package com.example.model

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

data class PackageGroup(
    val id: String,
    val name: String,
    val colorHex: Long = 0xFF6366F1
)

object PackageGroupColors {
    val options: List<Pair<String, Long>> = listOf(
        "بنفسجي (ألعاب)" to 0xFF8B5CF6,
        "وردي (بث ومشاهدة)" to 0xFFEC4899,
        "أخضر (عمل وشركات)" to 0xFF10B981,
        "أزرق (تصفح ومنزل)" to 0xFF3B82F6,
        "ذهبي (VIP)" to 0xFFF59E0B,
        "سماوي (خاص)" to 0xFF06B6D4
    )
}

data class ActivityLogItem(
    val id: String = java.util.UUID.randomUUID().toString(),
    val actionType: String = "general",
    val title: String,
    val details: String,
    val timestampMs: Long = System.currentTimeMillis()
)

data class AppSettings(
    val cashNumber: String = "01558812534",
    val instapayAccount: String = "01201395343",
    val cashOwnerName: String = "فودافون كاش أو إنستاباي",
    val msgTemplate: String = DEFAULT_REMINDER_TEMPLATE,
    val renewalConfirmationTemplate: String = RENEWAL_CONFIRMATION_TEMPLATE,
    val paymentConfirmationTemplate: String = PAYMENT_CONFIRMATION_TEMPLATE,
    val preRenewal48hTemplate: String = PRE_RENEWAL_48H_TEMPLATE,
    val currentMonth: String = DefaultDatabase.getRealMonthLabel(0),
    val previousMonth: String = DefaultDatabase.getRealMonthLabel(-1),
    val previousMonthCollected: Int = 0,
    val previousMonthUnpaid: Int = 0,
    val rolledOverEarlyRenewalMoney: Int = 0,
    val rolledOverEarlyRenewalCount: Int = 0,
    val packageGroups: List<PackageGroup> = DefaultDatabase.getDefaultPackageGroups(),
    val language: String = "ar",
    val isBiometricEnabled: Boolean = false,
    val isReadOnlyMode: Boolean = false,
    val isAutoCloudBackupEnabled: Boolean = true
) {
    fun getTemplateForType(type: WhatsAppMessageType): String {
        return when (type) {
            WhatsAppMessageType.RENEWAL_CONFIRMATION ->
                renewalConfirmationTemplate.ifBlank { RENEWAL_CONFIRMATION_TEMPLATE }
            WhatsAppMessageType.PAYMENT_REMINDER ->
                msgTemplate.ifBlank { DEFAULT_REMINDER_TEMPLATE }
            WhatsAppMessageType.PAYMENT_CONFIRMATION ->
                paymentConfirmationTemplate.ifBlank { PAYMENT_CONFIRMATION_TEMPLATE }
            WhatsAppMessageType.PRE_RENEWAL_48H_CONFIRMATION ->
                preRenewal48hTemplate.ifBlank { PRE_RENEWAL_48H_TEMPLATE }
        }
    }

    fun withUpdatedTemplateForType(type: WhatsAppMessageType, newTemplate: String): AppSettings {
        val clean = newTemplate.trim()
        return when (type) {
            WhatsAppMessageType.RENEWAL_CONFIRMATION -> copy(
                renewalConfirmationTemplate = clean.ifBlank { RENEWAL_CONFIRMATION_TEMPLATE }
            )
            WhatsAppMessageType.PAYMENT_REMINDER -> copy(
                msgTemplate = clean.ifBlank { DEFAULT_REMINDER_TEMPLATE }
            )
            WhatsAppMessageType.PAYMENT_CONFIRMATION -> copy(
                paymentConfirmationTemplate = clean.ifBlank { PAYMENT_CONFIRMATION_TEMPLATE }
            )
            WhatsAppMessageType.PRE_RENEWAL_48H_CONFIRMATION -> copy(
                preRenewal48hTemplate = clean.ifBlank { PRE_RENEWAL_48H_TEMPLATE }
            )
        }
    }

    companion object {
        const val DEFAULT_REMINDER_TEMPLATE =
            "أهلاً أ/ {الاسم}، تذكير بموعد تجديد باقة We Gold بقيمة {المبلغ} ج.م الخاصة برقم {الرقم}. يمكن التحويل عبر فودافون كاش ({رقم_الكاش}) أو إنستاباي ({انستاباي}). شكراً لك!"

        const val RENEWAL_CONFIRMATION_TEMPLATE =
            "مرحباً يا {الاسم} \uD83C\uDF89\nتم بحمد الله تجديد باقة الإنترنت الخاصة بك بنجاح على خط ({الخط}).\n📦 سعة الباقة المفعلة: {الجيجات} جيجا.\n📅 دورة التجديد: يوم {ميعاد_التجديد} من كل شهر.\nنتمنى لك استخداماً ممتعاً وسريعاً مع We Gold ✨"

        const val PAYMENT_CONFIRMATION_TEMPLATE =
            "أهلاً يا {الاسم} ✅\nتم تأكيد استلام مبلغ {المبلغ} ج.م بنجاح مقابل اشتراك باقة الإنترنت ({الجيجات} جيجا).\nشكراً لالتزامك بالسداد في الموعد \uD83C\uDF39\nWe Gold"

        const val PRE_RENEWAL_48H_TEMPLATE =
            "مرحباً يا {الاسم} \uD83C\uDF39\nنود تذكيرك بأنه متبقي 48 ساعة (يومين) على موعد تجديد باقة الإنترنت الخاصة بك ({الجيجات} جيجا) يوم {ميعاد_التجديد} من الشهر.\n💰 قيمة الاشتراك: {المبلغ} ج.م.\nيرجى الرد لتأكيد رغبتك في استمرار وتجديد الاشتراك في الموعد، ويمكنك التحويل على {رقم_الكاش} ({اسم_الكاش}).\nشكراً لك مع We Gold ✨"

        const val URGENT_TEMPLATE =
            "تنبيه هام يا {الاسم} ⚠️\nبخصوص باقة النت ({الجيجات} جيجا)، متبقي عليك مبلغ {المبلغ} ج.م بمناسبة تجديد الخط.\nيرجى سرعة السداد اليوم على رقم {رقم_الكاش} ({اسم_الكاش}) لضمان استمرار الخدمة دون انقطاع.\nشكراً لتفهمك \uD83E\uDD1D"

        const val THANKS_TEMPLATE = PAYMENT_CONFIRMATION_TEMPLATE

        fun defaultTemplateForType(type: WhatsAppMessageType): String {
            return when (type) {
                WhatsAppMessageType.RENEWAL_CONFIRMATION -> RENEWAL_CONFIRMATION_TEMPLATE
                WhatsAppMessageType.PAYMENT_REMINDER -> DEFAULT_REMINDER_TEMPLATE
                WhatsAppMessageType.PAYMENT_CONFIRMATION -> PAYMENT_CONFIRMATION_TEMPLATE
                WhatsAppMessageType.PRE_RENEWAL_48H_CONFIRMATION -> PRE_RENEWAL_48H_TEMPLATE
            }
        }
    }
}

enum class WhatsAppMessageType(val titleAr: String, val badgeAr: String) {
    RENEWAL_CONFIRMATION("تأكيد تجديد الباقة", "🔄 تأكيد تجديد الباقة"),
    PAYMENT_REMINDER("تذكير دفع للمتأخرين", "⏰ تذكير دفع للمتأخرين"),
    PAYMENT_CONFIRMATION("تأكيد دفع الاشتراك", "✅ تأكيد استلام الدفع"),
    PRE_RENEWAL_48H_CONFIRMATION("تأكيد الاشتراك قبل 48 ساعة", "⏳ تأكيد الاشتراك قبل 48 ساعة")
}

data class RouterLine(
    val id: String,
    val name: String,
    val quota: Int,
    val cost: Int,
    val renewalDay: Int,
    val packageGroupId: String = "pg_home",
    val extraQuota: Int = 0,
    val extraCost: Int = 0
) {
    val totalQuota: Int get() = quota + extraQuota
    val totalCost: Int get() = cost + extraCost
}

data class SubscriberLabelOption(
    val id: String,
    val title: String,
    val hexColor: Long
)

