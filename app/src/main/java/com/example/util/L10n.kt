package com.example.util

object L10n {
    fun tr(ar: String, en: String, language: String): String {
        return if (language.lowercase() == "en") en else ar
    }

    fun isEnglish(language: String): Boolean = language.lowercase() == "en"
}

object AppStrings {
    fun appTitle(lang: String) = "We Gold"

    fun totalCollected(lang: String) = L10n.tr("إجمالي الدخل المحصل", "Total Revenue Collected", lang)
    fun totalOverdue(lang: String) = L10n.tr("إجمالي المبالغ المتأخرة", "Total Overdue Amount", lang)
    fun totalSubscribers(lang: String) = L10n.tr("عدد المشتركين الكلي", "Total Subscribers", lang)
    fun unpaidSubscribers(lang: String) = L10n.tr("لم يسددوا بعد", "Unpaid Subscribers", lang)
    fun paidSubscribers(lang: String) = L10n.tr("المسددين", "Paid Subscribers", lang)

    fun groupDay1(lang: String) = L10n.tr("جروب يوم 1", "Group Day 1", lang)
    fun groupDay16(lang: String) = L10n.tr("جروب يوم 16", "Group Day 16", lang)
    fun baseLines(lang: String, count: Int) = L10n.tr("$count خطوط أساسية", "$count Base Lines", lang)

    fun filterAll(lang: String) = L10n.tr("الكل", "All", lang)
    fun filterUnpaid(lang: String) = L10n.tr("المتأخرين", "Unpaid", lang)
    fun filterPaid(lang: String) = L10n.tr("المسددين", "Paid", lang)
    fun filterVip(lang: String) = L10n.tr("المميزين", "VIP", lang)
    fun filterExpiring(lang: String) = L10n.tr("ينتهي قريباً", "Expiring Soon", lang)

    fun searchPlaceholder(lang: String) = L10n.tr("بحث بالاسم أو الرقم في الرئيسية...", "Search by name or number...", lang)
    fun addSubscriber(lang: String) = L10n.tr("إضافة مشترك", "Add Subscriber", lang)
    fun addLine(lang: String) = L10n.tr("إضافة خط", "Add Line", lang)

    fun activityLogTitle(lang: String) = L10n.tr("سجل النشاطات والعمليات", "Activity Log", lang)
    fun biometricLock(lang: String) = L10n.tr("قفل بالبصمة", "Biometric Lock", lang)
    fun languageToggle(lang: String) = L10n.tr("اللغة / Language", "Language", lang)

    fun pay(lang: String) = L10n.tr("سدد ✓", "Pay ✓", lang)
    fun undo(lang: String) = L10n.tr("تراجع ↩", "Undo ↩", lang)
    fun extraPackage(lang: String) = L10n.tr("+ باقة", "+ Extra", lang)
    fun whatsapp(lang: String) = L10n.tr("واتساب", "WhatsApp", lang)
    fun sms(lang: String) = L10n.tr("SMS", "SMS", lang)
    fun call(lang: String) = L10n.tr("اتصال", "Call", lang)
    fun edit(lang: String) = L10n.tr("تعديل", "Edit", lang)
    fun delete(lang: String) = L10n.tr("حذف", "Delete", lang)
}
