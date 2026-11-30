package com.example.data

import com.example.model.AppSettings
import com.example.model.DefaultDatabase
import com.example.model.PackageGroup
import com.example.model.RouterLine
import com.example.model.Subscriber
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val email: String = "",
    val displayName: String = "",
    val phone: String = "",
    val cashNumber: String = "01558812534",
    val instapayAccount: String = "01201395343",
    val cashOwnerName: String = "فودافون كاش أو إنستاباي",
    val msgTemplate: String = AppSettings.DEFAULT_REMINDER_TEMPLATE,
    val currentMonth: String = DefaultDatabase.getRealMonthLabel(0),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@IgnoreExtraProperties
data class CloudPackageGroup(
    @DocumentId val id: String = "",
    val userId: String = "",
    val groupKey: String = "",
    val name: String = "",
    val colorHex: Long = 0xFF6366F1,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun toDomainModel(): PackageGroup = PackageGroup(
        id = groupKey.ifBlank { id },
        name = name,
        colorHex = colorHex
    )
}

@IgnoreExtraProperties
data class CloudRouterLine(
    @DocumentId val id: String = "",
    val userId: String = "",
    val lineKey: String = "",
    val name: String = "",
    val quota: Long = 100L,
    val cost: Long = 1000L,
    val renewalDay: Long = 1L,
    val packageGroupId: String = "pg_home",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun toDomainModel(): RouterLine {
        val parts = packageGroupId.split("|")
        val baseGroup = parts.firstOrNull()?.ifBlank { "pg_home" } ?: "pg_home"
        val eq = parts.find { it.startsWith("eq=") }?.removePrefix("eq=")?.toIntOrNull() ?: 0
        val ec = parts.find { it.startsWith("ec=") }?.removePrefix("ec=")?.toIntOrNull() ?: 0
        return RouterLine(
            id = lineKey.ifBlank { id },
            name = name,
            quota = quota.toInt(),
            cost = cost.toInt(),
            renewalDay = renewalDay.toInt(),
            packageGroupId = baseGroup,
            extraQuota = eq.coerceAtLeast(0),
            extraCost = ec.coerceAtLeast(0)
        )
    }
}

@IgnoreExtraProperties
data class CloudSubscriber(
    @DocumentId val id: String = "",
    val userId: String = "",
    val subscriberKey: String = "",
    val lineId: String = "",
    val name: String = "",
    val phone: String = "",
    val quota: Long = 30L,
    val price: Long = 300L,
    val paid: Boolean = false,
    val renewalDay: Long = 1L,
    val notes: String = "",
    val reminderEnabled: Boolean = false,
    val labelColor: String = "none",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun toDomainModel(): Subscriber {
        val parts = labelColor.split("|")
        val baseLabel = parts.firstOrNull()?.ifBlank { "none" } ?: "none"
        val eq = parts.find { it.startsWith("eq=") }?.removePrefix("eq=")?.toIntOrNull() ?: 0
        val ep = parts.find { it.startsWith("ep=") }?.removePrefix("ep=")?.toIntOrNull() ?: 0
        val qc = parts.find { it.startsWith("qc=") }?.removePrefix("qc=")?.replace("_", " ") ?: ""
        val isArch = parts.any { it == "ar=1" }
        val isPre = parts.any { it == "pr=1" }
        val pa = parts.find { it.startsWith("pa=") }?.removePrefix("pa=")?.toIntOrNull() ?: 0
        val om = parts.find { it.startsWith("om=") }?.removePrefix("om=")?.toIntOrNull() ?: 0
        val odDays = parts.find { it.startsWith("od=") }?.removePrefix("od=")?.toLongOrNull() ?: 0L
        val overdueSinceMs = if (odDays > 0L) odDays * 86_400_000L else 0L
        return Subscriber(
            id = subscriberKey.ifBlank { id },
            lineId = lineId,
            name = name,
            phone = phone,
            quota = quota.toInt(),
            price = price.toInt(),
            paid = paid,
            renewalDay = renewalDay.toInt(),
            notes = notes,
            reminderEnabled = reminderEnabled,
            labelColor = baseLabel,
            extraQuota = eq.coerceAtLeast(0),
            extraPrice = ep.coerceAtLeast(0),
            quotaCategory = qc.ifBlank { "${quota} جيجا" },
            isArchived = isArch,
            isPreRenewedForNextMonth = isPre,
            preRenewedAmount = pa.coerceAtLeast(0),
            overdueMonthsCount = om.coerceAtLeast(0),
            overdueSinceMillis = overdueSinceMs
        )
    }
}

data class CloudRestoreSnapshot(
    val profile: UserProfile?,
    val settings: AppSettings,
    val lines: List<RouterLine>,
    val subscribers: List<Subscriber>
)