object SubscriberLabels {
    val options: List<SubscriberLabelOption> = listOf(
        SubscriberLabelOption("none", "بدون تصنيف", 0xFF64748B),
        SubscriberLabelOption("vip", "VIP / أولوية قصوى", 0xFFF59E0B),
        SubscriberLabelOption("high_speed", "باقة عالية / سرعة", 0xFF6366F1),
        SubscriberLabelOption("regular", "مشترك ملتزم", 0xFF10B981),
        SubscriberLabelOption("urgent", "مستعجل / متابعة", 0xFFF43F5E),
        SubscriberLabelOption("custom", "باقة خاصة", 0xFF06B6D4)
    )

    fun findById(id: String): SubscriberLabelOption {
        val cleanId = id.substringBefore("|")
        return options.find { it.id == cleanId } ?: options.first()
    }
}

data class WePackagePreset(
    val quotaGb: Int,
    val priceEgp: Int,
    val minutesAndSms: Int,
    val networkDescAr: String
)

/**
 * كتالوج باقات وي (WE) الرسمية بالجيجات والأسعار (التفعيل يوم 1 أو يوم 16 من كل شهر):
 * عند إدخال قيمة الجيجا يتم جلب السعر تلقائياً مع إتاحة تعديل السعر يدوياً في أي وقت.
 */
object WePackageCatalog {
    val packages: List<WePackagePreset> = listOf(
        WePackagePreset(10, 200, 1000, "1000 دقيقة أو رسالة لأي شبكة في مصر"),
        WePackagePreset(15, 250, 1000, "1000 دقيقة أو رسالة لأي شبكة في مصر"),
        WePackagePreset(20, 280, 1500, "1500 دقيقة أو رسالة لأي رقم في مصر"),
        WePackagePreset(30, 340, 1500, "1500 دقيقة أو رسالة لأي رقم في مصر"),
        WePackagePreset(35, 380, 1500, "1500 دقيقة أو رسالة لأي رقم في مصر"),
        WePackagePreset(40, 430, 2000, "2000 دقيقة أو رسالة لأي رقم في مصر"),
        WePackagePreset(50, 520, 2000, "2000 دقيقة أو رسالة لأي رقم في مصر"),
        WePackagePreset(60, 570, 2000, "2000 دقيقة أو رسالة لأي رقم في مصر"),
        WePackagePreset(70, 650, 2000, "2000 دقيقة أو رسالة لأي رقم في مصر")
    )

    fun findByQuota(quotaGb: Int): WePackagePreset? =
        packages.find { it.quotaGb == quotaGb }

    fun getAutoPriceForQuota(quotaGb: Int): Int? =
        findByQuota(quotaGb)?.priceEgp
}

data class Subscriber(
    val id: String,
    val lineId: String,
    val name: String,
    val phone: String,
    val quota: Int,
    val price: Int,
    val paid: Boolean,
    val renewalDay: Int,
    val notes: String = "",
    val reminderEnabled: Boolean = false,
    val labelColor: String = "none",
    val extraQuota: Int = 0,
    val extraPrice: Int = 0,
    val quotaCategory: String = "",
    val isArchived: Boolean = false,
    val archivedAtMillis: Long = 0L,
    val isPreRenewedForNextMonth: Boolean = false,
    val preRenewedAmount: Int = 0,
    val overdueMonthsCount: Int = 0,
    val overdueSinceMillis: Long = 0L,
    val paymentHistory: List<Long> = emptyList(),
    val overdueRolloverType: String = "none", // "none", "extra_only", "basic_and_extra"
    val subscriptionNumber: String = ""
) {
    val totalQuota: Int get() = quota + extraQuota
    val totalPrice: Int get() = price + extraPrice
    val effectiveQuotaCategory: String get() = quotaCategory.ifBlank { "${totalQuota} جيجا" }
    val effectiveSubscriptionNumber: String get() = subscriptionNumber.trim().ifBlank { phone.trim() }

    val effectiveRolloverType: String
        get() = when {
            overdueRolloverType == "extra_only" || notes.contains("ترحيل: إضافية فقط") -> "extra_only"
            overdueRolloverType == "basic_and_extra" || notes.contains("ترحيل: إضافية وأساسية") -> "basic_and_extra"
            else -> "none"
        }

    val isRolledOverExtraOnly: Boolean
        get() = !paid && effectiveRolloverType == "extra_only"

    val isRolledOverBasicAndExtra: Boolean
        get() = !paid && effectiveRolloverType == "basic_and_extra"

    /**
     * المبلغ غير المسدد (المطلوب سداده حالياً):
     * يدعم ترحيل المتأخر كـ (باقة إضافية فقط) أو (باقة إضافية وأساسية معاً).
     */
    val unpaidAmount: Int
        get() = when {
            paid -> 0
            effectiveRolloverType == "basic_and_extra" -> price + extraPrice
            effectiveRolloverType == "extra_only" -> if (extraPrice > 0) extraPrice else price
            extraPrice > 0 -> extraPrice
            else -> price
        }

    val isPostponed: Boolean
        get() = notes.contains("⏳") || notes.contains("مؤجل") || effectiveRolloverType != "none"

    val isPreRenewed: Boolean
        get() = isPreRenewedForNextMonth ||
            notes.contains("🚀") ||
            notes.contains("مجدد للشهر الجديد") ||
            notes.contains("دفع الشهر الجديد")

    val effectivePreRenewedAmount: Int
        get() = if (preRenewedAmount > 0) preRenewedAmount else totalPrice

    /**
     * دفعة الشهر الجديد المسبقة (تُضاف تلقائياً إلى حسابات التحصيل والأرباح عند تفعيل 'دفع الشهر الجديد')
     */
    val nextMonthAdvanceAmount: Int
        get() = if (isPreRenewed) effectivePreRenewedAmount else 0

    val currentMonthCollectedAmount: Int
        get() = when {
            paid -> totalPrice
            effectiveRolloverType == "basic_and_extra" -> 0
            effectiveRolloverType == "extra_only" -> if (extraPrice > 0) price else 0
            extraPrice > 0 -> price
            else -> 0
        }

    /**
     * المبلغ المحصّل فعلياً من المشترك (يشمل تحصيل الشهر الحالي + دفعات الشهر القادم المسبقة في حسابات الأرباح):
     */
    val collectedAmount: Int
        get() = currentMonthCollectedAmount + nextMonthAdvanceAmount

    val totalExpectedWithNextMonth: Int
        get() = totalPrice + nextMonthAdvanceAmount

    /**
     * عدد شهور التأخير المتراكمة:
     * - 0 إذا كان مسدداً.
     * - يزداد تلقائياً عند الترحيل أو بدء شهر جديد والمشترك لم يسدد بعد، أو بتقدم التاريخ الفعلي (كل 30 يوماً).
     */
    fun effectiveOverdueMonths(nowMillis: Long = System.currentTimeMillis()): Int {
        if (paid) return 0
        val stored = overdueMonthsCount.coerceAtLeast(1)
        if (overdueSinceMillis > 0L && nowMillis > overdueSinceMillis) {
            val elapsedDays = ((nowMillis - overdueSinceMillis) / 86_400_000L).toInt().coerceAtLeast(0)
            val calendarMonths = (elapsedDays / 30) + 1
            return maxOf(stored, calendarMonths)
        }
        return stored
    }

    /**
     * هل المشترك متأخر الشهر السابق ولم يدفع الشهر الحالي (أي متأخر شهرين أو أكثر)؟
     */
    fun isTwoMonthsOrMoreOverdue(nowMillis: Long = System.currentTimeMillis()): Boolean {
        return !paid && effectiveOverdueMonths(nowMillis) >= 2
    }

    /**
     * عدد الأيام المنقضية منذ بدء التأخير (أو منذ آخر موعد تجديد متزامن مع الوقت الفعلي).
     */
    fun overdueElapsedDays(
        nowMillis: Long = System.currentTimeMillis(),
        effectiveRenewalDay: Int = renewalDay
    ): Int {
        if (paid) return 0
        if (overdueSinceMillis > 0L && nowMillis > overdueSinceMillis) {
            return ((nowMillis - overdueSinceMillis) / 86_400_000L).toInt().coerceAtLeast(0)
        }
        return com.example.util.ReminderScheduler.calculateDaysSinceLastRenewal(effectiveRenewalDay, nowMillis)
    }

    fun formatOverdueMonthsShortAr(nowMillis: Long = System.currentTimeMillis()): String {
        if (paid) return ""
        return when (val m = effectiveOverdueMonths(nowMillis)) {
            1 -> "متأخر شهر"
            2 -> "متأخر شهرين"
            in 3..10 -> "متأخر $m شهور"
            else -> "متأخر $m شهر"
        }
    }

    fun formatOverdueDurationAr(
        nowMillis: Long = System.currentTimeMillis(),
        effectiveRenewalDay: Int = renewalDay
    ): String {
        if (paid) return ""
        val months = effectiveOverdueMonths(nowMillis)
        val days = overdueElapsedDays(nowMillis, effectiveRenewalDay)
        val monthsPart = when (months) {
            1 -> "متأخر لمدة شهر"
            2 -> "متأخر لمدة شهرين"
            in 3..10 -> "متأخر لمدة $months شهور"
            else -> "متأخر لمدة $months شهر"
        }
        return when {
            days > 0 -> "$monthsPart (منذ $days يوم)"
            months >= 2 -> "$monthsPart ($months دورات)"
            else -> "$monthsPart (الدورة الحالية)"
        }
    }

    fun accumulatedOverdueEstimate(nowMillis: Long = System.currentTimeMillis()): Int {
        if (paid) return 0
        val months = effectiveOverdueMonths(nowMillis)
        return if (months <= 1) unpaidAmount else unpaidAmount + (price * (months - 1))
    }

    /**
     * تسجيل تاريخ سداد جديد في مصفوفة سجل التحصيل الصغيرة داخل بيانات المشترك (أحدث 18 دفعة بحد أقصى).
     */
    fun withRecordedPayment(
        timestampMillis: Long = System.currentTimeMillis(),
        maxEntries: Int = 18
    ): Subscriber {
        val updatedHistory = (listOf(timestampMillis) + paymentHistory).take(maxEntries)
        return copy(paymentHistory = updatedHistory)
    }
}

