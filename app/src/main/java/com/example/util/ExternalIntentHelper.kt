package com.example.util

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.net.Uri
import android.provider.CalendarContract
import android.util.Base64
import android.widget.Toast
import androidx.core.content.FileProvider
import com.example.model.AppSettings
import com.example.model.RouterLine
import com.example.model.Subscriber
import com.example.model.WhatsAppMessageType
import java.io.File
import java.io.FileOutputStream
import java.net.URLDecoder
import java.nio.charset.StandardCharsets
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object ExternalIntentHelper {

    fun cleanEgyptianPhone(phone: String): String {
        var clean = phone.replace(Regex("[^0-9]"), "")
        if (clean.startsWith("0")) {
            clean = "2$clean"
        } else if (!clean.startsWith("20") && clean.length == 10) {
            clean = "20$clean"
        }
        return clean
    }

    fun formatMessageForSubscriber(
        sub: Subscriber,
        line: RouterLine?,
        settings: AppSettings
    ): String {
        val defaultType = if (sub.paid) {
            WhatsAppMessageType.RENEWAL_CONFIRMATION
        } else {
            WhatsAppMessageType.PAYMENT_REMINDER
        }
        return formatMessageForSubscriberByType(sub, line, settings, defaultType)
    }

    fun formatMessageForSubscriberByType(
        sub: Subscriber,
        line: RouterLine?,
        settings: AppSettings,
        type: WhatsAppMessageType
    ): String {
        val tpl = settings.getTemplateForType(type)
        val lineName = line?.name ?: "الخط الأساسي"
        val effectiveRenewalDay = line?.renewalDay ?: sub.renewalDay
        val requiredAmount = if (type == WhatsAppMessageType.PAYMENT_REMINDER && !sub.paid) {
            sub.unpaidAmount
        } else {
            sub.totalPrice
        }
        val quotaDisplay = if (type == WhatsAppMessageType.PAYMENT_REMINDER && !sub.paid && sub.extraPrice > 0 && sub.extraQuota > 0) {
            "${sub.extraQuota} (باقة إضافية)"
        } else {
            sub.totalQuota.toString()
        }
        val delayText = if (!sub.paid) {
            sub.formatOverdueDurationAr(effectiveRenewalDay = effectiveRenewalDay)
        } else {
            ""
        }
        val baseMsg = tpl
            .replace("{الاسم}", sub.name)
            .replace("[اسم المشترك]", sub.name)
            .replace("{الرقم}", sub.phone)
            .replace("[رقم المشترك]", sub.phone)
            .replace("{الجيجات}", quotaDisplay)
            .replace("{المبلغ}", requiredAmount.toString())
            .replace("[المبلغ]", requiredAmount.toString())
            .replace("{ميعاد_التجديد}", effectiveRenewalDay.toString())
            .replace("{رقم_الكاش}", settings.cashNumber)
            .replace("{انستاباي}", settings.instapayAccount)
            .replace("{حساب_انستاباي}", settings.instapayAccount)
            .replace("{اسم_الكاش}", settings.cashOwnerName)
            .replace("{الخط}", lineName)
            .replace("{مدة_التأخير}", delayText)

        var finalMsg = if (sub.extraPrice > 0) {
            val extraGbText = if (sub.extraQuota > 0) "(${sub.extraQuota} جيجا) " else ""
            when (type) {
                WhatsAppMessageType.PAYMENT_REMINDER -> {
                    val suffix = if (!sub.paid) {
                        "(ملاحظة: المبلغ المطلوب غير المسدد هو ${sub.extraPrice} ج.م ثمن الباقة الإضافية ${extraGbText}فقط)"
                    } else {
                        "(شامل الباقة الإضافية ${extraGbText}بقيمة ${sub.extraPrice} ج.م)"
                    }
                    if (baseMsg.contains(suffix)) baseMsg else "$baseMsg\n$suffix"
                }
                WhatsAppMessageType.RENEWAL_CONFIRMATION -> {
                    val suffix = "(شامل الباقة الإضافية ${extraGbText}ليصبح الإجمالي ${sub.totalQuota} جيجا)"
                    if (baseMsg.contains(suffix)) baseMsg else "$baseMsg\n$suffix"
                }
                WhatsAppMessageType.PAYMENT_CONFIRMATION,
                WhatsAppMessageType.PRE_RENEWAL_48H_CONFIRMATION -> {
                    val suffix = "(شامل الباقة الإضافية ${extraGbText}بقيمة ${sub.extraPrice} ج.م)"
                    if (baseMsg.contains(suffix)) baseMsg else "$baseMsg\n$suffix"
                }
            }
        } else {
            baseMsg
        }
        if (type == WhatsAppMessageType.PAYMENT_REMINDER && !sub.paid) {
            val effectiveMonths = sub.effectiveOverdueMonths()
            val elapsedDays = sub.overdueElapsedDays(effectiveRenewalDay = effectiveRenewalDay)
            if (effectiveMonths >= 2 || elapsedDays > 0) {
                val overdueSuffix = "(تنبيه تأخير: $delayText — التراكمي التقديري: ${sub.accumulatedOverdueEstimate()} ج.م)"
                if (!finalMsg.contains("(تنبيه تأخير:") && !tpl.contains("{مدة_التأخير}")) {
                    finalMsg = "$finalMsg\n$overdueSuffix"
                }
            }
        }
        return finalMsg
    }

    fun sendSmartWhatsAppReminder(
        context: Context,
        sub: Subscriber,
        line: RouterLine?,
        settings: AppSettings
    ) {
        val msgType = if (sub.paid) {
            WhatsAppMessageType.PAYMENT_CONFIRMATION
        } else {
            WhatsAppMessageType.PAYMENT_REMINDER
        }
        val formattedMessage = formatMessageForSubscriberByType(sub, line, settings, msgType)
        openWhatsApp(context, sub.phone, formattedMessage, sub.name)
    }

    /**
     * يحوّل نص الرسالة المعدّل داخل نافذة واتساب إلى قالب محفوظ خاص بالبند الذي يتم التعديل فيه
     * مع استعادة المتغيرات الديناميكية ({الاسم}، {الرقم}، {الجيجات}، {المبلغ}، {ميعاد_التجديد}، {رقم_الكاش}، {اسم_الكاش}، {الخط}).
     */
    fun extractTemplateFromEditedMessage(
        editedMessage: String,
        sub: Subscriber,
        line: RouterLine?,
        settings: AppSettings,
        type: WhatsAppMessageType
    ): String {
        val lineName = line?.name ?: "الخط الأساسي"
        val effectiveRenewalDay = line?.renewalDay ?: sub.renewalDay
        val requiredAmount = if (type == WhatsAppMessageType.PAYMENT_REMINDER && !sub.paid) {
            sub.unpaidAmount
        } else {
            sub.totalPrice
        }
        val quotaDisplay = if (type == WhatsAppMessageType.PAYMENT_REMINDER && !sub.paid && sub.extraPrice > 0 && sub.extraQuota > 0) {
            "${sub.extraQuota} (باقة إضافية)"
        } else {
            sub.totalQuota.toString()
        }

        var tpl = editedMessage.trim()
        val overdueIdx = tpl.lastIndexOf("\n(تنبيه تأخير:")
        if (overdueIdx >= 0) {
            tpl = tpl.substring(0, overdueIdx).trimEnd()
        }
        if (sub.extraPrice > 0) {
            val extraGbText = if (sub.extraQuota > 0) "(${sub.extraQuota} جيجا) " else ""
            val possibleSuffixes = listOf(
                "\n(ملاحظة: المبلغ المطلوب غير المسدد هو ${sub.extraPrice} ج.م ثمن الباقة الإضافية ${extraGbText}فقط)",
                "\n(شامل الباقة الإضافية ${extraGbText}بقيمة ${sub.extraPrice} ج.م)",
                "\n(شامل الباقة الإضافية ${extraGbText}ليصبح الإجمالي ${sub.totalQuota} جيجا)"
            )
            possibleSuffixes.forEach { suffix ->
                if (tpl.endsWith(suffix)) {
                    tpl = tpl.removeSuffix(suffix).trimEnd()
                }
            }
        }

        if (sub.name.isNotBlank()) {
            tpl = tpl.replace(sub.name, "{الاسم}")
        }
        if (sub.phone.isNotBlank()) {
            tpl = tpl.replace("الخاصة برقم ${sub.phone}", "الخاصة برقم {الرقم}")
            tpl = tpl.replace(sub.phone, "{الرقم}")
        }
        if (lineName.isNotBlank()) {
            tpl = tpl.replace("($lineName)", "({الخط})")
            tpl = tpl.replace(lineName, "{الخط}")
        }
        if (settings.cashNumber.isNotBlank()) {
            tpl = tpl.replace(settings.cashNumber, "{رقم_الكاش}")
        }
        if (settings.cashOwnerName.isNotBlank()) {
            tpl = tpl.replace("(${settings.cashOwnerName})", "({اسم_الكاش})")
            tpl = tpl.replace(settings.cashOwnerName, "{اسم_الكاش}")
        }
        tpl = tpl.replace("($quotaDisplay جيجا)", "({الجيجات} جيجا)")
        tpl = tpl.replace("سعة الباقة المفعلة: $quotaDisplay جيجا", "سعة الباقة المفعلة: {الجيجات} جيجا")
        tpl = tpl.replace("باقتك الحالية: $quotaDisplay جيجا", "باقتك الحالية: {الجيجات} جيجا")
        tpl = tpl.replace("$requiredAmount ج.م", "{المبلغ} ج.م")
        tpl = tpl.replace("يوم $effectiveRenewalDay من", "يوم {ميعاد_التجديد} من")
        tpl = tpl.replace("يوم ${sub.renewalDay} من", "يوم {ميعاد_التجديد} من")
        return tpl.trim()
    }

    /**
     * توليد كارت صورة فخم لتأكيد تجديد الباقة باسم المشترك لإرفاقه مباشرة عبر واتساب
     */
    fun generateRenewalConfirmationCardUri(
        context: Context,
        sub: Subscriber,
        line: RouterLine?
    ): Uri? {
        return try {
            val width = 760
            val height = 480
            val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bitmap)

            // Deep Obsidian Black Background
            val bgPaint = Paint().apply { color = Color.rgb(14, 8, 20) }
            canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), bgPaint)

            // Outer Gold Card Frame
            val cardPaint = Paint().apply {
                color = Color.rgb(24, 15, 32)
                isAntiAlias = true
            }
            val goldBorderPaint = Paint().apply {
                color = Color.rgb(245, 158, 11)
                style = Paint.Style.STROKE
                strokeWidth = 4f
                isAntiAlias = true
            }
            canvas.drawRoundRect(RectF(22f, 22f, (width - 22).toFloat(), (height - 22).toFloat()), 28f, 28f, cardPaint)
            canvas.drawRoundRect(RectF(22f, 22f, (width - 22).toFloat(), (height - 22).toFloat()), 28f, 28f, goldBorderPaint)

            // Header Title
            val headerPaint = Paint().apply {
                color = Color.rgb(252, 211, 77)
                textSize = 28f
                isFakeBoldText = true
                isAntiAlias = true
                textAlign = Paint.Align.CENTER
            }
            canvas.drawText("✨ We Gold — تأكيد تجديد الباقة ✨", width / 2f, 82f, headerPaint)

            val subTitlePaint = Paint().apply {
                color = Color.rgb(203, 187, 168)
                textSize = 15f
                isAntiAlias = true
                textAlign = Paint.Align.CENTER
            }
            val dateStr = SimpleDateFormat("yyyy/MM/dd - hh:mm a", Locale.US).format(Date())
            canvas.drawText("تاريخ التأكيد: $dateStr", width / 2f, 114f, subTitlePaint)

            // Subscriber Info Box
            val innerBoxPaint = Paint().apply {
                color = Color.rgb(18, 10, 24)
                isAntiAlias = true
            }
            canvas.drawRoundRect(RectF(50f, 138f, (width - 50).toFloat(), 370f), 20f, 20f, innerBoxPaint)
            canvas.drawRoundRect(
                RectF(50f, 138f, (width - 50).toFloat(), 370f),
                20f,
                20f,
                Paint(goldBorderPaint).apply { strokeWidth = 1.8f }
            )

            val labelPaint = Paint().apply {
                color = Color.rgb(251, 191, 36)
                textSize = 21f
                isFakeBoldText = true
                isAntiAlias = true
                textAlign = Paint.Align.CENTER
            }
            val valuePaint = Paint().apply {
                color = Color.rgb(255, 251, 242)
                textSize = 23f
                isFakeBoldText = true
                isAntiAlias = true
                textAlign = Paint.Align.CENTER
            }

            canvas.drawText("👤 المشترك: ${sub.name}", width / 2f, 186f, valuePaint)
            canvas.drawText("📦 سعة الباقة المفعلة: ${sub.totalQuota} GB", width / 2f, 236f, labelPaint)
            canvas.drawText("📶 الخط: ${line?.name ?: "الخط الأساسي"} • دورة يوم ${sub.renewalDay}", width / 2f, 286f, valuePaint)
            canvas.drawText("✅ الحالة: تم تجديد الباقة وتفعيلها بنجاح", width / 2f, 338f, labelPaint)

            val footerPaint = Paint().apply {
                color = Color.rgb(252, 211, 77)
                textSize = 15f
                isFakeBoldText = true
                isAntiAlias = true
                textAlign = Paint.Align.CENTER
            }
            canvas.drawText("We Gold • Ebrahim Sobhy — نتمنى لك استخداماً ممتعاً وسريعاً", width / 2f, 424f, footerPaint)

            val sharedDir = File(context.cacheDir, "shared").apply { if (!exists()) mkdirs() }
            val outFile = File(sharedDir, "we_gold_renewal_${sub.id}_${System.currentTimeMillis()}.png")
            FileOutputStream(outFile).use { fos ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 95, fos)
            }
            FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", outFile)
        } catch (_: Exception) {
            null
        }
    }

    /**
     * فتح واتساب مع إمكانية إرفاق صورة (في حالة تأكيد تجديد الباقة أو أي رسالة مرفقة بصورة)
     */
    fun openWhatsAppWithOptionalImage(
        context: Context,
        phone: String,
        message: String,
        imageUri: Uri?,
        subscriberName: String = ""
    ) {
        if (imageUri == null) {
            openWhatsApp(context, phone, message, subscriberName)
            return
        }

        val cleanPhone = cleanEgyptianPhone(phone)
        copyToClipboard(context, "رسالة واتساب", message)

        try {
            val sharedDir = File(context.cacheDir, "shared").apply { if (!exists()) mkdirs() }
            val outImgFile = File(sharedDir, "whatsapp_attached_${System.currentTimeMillis()}.jpg")
            context.contentResolver.openInputStream(imageUri)?.use { input ->
                FileOutputStream(outImgFile).use { output ->
                    input.copyTo(output)
                }
            }
            val fileProviderUri = if (outImgFile.exists() && outImgFile.length() > 0L) {
                FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", outImgFile)
            } else {
                imageUri
            }

            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "image/*"
                putExtra(Intent.EXTRA_STREAM, fileProviderUri)
                putExtra(Intent.EXTRA_TEXT, message)
                putExtra("jid", "$cleanPhone@s.whatsapp.net")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
            }

            val pm = context.packageManager
            val targetPackage = listOf("com.whatsapp", "com.whatsapp.w4b").firstOrNull { pkg ->
                try {
                    pm.getPackageInfo(pkg, 0)
                    true
                } catch (_: Exception) {
                    false
                }
            }

            if (targetPackage != null) {
                sendIntent.setPackage(targetPackage)
                context.startActivity(sendIntent)
                Toast.makeText(
                    context,
                    "جاري إرسال الصورة والرسالة عبر واتساب إلى $subscriberName...",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                context.startActivity(
                    Intent.createChooser(sendIntent, "إرسال صورة تأكيد التجديد عبر واتساب").apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                )
            }
        } catch (_: Exception) {
            openWhatsApp(context, phone, message, subscriberName)
        }
    }

    fun openWhatsApp(context: Context, phone: String, message: String, subscriberName: String = "") {
        val cleanPhone = cleanEgyptianPhone(phone)
        val encodedMsg = Uri.encode(message)
        val whatsappUri = Uri.parse("whatsapp://send?phone=$cleanPhone&text=$encodedMsg")

        try {
            val intent = Intent(Intent.ACTION_VIEW, whatsappUri).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            if (subscriberName.isNotEmpty()) {
                Toast.makeText(
                    context,
                    "جاري فتح واتساب لمراسلة $subscriberName...",
                    Toast.LENGTH_SHORT
                ).show()
            }
        } catch (_: ActivityNotFoundException) {
            try {
                val webUri = Uri.parse("https://wa.me/$cleanPhone?text=$encodedMsg")
                val webIntent = Intent(Intent.ACTION_VIEW, webUri).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(webIntent)
            } catch (_: Exception) {
                Toast.makeText(
                    context,
                    "تطبيق واتساب أو المتصفح غير متاح على هذا الجهاز",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    fun openDialer(context: Context, phone: String) {
        val clean = phone.replace(Regex("[^0-9+]"), "")
        try {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$clean")).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(context, "تعذر فتح تطبيق الاتصال", Toast.LENGTH_SHORT).show()
        }
    }

    fun openSms(context: Context, phone: String, message: String) {
        val clean = phone.replace(Regex("[^0-9+]"), "")
        try {
            val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:$clean")).apply {
                putExtra("sms_body", message)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        } catch (_: Exception) {
            try {
                val fallback = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("sms:$clean?body=${Uri.encode(message)}")
                ).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(fallback)
            } catch (_: Exception) {
                Toast.makeText(context, "تعذر فتح تطبيق الرسائل النصية", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun exportAndOpenCalendarIcs(
        context: Context,
        renewalDay: Int,
        subscribersCount: Int,
        totalAmount: Int
    ) {
        val nextRenewalMs = ReminderScheduler.calculateNextRenewalTimeMillis(renewalDay)
        val startCal = Calendar.getInstance().apply {
            timeInMillis = nextRenewalMs
            set(Calendar.HOUR_OF_DAY, 9)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val year = startCal.get(Calendar.YEAR)
        val monthZeroBased = startCal.get(Calendar.MONTH)
        val actualDay = startCal.get(Calendar.DAY_OF_MONTH)
        val endCal = Calendar.getInstance().apply {
            timeInMillis = startCal.timeInMillis
            set(Calendar.HOUR_OF_DAY, 10)
        }

        val monthStr = String.format("%02d", monthZeroBased + 1)
        val dayStr = String.format("%02d", actualDay)
        val dtStart = "${year}${monthStr}${dayStr}T090000"
        val dtEnd = "${year}${monthStr}${dayStr}T100000"
        val title = "تجديد باقات الإنترنت - يوم $renewalDay ($subscribersCount مشترك)"
        val description =
            "تذكير شهري بتحصيل وتجديد باقات الإنترنت لمشتركي يوم $renewalDay من الشهر. إجمالي التحصيل: $totalAmount ج.م"

        val icsContent = buildString {
            append("BEGIN:VCALENDAR\r\n")
            append("VERSION:2.0\r\n")
            append("PRODID:-//NetSubscribersManager//AR\r\n")
            append("BEGIN:VEVENT\r\n")
            append("DTSTART:$dtStart\r\n")
            append("DTEND:$dtEnd\r\n")
            append("RRULE:FREQ=MONTHLY\r\n")
            append("SUMMARY:$title\r\n")
            append("DESCRIPTION:$description\r\n")
            append("END:VEVENT\r\n")
            append("END:VCALENDAR\r\n")
        }

        // First write the .ics file and try opening via FileProvider (text/calendar) or CalendarContract
        try {
            val calDir = File(context.cacheDir, "calendar")
            if (!calDir.exists()) calDir.mkdirs()
            val icsFile = File(calDir, "renewal_day_$renewalDay.ics")
            FileOutputStream(icsFile).use { fos ->
                fos.write(icsContent.toByteArray(StandardCharsets.UTF_8))
            }

            val contentUri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                icsFile
            )

            val viewIcsIntent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(contentUri, "text/calendar")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
            }

            if (viewIcsIntent.resolveActivity(context.packageManager) != null) {
                context.startActivity(viewIcsIntent)
                Toast.makeText(
                    context,
                    "تم إنشاء وفتح ملف التقويم (.ics) لموعد تجديد يوم $renewalDay",
                    Toast.LENGTH_SHORT
                ).show()
                return
            }
        } catch (_: Exception) {
        }

        // Fallback to CalendarContract.Events.CONTENT_URI so it works on all Android devices
        try {
            val insertIntent = Intent(Intent.ACTION_INSERT).apply {
                data = CalendarContract.Events.CONTENT_URI
                putExtra(CalendarContract.Events.TITLE, title)
                putExtra(CalendarContract.Events.DESCRIPTION, description)
                putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, startCal.timeInMillis)
                putExtra(CalendarContract.EXTRA_EVENT_END_TIME, endCal.timeInMillis)
                putExtra(CalendarContract.Events.RRULE, "FREQ=MONTHLY")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(insertIntent)
            Toast.makeText(
                context,
                "جاري فتح التقويم لإضافة تذكير يوم $renewalDay...",
                Toast.LENGTH_SHORT
            ).show()
        } catch (_: Exception) {
            copyToClipboard(context, "تذكير التقويم", "$title\n$description")
            Toast.makeText(
                context,
                "تم حفظ ملف .ics ونسخ تفاصيل التذكير للحافظة (يوم $renewalDay)",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun handleWebUrlOverride(context: Context, url: String): Boolean {
        if (url.startsWith("file:///")) return false

        if (url.startsWith("data:text/calendar") || url.endsWith(".ics")) {
            handleCalendarDataUri(context, url)
            return true
        }

        if (url.startsWith("tel:")) {
            openDialer(context, url.removePrefix("tel:"))
            return true
        }

        if (url.startsWith("sms:") || url.startsWith("smsto:")) {
            try {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(intent)
            } catch (_: Exception) {
                Toast.makeText(context, "تعذر فتح تطبيق الرسائل", Toast.LENGTH_SHORT).show()
            }
            return true
        }

        if (url.startsWith("whatsapp://") || url.contains("wa.me/") || url.contains("api.whatsapp.com")) {
            try {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(intent)
            } catch (_: ActivityNotFoundException) {
                if (url.startsWith("whatsapp://send")) {
                    val parsed = Uri.parse(url)
                    val phone = parsed.getQueryParameter("phone").orEmpty()
                    val text = parsed.getQueryParameter("text").orEmpty()
                    val webUri = Uri.parse("https://wa.me/$phone?text=${Uri.encode(text)}")
                    try {
                        context.startActivity(
                            Intent(Intent.ACTION_VIEW, webUri).apply {
                                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            }
                        )
                    } catch (_: Exception) {
                        Toast.makeText(context, "واتساب غير مثبت على الجهاز", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(context, "واتساب غير مثبت على الجهاز", Toast.LENGTH_SHORT).show()
                }
            }
            return true
        }

        if (url.startsWith("intent://")) {
            try {
                val intent = Intent.parseUri(url, Intent.URI_INTENT_SCHEME)
                if (intent != null) {
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    context.startActivity(intent)
                    return true
                }
            } catch (_: Exception) {
            }
        }

        return false
    }

    private fun handleCalendarDataUri(context: Context, url: String) {
        try {
            var icsContent = ""
            if (url.startsWith("data:text/calendar")) {
                val commaIdx = url.indexOf(',')
                if (commaIdx != -1) {
                    val meta = url.substring(0, commaIdx)
                    val payload = url.substring(commaIdx + 1)
                    icsContent = if (meta.contains("base64")) {
                        String(Base64.decode(payload, Base64.DEFAULT), StandardCharsets.UTF_8)
                    } else {
                        URLDecoder.decode(payload, "UTF-8")
                    }
                }
            }
            if (icsContent.isNotBlank()) {
                val calDir = File(context.cacheDir, "calendar")
                if (!calDir.exists()) calDir.mkdirs()
                val icsFile = File(calDir, "renewal_reminder.ics")
                FileOutputStream(icsFile).use { fos ->
                    fos.write(icsContent.toByteArray(StandardCharsets.UTF_8))
                }
                val contentUri = FileProvider.getUriForFile(
                    context,
                    "${context.packageName}.fileprovider",
                    icsFile
                )
                val calIntent = Intent(Intent.ACTION_VIEW).apply {
                    setDataAndType(contentUri, "text/calendar")
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                if (calIntent.resolveActivity(context.packageManager) != null) {
                    context.startActivity(calIntent)
                    return
                }
            }
        } catch (_: Exception) {
        }
        exportAndOpenCalendarIcs(context, 1, 38, 16760)
    }

    fun copyToClipboard(context: Context, label: String, text: String) {
        val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        cm?.setPrimaryClip(ClipData.newPlainText(label, text))
    }

    fun downloadApkToDeviceDownloads(context: Context): Boolean {
        return try {
            val sourceApk = File(context.applicationInfo.sourceDir)
            val fileName = "NetSubscribersManager_${System.currentTimeMillis() / 1000}.apk"

            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
                val resolver = context.contentResolver
                val contentValues = android.content.ContentValues().apply {
                    put(android.provider.MediaStore.MediaColumns.DISPLAY_NAME, "NetSubscribersManager.apk")
                    put(android.provider.MediaStore.MediaColumns.MIME_TYPE, "application/vnd.android.package-archive")
                    put(android.provider.MediaStore.MediaColumns.RELATIVE_PATH, android.os.Environment.DIRECTORY_DOWNLOADS)
                    put(android.provider.MediaStore.MediaColumns.IS_PENDING, 1)
                }
                val collection = android.provider.MediaStore.Downloads.getContentUri(
                    android.provider.MediaStore.VOLUME_EXTERNAL_PRIMARY
                )
                val itemUri = resolver.insert(collection, contentValues)
                if (itemUri != null) {
                    resolver.openOutputStream(itemUri)?.use { output ->
                        sourceApk.inputStream().use { input ->
                            input.copyTo(output)
                        }
                    }
                    contentValues.clear()
                    contentValues.put(android.provider.MediaStore.MediaColumns.IS_PENDING, 0)
                    resolver.update(itemUri, contentValues, null, null)
                    Toast.makeText(
                        context,
                        "✅ تم تحميل ملف NetSubscribersManager.apk مباشرة في مجلد التنزيلات (Downloads) على الموبايل!",
                        Toast.LENGTH_LONG
                    ).show()
                    return true
                }
            }

            // Fallback for API 24-28
            val downloadsDir = context.getExternalFilesDir(android.os.Environment.DIRECTORY_DOWNLOADS)
                ?: File(context.cacheDir, "shared")
            if (!downloadsDir.exists()) downloadsDir.mkdirs()
            val outFile = File(downloadsDir, fileName)
            sourceApk.inputStream().use { input ->
                FileOutputStream(outFile).use { output ->
                    input.copyTo(output)
                }
            }
            Toast.makeText(
                context,
                "✅ تم تحميل وحفظ ملف NetSubscribersManager.apk على الموبايل بنجاح!",
                Toast.LENGTH_LONG
            ).show()
            true
        } catch (e: Exception) {
            Toast.makeText(
                context,
                "تعذر تحميل ملف APK: ${e.localizedMessage}",
                Toast.LENGTH_SHORT
            ).show()
            false
        }
    }

    fun shareApkFileToDrive(context: Context) {
        try {
            val sourceApk = File(context.applicationInfo.sourceDir)
            val sharedDir = File(context.cacheDir, "shared")
            if (!sharedDir.exists()) sharedDir.mkdirs()
            val outApkFile = File(sharedDir, "NetSubscribersManager.apk")
            sourceApk.inputStream().use { input ->
                FileOutputStream(outApkFile).use { output ->
                    input.copyTo(output)
                }
            }
            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                outApkFile
            )
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/vnd.android.package-archive"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_SUBJECT, "تطبيق مدير باقات النت والمشتركين (NetSubscribersManager.apk)")
                putExtra(
                    Intent.EXTRA_TEXT,
                    "ملف تثبيت تطبيق مدير باقات النت والمشتركين بصيغة APK جاهز للرفع على Google Drive أو المشاركة."
                )
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(
                Intent.createChooser(shareIntent, "رفع ملف NetSubscribersManager.apk على Google Drive أو مشاركته").apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
            )
            Toast.makeText(
                context,
                "تم تجهيز ملف NetSubscribersManager.apk للرفع والمشاركة!",
                Toast.LENGTH_SHORT
            ).show()
        } catch (e: Exception) {
            Toast.makeText(
                context,
                "تعذر استخراج ملف APK: ${e.localizedMessage}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun saveBackupJsonToDownloads(context: Context, jsonContent: String): Boolean {
        return try {
            val fileName = "net_subscribers_backup.json"
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
                val resolver = context.contentResolver
                val contentValues = android.content.ContentValues().apply {
                    put(android.provider.MediaStore.MediaColumns.DISPLAY_NAME, fileName)
                    put(android.provider.MediaStore.MediaColumns.MIME_TYPE, "application/json")
                    put(
                        android.provider.MediaStore.MediaColumns.RELATIVE_PATH,
                        android.os.Environment.DIRECTORY_DOWNLOADS
                    )
                    put(android.provider.MediaStore.MediaColumns.IS_PENDING, 1)
                }
                val collection = android.provider.MediaStore.Downloads.getContentUri(
                    android.provider.MediaStore.VOLUME_EXTERNAL_PRIMARY
                )
                val itemUri = resolver.insert(collection, contentValues)
                if (itemUri != null) {
                    resolver.openOutputStream(itemUri)?.use { output ->
                        output.write(jsonContent.toByteArray(StandardCharsets.UTF_8))
                    }
                    contentValues.clear()
                    contentValues.put(android.provider.MediaStore.MediaColumns.IS_PENDING, 0)
                    resolver.update(itemUri, contentValues, null, null)
                    Toast.makeText(
                        context,
                        "✅ تم حفظ النسخة الاحتياطية ($fileName) في مجلد التنزيلات (Downloads)!",
                        Toast.LENGTH_LONG
                    ).show()
                    return true
                }
            }

            val downloadsDir = context.getExternalFilesDir(android.os.Environment.DIRECTORY_DOWNLOADS)
                ?: File(context.cacheDir, "shared")
            if (!downloadsDir.exists()) downloadsDir.mkdirs()
            val outFile = File(downloadsDir, fileName)
            FileOutputStream(outFile).use { output ->
                output.write(jsonContent.toByteArray(StandardCharsets.UTF_8))
            }
            Toast.makeText(
                context,
                "✅ تم حفظ النسخة الاحتياطية ($fileName) بنجاح!",
                Toast.LENGTH_LONG
            ).show()
            true
        } catch (e: Exception) {
            Toast.makeText(
                context,
                "تعذر حفظ ملف النسخة الاحتياطية: ${e.localizedMessage}",
                Toast.LENGTH_SHORT
            ).show()
            false
        }
    }

    fun shareBackupJsonFile(context: Context, jsonContent: String) {
        try {
            val sharedDir = File(context.cacheDir, "shared")
            if (!sharedDir.exists()) sharedDir.mkdirs()
            val outFile = File(sharedDir, "net_subscribers_backup.json")
            FileOutputStream(outFile).use { output ->
                output.write(jsonContent.toByteArray(StandardCharsets.UTF_8))
            }
            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                outFile
            )
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/json"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_SUBJECT, "نسخة احتياطية - مدير باقات النت والمشتركين (JSON)")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(
                Intent.createChooser(shareIntent, "مشاركة أو حفظ ملف النسخة الاحتياطية (.json)").apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
            )
        } catch (e: Exception) {
            Toast.makeText(
                context,
                "تعذر مشاركة ملف JSON: ${e.localizedMessage}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun readBackupJsonFromUri(context: Context, uri: Uri): String? {
        return try {
            context.contentResolver.openInputStream(uri)?.use { input ->
                input.bufferedReader(StandardCharsets.UTF_8).readText()
            }
        } catch (_: Exception) {
            null
        }
    }

    fun readBackupJsonFromDownloads(context: Context): String? {
        try {
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
                val resolver = context.contentResolver
                val collection = android.provider.MediaStore.Downloads.getContentUri(
                    android.provider.MediaStore.VOLUME_EXTERNAL_PRIMARY
                )
                val projection = arrayOf(
                    android.provider.MediaStore.MediaColumns._ID,
                    android.provider.MediaStore.MediaColumns.DISPLAY_NAME,
                    android.provider.MediaStore.MediaColumns.DATE_MODIFIED
                )
                val selection = "${android.provider.MediaStore.MediaColumns.DISPLAY_NAME} LIKE ?"
                val selectionArgs = arrayOf("%net_subscribers_backup%")
                val sortOrder = "${android.provider.MediaStore.MediaColumns.DATE_MODIFIED} DESC"
                resolver.query(collection, projection, selection, selectionArgs, sortOrder)?.use { cursor ->
                    val idCol = cursor.getColumnIndexOrThrow(android.provider.MediaStore.MediaColumns._ID)
                    if (cursor.moveToFirst()) {
                        val id = cursor.getLong(idCol)
                        val itemUri = android.content.ContentUris.withAppendedId(collection, id)
                        resolver.openInputStream(itemUri)?.use { input ->
                            val text = input.bufferedReader(StandardCharsets.UTF_8).readText()
                            if (text.isNotBlank()) return text
                        }
                    }
                }
            }
            val downloadsDir = context.getExternalFilesDir(android.os.Environment.DIRECTORY_DOWNLOADS)
            val candidate1 = downloadsDir?.let { File(it, "net_subscribers_backup.json") }
            if (candidate1 != null && candidate1.exists()) {
                return candidate1.readText(StandardCharsets.UTF_8)
            }
            val candidate2 = File(File(context.cacheDir, "shared"), "net_subscribers_backup.json")
            if (candidate2.exists()) {
                return candidate2.readText(StandardCharsets.UTF_8)
            }
        } catch (_: Exception) {
        }
        return null
    }
}
