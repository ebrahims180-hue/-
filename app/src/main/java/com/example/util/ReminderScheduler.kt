package com.example.util

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.widget.Toast
import com.example.model.Subscriber
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object ReminderScheduler {

    private const val HOURS_48_MILLIS = 48L * 60L * 60L * 1000L
    private const val DAY_MILLIS = 24L * 60L * 60L * 1000L

    data class RealTimeRenewalSchedule(
        val renewalDay: Int,
        val effectiveDayInNextCycle: Int,
        val nextRenewalMillis: Long,
        val nextRenewalDateAr: String,
        val shortNextDateAr: String,
        val next48hReminderMillis: Long,
        val next48hReminderDateAr: String,
        val daysRemaining: Int,
        val hoursRemaining: Int,
        val countdownLabelAr: String,
        val isDueToday: Boolean,
        val isWithin48Hours: Boolean,
        val daysSinceLastCycle: Int
    )

    fun clampedDayInMonth(renewalDay: Int, year: Int, monthZeroBased: Int): Int {
        val temp = Calendar.getInstance().apply {
            set(Calendar.YEAR, year)
            set(Calendar.MONTH, monthZeroBased)
            set(Calendar.DAY_OF_MONTH, 1)
        }
        val maxDay = temp.getActualMaximum(Calendar.DAY_OF_MONTH)
        return renewalDay.coerceIn(1, maxDay)
    }

    fun getRealMonthLabels(nowMillis: Long = System.currentTimeMillis()): Pair<String, String> {
        val currentCal = Calendar.getInstance().apply { timeInMillis = nowMillis }
        val prevCal = (currentCal.clone() as Calendar).apply { add(Calendar.MONTH, -1) }
        val curLabel = "شهر ${currentCal.get(Calendar.MONTH) + 1}/${currentCal.get(Calendar.YEAR) % 100}"
        val prevLabel = "شهر ${prevCal.get(Calendar.MONTH) + 1}/${prevCal.get(Calendar.YEAR) % 100}"
        return curLabel to prevLabel
    }

    fun formatLiveClockDateAr(nowMillis: Long = System.currentTimeMillis()): Pair<String, String> {
        val dateStr = try {
            SimpleDateFormat("EEEE d MMMM yyyy", Locale("ar", "EG")).format(Date(nowMillis))
        } catch (_: Exception) {
            SimpleDateFormat("yyyy/MM/dd", Locale.US).format(Date(nowMillis))
        }
        val timeStr = try {
            SimpleDateFormat("hh:mm a", Locale("ar", "EG")).format(Date(nowMillis))
        } catch (_: Exception) {
            SimpleDateFormat("hh:mm a", Locale.US).format(Date(nowMillis))
        }
        return dateStr to timeStr
    }

    fun formatLiveClockSummaryAr(nowMillis: Long = System.currentTimeMillis()): String {
        val (d, t) = formatLiveClockDateAr(nowMillis)
        return "$d • $t"
    }

    fun calculateDaysSinceLastRenewal(
        renewalDay: Int,
        nowMillis: Long = System.currentTimeMillis()
    ): Int {
        val todayStart = Calendar.getInstance().apply {
            timeInMillis = nowMillis
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val todayDay = todayStart.get(Calendar.DAY_OF_MONTH)
        val clampedThisMonth = clampedDayInMonth(
            renewalDay,
            todayStart.get(Calendar.YEAR),
            todayStart.get(Calendar.MONTH)
        )
        val lastCal = (todayStart.clone() as Calendar).apply {
            if (clampedThisMonth > todayDay) {
                add(Calendar.MONTH, -1)
            }
            val clamped = clampedDayInMonth(
                renewalDay,
                get(Calendar.YEAR),
                get(Calendar.MONTH)
            )
            set(Calendar.DAY_OF_MONTH, clamped)
        }
        val diff = ((todayStart.timeInMillis - lastCal.timeInMillis) / DAY_MILLIS).toInt()
        return diff.coerceAtLeast(0)
    }

    fun calculateRealTimeRenewalSchedule(
        renewalDay: Int,
        nowMillis: Long = System.currentTimeMillis()
    ): RealTimeRenewalSchedule {
        val safeRequestedDay = renewalDay.coerceIn(1, 31)
        val nowCal = Calendar.getInstance().apply { timeInMillis = nowMillis }
        val todayStart = (nowCal.clone() as Calendar).apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }

        val currentClamped = clampedDayInMonth(
            safeRequestedDay,
            todayStart.get(Calendar.YEAR),
            todayStart.get(Calendar.MONTH)
        )
        val todayDay = todayStart.get(Calendar.DAY_OF_MONTH)
        val isDueToday = todayDay == currentClamped

        val targetStart = (todayStart.clone() as Calendar).apply {
            if (todayDay > currentClamped) {
                add(Calendar.MONTH, 1)
            }
            val nextClamped = clampedDayInMonth(
                safeRequestedDay,
                get(Calendar.YEAR),
                get(Calendar.MONTH)
            )
            set(Calendar.DAY_OF_MONTH, nextClamped)
        }

        val effectiveNextDay = targetStart.get(Calendar.DAY_OF_MONTH)
        val nextRenewalMillis = (targetStart.clone() as Calendar).apply {
            set(Calendar.HOUR_OF_DAY, 9)
            set(Calendar.MINUTE, 0)
        }.timeInMillis

        val fullDateAr = try {
            SimpleDateFormat("EEEE d MMMM yyyy", Locale("ar", "EG")).format(Date(targetStart.timeInMillis))
        } catch (_: Exception) {
            SimpleDateFormat("yyyy/MM/dd", Locale.US).format(Date(targetStart.timeInMillis))
        }
        val shortDateAr = try {
            SimpleDateFormat("d MMMM", Locale("ar", "EG")).format(Date(targetStart.timeInMillis))
        } catch (_: Exception) {
            SimpleDateFormat("dd/MM", Locale.US).format(Date(targetStart.timeInMillis))
        }

        val next48hMs = calculateNext48hReminderTimeMillis(safeRequestedDay, nowMillis)
        val next48hDateAr = try {
            SimpleDateFormat("d MMMM • hh:mm a", Locale("ar", "EG")).format(Date(next48hMs))
        } catch (_: Exception) {
            SimpleDateFormat("dd/MM HH:mm", Locale.US).format(Date(next48hMs))
        }

        val diffMillis = (targetStart.timeInMillis - nowMillis).coerceAtLeast(0L)
        val totalHours = diffMillis / (60L * 60L * 1000L)
        val calendarDaysDiff = ((targetStart.timeInMillis - todayStart.timeInMillis) / DAY_MILLIS).toInt().coerceAtLeast(0)
        val remHours = (totalHours % 24L).toInt()
        val remWholeDays = (totalHours / 24L).toInt()

        val countdownLabelAr = when {
            isDueToday -> "اليوم موعد التجديد! 🔔"
            calendarDaysDiff == 1 -> if (remHours > 0) "غداً • متبقي $totalHours ساعة" else "غداً موعد التجديد"
            remWholeDays >= 1 -> if (remHours > 0) "متبقي $remWholeDays يوم و $remHours س" else "متبقي $remWholeDays يوم"
            else -> "متبقي $remHours ساعة"
        }

        return RealTimeRenewalSchedule(
            renewalDay = safeRequestedDay,
            effectiveDayInNextCycle = effectiveNextDay,
            nextRenewalMillis = nextRenewalMillis,
            nextRenewalDateAr = if (isDueToday) "اليوم ($fullDateAr)" else fullDateAr,
            shortNextDateAr = if (isDueToday) "اليوم ($shortDateAr)" else shortDateAr,
            next48hReminderMillis = next48hMs,
            next48hReminderDateAr = next48hDateAr,
            daysRemaining = calendarDaysDiff,
            hoursRemaining = remHours,
            countdownLabelAr = countdownLabelAr,
            isDueToday = isDueToday,
            isWithin48Hours = calendarDaysDiff in 0..2,
            daysSinceLastCycle = calculateDaysSinceLastRenewal(safeRequestedDay, nowMillis)
        )
    }

    /**
     * يحسب توقيت التنبيه القادم (قبل موعد التجديد بـ 48 ساعة عند الساعة 09:00 صباحاً).
     */
    fun calculateNext48hReminderTimeMillis(
        renewalDay: Int,
        nowMillis: Long = System.currentTimeMillis()
    ): Long {
        val cal = Calendar.getInstance().apply {
            timeInMillis = nowMillis
            set(Calendar.DAY_OF_MONTH, clampedDayInMonth(renewalDay, get(Calendar.YEAR), get(Calendar.MONTH)))
            set(Calendar.HOUR_OF_DAY, 9)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }

        var triggerTime = cal.timeInMillis - HOURS_48_MILLIS
        while (triggerTime <= nowMillis) {
            cal.add(Calendar.MONTH, 1)
            cal.set(Calendar.DAY_OF_MONTH, clampedDayInMonth(renewalDay, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH)))
            triggerTime = cal.timeInMillis - HOURS_48_MILLIS
        }
        return triggerTime
    }

    fun formatReminderDateArabic(timeMillis: Long): String {
        return try {
            val sdf = SimpleDateFormat("EEEE d MMMM yyyy - hh:mm a", Locale("ar", "EG"))
            sdf.format(Date(timeMillis))
        } catch (_: Exception) {
            SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(Date(timeMillis))
        }
    }

    fun scheduleSubscriberReminder(context: Context, subscriber: Subscriber): Long {
        RenewalReminderReceiver.ensureChannelCreated(context)
        val triggerAtMillis = calculateNext48hReminderTimeMillis(subscriber.renewalDay)

        val intent = Intent(context, RenewalReminderReceiver::class.java).apply {
            putExtra(RenewalReminderReceiver.EXTRA_SUB_ID, subscriber.id)
            putExtra(RenewalReminderReceiver.EXTRA_SUB_NAME, subscriber.name)
            putExtra(RenewalReminderReceiver.EXTRA_SUB_QUOTA, subscriber.quota)
            putExtra(RenewalReminderReceiver.EXTRA_SUB_PRICE, subscriber.price)
            putExtra(RenewalReminderReceiver.EXTRA_RENEWAL_DAY, subscriber.renewalDay)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            subscriber.id.hashCode(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager
        alarmManager?.setAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            triggerAtMillis,
            pendingIntent
        )
        return triggerAtMillis
    }

    fun cancelSubscriberReminder(context: Context, subscriberId: String) {
        val intent = Intent(context, RenewalReminderReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            subscriberId.hashCode(),
            intent,
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
        )
        if (pendingIntent != null) {
            val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager
            alarmManager?.cancel(pendingIntent)
            pendingIntent.cancel()
        }
    }

    fun sendImmediateTestNotification(
        context: Context,
        name: String,
        quota: Int,
        price: Int,
        renewalDay: Int
    ) {
        val cleanName = name.ifBlank { "مشترك تجريبي" }
        RenewalReminderReceiver.showLocalNotification(
            context = context,
            subId = "test_${System.currentTimeMillis()}",
            subName = cleanName,
            subQuota = quota,
            subPrice = price,
            renewalDay = renewalDay
        )
        Toast.makeText(
            context,
            "🔔 تم إرسال إشعار التذكير المحلي (قبل 48 ساعة) للمشترك: $cleanName",
            Toast.LENGTH_SHORT
        ).show()
    }

    /**
     * جدولة المهام الخلفية التلقائية حسب أيام التجديد المتزامنة مع التاريخ الفعلي:
     * - تحديث حالة 'تم الدفع' إلى 'لم يدفع' مع استثناء 'تأجيل دفع'
     * - إنشاء التقرير النصي التلقائي في نهاية يوم التجديد للمتأخرين وعرضه عند فتح التطبيق
     */
    fun scheduleMonthlyCycleBackgroundJobs(
        context: Context,
        customDays: Collection<Int> = emptyList()
    ) {
        try {
            val appContext = context.applicationContext
            RenewalReminderReceiver.ensureChannelCreated(appContext)
            val alarmManager = appContext.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return

            val allDays = (listOf(1, 16) + customDays.map { it.coerceIn(1, 31) }).distinct()
            allDays.forEach { groupDay ->
                // 1. منبه بداية يوم التجديد (00:05 صباحاً)
                val startTriggerMs = calculateNextMonthlyCycleTimeMillis(groupDay, hourOfDay = 0, minute = 5)
                val startIntent = Intent(appContext, RenewalReminderReceiver::class.java).apply {
                    action = RenewalReminderReceiver.ACTION_BACKGROUND_CYCLE_RENEWAL
                    putExtra(RenewalReminderReceiver.EXTRA_RENEWAL_DAY, groupDay)
                }
                val startPending = PendingIntent.getBroadcast(
                    appContext,
                    8000 + groupDay,
                    startIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, startTriggerMs, startPending)

                // 2. منبه نهاية يوم التجديد (23:30 مساءً) لإصدار التقرير النصي التلقائي للمتأخرين
                val eodTriggerMs = calculateNextMonthlyCycleTimeMillis(groupDay, hourOfDay = 23, minute = 30)
                val eodIntent = Intent(appContext, RenewalReminderReceiver::class.java).apply {
                    action = RenewalReminderReceiver.ACTION_END_OF_DAY_UNPAID_REPORT
                    putExtra(RenewalReminderReceiver.EXTRA_RENEWAL_DAY, groupDay)
                }
                val eodPending = PendingIntent.getBroadcast(
                    appContext,
                    9000 + groupDay,
                    eodIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, eodTriggerMs, eodPending)

                // 3. منبه التذكير التلقائي قبل الموعد بيومين (48 ساعة) لكل موعد تجديد
                val twoDayBeforeGroupMs = calculateNext48hReminderTimeMillis(groupDay)
                val twoDayGroupIntent = Intent(appContext, RenewalReminderReceiver::class.java).apply {
                    action = RenewalReminderReceiver.ACTION_GROUP_48H_ADVANCE_ALERT
                    putExtra(RenewalReminderReceiver.EXTRA_RENEWAL_DAY, groupDay)
                }
                val twoDayGroupPending = PendingIntent.getBroadcast(
                    appContext,
                    7000 + groupDay,
                    twoDayGroupIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, twoDayBeforeGroupMs, twoDayGroupPending)
            }
        } catch (_: Exception) {
        }
    }

    /**
     * يقوم بتسجيل وجدولة تنبيهات التجديد تلقائياً لجميع المشتركين قبل موعد التجديد بيومين (48 ساعة).
     */
    fun scheduleAllSubscribersTwoDayReminders(
        context: Context,
        subscribers: List<Subscriber>,
        lines: List<com.example.model.RouterLine> = emptyList()
    ) {
        try {
            val appContext = context.applicationContext
            RenewalReminderReceiver.ensureChannelCreated(appContext)
            val linesById = lines.associateBy { it.id }
            subscribers.forEach { sub ->
                if (sub.isArchived) {
                    cancelSubscriberReminder(appContext, sub.id)
                } else {
                    val effectiveDay = linesById[sub.lineId]?.renewalDay ?: sub.renewalDay
                    scheduleSubscriberReminder(appContext, sub.copy(renewalDay = effectiveDay))
                }
            }
        } catch (_: Exception) {
        }
    }

    /**
     * يحسب تاريخ التجديد القادم للمشترك بالملي ثانية.
     */
    fun calculateNextRenewalTimeMillis(renewalDay: Int, nowMillis: Long = System.currentTimeMillis()): Long {
        val todayCal = Calendar.getInstance().apply { timeInMillis = nowMillis }
        val todayDay = todayCal.get(Calendar.DAY_OF_MONTH)
        val currentClamped = clampedDayInMonth(renewalDay, todayCal.get(Calendar.YEAR), todayCal.get(Calendar.MONTH))
        val cal = Calendar.getInstance().apply {
            timeInMillis = nowMillis
            if (currentClamped < todayDay) {
                add(Calendar.MONTH, 1)
            }
            set(Calendar.DAY_OF_MONTH, clampedDayInMonth(renewalDay, get(Calendar.YEAR), get(Calendar.MONTH)))
            set(Calendar.HOUR_OF_DAY, 9)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return cal.timeInMillis
    }

    /**
     * يحسب عدد الأيام المتبقية حتى موعد التجديد القادم (0 = اليوم هو يوم التجديد، 1 = غداً، 2 = بعد يومين).
     */
    fun calculateDaysUntilRenewal(renewalDay: Int, nowMillis: Long = System.currentTimeMillis()): Int {
        val todayCal = Calendar.getInstance().apply {
            timeInMillis = nowMillis
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val todayDay = todayCal.get(Calendar.DAY_OF_MONTH)
        val currentClamped = clampedDayInMonth(renewalDay, todayCal.get(Calendar.YEAR), todayCal.get(Calendar.MONTH))
        if (currentClamped == todayDay) return 0
        val targetCal = (todayCal.clone() as Calendar).apply {
            if (currentClamped < todayDay) {
                add(Calendar.MONTH, 1)
            }
            set(Calendar.DAY_OF_MONTH, clampedDayInMonth(renewalDay, get(Calendar.YEAR), get(Calendar.MONTH)))
        }
        val diffMs = targetCal.timeInMillis - todayCal.timeInMillis
        return ((diffMs + (12L * 3600_000L)) / DAY_MILLIS).toInt().coerceAtLeast(0)
    }

    /**
     * يحسب يوم الشهر الذي يوافق "قبل موعد التجديد بيومين" داخل شهر وسنة معينين لعرضه في التقويم التفاعلي.
     */
    fun getTwoDayAdvanceAlertDayInMonth(renewalDay: Int, year: Int, monthZeroBased: Int): Int {
        val safeDay = clampedDayInMonth(renewalDay, year, monthZeroBased)
        if (safeDay > 2) return safeDay - 2
        val cal = Calendar.getInstance().apply {
            set(Calendar.YEAR, year)
            set(Calendar.MONTH, monthZeroBased)
            set(Calendar.DAY_OF_MONTH, 1)
        }
        val maxDaysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
        return if (safeDay == 1) (maxDaysInMonth - 1).coerceAtLeast(27) else maxDaysInMonth
    }

    private fun calculateNextMonthlyCycleTimeMillis(dayOfMonth: Int, hourOfDay: Int, minute: Int): Long {
        val now = System.currentTimeMillis()
        val cal = Calendar.getInstance().apply {
            set(Calendar.DAY_OF_MONTH, clampedDayInMonth(dayOfMonth, get(Calendar.YEAR), get(Calendar.MONTH)))
            set(Calendar.HOUR_OF_DAY, hourOfDay)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        while (cal.timeInMillis <= now) {
            cal.add(Calendar.MONTH, 1)
            cal.set(Calendar.DAY_OF_MONTH, clampedDayInMonth(dayOfMonth, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH)))
        }
        return cal.timeInMillis
    }
}