data class CycleRenewalReport(
    val groupDay: Int,
    val cycleTitle: String = "",
    val renewedSubscribersCount: Int = 0,
    val excludedPostponedCount: Int = 0,
    val previousUnpaidSubscribers: List<Subscriber> = emptyList(),
    val totalUnpaidAmount: Int = 0,
    val reportText: String = "",
    val isAutoTriggered: Boolean = false,
    val timestampMs: Long = System.currentTimeMillis()
)

object DefaultDatabase {
    private const val PREF_NAME = "net_subscribers_manager_prefs"
    private const val KEY_DATA = "net_subscribers_manager_v1"
    private const val KEY_BIOMETRIC_ENABLED = "we_gold_biometric_lock_enabled_v1"
    private const val KEY_LAST_RENEWED_DAY1_CYCLE = "we_gold_last_renewed_day1_cycle_v1"
    private const val KEY_LAST_RENEWED_DAY16_CYCLE = "we_gold_last_renewed_day16_cycle_v1"
    private const val KEY_PENDING_POPUP_REPORT_JSON = "we_gold_pending_popup_report_json_v1"
    private const val KEY_ACTIVE_CYCLE_ALERT_BANNER = "we_gold_active_cycle_alert_banner_v1"
    private const val KEY_SUBSCRIPTION_NUMBERS_MAP = "we_gold_subscription_numbers_map_v1"

    fun getRealMonthLabel(offsetMonths: Int = 0): String {
        val cal = java.util.Calendar.getInstance().apply {
            if (offsetMonths != 0) add(java.util.Calendar.MONTH, offsetMonths)
        }
        return "شهر ${cal.get(java.util.Calendar.MONTH) + 1}/${cal.get(java.util.Calendar.YEAR) % 100}"
    }

    fun getLastRenewedCycle(context: Context, groupDay: Int): String {
        return try {
            val key = if (groupDay == 1) KEY_LAST_RENEWED_DAY1_CYCLE else KEY_LAST_RENEWED_DAY16_CYCLE
            context.applicationContext
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .getString(key, "") ?: ""
        } catch (_: Exception) {
            ""
        }
    }

    fun setLastRenewedCycle(context: Context, groupDay: Int, cycleKey: String) {
        try {
            val key = if (groupDay == 1) KEY_LAST_RENEWED_DAY1_CYCLE else KEY_LAST_RENEWED_DAY16_CYCLE
            context.applicationContext
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .edit()
                .putString(key, cycleKey)
                .commit()
        } catch (_: Exception) {
        }
    }

    fun saveCycleAlertBanner(context: Context, message: String) {
        try {
            context.applicationContext
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .edit()
                .putString(KEY_ACTIVE_CYCLE_ALERT_BANNER, message)
                .commit()
        } catch (_: Exception) {
        }
    }

    fun getCycleAlertBanner(context: Context): String {
        return try {
            context.applicationContext
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .getString(KEY_ACTIVE_CYCLE_ALERT_BANNER, "") ?: ""
        } catch (_: Exception) {
            ""
        }
    }

    fun savePendingPopupReport(context: Context, report: CycleRenewalReport) {
        try {
            val obj = JSONObject().apply {
                put("groupDay", report.groupDay)
                put("cycleTitle", report.cycleTitle)
                put("renewedSubscribersCount", report.renewedSubscribersCount)
                put("excludedPostponedCount", report.excludedPostponedCount)
                put("totalUnpaidAmount", report.totalUnpaidAmount)
                put("reportText", report.reportText)
                put("isAutoTriggered", report.isAutoTriggered)
                put("timestampMs", report.timestampMs)
                val unpaidArr = JSONArray()
                report.previousUnpaidSubscribers.forEach { s ->
                    unpaidArr.put(
                        JSONObject().apply {
                            put("id", s.id)
                            put("lineId", s.lineId)
                            put("name", s.name)
                            put("phone", s.phone)
                            put("quota", s.quota)
                            put("price", s.price)
                            put("paid", s.paid)
                            put("renewalDay", s.renewalDay)
                            put("notes", s.notes)
                            put("reminderEnabled", s.reminderEnabled)
                            put("labelColor", s.labelColor)
                            put("extraQuota", s.extraQuota)
                            put("extraPrice", s.extraPrice)
                            put("quotaCategory", s.quotaCategory)
                            put("overdueMonthsCount", s.overdueMonthsCount)
                            put("overdueSinceMillis", s.overdueSinceMillis)
                            put("subscriptionNumber", s.subscriptionNumber)
                        }
                    )
                }
                put("previousUnpaidSubscribers", unpaidArr)
            }
            context.applicationContext
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .edit()
                .putString(KEY_PENDING_POPUP_REPORT_JSON, obj.toString())
                .commit()
        } catch (_: Exception) {
        }
    }

    fun getPendingPopupReport(context: Context): CycleRenewalReport? {
        return try {
            val raw = context.applicationContext
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .getString(KEY_PENDING_POPUP_REPORT_JSON, null)
            if (raw.isNullOrBlank()) return null
            val obj = JSONObject(raw)
            val unpaidList = mutableListOf<Subscriber>()
            val unpaidArr = obj.optJSONArray("previousUnpaidSubscribers")
            if (unpaidArr != null) {
                for (i in 0 until unpaidArr.length()) {
                    val item = unpaidArr.getJSONObject(i)
                    unpaidList.add(
                        Subscriber(
                            id = item.optString("id"),
                            lineId = item.optString("lineId"),
                            name = item.optString("name"),
                            phone = item.optString("phone"),
                            quota = item.optInt("quota", 30),
                            price = item.optInt("price", 300),
                            paid = item.optBoolean("paid", false),
                            renewalDay = item.optInt("renewalDay", 1),
                            notes = item.optString("notes", ""),
                            reminderEnabled = item.optBoolean("reminderEnabled", false),
                            labelColor = item.optString("labelColor", "none"),
                            extraQuota = item.optInt("extraQuota", 0),
                            extraPrice = item.optInt("extraPrice", 0),
                            quotaCategory = item.optString("quotaCategory", ""),
                            overdueMonthsCount = item.optInt("overdueMonthsCount", 0).coerceAtLeast(0),
                            overdueSinceMillis = item.optLong("overdueSinceMillis", 0L).coerceAtLeast(0L),
                            subscriptionNumber = item.optString("subscriptionNumber", "")
                        )
                    )
                }
            }
            CycleRenewalReport(
                groupDay = obj.optInt("groupDay", 1),
                cycleTitle = obj.optString("cycleTitle", ""),
                renewedSubscribersCount = obj.optInt("renewedSubscribersCount", 0),
                excludedPostponedCount = obj.optInt("excludedPostponedCount", 0),
                previousUnpaidSubscribers = unpaidList,
                totalUnpaidAmount = obj.optInt("totalUnpaidAmount", 0),
                reportText = obj.optString("reportText", ""),
                isAutoTriggered = obj.optBoolean("isAutoTriggered", true),
                timestampMs = obj.optLong("timestampMs", System.currentTimeMillis())
            )
        } catch (_: Exception) {
            null
        }
    }

