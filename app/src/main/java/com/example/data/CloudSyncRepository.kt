package com.example.data

import android.content.Context
import com.example.R
import com.example.model.AppSettings
import com.example.model.DefaultDatabase
import com.example.model.PackageGroup
import com.example.model.RouterLine
import com.example.model.Subscriber
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class CloudSyncRepository(
    private val db: FirebaseFirestore
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    fun buildDocId(userId: String, itemKey: String): String {
        val safeUser = userId.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(56)
        val safeKey = itemKey.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(56)
        return "${safeUser}_${safeKey}"
    }

    // 1. Realtime Observation Flows (aligned with firestore.rules allow list: resource.data.userId == request.auth.uid)
    fun observeUserProfile(userId: String): Flow<UserProfile?> =
        db.collection(COLLECTION_USERS).document(userId)
            .snapshots()
            .map { snapshot ->
                snapshot.toObject(UserProfile::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            }

    fun observePackageGroups(userId: String): Flow<List<PackageGroup>> =
        db.collection(COLLECTION_PACKAGE_GROUPS)
            .whereEqualTo("userId", userId)
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(CloudPackageGroup::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                    .map { it.toDomainModel() }
            }

    fun observeRouterLines(userId: String): Flow<List<RouterLine>> =
        db.collection(COLLECTION_LINES)
            .whereEqualTo("userId", userId)
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(CloudRouterLine::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                    .map { it.toDomainModel() }
            }

    fun observeSubscribers(userId: String): Flow<List<Subscriber>> =
        db.collection(COLLECTION_SUBSCRIBERS)
            .whereEqualTo("userId", userId)
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(CloudSubscriber::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                    .map { it.toDomainModel() }
            }

    // 2. Single-Entity Operations
    suspend fun getUserProfile(userId: String): Result<UserProfile?> = runCatching {
        val docRef = db.collection(COLLECTION_USERS).document(userId)
        try {
            val snap = docRef.get().await()
            if (snap.exists()) {
                snap.toObject(UserProfile::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            } else {
                null
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.GET, docRef.path)
            throw e
        }
    }

    suspend fun saveUserProfile(
        userId: String,
        email: String,
        displayName: String,
        phone: String,
        settings: AppSettings
    ): Result<Unit> = runCatching {
        val docRef = db.collection(COLLECTION_USERS).document(userId)
        val cleanName = displayName.trim().ifEmpty { email.substringBefore("@").ifEmpty { "مدير الشبكة" } }.take(100)
        val cleanEmail = email.trim().take(200)
        val cleanPhone = phone.trim().take(30)
        val cleanCashNum = settings.cashNumber.trim().ifEmpty { "01558812534" }.take(30)
        val cleanInstapay = settings.instapayAccount.trim().ifEmpty { "01201395343" }.take(30)
        val cleanCashOwner = settings.cashOwnerName.trim().ifEmpty { "فودافون كاش أو إنستاباي" }.take(100)
        val remTpl = settings.msgTemplate.trim().ifEmpty { AppSettings.DEFAULT_REMINDER_TEMPLATE }.take(450)
        val renTpl = settings.renewalConfirmationTemplate.trim().ifEmpty { AppSettings.RENEWAL_CONFIRMATION_TEMPLATE }.take(450)
        val paidTpl = settings.paymentConfirmationTemplate.trim().ifEmpty { AppSettings.PAYMENT_CONFIRMATION_TEMPLATE }.take(450)
        val pre48Tpl = settings.preRenewal48hTemplate.trim().ifEmpty { AppSettings.PRE_RENEWAL_48H_TEMPLATE }.take(450)
        val cleanTemplate = buildString {
            append(remTpl)
            append("\n@@TPL_RENEWAL@@\n").append(renTpl)
            append("\n@@TPL_PAID@@\n").append(paidTpl)
            append("\n@@TPL_48H@@\n").append(pre48Tpl)
        }.take(2000)
        val baseMonth = settings.currentMonth.substringBefore("|").trim()
            .ifEmpty { DefaultDatabase.getRealMonthLabel(0) }.take(25)
        val cleanMonth = "$baseMonth|bio=${if (settings.isBiometricEnabled) 1 else 0}|ro=${if (settings.isReadOnlyMode) 1 else 0}".take(50)

        try {
            val existing = docRef.get().await()
            if (existing.exists()) {
                val updatePayload = mapOf(
                    "email" to cleanEmail,
                    "displayName" to cleanName,
                    "phone" to cleanPhone,
                    "cashNumber" to cleanCashNum,
                    "instapayAccount" to cleanInstapay,
                    "cashOwnerName" to cleanCashOwner,
                    "msgTemplate" to cleanTemplate,
                    "currentMonth" to cleanMonth,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.update(updatePayload).await()
            } else {
                val createPayload = mapOf(
                    "userId" to userId,
                    "email" to cleanEmail,
                    "displayName" to cleanName,
                    "phone" to cleanPhone,
                    "cashNumber" to cleanCashNum,
                    "instapayAccount" to cleanInstapay,
                    "cashOwnerName" to cleanCashOwner,
                    "msgTemplate" to cleanTemplate,
                    "currentMonth" to cleanMonth,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(createPayload).await()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            throw e
        }
    }

    suspend fun savePackageGroup(
        userId: String,
        group: PackageGroup,
        knownExists: Boolean? = null
    ): Result<String> = runCatching {
        val docId = buildDocId(userId, group.id)
        val docRef = db.collection(COLLECTION_PACKAGE_GROUPS).document(docId)
        try {
            val exists = knownExists ?: docRef.get().await().exists()
            if (exists) {
                docRef.update(
                    mapOf(
                        "groupKey" to group.id.take(100),
                        "name" to group.name.trim().ifEmpty { "مجموعة" }.take(100),
                        "colorHex" to group.colorHex,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.set(
                    mapOf(
                        "userId" to userId,
                        "groupKey" to group.id.take(100),
                        "name" to group.name.trim().ifEmpty { "مجموعة" }.take(100),
                        "colorHex" to group.colorHex,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            docId
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            throw e
        }
    }

    suspend fun deletePackageGroup(userId: String, groupKey: String): Result<Unit> = runCatching {
        val docId = buildDocId(userId, groupKey)
        val docRef = db.collection(COLLECTION_PACKAGE_GROUPS).document(docId)
        try {
            docRef.delete().await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docRef.path)
            throw e
        }
    }

    suspend fun saveRouterLine(
        userId: String,
        line: RouterLine,
        knownExists: Boolean? = null
    ): Result<String> = runCatching {
        val docId = buildDocId(userId, line.id)
        val docRef = db.collection(COLLECTION_LINES).document(docId)
        val safeQuota = line.quota.coerceIn(0, 100000).toLong()
        val safeCost = line.cost.coerceIn(0, 1000000).toLong()
        val safeDay = line.renewalDay.coerceIn(1, 31).toLong()
        val baseGroup = line.packageGroupId.substringBefore("|").ifBlank { "pg_home" }.take(40)
        val safeGroupId = if (line.extraQuota > 0 || line.extraCost > 0) {
            "$baseGroup|eq=${line.extraQuota}|ec=${line.extraCost}".take(100)
        } else {
            baseGroup
        }
        try {
            val exists = knownExists ?: docRef.get().await().exists()
            if (exists) {
                docRef.update(
                    mapOf(
                        "lineKey" to line.id.take(100),
                        "name" to line.name.trim().ifEmpty { "خط" }.take(150),
                        "quota" to safeQuota,
                        "cost" to safeCost,
                        "renewalDay" to safeDay,
                        "packageGroupId" to safeGroupId,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.set(
                    mapOf(
                        "userId" to userId,
                        "lineKey" to line.id.take(100),
                        "name" to line.name.trim().ifEmpty { "خط" }.take(150),
                        "quota" to safeQuota,
                        "cost" to safeCost,
                        "renewalDay" to safeDay,
                        "packageGroupId" to safeGroupId,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            docId
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            throw e
        }
    }

    suspend fun deleteRouterLine(userId: String, lineKey: String): Result<Unit> = runCatching {
        val docId = buildDocId(userId, lineKey)
        val docRef = db.collection(COLLECTION_LINES).document(docId)
        try {
            docRef.delete().await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docRef.path)
            throw e
        }
    }

    suspend fun saveSubscriber(
        userId: String,
        sub: Subscriber,
        knownExists: Boolean? = null
    ): Result<String> = runCatching {
        val docId = buildDocId(userId, sub.id)
        val docRef = db.collection(COLLECTION_SUBSCRIBERS).document(docId)
        val safeQuota = sub.quota.coerceIn(0, 100000).toLong()
        val safePrice = sub.price.coerceIn(0, 1000000).toLong()
        val safeDay = sub.renewalDay.coerceIn(1, 31).toLong()
        val baseLabel = sub.labelColor.substringBefore("|").ifBlank { "none" }.take(12)
        val safeCategory = sub.quotaCategory.trim().replace(" ", "_").take(12)
        val sb = StringBuilder(baseLabel)
        if (!sub.paid && (sub.overdueMonthsCount > 0 || sub.overdueSinceMillis > 0L)) {
            val om = sub.overdueMonthsCount.coerceAtLeast(1)
            sb.append("|om=$om")
            if (sub.overdueSinceMillis > 0L) {
                val odDays = (sub.overdueSinceMillis / 86_400_000L).coerceAtLeast(1L)
                sb.append("|od=$odDays")
            }
        }
        if (sub.isArchived) {
            sb.append("|ar=1")
        }
        if (sub.isPreRenewedForNextMonth) {
            sb.append("|pr=1|pa=${sub.effectivePreRenewedAmount}")
        }
        if (sub.extraQuota > 0 || sub.extraPrice > 0) {
            sb.append("|eq=${sub.extraQuota}|ep=${sub.extraPrice}")
        }
        if (safeCategory.isNotBlank()) {
            val tag = "|qc=$safeCategory"
            if (sb.length + tag.length <= 50) {
                sb.append(tag)
            }
        }
        val safeLabel = sb.toString().take(50)
        try {
            val exists = knownExists ?: docRef.get().await().exists()
            if (exists) {
                docRef.update(
                    mapOf(
                        "subscriberKey" to sub.id.take(100),
                        "lineId" to sub.lineId.ifBlank { "l1" }.take(100),
                        "name" to sub.name.trim().ifEmpty { "مشترك" }.take(150),
                        "phone" to sub.phone.trim().ifEmpty { "01000000000" }.take(30),
                        "quota" to safeQuota,
                        "price" to safePrice,
                        "paid" to sub.paid,
                        "renewalDay" to safeDay,
                        "notes" to sub.notes.take(500),
                        "reminderEnabled" to sub.reminderEnabled,
                        "labelColor" to safeLabel,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.set(
                    mapOf(
                        "userId" to userId,
                        "subscriberKey" to sub.id.take(100),
                        "lineId" to sub.lineId.ifBlank { "l1" }.take(100),
                        "name" to sub.name.trim().ifEmpty { "مشترك" }.take(150),
                        "phone" to sub.phone.trim().ifEmpty { "01000000000" }.take(30),
                        "quota" to safeQuota,
                        "price" to safePrice,
                        "paid" to sub.paid,
                        "renewalDay" to safeDay,
                        "notes" to sub.notes.take(500),
                        "reminderEnabled" to sub.reminderEnabled,
                        "labelColor" to safeLabel,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            docId
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            throw e
        }
    }

    suspend fun getSubscriberByDocId(docId: String): Result<CloudSubscriber?> = runCatching {
        val docRef = db.collection(COLLECTION_SUBSCRIBERS).document(docId)
        try {
            val snap = docRef.get().await()
            snap.toObject(CloudSubscriber::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.GET, docRef.path)
            throw e
        }
    }

    suspend fun getUserSubscribers(userId: String): Result<List<Subscriber>> = runCatching {
        try {
            val snap = db.collection(COLLECTION_SUBSCRIBERS)
                .whereEqualTo("userId", userId)
                .get()
                .await()
            snap.toObjects(CloudSubscriber::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                .map { it.toDomainModel() }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.LIST, COLLECTION_SUBSCRIBERS)
            throw e
        }
    }

    suspend fun deleteSubscriber(userId: String, subscriberKey: String): Result<Unit> = runCatching {
        val docId = buildDocId(userId, subscriberKey)
        val docRef = db.collection(COLLECTION_SUBSCRIBERS).document(docId)
        try {
            docRef.delete().await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docRef.path)
            throw e
        }
    }

    // 3. Full Cloud Backup & Restore
    suspend fun backupFullStateToCloud(
        userId: String,
        email: String,
        displayName: String,
        phone: String,
        settings: AppSettings,
        lines: List<RouterLine>,
        subscribers: List<Subscriber>
    ): Result<Unit> = runCatching {
        saveUserProfile(userId, email, displayName, phone, settings).getOrThrow()

        // Sync package groups
        val existingGroupsSnap = try {
            db.collection(COLLECTION_PACKAGE_GROUPS)
                .whereEqualTo("userId", userId)
                .get()
                .await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.LIST, COLLECTION_PACKAGE_GROUPS)
            throw e
        }
        val existingGroupIds = existingGroupsSnap.documents.map { it.id }.toSet()
        val activeGroupDocIds = settings.packageGroups.map { buildDocId(userId, it.id) }.toSet()
        for (doc in existingGroupsSnap.documents) {
            if (doc.id !in activeGroupDocIds) {
                doc.reference.delete().await()
            }
        }
        for (group in settings.packageGroups) {
            val docId = buildDocId(userId, group.id)
            savePackageGroup(userId, group, knownExists = docId in existingGroupIds).getOrThrow()
        }

        // Sync router lines
        val existingLinesSnap = try {
            db.collection(COLLECTION_LINES)
                .whereEqualTo("userId", userId)
                .get()
                .await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.LIST, COLLECTION_LINES)
            throw e
        }
        val existingLineIds = existingLinesSnap.documents.map { it.id }.toSet()
        val activeLineDocIds = lines.map { buildDocId(userId, it.id) }.toSet()
        for (doc in existingLinesSnap.documents) {
            if (doc.id !in activeLineDocIds) {
                doc.reference.delete().await()
            }
        }
        for (line in lines) {
            val docId = buildDocId(userId, line.id)
            saveRouterLine(userId, line, knownExists = docId in existingLineIds).getOrThrow()
        }

        // Sync subscribers
        val existingSubsSnap = try {
            db.collection(COLLECTION_SUBSCRIBERS)
                .whereEqualTo("userId", userId)
                .get()
                .await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.LIST, COLLECTION_SUBSCRIBERS)
            throw e
        }
        val existingSubIds = existingSubsSnap.documents.map { it.id }.toSet()
        val activeSubDocIds = subscribers.map { buildDocId(userId, it.id) }.toSet()
        for (doc in existingSubsSnap.documents) {
            if (doc.id !in activeSubDocIds) {
                doc.reference.delete().await()
            }
        }
        for (sub in subscribers) {
            val docId = buildDocId(userId, sub.id)
            saveSubscriber(userId, sub, knownExists = docId in existingSubIds).getOrThrow()
        }
    }

    suspend fun restoreFullStateFromCloud(userId: String): Result<CloudRestoreSnapshot?> = runCatching {
        val profile = getUserProfile(userId).getOrThrow()

        val groupsSnap = try {
            db.collection(COLLECTION_PACKAGE_GROUPS)
                .whereEqualTo("userId", userId)
                .get()
                .await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.LIST, COLLECTION_PACKAGE_GROUPS)
            throw e
        }
        val cloudGroups = groupsSnap
            .toObjects(CloudPackageGroup::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            .map { it.toDomainModel() }

        val linesSnap = try {
            db.collection(COLLECTION_LINES)
                .whereEqualTo("userId", userId)
                .get()
                .await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.LIST, COLLECTION_LINES)
            throw e
        }
        val cloudLines = linesSnap
            .toObjects(CloudRouterLine::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            .map { it.toDomainModel() }

        val subsSnap = try {
            db.collection(COLLECTION_SUBSCRIBERS)
                .whereEqualTo("userId", userId)
                .get()
                .await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.LIST, COLLECTION_SUBSCRIBERS)
            throw e
        }
        val cloudSubs = subsSnap
            .toObjects(CloudSubscriber::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            .map { it.toDomainModel() }

        if (profile == null && cloudLines.isEmpty() && cloudSubs.isEmpty()) {
            return@runCatching null
        }

        val resolvedGroups = cloudGroups.ifEmpty { DefaultDatabase.getDefaultPackageGroups() }
        val resolvedSettings = if (profile != null) {
            val monthParts = profile.currentMonth.split("|")
            val realCurrentMonth = DefaultDatabase.getRealMonthLabel(0)
            val baseMonth = monthParts.firstOrNull()?.ifBlank { realCurrentMonth } ?: realCurrentMonth
            val cloudBio = monthParts.find { it.startsWith("bio=") }?.removePrefix("bio=") == "1"
            val cloudRo = monthParts.find { it.startsWith("ro=") }?.removePrefix("ro=") == "1"
            val rawTpl = profile.msgTemplate
            val remTpl = rawTpl.substringBefore("\n@@TPL_RENEWAL@@\n").trim()
                .ifBlank { AppSettings.DEFAULT_REMINDER_TEMPLATE }
            val renTpl = if (rawTpl.contains("\n@@TPL_RENEWAL@@\n")) {
                rawTpl.substringAfter("\n@@TPL_RENEWAL@@\n")
                    .substringBefore("\n@@TPL_PAID@@\n").trim()
                    .ifBlank { AppSettings.RENEWAL_CONFIRMATION_TEMPLATE }
            } else AppSettings.RENEWAL_CONFIRMATION_TEMPLATE
            val paidTpl = if (rawTpl.contains("\n@@TPL_PAID@@\n")) {
                rawTpl.substringAfter("\n@@TPL_PAID@@\n")
                    .substringBefore("\n@@TPL_48H@@\n").trim()
                    .ifBlank { AppSettings.PAYMENT_CONFIRMATION_TEMPLATE }
            } else AppSettings.PAYMENT_CONFIRMATION_TEMPLATE
            val pre48Tpl = if (rawTpl.contains("\n@@TPL_48H@@\n")) {
                rawTpl.substringAfter("\n@@TPL_48H@@\n").trim()
                    .ifBlank { AppSettings.PRE_RENEWAL_48H_TEMPLATE }
            } else AppSettings.PRE_RENEWAL_48H_TEMPLATE

            AppSettings(
                cashNumber = profile.cashNumber.ifBlank { "01558812534" },
                instapayAccount = profile.instapayAccount.ifBlank { "01201395343" },
                cashOwnerName = profile.cashOwnerName.ifBlank { "فودافون كاش أو إنستاباي" },
                msgTemplate = remTpl,
                renewalConfirmationTemplate = renTpl,
                paymentConfirmationTemplate = paidTpl,
                preRenewal48hTemplate = pre48Tpl,
                currentMonth = baseMonth,
                isBiometricEnabled = cloudBio,
                isReadOnlyMode = cloudRo,
                packageGroups = resolvedGroups
            )
        } else {
            AppSettings(packageGroups = resolvedGroups)
        }

        CloudRestoreSnapshot(
            profile = profile,
            settings = resolvedSettings,
            lines = cloudLines.ifEmpty { DefaultDatabase.getDefaultLines() },
            subscribers = cloudSubs
        )
    }

    companion object {
        const val COLLECTION_USERS = "users"
        const val COLLECTION_PACKAGE_GROUPS = "package_groups"
        const val COLLECTION_LINES = "lines"
        const val COLLECTION_SUBSCRIBERS = "subscribers"
    }
}
