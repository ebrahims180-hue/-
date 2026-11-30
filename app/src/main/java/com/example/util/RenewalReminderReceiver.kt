package com.example.util

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R
import com.example.model.DefaultDatabase

class RenewalReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action
        if (action == ACTION_BACKGROUND_CYCLE_RENEWAL || action == ACTION_END_OF_DAY_UNPAID_REPORT) {
            val groupDay = intent.getIntExtra(EXTRA_RENEWAL_DAY, 1)
            val report = DefaultDatabase.executeBackgroundCycleRenewalAndReport(
                context = context,
                groupDay = groupDay,
                isAutoTriggered = true
            )
            if (report != null) {
                showCycleRenewalNotification(
                    context = context,
                    groupDay = groupDay,
                    renewedCount = report.renewedSubscribersCount,
                    excludedPostponedCount = report.excludedPostponedCount,
                    unpaidCount = report.previousUnpaidSubscribers.size,
                    totalUnpaid = report.totalUnpaidAmount
                )
            }
            ReminderScheduler.scheduleMonthlyCycleBackgroundJobs(context)
            return
        }

        if (action == ACTION_GROUP_48H_ADVANCE_ALERT) {
            val groupDay = intent.getIntExtra(EXTRA_RENEWAL_DAY, 1)
            val (_, lines, subscribers) = DefaultDatabase.loadState(context)
            val linesById = lines.associateBy { it.id }
            val matchingSubs = subscribers.filter { sub ->
                val effDay = linesById[sub.lineId]?.renewalDay ?: sub.renewalDay
                effDay == groupDay
            }
            val unpaidCount = matchingSubs.count { !it.paid }
            val totalExpected = matchingSubs.sumOf { it.totalPrice }
            showGroup48hAdvanceNotification(
                context = context,
                groupDay = groupDay,
                totalSubsCount = matchingSubs.size,
                unpaidCount = unpaidCount,
                totalExpectedAmount = totalExpected
            )
            ReminderScheduler.scheduleMonthlyCycleBackgroundJobs(context)
            return
        }

        val subId = intent.getStringExtra(EXTRA_SUB_ID) ?: "sub_default"
        val subName = intent.getStringExtra(EXTRA_SUB_NAME) ?: "مشترك"
        val subQuota = intent.getIntExtra(EXTRA_SUB_QUOTA, 30)
        val subPrice = intent.getIntExtra(EXTRA_SUB_PRICE, 310)
        val renewalDay = intent.getIntExtra(EXTRA_RENEWAL_DAY, 1)

        showLocalNotification(
            context = context,
            subId = subId,
            subName = subName,
            subQuota = subQuota,
            subPrice = subPrice,
            renewalDay = renewalDay
        )
    }

    companion object {
        const val CHANNEL_ID = "renewal_48h_reminders_channel"
        const val ACTION_BACKGROUND_CYCLE_RENEWAL = "com.example.ACTION_BACKGROUND_CYCLE_RENEWAL"
        const val ACTION_END_OF_DAY_UNPAID_REPORT = "com.example.ACTION_END_OF_DAY_UNPAID_REPORT"
        const val ACTION_GROUP_48H_ADVANCE_ALERT = "com.example.ACTION_GROUP_48H_ADVANCE_ALERT"
        const val EXTRA_SUB_ID = "extra_sub_id"
        const val EXTRA_SUB_NAME = "extra_sub_name"
        const val EXTRA_SUB_QUOTA = "extra_sub_quota"
        const val EXTRA_SUB_PRICE = "extra_sub_price"
        const val EXTRA_RENEWAL_DAY = "extra_renewal_day"

        fun ensureChannelCreated(context: Context) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val channel = NotificationChannel(
                    CHANNEL_ID,
                    "تذكيرات وتجديدات الباقات الشهرية",
                    NotificationManager.IMPORTANCE_HIGH
                ).apply {
                    description = "إشعارات تنبيه تجديد الباقات وتقارير المتأخرين ليوم 1 ويوم 16"
                }
                val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
                nm?.createNotificationChannel(channel)
            }
        }

        fun showCycleRenewalNotification(
            context: Context,
            groupDay: Int,
            renewedCount: Int,
            excludedPostponedCount: Int,
            unpaidCount: Int,
            totalUnpaid: Int
        ) {
            ensureChannelCreated(context)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                val granted = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
                if (!granted) return
            }

            val openAppIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val pendingIntent = PendingIntent.getActivity(
                context,
                9500 + groupDay,
                openAppIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val title = "👑 دورة تحصيل جديدة لجروب يوم $groupDay + تقرير المتأخرين"
            val message = buildString {
                append("تم تحديث حالة ($renewedCount) مشترك إلى «لم يدفع» استعداداً لدورة التجديد الجديدة")
                if (excludedPostponedCount > 0) {
                    append(" مع استثناء ($excludedPostponedCount) مؤجل دفع ⏳.")
                } else {
                    append(".")
                }
                append(" المتأخرون من الباقات السابقة: $unpaidCount مشترك ($totalUnpaid ج.م). اضغط لعرض التقرير.")
            }

            val notification = NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle(title)
                .setContentText(message)
                .setStyle(NotificationCompat.BigTextStyle().bigText(message))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .setContentIntent(pendingIntent)
                .build()

            try {
                NotificationManagerCompat.from(context).notify(9500 + groupDay, notification)
            } catch (_: SecurityException) {
            }
        }

        fun showLocalNotification(
            context: Context,
            subId: String,
            subName: String,
            subQuota: Int,
            subPrice: Int,
            renewalDay: Int
        ) {
            ensureChannelCreated(context)

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                val granted = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
                if (!granted) return
            }

            val openAppIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val pendingIntent = PendingIntent.getActivity(
                context,
                subId.hashCode(),
                openAppIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val title = "⏰ تذكير تجديد باقة: $subName (بعد 48 ساعة)"
            val message =
                "يتبقى 48 ساعة على موعد تجديد باقة المشترك $subName ($subQuota GB - مطلوب $subPrice ج.م) يوم $renewalDay من الشهر."

            val notification = NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle(title)
                .setContentText(message)
                .setStyle(NotificationCompat.BigTextStyle().bigText(message))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .setContentIntent(pendingIntent)
                .build()

            try {
                NotificationManagerCompat.from(context).notify(subId.hashCode(), notification)
            } catch (_: SecurityException) {
            }
        }

        fun showGroup48hAdvanceNotification(
            context: Context,
            groupDay: Int,
            totalSubsCount: Int,
            unpaidCount: Int,
            totalExpectedAmount: Int
        ) {
            ensureChannelCreated(context)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                val granted = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
                if (!granted) return
            }

            val openAppIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val pendingIntent = PendingIntent.getActivity(
                context,
                7500 + groupDay,
                openAppIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val title = "📅 تنبيه تقويم التجديد: يتبقى يومان على تجديد جروب يوم $groupDay"
            val message =
                "تذكير تلقائي من تقويم We Gold: بعد يومين يحين موعد تجديد باقات جروب يوم $groupDay لعدد ($totalSubsCount) مشترك بإجمالي ($totalExpectedAmount ج.م) — متبقي بدون سداد حالياً: ($unpaidCount) مشترك."

            val notification = NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle(title)
                .setContentText(message)
                .setStyle(NotificationCompat.BigTextStyle().bigText(message))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .setContentIntent(pendingIntent)
                .build()

            try {
                NotificationManagerCompat.from(context).notify(7500 + groupDay, notification)
            } catch (_: SecurityException) {
            }
        }
    }
}