    fun clearPendingPopupReport(context: Context) {
        try {
            context.applicationContext
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .edit()
                .remove(KEY_PENDING_POPUP_REPORT_JSON)
                .commit()
        } catch (_: Exception) {
        }
    }

    /**
     * وظيفة تعمل في الخلفية يوم 1 ويوم 16 من كل شهر:
     * 1) تنشئ تقريراً نصياً تلقائياً يضم أسماء المشتركين الذين لم يسددوا الباقات السابقة.
     * 2) تحدث حالة 'تم الدفع' تلقائياً لجميع مشتركي الجروب إلى 'لم يدفع' استعداداً لدورة التجديد الجديدة،
     *    مع استثناء من تم التأشير عليهم بـ 'تأجيل دفع' (⏳).
     * 3) تحفظ التقرير لعرضه في نافذة منبثقة عند فتح التطبيق + تحفظ تنبيه بدء دورة التحصيل الجديدة.
     */
    fun executeBackgroundCycleRenewalAndReport(
        context: Context,
        groupDay: Int,
        isAutoTriggered: Boolean = true
    ): CycleRenewalReport? {
        val appContext = context.applicationContext
        val (settings, lines, subscribers) = loadState(appContext)
        val lineMap = lines.associateBy { it.id }

        val groupSubscribers = subscribers.filter { sub ->
            if (sub.isArchived) return@filter false
            val effectiveDay = lineMap[sub.lineId]?.renewalDay ?: sub.renewalDay
            effectiveDay == groupDay
        }
        if (groupSubscribers.isEmpty()) return null

        val previousUnpaid = groupSubscribers.filter { !it.paid && !it.isPreRenewed }
        val postponedSubs = groupSubscribers.filter { it.isPostponed }
        val preRenewedSubs = groupSubscribers.filter { it.isPreRenewed }
        val preRenewedMoney = preRenewedSubs.sumOf { it.effectivePreRenewedAmount }
        val renewedCount = (groupSubscribers.size - postponedSubs.size - preRenewedSubs.size).coerceAtLeast(0)
        val totalUnpaidAmount = previousUnpaid.sumOf { it.unpaidAmount }

        val todayStr = java.text.SimpleDateFormat("yyyy/MM/dd", java.util.Locale.US).format(java.util.Date())
        val cycleKey = java.text.SimpleDateFormat("yyyy-MM", java.util.Locale.US).format(java.util.Date())

        val sb = StringBuilder()
        sb.appendLine("👑 *تقرير We Gold التلقائي لنهاية دورة جروب يوم $groupDay*")
        sb.appendLine("📅 تاريخ التقرير والتجديد: $todayStr")
        sb.appendLine("🔄 تم بدء دورة التحصيل الجديدة وتحديث حالة ($renewedCount) مشترك إلى «لم يدفع».")
        if (preRenewedSubs.isNotEmpty()) {
            sb.appendLine("🚀 تم ترحيل (${preRenewedSubs.size}) مشترك مجدد مبكراً للشهر الجديد بمبلغ إجمالي ($preRenewedMoney ج.م) كمسددين تلقائياً ✓.")
        }
        if (postponedSubs.isNotEmpty()) {
            sb.appendLine("⏳ تم استثناء (${postponedSubs.size}) مشترك مؤشر عليهم بـ «تأجيل دفع» من التصفير التلقائي.")
        }
        sb.appendLine("━━━━━━━━━━━━━━━━━━━━")
        if (previousUnpaid.isEmpty()) {
            sb.appendLine("✅ *جميع مشتركي جروب يوم $groupDay قاموا بسداد الباقات السابقة بالكامل!*")
        } else {
            sb.appendLine("⚠️ *أسماء المشتركين الذين لم يسددوا الباقات السابقة (${previousUnpaid.size} مشترك - إجمالي المتأخرات: $totalUnpaidAmount ج.م):*")
            previousUnpaid.forEachIndexed { idx, sub ->
                val lineName = lineMap[sub.lineId]?.name ?: "خط غير محدد"
                val postponeBadge = if (sub.isPostponed) " ⏳(مؤجل دفع)" else ""
                sb.appendLine("${idx + 1}. *${sub.name}*$postponeBadge — المطلوب: *${sub.unpaidAmount} ج.م* — 📞 ${sub.phone} ($lineName)")
            }
        }
        sb.appendLine("━━━━━━━━━━━━━━━━━━━━")
        sb.appendLine("🔔 *تنبيه الإدارة:* بدأت دورة تحصيل جديدة لجروب يوم $groupDay.")

        val reportText = sb.toString().trim()

        val nowMillis = System.currentTimeMillis()
        // تحديث حالة 'تم الدفع' تلقائياً إلى 'لم يدفع' مع احتساب مدة وشهور التأخير المتراكمة
        val updatedSubs = subscribers.map { sub ->
            if (sub.isArchived) {
                sub
            } else {
                val effectiveDay = lineMap[sub.lineId]?.renewalDay ?: sub.renewalDay
                if (effectiveDay == groupDay) {
                    when {
                        sub.isPreRenewed -> {
                            val cleanNote = sub.notes
                                .replace(Regex("🚀\\s*مجدد للشهر الجديد[^•|]*[•|\\-]?\\s*"), "")
                                .replace("🚀", "")
                                .trim()
                            sub.copy(
                                paid = true,
                                isPreRenewedForNextMonth = false,
                                preRenewedAmount = 0,
                                overdueMonthsCount = 0,
                                overdueSinceMillis = 0L,
                                notes = if (cleanNote.isBlank()) "✅ مرحّل من التجديد المبكر" else "$cleanNote • ✅ مرحّل من التجديد المبكر"
                            )
                        }
                        sub.isPostponed -> {
                            if (!sub.paid) {
                                val nextMonths = maxOf(sub.overdueMonthsCount, 1) + 1
                                val sinceMs = if (sub.overdueSinceMillis > 0L) sub.overdueSinceMillis else nowMillis - (30L * 86_400_000L)
                                sub.copy(overdueMonthsCount = nextMonths, overdueSinceMillis = sinceMs)
                            } else sub
                        }
                        !sub.paid -> {
                            val nextMonths = maxOf(sub.overdueMonthsCount, 1) + 1
                            val sinceMs = if (sub.overdueSinceMillis > 0L) sub.overdueSinceMillis else nowMillis - (30L * 86_400_000L)
                            sub.copy(
                                paid = false,
                                overdueMonthsCount = nextMonths,
                                overdueSinceMillis = sinceMs
                            )
                        }
                        else -> sub.copy(
                            paid = false,
                            overdueMonthsCount = 1,
                            overdueSinceMillis = nowMillis
                        )
                    }
                } else {
                    sub
                }
            }
        }

        val updatedPreviousUnpaid = updatedSubs.filter { sub ->
            if (sub.isArchived) return@filter false
            val effectiveDay = lineMap[sub.lineId]?.renewalDay ?: sub.renewalDay
            effectiveDay == groupDay && !sub.paid && !sub.isPreRenewed
        }

        val sbUpdated = StringBuilder()
        sbUpdated.appendLine("👑 *تقرير We Gold التلقائي لنهاية دورة جروب يوم $groupDay*")
        sbUpdated.appendLine("📅 تاريخ التقرير والتجديد: $todayStr")
        sbUpdated.appendLine("🔄 تم بدء دورة التحصيل الجديدة وتحديث حالة ($renewedCount) مشترك إلى «لم يدفع».")
        if (preRenewedSubs.isNotEmpty()) {
            sbUpdated.appendLine("🚀 تم ترحيل (${preRenewedSubs.size}) مشترك مجدد مبكراً للشهر الجديد بمبلغ إجمالي ($preRenewedMoney ج.م) كمسددين تلقائياً ✓.")
        }
        if (postponedSubs.isNotEmpty()) {
            sbUpdated.appendLine("⏳ تم استثناء (${postponedSubs.size}) مشترك مؤشر عليهم بـ «تأجيل دفع» من التصفير التلقائي.")
        }
        sbUpdated.appendLine("━━━━━━━━━━━━━━━━━━━━")
        if (previousUnpaid.isEmpty()) {
            sbUpdated.appendLine("✅ *جميع مشتركي جروب يوم $groupDay قاموا بسداد الباقات السابقة بالكامل!*")
        } else {
            sbUpdated.appendLine("⚠️ *أسماء المشتركين المتأخرين من الدورة السابقة (${previousUnpaid.size} مشترك - إجمالي الشهر: $totalUnpaidAmount ج.م):*")
            previousUnpaid.forEachIndexed { idx, oldSub ->
                val updatedSub = updatedPreviousUnpaid.find { it.id == oldSub.id } ?: oldSub
                val lineName = lineMap[oldSub.lineId]?.name ?: "خط غير محدد"
                val postponeBadge = if (oldSub.isPostponed) " ⏳(مؤجل دفع)" else ""
                val delayBadge = updatedSub.formatOverdueDurationAr(nowMillis, groupDay)
                sbUpdated.appendLine("${idx + 1}. *${oldSub.name}*$postponeBadge — [$delayBadge] — المطلوب: *${oldSub.unpaidAmount} ج.م* — 📞 ${oldSub.phone} ($lineName)")
            }
        }
        sbUpdated.appendLine("━━━━━━━━━━━━━━━━━━━━")
        sbUpdated.appendLine("🔔 *تنبيه الإدارة:* بدأت دورة تحصيل جديدة لجروب يوم $groupDay.")
        val finalReportText = sbUpdated.toString().trim()

        val updatedSettings = settings.copy(
            rolledOverEarlyRenewalMoney = preRenewedMoney,
            rolledOverEarlyRenewalCount = preRenewedSubs.size
        )

        saveState(appContext, updatedSettings, lines, updatedSubs)
        setLastRenewedCycle(appContext, groupDay, cycleKey)

        val alertMsg = buildString {
            append("🔔 بدأت دورة تحصيل جديدة لجروب يوم $groupDay ($todayStr): ")
            append("تم تحويل $renewedCount مشترك إلى «لم يدفع»")
            if (preRenewedSubs.isNotEmpty()) {
                append(" • 🚀 تم ترحيل ${preRenewedSubs.size} مجدد مبكراً ($preRenewedMoney ج.م)")
            }
            if (postponedSubs.isNotEmpty()) {
                append(" • استثناء ${postponedSubs.size} مؤجل ⏳")
            }
            if (previousUnpaid.isNotEmpty()) {
                append(" • متأخرون: ${previousUnpaid.size} ($totalUnpaidAmount ج.م)")
            }
        }
        saveCycleAlertBanner(appContext, alertMsg)

        val reportObj = CycleRenewalReport(
            groupDay = groupDay,
            cycleTitle = "دورة يوم $groupDay ($todayStr)",
            renewedSubscribersCount = renewedCount,
            excludedPostponedCount = postponedSubs.size,
            previousUnpaidSubscribers = updatedPreviousUnpaid.ifEmpty { previousUnpaid },
            totalUnpaidAmount = totalUnpaidAmount,
            reportText = finalReportText,
            isAutoTriggered = isAutoTriggered
        )
        savePendingPopupReport(appContext, reportObj)
        return reportObj
    }

    fun getDefaultPackageGroups(): List<PackageGroup> = listOf(
        PackageGroup("pg_gaming", "ألعاب 🎮", 0xFF8B5CF6),
        PackageGroup("pg_streaming", "بث ومشاهدة 📺", 0xFFEC4899),
        PackageGroup("pg_work", "عمل وشركات 💼", 0xFF10B981),
        PackageGroup("pg_home", "منزل وتصفح 🏠", 0xFF3B82F6)
    )

    fun getDefaultLines(): List<RouterLine> = emptyList()

    fun getDefaultSubscribers(): List<Subscriber> = emptyList()

    fun getSampleLines(): List<RouterLine> = listOf(
        RouterLine("l1", "خط 01288092253", 165, 1860, 1, "pg_gaming"),
        RouterLine("l2", "خط 01500007124", 175, 1950, 1, "pg_streaming"),
        RouterLine("l3", "خط 01599991957", 180, 2040, 1, "pg_work"),
        RouterLine("l4", "خط 01551764815 (يوم 1)", 100, 1290, 1, "pg_home"),
        RouterLine("l5", "خط 01514111197 (يوم 1)", 135, 1590, 1, "pg_gaming"),
        RouterLine("l6", "خط 01588889436 (يوم 1)", 180, 1930, 1, "pg_streaming"),
        RouterLine("l7", "دارك يوم 1", 20, 280, 1, "pg_work"),
        RouterLine("l8", "دارك يوم 16", 280, 3310, 16, "pg_gaming"),
        RouterLine("l9", "كمال يوم 1", 60, 660, 1, "pg_home"),
        RouterLine("l10", "كمال يوم 16", 20, 250, 16, "pg_work"),
        RouterLine("l11", "عطوه", 35, 470, 1, "pg_home")
    )

    fun getSampleSubscribers(): List<Subscriber> = listOf(
        // Line 1: 01288092253
        Subscriber("s1", "l1", "حويت", "01507995262", 20, 280, true, 1, ""),
        Subscriber("s2", "l1", "نظير 2", "01556694462", 15, 220, true, 1, ""),
        Subscriber("s3", "l1", "جيمي", "01558718529", 40, 430, true, 1, ""),
        Subscriber("s4", "l1", "عبدالمؤمن", "01558713781", 30, 310, true, 1, ""),
        Subscriber("s5", "l1", "فايد", "01503443380", 30, 310, true, 1, ""),
        Subscriber("s6", "l1", "اخو نبيل", "01551623484", 30, 310, true, 1, ""),

        // Line 2: 01500007124
        Subscriber("s7", "l2", "صاحب عمر", "01550528072", 20, 280, true, 1, ""),
        Subscriber("s8", "l2", "عمرو متولى", "01500652526", 30, 320, true, 1, ""),
        Subscriber("s9", "l2", "كريم اشرف", "01552423491", 60, 570, true, 1, ""),
        Subscriber("s10", "l2", "شداد", "01556968375", 30, 310, true, 1, ""),
        Subscriber("s11", "l2", "امجد", "01006648492", 60, 570, true, 1, ""),
        Subscriber("s12", "l2", "صاحب امجد", "01550697909", 40, 430, true, 1, ""),

        // Line 3: 01599991957
        Subscriber("s13", "l3", "نظير 1", "01553119499", 40, 420, true, 1, ""),
        Subscriber("s14", "l3", "عز", "01550403437", 40, 420, true, 1, ""),
        Subscriber("s15", "l3", "فؤش", "01129668189", 15, 220, true, 1, ""),
        Subscriber("s16", "l3", "كريم ممدوح", "01556554048", 10, 180, true, 1, ""),
        Subscriber("s17", "l3", "كومى", "01553937152", 50, 500, false, 1, "متبقي عليه 500 ج"),
        Subscriber("s18", "l3", "صاحب حويت", "01554663024", 10, 200, true, 1, ""),

        // Line 4: 01551764815 (يوم 1)
        Subscriber("s19", "l4", "السلاوى (15 جيجا)", "01558812534", 15, 230, false, 1, "متبقي"),
        Subscriber("s20", "l4", "السلاوى (25 جيجا)", "01551588432", 25, 290, false, 1, "متبقي"),
        Subscriber("s21", "l4", "اسلام الخولى", "01555713924", 30, 340, false, 1, "متبقي"),
        Subscriber("s22", "l4", "هباله", "01550046081", 20, 250, false, 1, "دارك يوم 1 - متبقي"),
        Subscriber("s23", "l4", "حسن سكر", "01507031998", 15, 220, false, 1, "متبقي"),
        Subscriber("s24", "l4", "على عادل", "01505610372", 20, 250, false, 1, "متبقي"),

        // Line 5: 01514111197 (يوم 1)
        Subscriber("s25", "l5", "نبيل", "01508362104", 30, 310, true, 1, "دارك يوم 1"),
        Subscriber("s26", "l5", "حسام شفيق", "01550424542", 20, 250, true, 1, ""),
        Subscriber("s27", "l5", "فؤاد", "01559412084", 30, 320, true, 1, ""),
        Subscriber("s28", "l5", "سامى", "01501601182", 30, 310, false, 1, "متبقي"),
        Subscriber("s29", "l5", "اسلام اشرف", "01559514425", 20, 280, true, 1, ""),
        Subscriber("s30", "l5", "سيد الخولى", "01554521973", 40, 430, false, 1, "دارك يوم 1 - متبقي"),

        // Line 6: 01588889436
        Subscriber("s31", "l6", "شعبان", "01558166668", 30, 340, true, 1, "دارك يوم 1"),
        Subscriber("s32", "l6", "احمد المنصورى", "01515360531", 40, 430, true, 1, ""),
        Subscriber("s33", "l6", "ابو شادى", "01120696191", 40, 420, true, 1, ""),
        Subscriber("s34", "l6", "يوسف", "01557761880", 40, 420, true, 1, "دارك يوم 1"),
        Subscriber("s35", "l6", "عطوه", "01555776893", 30, 320, true, 1, ""),

        // Group 7: دارك يوم 1
        Subscriber("s36", "l7", "حسام خالد", "01509092210", 20, 280, true, 1, "دارك يوم 1"),

        // Group 8: دارك يوم 16
        Subscriber("s37", "l8", "جماز", "01553710329", 30, 320, true, 16, ""),
        Subscriber("s38", "l8", "عطوه (16)", "01551835487", 30, 320, true, 16, "هيطلع"),
        Subscriber("s39", "l8", "عبدالناصر", "01553637415", 30, 320, true, 16, ""),
        Subscriber("s40", "l8", "ايمن", "01116682427", 40, 430, true, 16, ""),
        Subscriber("s41", "l8", "ايمن 1", "01553007393", 40, 430, true, 16, ""),
        Subscriber("s42", "l8", "ايمن 2", "01505513196", 40, 430, true, 16, ""),
        Subscriber("s43", "l8", "سليم", "01550789180", 20, 280, true, 16, ""),
        Subscriber("s44", "l8", "شاور", "01553331190", 10, 200, true, 16, ""),
        Subscriber("s45", "l8", "ايجوو", "01503420534", 40, 400, true, 16, ""),
        Subscriber("s46", "l8", "ش محمد", "01555361131", 20, 280, true, 16, ""),

        // Group 9: كمال يوم 1
        Subscriber("s47", "l9", "ابو سريع 1", "01553582104", 30, 330, true, 1, ""),
        Subscriber("s48", "l9", "ابوسريع 2", "01503459206", 30, 330, true, 1, ""),

        // Group 10: كمال يوم 16
        Subscriber("s49", "l10", "حسني", "01554807593", 20, 250, true, 16, ""),

        // Group 11: عطوه
        Subscriber("s50", "l11", "الهمبوق", "01552908045", 10, 180, true, 1, ""),
        Subscriber("s51", "l11", "موسي", "01557177343", 25, 290, true, 1, "")
    )

    fun serializeStateToJson(
        settings: AppSettings,
        lines: List<RouterLine>,
        subscribers: List<Subscriber>
    ): String {
        val root = JSONObject()
        val groupsArr = JSONArray()
        settings.packageGroups.forEach { pg ->
            groupsArr.put(JSONObject().apply {
                put("id", pg.id)
                put("name", pg.name)
                put("colorHex", pg.colorHex)
            })
        }
        val settingsObj = JSONObject().apply {
            put("cashNumber", settings.cashNumber)
            put("instapayAccount", settings.instapayAccount)
            put("cashOwnerName", settings.cashOwnerName)
            put("msgTemplate", settings.msgTemplate)
            put("renewalConfirmationTemplate", settings.renewalConfirmationTemplate)
            put("paymentConfirmationTemplate", settings.paymentConfirmationTemplate)
            put("preRenewal48hTemplate", settings.preRenewal48hTemplate)
            put("currentMonth", settings.currentMonth)
            put("previousMonth", settings.previousMonth)
            put("previousMonthCollected", settings.previousMonthCollected)
            put("previousMonthUnpaid", settings.previousMonthUnpaid)
            put("rolledOverEarlyRenewalMoney", settings.rolledOverEarlyRenewalMoney)
            put("rolledOverEarlyRenewalCount", settings.rolledOverEarlyRenewalCount)
            put("language", settings.language)
            put("isBiometricEnabled", settings.isBiometricEnabled)
            put("isReadOnlyMode", settings.isReadOnlyMode)
            put("isAutoCloudBackupEnabled", settings.isAutoCloudBackupEnabled)
            put("packageGroups", groupsArr)
        }
        root.put("settings", settingsObj)
        root.put("packageGroups", groupsArr)

        val linesArr = JSONArray()
        lines.forEach { l ->
            linesArr.put(JSONObject().apply {
                put("id", l.id)
                put("name", l.name)
                put("quota", l.quota)
                put("cost", l.cost)
                put("renewalDay", l.renewalDay)
                put("packageGroupId", l.packageGroupId)
                put("extraQuota", l.extraQuota)
                put("extraCost", l.extraCost)
            })
        }
        root.put("lines", linesArr)

        val subsArr = JSONArray()
        subscribers.forEach { s ->
            subsArr.put(JSONObject().apply {
                put("id", s.id)
                put("lineId", s.lineId)
                put("name", s.name)
                put("phone", s.phone)
                put("quota", s.quota)
                put("price", s.price)
                put("paid", s.paid)
                put("renewalDay", s.renewalDay)
                put("notes", s.notes)
                put("reminderEnabled", s.reminderEnabled)
                put("labelColor", s.labelColor)
                put("extraQuota", s.extraQuota)
                put("extraPrice", s.extraPrice)
                put("quotaCategory", s.quotaCategory)
                put("isArchived", s.isArchived)
                put("archivedAtMillis", s.archivedAtMillis)
                put("isPreRenewedForNextMonth", s.isPreRenewedForNextMonth)
                put("preRenewedAmount", s.preRenewedAmount)
                put("overdueMonthsCount", s.overdueMonthsCount)
                put("overdueSinceMillis", s.overdueSinceMillis)
                put("overdueRolloverType", s.overdueRolloverType)
                put("subscriptionNumber", s.subscriptionNumber)
                put("paymentHistory", JSONArray().apply {
                    s.paymentHistory.take(18).forEach { ts -> put(ts) }
                })
            })
        }
        root.put("subscribers", subsArr)
        return root.toString(2)
    }

    fun parseStateFromJson(raw: String): Triple<AppSettings, List<RouterLine>, List<Subscriber>>? {
        return try {
            val root = JSONObject(raw)
            val linesArr = root.optJSONArray("lines")
            val subsArr = root.optJSONArray("subscribers")
            if (linesArr == null || subsArr == null) return null

            val sObj = root.optJSONObject("settings")
            val pgArr = root.optJSONArray("packageGroups") ?: sObj?.optJSONArray("packageGroups")
            val parsedGroups = if (pgArr != null && pgArr.length() > 0) {
                buildList {
                    for (i in 0 until pgArr.length()) {
                        val g = pgArr.getJSONObject(i)
                        add(
                            PackageGroup(
                                id = g.optString("id", "pg_${i + 1}"),
                                name = g.optString("name", "مجموعة ${i + 1}"),
                                colorHex = g.optLong("colorHex", 0xFF6366F1)
                            )
                        )
                    }
                }
            } else {
                getDefaultPackageGroups()
            }

            val settings = if (sObj != null) {
                AppSettings(
                    cashNumber = sObj.optString("cashNumber", "01558812534"),
                    instapayAccount = sObj.optString("instapayAccount", "01201395343"),
                    cashOwnerName = sObj.optString("cashOwnerName", "فودافون كاش أو إنستاباي"),
                    msgTemplate = sObj.optString("msgTemplate", AppSettings.DEFAULT_REMINDER_TEMPLATE),
                    renewalConfirmationTemplate = sObj.optString(
                        "renewalConfirmationTemplate",
                        AppSettings.RENEWAL_CONFIRMATION_TEMPLATE
                    ),
                    paymentConfirmationTemplate = sObj.optString(
                        "paymentConfirmationTemplate",
                        AppSettings.PAYMENT_CONFIRMATION_TEMPLATE
                    ),
                    preRenewal48hTemplate = sObj.optString(
                        "preRenewal48hTemplate",
                        AppSettings.PRE_RENEWAL_48H_TEMPLATE
                    ),
                    currentMonth = sObj.optString("currentMonth", "شهر 11/26"),
                    previousMonth = sObj.optString("previousMonth", "شهر 10/26"),
                    previousMonthCollected = sObj.optInt("previousMonthCollected", 0),
                    previousMonthUnpaid = sObj.optInt("previousMonthUnpaid", 0),
                    rolledOverEarlyRenewalMoney = sObj.optInt("rolledOverEarlyRenewalMoney", 0),
                    rolledOverEarlyRenewalCount = sObj.optInt("rolledOverEarlyRenewalCount", 0),
                    language = sObj.optString("language", "ar"),
                    isBiometricEnabled = sObj.optBoolean("isBiometricEnabled", false),
                    isReadOnlyMode = sObj.optBoolean("isReadOnlyMode", false),
                    isAutoCloudBackupEnabled = sObj.optBoolean("isAutoCloudBackupEnabled", true),
                    packageGroups = parsedGroups
                )
            } else AppSettings(packageGroups = parsedGroups)

            val defaultLinesMap = getDefaultLines().associateBy { it.id }
            val lines = buildList {
                for (i in 0 until linesArr.length()) {
                    val o = linesArr.getJSONObject(i)
                    val quotaVal = o.opt("quota")
                    val parsedQuota = when (quotaVal) {
                        is Number -> quotaVal.toInt()
                        is String -> Regex("\\d+").find(quotaVal)?.value?.toIntOrNull() ?: 100
                        else -> 100
                    }
                    val lineId = o.optString("id", "l_${i + 1}")
                    val fallbackGroupId = defaultLinesMap[lineId]?.packageGroupId ?: parsedGroups.firstOrNull()?.id ?: "pg_home"
                    add(
                        RouterLine(
                            id = lineId,
                            name = o.optString("name", "خط ${i + 1}"),
                            quota = parsedQuota,
                            cost = o.optInt("cost", 1000),
                            renewalDay = o.optInt("renewalDay", 1),
                            packageGroupId = o.optString("packageGroupId", fallbackGroupId).ifBlank { fallbackGroupId },
                            extraQuota = o.optInt("extraQuota", 0).coerceAtLeast(0),
                            extraCost = o.optInt("extraCost", 0).coerceAtLeast(0)
                        )
                    )
                }
            }

            val subs = buildList {
                for (i in 0 until subsArr.length()) {
                    val o = subsArr.getJSONObject(i)
                    val parsedQuota = o.optInt("quota", 30)
                    val historyArr = o.optJSONArray("paymentHistory")
                    val parsedHistory = if (historyArr != null) {
                        buildList {
                            for (hIdx in 0 until historyArr.length()) {
                                val ts = historyArr.optLong(hIdx, 0L)
                                if (ts > 0L) add(ts)
                            }
                        }.take(18)
                    } else {
                        emptyList()
                    }
                    add(
                        Subscriber(
                            id = o.optString("id", "s_${i + 1}"),
                            lineId = o.optString("lineId", lines.firstOrNull()?.id ?: "l1"),
                            name = o.optString("name", "مشترك"),
                            phone = o.optString("phone", ""),
                            quota = parsedQuota,
                            price = o.optInt("price", 300),
                            paid = o.optBoolean("paid", false),
                            renewalDay = o.optInt("renewalDay", 1),
                            notes = o.optString("notes", ""),
                            reminderEnabled = o.optBoolean("reminderEnabled", false),
                            labelColor = o.optString("labelColor", "none").substringBefore("|"),
                            extraQuota = o.optInt("extraQuota", 0).coerceAtLeast(0),
                            extraPrice = o.optInt("extraPrice", 0).coerceAtLeast(0),
                            quotaCategory = o.optString("quotaCategory", "").ifBlank { "${parsedQuota} جيجا" },
                            isArchived = o.optBoolean("isArchived", false),
                            archivedAtMillis = o.optLong("archivedAtMillis", 0L),
                            isPreRenewedForNextMonth = o.optBoolean("isPreRenewedForNextMonth", false),
                            preRenewedAmount = o.optInt("preRenewedAmount", 0).coerceAtLeast(0),
                            overdueMonthsCount = o.optInt("overdueMonthsCount", 0).coerceAtLeast(0),
                            overdueSinceMillis = o.optLong("overdueSinceMillis", 0L).coerceAtLeast(0L),
                            paymentHistory = parsedHistory,
                            overdueRolloverType = o.optString("overdueRolloverType", "none"),
                            subscriptionNumber = o.optString("subscriptionNumber", "")
                        )
                    )
                }
            }

            Triple(settings, lines, subs)
        } catch (_: Exception) {
            null
        }
    }

    fun saveBiometricEnabled(context: Context, enabled: Boolean) {
        try {
            context.applicationContext
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .edit()
                .putBoolean(KEY_BIOMETRIC_ENABLED, enabled)
                .commit()
        } catch (_: Exception) {
        }
    }

    fun getSavedBiometricEnabled(context: Context, fallback: Boolean = false): Boolean {
        return try {
            val prefs = context.applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            if (prefs.contains(KEY_BIOMETRIC_ENABLED)) {
                prefs.getBoolean(KEY_BIOMETRIC_ENABLED, fallback)
            } else {
                fallback
            }
        } catch (_: Exception) {
            fallback
        }
    }

    fun loadSubscriptionNumbers(context: Context): Map<String, String> {
        return try {
            val raw = context.applicationContext
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .getString(KEY_SUBSCRIPTION_NUMBERS_MAP, null)
            if (raw.isNullOrBlank()) return emptyMap()
            val obj = JSONObject(raw)
            buildMap {
                obj.keys().forEach { key ->
                    val v = obj.optString(key, "").trim()
                    if (v.isNotEmpty()) put(key, v)
                }
            }
        } catch (_: Exception) {
            emptyMap()
        }
    }

    fun saveState(
        context: Context,
        settings: AppSettings,
        lines: List<RouterLine>,
        subscribers: List<Subscriber>
    ) {
        try {
            val prefs = context.applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            val json = serializeStateToJson(settings, lines, subscribers)
            val existingMap = loadSubscriptionNumbers(context).toMutableMap()
            subscribers.forEach { sub ->
                val sn = sub.subscriptionNumber.trim()
                if (sn.isNotEmpty()) {
                    existingMap[sub.id] = sn
                }
            }
            val subNumJson = JSONObject().apply {
                existingMap.forEach { (k, v) -> put(k, v) }
            }.toString()
            prefs.edit()
                .putString(KEY_DATA, json)
                .putString(KEY_SUBSCRIPTION_NUMBERS_MAP, subNumJson)
                .putBoolean(KEY_BIOMETRIC_ENABLED, settings.isBiometricEnabled)
                .commit()
        } catch (_: Exception) {
        }
    }

    fun loadState(context: Context): Triple<AppSettings, List<RouterLine>, List<Subscriber>> {
        try {
            val prefs = context.applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            val raw = prefs.getString(KEY_DATA, null)
            if (raw == null) {
                val savedBio = prefs.getBoolean(KEY_BIOMETRIC_ENABLED, false)
                return Triple(AppSettings(isBiometricEnabled = savedBio), getDefaultLines(), getDefaultSubscribers())
            }
            val parsed = parseStateFromJson(raw)
                ?: return Triple(
                    AppSettings(isBiometricEnabled = prefs.getBoolean(KEY_BIOMETRIC_ENABLED, false)),
                    getDefaultLines(),
                    getDefaultSubscribers()
                )
            val (parsedSettings, parsedLines, parsedSubs) = parsed
            val effectiveBiometric = if (prefs.contains(KEY_BIOMETRIC_ENABLED)) {
                prefs.getBoolean(KEY_BIOMETRIC_ENABLED, parsedSettings.isBiometricEnabled)
            } else {
                parsedSettings.isBiometricEnabled
            }
            return Triple(parsedSettings.copy(isBiometricEnabled = effectiveBiometric), parsedLines, parsedSubs)
        } catch (_: Exception) {
            return Triple(AppSettings(), getDefaultLines(), getDefaultSubscribers())
        }
    }

    val JAVA_MAIN_ACTIVITY_CODE = """
package com.example;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.util.Base64;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import java.io.File;
import java.io.FileOutputStream;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public class MainActivity extends AppCompatActivity {

    private WebView webView;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        webView = new WebView(this);
        setContentView(webView);

        // إعدادات WebView لتشغيل الجافاسكريبت والتخزين المحلي LocalStorage
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);

        webView.setWebChromeClient(new WebChromeClient());

        // معالجة الروابط الخارجية: whatsapp:// , wa.me , tel: , sms: , وملفات التقويم .ics
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return handleCustomUri(request.getUrl().toString());
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return handleCustomUri(url);
            }
        });

        // دعم تنزيل وفتح ملفات التقويم (.ics) مباشرة في تطبيق التقويم
        webView.setDownloadListener(new DownloadListener() {
            @Override
            public void onDownloadStart(String url, String userAgent,
                                        String contentDisposition, String mimeType,
                                        long contentLength) {
                if ((mimeType != null && mimeType.contains("text/calendar"))
                        || url.startsWith("data:text/calendar")
                        || url.endsWith(".ics")) {
                    openCalendarFromDataOrUrl(url);
                } else {
                    try {
                        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                        startActivity(intent);
                    } catch (Exception e) {
                        Toast.makeText(MainActivity.this,
                                "تعذر فتح الملف", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        // تحميل ملف index.html من مجلد assets
        webView.loadUrl("file:///android_asset/index.html");

        // دعم زر الرجوع في الهاتف للتنقل داخل التطبيق
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (webView.canGoBack()) {
                    webView.goBack();
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    private boolean handleCustomUri(String url) {
        if (url == null) return false;

        // 1. السماح بالروابط العادية داخل الصفحة
        if (url.startsWith("file:///")) {
            return false;
        }

        // 2. معالجة ملفات التقويم data:text/calendar أو .ics
        if (url.startsWith("data:text/calendar") || url.endsWith(".ics")) {
            openCalendarFromDataOrUrl(url);
            return true;
        }

        // 3. معالجة روابط الاتصال الهاتفي tel:
        if (url.startsWith("tel:")) {
            try {
                Intent dialIntent = new Intent(Intent.ACTION_DIAL, Uri.parse(url));
                startActivity(dialIntent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "لا يوجد تطبيق اتصال على الجهاز", Toast.LENGTH_SHORT).show();
            }
            return true;
        }

        // 4. معالجة الرسائل النصية sms:
        if (url.startsWith("sms:") || url.startsWith("smsto:")) {
            try {
                Intent smsIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(smsIntent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "لا يوجد تطبيق رسائل على الجهاز", Toast.LENGTH_SHORT).show();
            }
            return true;
        }

        // 5. معالجة روابط الواتساب whatsapp:// أو https://wa.me/ أو api.whatsapp.com
        if (url.startsWith("whatsapp://")
                || url.contains("wa.me/")
                || url.contains("api.whatsapp.com")) {
            try {
                Intent whatsappIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(whatsappIntent);
            } catch (ActivityNotFoundException e) {
                // في حال عدم تثبيت واتساب، افتح رابط الويب wa.me في المتصفح
                if (url.startsWith("whatsapp://send")) {
                    Uri parsed = Uri.parse(url);
                    String phone = parsed.getQueryParameter("phone");
                    String text = parsed.getQueryParameter("text");
                    String webUrl = "https://wa.me/" + (phone != null ? phone : "")
                            + "?text=" + Uri.encode(text != null ? text : "");
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(webUrl)));
                } else {
                    Toast.makeText(this, "تطبيق واتساب غير مثبت على هذا الجهاز", Toast.LENGTH_SHORT).show();
                }
            }
            return true;
        }

        // 6. معالجة روابط intent:// الخاصة بأندرويد
        if (url.startsWith("intent://")) {
            try {
                Intent intent = Intent.parseUri(url, Intent.URI_INTENT_SCHEME);
                if (intent != null) {
                    startActivity(intent);
                    return true;
                }
            } catch (Exception ignored) {
            }
        }

        return false;
    }

    private void openCalendarFromDataOrUrl(String url) {
        try {
            String icsContent = "";
            if (url.startsWith("data:text/calendar")) {
                int commaIndex = url.indexOf(',');
                if (commaIndex != -1) {
                    String meta = url.substring(0, commaIndex);
                    String dataPart = url.substring(commaIndex + 1);
                    if (meta.contains("base64")) {
                        byte[] decoded = Base64.decode(dataPart, Base64.DEFAULT);
                        icsContent = new String(decoded, StandardCharsets.UTF_8);
                    } else {
                        icsContent = URLDecoder.decode(dataPart, "UTF-8");
                    }
                }
            }

            if (!icsContent.isEmpty()) {
                File calDir = new File(getCacheDir(), "calendar");
                if (!calDir.exists()) calDir.mkdirs();
                File icsFile = new File(calDir, "renewal_reminder.ics");
                try (FileOutputStream fos = new FileOutputStream(icsFile)) {
                    fos.write(icsContent.getBytes(StandardCharsets.UTF_8));
                }

                Uri contentUri = FileProvider.getUriForFile(
                        this,
                        getPackageName() + ".fileprovider",
                        icsFile
                );

                Intent calIntent = new Intent(Intent.ACTION_VIEW);
                calIntent.setDataAndType(contentUri, "text/calendar");
                calIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                startActivity(calIntent);
                return;
            }
        } catch (Exception ignored) {
        }

        // بديل مباشر عبر CalendarContract في حال عدم وجود قارئ ملفات .ics
        Intent insertIntent = new Intent(Intent.ACTION_INSERT)
                .setData(CalendarContract.Events.CONTENT_URI)
                .putExtra(CalendarContract.Events.TITLE, "موعد تجديد باقات الإنترنت والمشتركين")
                .putExtra(CalendarContract.Events.DESCRIPTION, "تذكير بتحصيل وتجديد خطوط الإنترنت (يوم 1 ويوم 16)");
        startActivity(insertIntent);
    }
}
    """.trimIndent()

    val ANDROID_MANIFEST_CODE = """
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">

    <!-- صلاحية الإنترنت لتحميل مكتبات الخطوط والأيقونات وروابط الواتساب -->
    <uses-permission android:name="android.permission.INTERNET" />
    <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />

    <!-- إعدادات السماح بفتح روابط الواتساب والاتصال والتقويم في أندرويد 11+ (API 30+) -->
    <queries>
        <!-- واتساب العادي وواتساب للأعمال -->
        <package android:name="com.whatsapp" />
        <package android:name="com.whatsapp.w4b" />

        <intent>
            <action android:name="android.intent.action.VIEW" />
            <data android:scheme="whatsapp" />
        </intent>
        <intent>
            <action android:name="android.intent.action.VIEW" />
            <data android:scheme="https" android:host="wa.me" />
        </intent>

        <!-- روابط الاتصال الهاتفي tel: -->
        <intent>
            <action android:name="android.intent.action.DIAL" />
            <data android:scheme="tel" />
        </intent>
        <intent>
            <action android:name="android.intent.action.VIEW" />
            <data android:scheme="tel" />
        </intent>

        <!-- الرسائل النصية sms: -->
        <intent>
            <action android:name="android.intent.action.SENDTO" />
            <data android:scheme="sms" />
        </intent>

        <!-- أحداث وملفات التقويم (.ics) -->
        <intent>
            <action android:name="android.intent.action.INSERT" />
            <data android:mimeType="vnd.android.cursor.dir/event" />
        </intent>
        <intent>
            <action android:name="android.intent.action.VIEW" />
            <data android:mimeType="text/calendar" />
        </intent>
    </queries>

    <application
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:usesCleartextTraffic="true"
        android:theme="@style/Theme.MyApplication">

        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:configChanges="orientation|screenSize|keyboardHidden">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>

        <!-- FileProvider لفتح ومشاركة ملفات التقويم (.ics) -->
        <provider
            android:name="androidx.core.content.FileProvider"
            android:authorities="${'$'}{applicationId}.fileprovider"
            android:exported="false"
            android:grantUriPermissions="true">
            <meta-data
                android:name="android.support.FILE_PROVIDER_PATHS"
                android:resource="@xml/file_paths" />
        </provider>
    </application>

</manifest>
    """.trimIndent()
}
