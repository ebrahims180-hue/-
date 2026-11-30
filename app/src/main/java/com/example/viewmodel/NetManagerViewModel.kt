package com.example.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CloudSyncRepository
import com.example.model.ActivityLogItem
import com.example.model.AppSettings
import com.example.model.CycleRenewalReport
import com.example.model.DefaultDatabase
import com.example.model.PackageGroup
import com.example.model.RouterLine
import com.example.model.Subscriber
import com.example.model.WhatsAppMessageType
import com.example.ui.components.AuthPhoneStorage
import java.text.Collator
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class PaymentFilter { ALL, UNPAID, OVERDUE_TWO_MONTHS, PAID, PAID_NEXT_MONTH, VIP, EXPIRING_SOON }

enum class SubscriberSortBy { DEFAULT, NAME, RENEWAL_DAY, PAYMENT_STATUS, AMOUNT, REQUIRED_AMOUNT }
enum class SortDirection { ASC, DESC }

data class ConfirmDialogState(
    val title: String,
    val message: String,
    val onConfirm: () -> Unit
)

data class UndoSnapshot(
    val settings: AppSettings,
    val lines: List<RouterLine>,
    val subscribers: List<Subscriber>,
    val actionLabel: String
)

data class NetManagerUiState(
    val currentUserId: String = "",
    val userEmail: String = "",
    val userDisplayName: String = "",
    val userPhone: String = "01558812534",
    val isCloudSyncing: Boolean = false,
    val lastCloudSyncStatus: String = "غير مسجل الدخول — اضغط لتسجيل الدخول واستعادة الداتا السحابية 🔑",
    val showCloudAccountModal: Boolean = false,
    val settings: AppSettings = AppSettings(),
    val lines: List<RouterLine> = DefaultDatabase.getDefaultLines(),
    val subscribers: List<Subscriber> = DefaultDatabase.getDefaultSubscribers(),
    val activityLogs: List<ActivityLogItem> = emptyList(),
    val showActivityLogModal: Boolean = false,
    val isUnlocked: Boolean = true,
    val searchQuery: String = "",
    val paymentFilter: PaymentFilter = PaymentFilter.ALL,
    val quotaCategoryFilter: String? = null,
    val sortBy: SubscriberSortBy = SubscriberSortBy.DEFAULT,
    val sortDirection: SortDirection = SortDirection.ASC,
    val dayFilter: Int? = null, // null = all days, 1 = day 1, 16 = day 16
    val selectedLineId: String = "all",
    val selectedPackageGroupId: String = "all",
    val isWebViewMode: Boolean = false,
    val showSettingsModal: Boolean = false,
    val showMsgSettingsModal: Boolean = false,
    val showUnpaidBroadcastModal: Boolean = false,
    val showSubscriberModal: Boolean = false,
    val editingSubscriber: Subscriber? = null,
    val showLineModal: Boolean = false,
    val editingLine: RouterLine? = null,
    val showPackageGroupsModal: Boolean = false,
    val showApkCodeGuideModal: Boolean = false,
    val showBackupRestoreModal: Boolean = false,
    val showCashFlowModal: Boolean = false,
    val showRenewalCalendarModal: Boolean = false,
    val showArchivedSubscribersModal: Boolean = false,
    val showEarlyRenewalRolloverModal: Boolean = false,
    val cycleRenewalReport: CycleRenewalReport? = null,
    val cycleAlertBanner: String = "",
    val confirmDialog: ConfirmDialogState? = null,
    val toastMessage: String? = null,
    val canUndo: Boolean = false,
    val canRedo: Boolean = false,
    val lastUndoLabel: String = "",
    val lastRedoLabel: String = "",
    val lastTimeSyncMillis: Long = System.currentTimeMillis()
)

class NetManagerViewModel(
    private val repository: CloudSyncRepository,
    private val currentUserId: String,
    private val userEmail: String = "",
    private val userDisplayName: String = ""
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        NetManagerUiState(
            currentUserId = currentUserId,
            userEmail = userEmail,
            userDisplayName = userDisplayName,
            lastCloudSyncStatus = if (currentUserId.isNotBlank()) {
                "متصل بالسحابة ومفعّل الحفظ التلقائي ☁️"
            } else {
                "غير مسجل الدخول — اضغط لتسجيل الدخول واستعادة الداتا السحابية 🔑"
            }
        )
    )
    val uiState: StateFlow<NetManagerUiState> = _uiState.asStateFlow()

    private var isLoaded = false
    private val undoStack = ArrayDeque<UndoSnapshot>()
    private val redoStack = ArrayDeque<UndoSnapshot>()
    private val maxUndoDepth = 30

    private fun pushUndoSnapshot(actionLabel: String) {
        val current = _uiState.value
        undoStack.addLast(
            UndoSnapshot(
                settings = current.settings,
                lines = current.lines,
                subscribers = current.subscribers,
                actionLabel = actionLabel
            )
        )
        while (undoStack.size > maxUndoDepth) {
            undoStack.removeFirst()
        }
        redoStack.clear()
        _uiState.update {
            it.copy(
                canUndo = undoStack.isNotEmpty(),
                canRedo = false,
                lastUndoLabel = undoStack.lastOrNull()?.actionLabel.orEmpty(),
                lastRedoLabel = ""
            )
        }
    }

    fun undo(context: Context) {
        val isEnglish = _uiState.value.settings.language == "en"
        if (undoStack.isEmpty()) {
            showToast(if (isEnglish) "Nothing to undo" else "لا توجد خطوة سابقة للتراجع عنها ↩️")
            return
        }
        val appContext = context.applicationContext
        val currentState = _uiState.value
        val target = undoStack.removeLast()
        redoStack.addLast(
            UndoSnapshot(
                settings = currentState.settings,
                lines = currentState.lines,
                subscribers = currentState.subscribers,
                actionLabel = target.actionLabel
            )
        )
        while (redoStack.size > maxUndoDepth) {
            redoStack.removeFirst()
        }

        val validLineId = if (currentState.selectedLineId != "all" && target.lines.none { it.id == currentState.selectedLineId }) {
            "all"
        } else {
            currentState.selectedLineId
        }
        val validGroupId = if (currentState.selectedPackageGroupId != "all" && target.settings.packageGroups.none { it.id == currentState.selectedPackageGroupId }) {
            "all"
        } else {
            currentState.selectedPackageGroupId
        }

        _uiState.update { state ->
            state.copy(
                settings = target.settings,
                lines = target.lines,
                subscribers = target.subscribers,
                selectedLineId = validLineId,
                selectedPackageGroupId = validGroupId,
                canUndo = undoStack.isNotEmpty(),
                canRedo = redoStack.isNotEmpty(),
                lastUndoLabel = undoStack.lastOrNull()?.actionLabel.orEmpty(),
                lastRedoLabel = redoStack.lastOrNull()?.actionLabel.orEmpty(),
                toastMessage = if (isEnglish) {
                    "↩️ Undone: ${target.actionLabel}"
                } else {
                    "↩️ تم التراجع عن: ${target.actionLabel}"
                }
            )
        }

        applyRestoredRemindersAndSync(
            appContext = appContext,
            previousSubscribers = currentState.subscribers,
            restoredSettings = target.settings,
            restoredLines = target.lines,
            restoredSubscribers = target.subscribers,
            activityTitle = "تراجع (Undo) ↩️",
            activityDetails = "تم التراجع عن: ${target.actionLabel}"
        )
    }

    fun redo(context: Context) {
        val isEnglish = _uiState.value.settings.language == "en"
        if (redoStack.isEmpty()) {
            showToast(if (isEnglish) "Nothing to redo" else "لا توجد خطوة لإعادة تنفيذها ↪️")
            return
        }
        val appContext = context.applicationContext
        val currentState = _uiState.value
        val target = redoStack.removeLast()
        undoStack.addLast(
            UndoSnapshot(
                settings = currentState.settings,
                lines = currentState.lines,
                subscribers = currentState.subscribers,
                actionLabel = target.actionLabel
            )
        )
        while (undoStack.size > maxUndoDepth) {
            undoStack.removeFirst()
        }

        val validLineId = if (currentState.selectedLineId != "all" && target.lines.none { it.id == currentState.selectedLineId }) {
            "all"
        } else {
            currentState.selectedLineId
        }
        val validGroupId = if (currentState.selectedPackageGroupId != "all" && target.settings.packageGroups.none { it.id == currentState.selectedPackageGroupId }) {
            "all"
        } else {
            currentState.selectedPackageGroupId
        }

        _uiState.update { state ->
            state.copy(
                settings = target.settings,
                lines = target.lines,
                subscribers = target.subscribers,
                selectedLineId = validLineId,
                selectedPackageGroupId = validGroupId,
                canUndo = undoStack.isNotEmpty(),
                canRedo = redoStack.isNotEmpty(),
                lastUndoLabel = undoStack.lastOrNull()?.actionLabel.orEmpty(),
                lastRedoLabel = redoStack.lastOrNull()?.actionLabel.orEmpty(),
                toastMessage = if (isEnglish) {
                    "↪️ Redone: ${target.actionLabel}"
                } else {
                    "↪️ عدم تراجع (إعادة): ${target.actionLabel}"
                }
            )
        }

        applyRestoredRemindersAndSync(
            appContext = appContext,
            previousSubscribers = currentState.subscribers,
            restoredSettings = target.settings,
            restoredLines = target.lines,
            restoredSubscribers = target.subscribers,
            activityTitle = "عدم تراجع (Redo) ↪️",
            activityDetails = "تم إعادة تنفيذ: ${target.actionLabel}"
        )
    }

    private fun applyRestoredRemindersAndSync(
        appContext: Context,
        previousSubscribers: List<Subscriber>,
        restoredSettings: AppSettings,
        restoredLines: List<RouterLine>,
        restoredSubscribers: List<Subscriber>,
        activityTitle: String,
        activityDetails: String
    ) {
        val activeRestoredIds = restoredSubscribers.filter { !it.isArchived }.map { it.id }.toSet()
        previousSubscribers.filter { it.id !in activeRestoredIds }.forEach { removed ->
            com.example.util.ReminderScheduler.cancelSubscriberReminder(appContext, removed.id)
        }
        com.example.util.ReminderScheduler.scheduleAllSubscribersTwoDayReminders(
            appContext,
            restoredSubscribers,
            restoredLines
        )
        logActivity("undo_redo", activityTitle, activityDetails)
        persistLocal(appContext)
        if (currentUserId.isNotBlank()) {
            val phone = _uiState.value.userPhone
            viewModelScope.launch {
                val res = repository.backupFullStateToCloud(
                    userId = currentUserId,
                    email = userEmail,
                    displayName = userDisplayName,
                    phone = phone,
                    settings = restoredSettings,
                    lines = restoredLines,
                    subscribers = restoredSubscribers
                )
                _uiState.update {
                    it.copy(
                        lastCloudSyncStatus = if (res.isSuccess) {
                            "تمت مزامنة التراجع مع السحابة تلقائياً ☁️"
                        } else {
                            "تم التراجع محلياً (تعذرت المزامنة السحابية)"
                        }
                    )
                }
            }
        }
    }

    fun loadIfNeeded(context: Context) {
        val appContext = context.applicationContext
        if (isLoaded) {
            com.example.util.ReminderScheduler.scheduleMonthlyCycleBackgroundJobs(
                appContext,
                customDays = _uiState.value.lines.map { it.renewalDay }
            )
            val savedBio = DefaultDatabase.getSavedBiometricEnabled(appContext, _uiState.value.settings.isBiometricEnabled)
            val pendingReport = DefaultDatabase.getPendingPopupReport(appContext)
            val activeBanner = DefaultDatabase.getCycleAlertBanner(appContext)
            _uiState.update { state ->
                state.copy(
                    settings = if (savedBio != state.settings.isBiometricEnabled) {
                        state.settings.copy(isBiometricEnabled = savedBio)
                    } else state.settings,
                    cycleRenewalReport = pendingReport ?: state.cycleRenewalReport,
                    cycleAlertBanner = activeBanner.ifBlank { state.cycleAlertBanner }
                )
            }
            return
        }
        isLoaded = true
        val (loadedSettings, lines, subscribers) = DefaultDatabase.loadState(appContext)
        val savedBio = DefaultDatabase.getSavedBiometricEnabled(appContext, loadedSettings.isBiometricEnabled)
        val now = System.currentTimeMillis()
        val (realCurrMonth, realPrevMonth) = com.example.util.ReminderScheduler.getRealMonthLabels(now)
        val resolvedCurrMonth = loadedSettings.currentMonth.takeIf { it.isNotBlank() && it != "شهر 11/26" } ?: realCurrMonth
        val resolvedPrevMonth = loadedSettings.previousMonth.takeIf { it.isNotBlank() && it != "شهر 10/26" } ?: realPrevMonth
        val settings = loadedSettings.copy(
            isBiometricEnabled = savedBio,
            currentMonth = resolvedCurrMonth,
            previousMonth = resolvedPrevMonth
        )
        DefaultDatabase.saveBiometricEnabled(appContext, savedBio)
        val linkedPhone = AuthPhoneStorage.getLinkedPhone(appContext)
        val pendingReport = DefaultDatabase.getPendingPopupReport(appContext)
        val activeBanner = DefaultDatabase.getCycleAlertBanner(appContext)
        val sortPrefs = appContext.getSharedPreferences("we_gold_sort_prefs", Context.MODE_PRIVATE)
        val savedSortBy = runCatching {
            SubscriberSortBy.valueOf(sortPrefs.getString("sort_by", SubscriberSortBy.DEFAULT.name) ?: SubscriberSortBy.DEFAULT.name)
        }.getOrDefault(SubscriberSortBy.DEFAULT)
        val savedSortDir = runCatching {
            SortDirection.valueOf(sortPrefs.getString("sort_dir", SortDirection.ASC.name) ?: SortDirection.ASC.name)
        }.getOrDefault(SortDirection.ASC)
        _uiState.update {
            it.copy(
                userPhone = linkedPhone,
                settings = settings,
                lines = lines,
                subscribers = subscribers,
                sortBy = savedSortBy,
                sortDirection = savedSortDir,
                isUnlocked = !savedBio,
                cycleRenewalReport = pendingReport,
                cycleAlertBanner = activeBanner,
                lastTimeSyncMillis = now
            )
        }
        com.example.util.ReminderScheduler.scheduleMonthlyCycleBackgroundJobs(
            appContext,
            customDays = lines.map { it.renewalDay }
        )
        com.example.util.ReminderScheduler.scheduleAllSubscribersTwoDayReminders(appContext, subscribers, lines)
        checkAndRunAutomaticCycleRenewal(appContext)
        syncWithCloudOnLaunch(appContext, linkedPhone)
    }

    fun syncRealTimeAndSchedules(context: Context, showFeedback: Boolean = true) {
        val appContext = context.applicationContext
        val now = System.currentTimeMillis()
        val (realCurrMonth, realPrevMonth) = com.example.util.ReminderScheduler.getRealMonthLabels(now)
        val state = _uiState.value
        val customDays = state.lines.map { it.renewalDay }
        com.example.util.ReminderScheduler.scheduleMonthlyCycleBackgroundJobs(appContext, customDays = customDays)
        com.example.util.ReminderScheduler.scheduleAllSubscribersTwoDayReminders(appContext, state.subscribers, state.lines)
        val nearestSchedule = state.lines
            .distinctBy { it.renewalDay }
            .map { line ->
                line to com.example.util.ReminderScheduler.calculateRealTimeRenewalSchedule(line.renewalDay, now)
            }
            .minByOrNull { it.second.nextRenewalMillis }
        val clockLabel = com.example.util.ReminderScheduler.formatLiveClockSummaryAr(now)
        val nearestText = nearestSchedule?.let { (line, sched) ->
            " • أقرب تجديد: ${line.name} (${sched.shortNextDateAr} — ${sched.countdownLabelAr})"
        } ?: ""

        _uiState.update { s ->
            s.copy(
                settings = s.settings.copy(
                    currentMonth = realCurrMonth,
                    previousMonth = realPrevMonth
                ),
                lastTimeSyncMillis = now,
                toastMessage = if (showFeedback) {
                    "🕒 تمت مزامنة التاريخ والوقت الفعلي ($clockLabel)$nearestText"
                } else {
                    s.toastMessage
                }
            )
        }
        if (showFeedback) {
            logActivity(
                actionType = "time_sync",
                title = "مزامنة التاريخ والوقت الفعلي 🕒",
                details = "$clockLabel • الشهر الحالي: $realCurrMonth$nearestText"
            )
        }
        persistLocal(appContext)
    }

    fun setShowRenewalCalendarModal(show: Boolean) {
        _uiState.update { it.copy(showRenewalCalendarModal = show) }
    }

    fun setShowArchivedSubscribersModal(show: Boolean) {
        _uiState.update { it.copy(showArchivedSubscribersModal = show) }
    }

    fun syncAndScheduleAllTwoDayReminders(context: Context) {
        val state = _uiState.value
        com.example.util.ReminderScheduler.scheduleMonthlyCycleBackgroundJobs(
            context.applicationContext,
            customDays = state.lines.map { it.renewalDay }
        )
        com.example.util.ReminderScheduler.scheduleAllSubscribersTwoDayReminders(
            context.applicationContext,
            state.subscribers,
            state.lines
        )
        _uiState.update {
            it.copy(
                lastTimeSyncMillis = System.currentTimeMillis(),
                toastMessage = "📅 تم تسجيل مواعيد تجديد (${state.subscribers.size}) مشترك وتفعيل التنبيه التلقائي قبل الموعد بيومين!"
            )
        }
    }

    private fun syncWithCloudOnLaunch(appContext: Context, initialPhone: String) {
        if (currentUserId.isBlank()) return
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isCloudSyncing = true,
                    lastCloudSyncStatus = "جاري فحص ومزامنة النسخة السحابية..."
                )
            }
            val restoreResult = repository.restoreFullStateFromCloud(currentUserId)
            restoreResult.fold(
                onSuccess = { cloudSnapshot ->
                    if (cloudSnapshot != null && (cloudSnapshot.lines.isNotEmpty() || cloudSnapshot.subscribers.isNotEmpty())) {
                        val resolvedPhone = cloudSnapshot.profile?.phone?.ifBlank { initialPhone } ?: initialPhone
                        AuthPhoneStorage.saveLinkedPhone(appContext, resolvedPhone)
                        val localBio = DefaultDatabase.getSavedBiometricEnabled(
                            appContext,
                            _uiState.value.settings.isBiometricEnabled
                        )
                        val mergedBio = localBio || cloudSnapshot.settings.isBiometricEnabled
                        val mergedSettings = cloudSnapshot.settings.copy(isBiometricEnabled = mergedBio)
                        val localHistoryMap = _uiState.value.subscribers.associate { it.id to it.paymentHistory }
                        val localSubNumMap = _uiState.value.subscribers.associate { it.id to it.subscriptionNumber }
                        val persistedSubNums = DefaultDatabase.loadSubscriptionNumbers(appContext)
                        val mergedCloudSubscribers = cloudSnapshot.subscribers.map { sub ->
                            val localHist = localHistoryMap[sub.id].orEmpty()
                            val resolvedSubNum = sub.subscriptionNumber.ifBlank {
                                localSubNumMap[sub.id].orEmpty().ifBlank { persistedSubNums[sub.id].orEmpty() }
                            }
                            sub.copy(
                                paymentHistory = if (sub.paymentHistory.isEmpty() && localHist.isNotEmpty()) localHist else sub.paymentHistory,
                                subscriptionNumber = resolvedSubNum
                            )
                        }
                        DefaultDatabase.saveBiometricEnabled(appContext, mergedBio)
                        DefaultDatabase.saveState(
                            appContext,
                            mergedSettings,
                            cloudSnapshot.lines,
                            mergedCloudSubscribers
                        )
                        _uiState.update {
                            it.copy(
                                userPhone = resolvedPhone,
                                settings = mergedSettings,
                                lines = cloudSnapshot.lines,
                                subscribers = mergedCloudSubscribers,
                                isCloudSyncing = false,
                                lastCloudSyncStatus = "تم استعادة ومزامنة بياناتك من السحابة تلقائياً ✅",
                                toastMessage = "☁️ تم استعادة بياناتك المحفوظة من السحابة تلقائياً!"
                            )
                        }
                        if ((cloudSnapshot.profile?.phone.isNullOrBlank() && initialPhone.isNotBlank()) ||
                            mergedBio != cloudSnapshot.settings.isBiometricEnabled
                        ) {
                            repository.saveUserProfile(
                                userId = currentUserId,
                                email = userEmail,
                                displayName = userDisplayName,
                                phone = resolvedPhone,
                                settings = mergedSettings
                            )
                        }
                    } else {
                        // First login for this account: upload current local data to cloud
                        val currentState = _uiState.value
                        val backupResult = repository.backupFullStateToCloud(
                            userId = currentUserId,
                            email = userEmail,
                            displayName = userDisplayName,
                            phone = currentState.userPhone,
                            settings = currentState.settings,
                            lines = currentState.lines,
                            subscribers = currentState.subscribers
                        )
                        _uiState.update {
                            it.copy(
                                isCloudSyncing = false,
                                lastCloudSyncStatus = if (backupResult.isSuccess) {
                                    "تم إنشاء نسخة احتياطية سحابية كاملة لحسابك ✅"
                                } else {
                                    "تعذر المزامنة الأولية مع السحابة"
                                },
                                toastMessage = if (backupResult.isSuccess) {
                                    "☁️ تم ربط حسابك وحفظ جميع الخطوط والمشتركين على السحابة!"
                                } else null
                            )
                        }
                    }
                },
                onFailure = {
                    _uiState.update {
                        it.copy(
                            isCloudSyncing = false,
                            lastCloudSyncStatus = "يعمل بالنسخة المحلية (تعذر الاتصال بالسحابة)"
                        )
                    }
                }
            )
        }
    }

    private fun persistLocal(context: Context) {
        val state = _uiState.value
        DefaultDatabase.saveState(context.applicationContext, state.settings, state.lines, state.subscribers)
    }

    fun setShowCloudAccountModal(show: Boolean) {
        _uiState.update { it.copy(showCloudAccountModal = show) }
    }

    fun updateAccountPhone(context: Context, newPhone: String) {
        val cleanPhone = newPhone.trim()
        if (cleanPhone.isEmpty()) return
        AuthPhoneStorage.saveLinkedPhone(context.applicationContext, cleanPhone)
        if (currentUserId.isBlank()) {
            _uiState.update {
                it.copy(
                    userPhone = cleanPhone,
                    toastMessage = "تم حفظ رقم الموبايل ($cleanPhone) بنجاح!"
                )
            }
            return
        }
        _uiState.update {
            it.copy(
                userPhone = cleanPhone,
                isCloudSyncing = true
            )
        }
        viewModelScope.launch {
            val state = _uiState.value
            val result = repository.saveUserProfile(
                userId = currentUserId,
                email = userEmail,
                displayName = userDisplayName,
                phone = cleanPhone,
                settings = state.settings
            )
            _uiState.update {
                it.copy(
                    isCloudSyncing = false,
                    lastCloudSyncStatus = if (result.isSuccess) {
                        "تم تحديث رقم الموبايل المرتبط بالحساب السحابي ✅"
                    } else {
                        "تعذر تحديث رقم الموبايل في السحابة"
                    },
                    toastMessage = if (result.isSuccess) {
                        "تم حفظ رقم الموبايل ($cleanPhone) في حسابك السحابي بنجاح!"
                    } else {
                        "تعذر حفظ الرقم في السحابة"
                    }
                )
            }
        }
    }

    fun backupToCloudNow(context: Context) {
        persistLocal(context)
        if (currentUserId.isBlank()) return
        val state = _uiState.value
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isCloudSyncing = true,
                    lastCloudSyncStatus = "جاري رفع جميع البيانات للسحابة..."
                )
            }
            val result = repository.backupFullStateToCloud(
                userId = currentUserId,
                email = userEmail,
                displayName = userDisplayName,
                phone = state.userPhone,
                settings = state.settings,
                lines = state.lines,
                subscribers = state.subscribers
            )
            _uiState.update {
                it.copy(
                    isCloudSyncing = false,
                    lastCloudSyncStatus = if (result.isSuccess) {
                        "تم حفظ جميع الخطوط والمشتركين بالسحابة بنجاح ✅"
                    } else {
                        "حدث خطأ أثناء الرفع للسحابة"
                    },
                    toastMessage = if (result.isSuccess) {
                        "☁️ تم رفع وحفظ ${state.lines.size} خط و ${state.subscribers.size} مشترك في حسابك السحابي!"
                    } else {
                        "❌ تعذر الرفع للسحابة، تحقق من اتصال الإنترنت"
                    }
                )
            }
        }
    }

    fun restoreFromCloudNow(context: Context) {
        if (currentUserId.isBlank()) return
        val appContext = context.applicationContext
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isCloudSyncing = true,
                    lastCloudSyncStatus = "جاري استعادة البيانات من السحابة..."
                )
            }
            val result = repository.restoreFullStateFromCloud(currentUserId)
            result.fold(
                onSuccess = { snapshot ->
                    if (snapshot != null && (snapshot.lines.isNotEmpty() || snapshot.subscribers.isNotEmpty())) {
                        pushUndoSnapshot("استعادة من السحابة")
                        val phone = snapshot.profile?.phone?.ifBlank { _uiState.value.userPhone } ?: _uiState.value.userPhone
                        AuthPhoneStorage.saveLinkedPhone(appContext, phone)
                        val localBio = DefaultDatabase.getSavedBiometricEnabled(
                            appContext,
                            _uiState.value.settings.isBiometricEnabled
                        )
                        val mergedBio = localBio || snapshot.settings.isBiometricEnabled
                        val mergedSettings = snapshot.settings.copy(isBiometricEnabled = mergedBio)
                        val localHistoryMap = _uiState.value.subscribers.associate { it.id to it.paymentHistory }
                        val localSubNumMap = _uiState.value.subscribers.associate { it.id to it.subscriptionNumber }
                        val persistedSubNums = DefaultDatabase.loadSubscriptionNumbers(appContext)
                        val mergedCloudSubscribers = snapshot.subscribers.map { sub ->
                            val localHist = localHistoryMap[sub.id].orEmpty()
                            val resolvedSubNum = sub.subscriptionNumber.ifBlank {
                                localSubNumMap[sub.id].orEmpty().ifBlank { persistedSubNums[sub.id].orEmpty() }
                            }
                            sub.copy(
                                paymentHistory = if (sub.paymentHistory.isEmpty() && localHist.isNotEmpty()) localHist else sub.paymentHistory,
                                subscriptionNumber = resolvedSubNum
                            )
                        }
                        DefaultDatabase.saveBiometricEnabled(appContext, mergedBio)
                        DefaultDatabase.saveState(
                            appContext,
                            mergedSettings,
                            snapshot.lines,
                            mergedCloudSubscribers
                        )
                        _uiState.update {
                            it.copy(
                                userPhone = phone,
                                settings = mergedSettings,
                                lines = snapshot.lines,
                                subscribers = mergedCloudSubscribers,
                                isCloudSyncing = false,
                                lastCloudSyncStatus = "تم استعادة البيانات من السحابة بنجاح ✅",
                                toastMessage = "✅ تم استرجاع ${snapshot.lines.size} خط و ${snapshot.subscribers.size} مشترك من حسابك السحابي!"
                            )
                        }
                    } else {
                        _uiState.update {
                            it.copy(
                                isCloudSyncing = false,
                                lastCloudSyncStatus = "لا توجد نسخة سحابية سابقة، اضغط حفظ بالسحابة أولاً",
                                toastMessage = "لا توجد نسخة محفوظة مسبقاً على السحابة لهذا الحساب"
                            )
                        }
                    }
                },
                onFailure = {
                    _uiState.update {
                        it.copy(
                            isCloudSyncing = false,
                            lastCloudSyncStatus = "تعذر الاستعادة من السحابة",
                            toastMessage = "❌ تعذر الاتصال بالسحابة لاستعادة البيانات"
                        )
                    }
                }
            )
        }
    }

    fun setSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun setPaymentFilter(filter: PaymentFilter) {
        _uiState.update { it.copy(paymentFilter = filter) }
    }

    fun setSortBy(field: SubscriberSortBy, context: Context? = null) {
        var nextSortBy = field
        var nextDirection = SortDirection.ASC
        _uiState.update {
            if (it.sortBy == field) {
                nextDirection = if (it.sortDirection == SortDirection.ASC) SortDirection.DESC else SortDirection.ASC
                it.copy(sortDirection = nextDirection)
            } else {
                nextDirection = if (field == SubscriberSortBy.REQUIRED_AMOUNT) SortDirection.DESC else SortDirection.ASC
                it.copy(sortBy = field, sortDirection = nextDirection)
            }
        }
        context?.applicationContext
            ?.getSharedPreferences("we_gold_sort_prefs", Context.MODE_PRIVATE)
            ?.edit()
            ?.putString("sort_by", nextSortBy.name)
            ?.putString("sort_dir", nextDirection.name)
            ?.apply()
    }

    fun toggleSortDirection(context: Context? = null) {
        var nextDirection = SortDirection.ASC
        _uiState.update {
            nextDirection = if (it.sortDirection == SortDirection.ASC) SortDirection.DESC else SortDirection.ASC
            it.copy(sortDirection = nextDirection)
        }
        context?.applicationContext
            ?.getSharedPreferences("we_gold_sort_prefs", Context.MODE_PRIVATE)
            ?.edit()
            ?.putString("sort_dir", nextDirection.name)
            ?.apply()
    }

    fun setDayFilter(day: Int?) {
        _uiState.update { it.copy(dayFilter = day) }
    }

    fun setSelectedLineId(lineId: String) {
        _uiState.update {
            it.copy(
                selectedLineId = lineId,
                paymentFilter = PaymentFilter.ALL,
                searchQuery = ""
            )
        }
    }

    fun setSelectedPackageGroupId(groupId: String) {
        _uiState.update { it.copy(selectedPackageGroupId = groupId) }
    }

    fun applyPackageGroupQuickFilter(groupId: String, filter: PaymentFilter) {
        _uiState.update { state ->
            val isSame = state.selectedPackageGroupId == groupId && state.paymentFilter == filter
            if (isSame) {
                state.copy(
                    selectedPackageGroupId = "all",
                    paymentFilter = PaymentFilter.ALL
                )
            } else {
                state.copy(
                    selectedPackageGroupId = groupId,
                    selectedLineId = "all",
                    paymentFilter = filter
                )
            }
        }
    }

    fun toggleWebViewMode(enabled: Boolean) {
        _uiState.update { it.copy(isWebViewMode = enabled) }
    }

    fun toggleSubscriberPaid(context: Context, subscriberId: String) {
        val targetName = _uiState.value.subscribers.find { it.id == subscriberId }?.name ?: "مشترك"
        pushUndoSnapshot("حالة سداد $targetName")
        val now = System.currentTimeMillis()
        var updatedSubscriber: Subscriber? = null
        var subName = ""
        var subPrice = 0
        var nowPaid = false
        var clearedDelayText = ""
        var newOverdueText = ""
        _uiState.update { state ->
            val lineMap = state.lines.associateBy { it.id }
            val updated = state.subscribers.map { sub ->
                if (sub.id == subscriberId) {
                    nowPaid = !sub.paid
                    subName = sub.name
                    subPrice = if (sub.extraPrice > 0) sub.extraPrice else sub.price
                    val effDay = lineMap[sub.lineId]?.renewalDay ?: sub.renewalDay
                    val modified = if (nowPaid) {
                        if (!sub.paid && (sub.overdueMonthsCount > 0 || sub.overdueSinceMillis > 0L)) {
                            clearedDelayText = sub.formatOverdueDurationAr(now, effDay)
                        }
                        val cleanedPaidNotes = sub.notes
                            .replace(Regex("🚨\\s*متأخر شهرين[^•|]*[•|\\-]?\\s*"), "")
                            .trim()
                        sub.withRecordedPayment(now).copy(
                            paid = true,
                            overdueMonthsCount = 0,
                            overdueSinceMillis = 0L,
                            notes = cleanedPaidNotes
                        )
                    } else {
                        val nextMonths = sub.overdueMonthsCount.coerceAtLeast(1)
                        val sinceMs = if (sub.overdueSinceMillis > 0L) sub.overdueSinceMillis else now
                        val tmp = sub.copy(
                            paid = false,
                            overdueMonthsCount = nextMonths,
                            overdueSinceMillis = sinceMs
                        )
                        newOverdueText = tmp.formatOverdueDurationAr(now, effDay)
                        tmp
                    }
                    updatedSubscriber = modified
                    modified
                } else sub
            }
            val delaySuffix = if (nowPaid && clearedDelayText.isNotBlank()) {
                " • تم تصفية ($clearedDelayText)"
            } else ""
            state.copy(
                subscribers = updated,
                toastMessage = if (nowPaid) {
                    "تم تأكيد سداد: $subName ($subPrice ج.م) ✓$delaySuffix"
                } else {
                    "تم تحويل $subName إلى غير مسدد ($newOverdueText • المطلوب: $subPrice ج.م)"
                }
            )
        }
        if (nowPaid && clearedDelayText.isNotBlank()) {
            logActivity(
                actionType = "payment_cleared",
                title = "تصفية تأخير وسداد مشترك ✓",
                details = "$subName ($subPrice ج.م) — كان: $clearedDelayText"
            )
        }
        persistLocal(context)
        if (currentUserId.isNotBlank()) {
            updatedSubscriber?.let { sub ->
                viewModelScope.launch {
                    repository.saveSubscriber(currentUserId, sub)
                    _uiState.update { it.copy(lastCloudSyncStatus = "تم مزامنة حالة سداد ${sub.name} مع السحابة ☁️") }
                }
            }
        }
    }

    fun saveSettings(
        context: Context,
        cashNumber: String,
        instapayAccount: String,
        cashOwnerName: String,
        msgTemplate: String,
        renewalConfirmationTemplate: String? = null,
        paymentConfirmationTemplate: String? = null,
        preRenewal48hTemplate: String? = null,
        closeModal: Boolean = true,
        customToast: String? = null
    ) {
        pushUndoSnapshot("تعديل إعدادات الرسائل والكاش")
        _uiState.update { state ->
            state.copy(
                settings = state.settings.copy(
                    cashNumber = cashNumber.trim().ifEmpty { "01558812534" },
                    instapayAccount = instapayAccount.trim().ifEmpty { "01201395343" },
                    cashOwnerName = cashOwnerName.trim().ifEmpty { "فودافون كاش أو إنستاباي" },
                    msgTemplate = msgTemplate.ifBlank { AppSettings.DEFAULT_REMINDER_TEMPLATE },
                    renewalConfirmationTemplate = renewalConfirmationTemplate?.ifBlank {
                        AppSettings.RENEWAL_CONFIRMATION_TEMPLATE
                    } ?: state.settings.renewalConfirmationTemplate,
                    paymentConfirmationTemplate = paymentConfirmationTemplate?.ifBlank {
                        AppSettings.PAYMENT_CONFIRMATION_TEMPLATE
                    } ?: state.settings.paymentConfirmationTemplate,
                    preRenewal48hTemplate = preRenewal48hTemplate?.ifBlank {
                        AppSettings.PRE_RENEWAL_48H_TEMPLATE
                    } ?: state.settings.preRenewal48hTemplate
                ),
                showMsgSettingsModal = if (closeModal) false else state.showMsgSettingsModal,
                toastMessage = customToast ?: "تم حفظ صيغ الرسائل ورقم الكاش بنجاح!"
            )
        }
        persistLocal(context)
        if (currentUserId.isNotBlank()) {
            val state = _uiState.value
            viewModelScope.launch {
                repository.saveUserProfile(
                    userId = currentUserId,
                    email = userEmail,
                    displayName = userDisplayName,
                    phone = state.userPhone,
                    settings = state.settings
                )
                _uiState.update { it.copy(lastCloudSyncStatus = "تم مزامنة إعدادات الكاش والرسائل مع السحابة ☁️") }
            }
        }
    }

    fun saveWhatsAppTemplateForItem(
        context: Context,
        type: WhatsAppMessageType,
        newTemplate: String,
        showToastNotification: Boolean = true
    ) {
        pushUndoSnapshot("تعديل رسالة ${type.titleAr}")
        _uiState.update { state ->
            val updatedSettings = state.settings.withUpdatedTemplateForType(type, newTemplate)
            state.copy(
                settings = updatedSettings,
                toastMessage = if (showToastNotification) {
                    "✅ تم حفظ التعديل في بند «${type.titleAr}» بنجاح!"
                } else {
                    state.toastMessage
                }
            )
        }
        persistLocal(context)
        if (currentUserId.isNotBlank()) {
            val state = _uiState.value
            viewModelScope.launch {
                repository.saveUserProfile(
                    userId = currentUserId,
                    email = userEmail,
                    displayName = userDisplayName,
                    phone = state.userPhone,
                    settings = state.settings
                )
                _uiState.update { it.copy(lastCloudSyncStatus = "تم حفظ تعديل بند (${type.titleAr}) في السحابة ☁️") }
            }
        }
    }

    fun openAddSubscriberModal() {
        _uiState.update {
            it.copy(
                showSubscriberModal = true,
                editingSubscriber = null
            )
        }
    }

    fun openEditSubscriberModal(subscriber: Subscriber) {
        _uiState.update {
            it.copy(
                showSubscriberModal = true,
                editingSubscriber = subscriber
            )
        }
    }

    fun closeSubscriberModal() {
        _uiState.update {
            it.copy(
                showSubscriberModal = false,
                editingSubscriber = null
            )
        }
    }

    fun saveSubscriber(
        context: Context,
        existingId: String?,
        name: String,
        phone: String,
        lineId: String,
        quota: Int,
        price: Int,
        renewalDay: Int,
        paid: Boolean,
        notes: String,
        reminderEnabled: Boolean = false,
        labelColor: String = "none",
        quotaCategory: String = "",
        isPreRenewedForNextMonth: Boolean? = null,
        preRenewedAmountInput: Int? = null,
        overdueMonthsCountInput: Int? = null,
        paymentHistoryOverride: List<Long>? = null,
        subscriptionNumber: String? = null
    ) {
        val cleanName = name.trim()
        val cleanPhone = phone.trim()
        val cleanSubNum = subscriptionNumber?.trim().orEmpty()
        if (cleanName.isEmpty() || (cleanPhone.isEmpty() && cleanSubNum.isEmpty())) return

        pushUndoSnapshot(if (existingId != null) "تعديل $cleanName" else "إضافة $cleanName")
        val now = System.currentTimeMillis()
        val subId = existingId ?: "s_${now}"
        val existingSub = if (existingId != null) {
            _uiState.value.subscribers.find { it.id == existingId }
        } else null
        val resolvedCategory = quotaCategory.trim().ifBlank { "${quota} جيجا" }
        val resolvedPreRenewed = isPreRenewedForNextMonth ?: (existingSub?.isPreRenewedForNextMonth ?: false)
        val extraPr = existingSub?.extraPrice ?: 0
        val resolvedPreRenewedAmount = if (resolvedPreRenewed) {
            (preRenewedAmountInput?.takeIf { it > 0 }) ?: (price + extraPr)
        } else {
            0
        }
        val finalPaid = if (resolvedPreRenewed) true else paid
        val baseHistory = (paymentHistoryOverride ?: existingSub?.paymentHistory ?: emptyList())
            .filter { it > 0L }
            .take(18)
        val wasAlreadyPaid = existingSub?.paid == true
        val wasAlreadyPreRenewed = existingSub?.isPreRenewed == true
        val shouldRecordPaymentNow = (!wasAlreadyPaid && finalPaid) || (!wasAlreadyPreRenewed && resolvedPreRenewed)
        val resolvedHistory = if (shouldRecordPaymentNow) {
            (listOf(now) + baseHistory).take(18)
        } else {
            baseHistory
        }
        val resolvedOverdueMonths = if (finalPaid) {
            0
        } else {
            (overdueMonthsCountInput ?: existingSub?.overdueMonthsCount ?: 1).coerceAtLeast(1)
        }
        val resolvedOverdueSince = if (finalPaid) {
            0L
        } else {
            val prevMonths = existingSub?.overdueMonthsCount ?: 0
            val prevSince = existingSub?.overdueSinceMillis ?: 0L
            if (prevSince > 0L && prevMonths == resolvedOverdueMonths) {
                prevSince
            } else {
                now - ((resolvedOverdueMonths - 1).coerceAtLeast(0) * 30L * 86_400_000L)
            }
        }
        val resolvedSubscriptionNumber = (subscriptionNumber ?: existingSub?.subscriptionNumber ?: "").trim()
        val savedSub = Subscriber(
            id = subId,
            lineId = lineId,
            name = cleanName,
            phone = cleanPhone,
            quota = quota,
            price = price,
            paid = finalPaid,
            renewalDay = renewalDay.coerceIn(1, 31),
            notes = notes.trim(),
            reminderEnabled = true,
            labelColor = labelColor,
            extraQuota = existingSub?.extraQuota ?: 0,
            extraPrice = extraPr,
            quotaCategory = resolvedCategory,
            isArchived = existingSub?.isArchived ?: false,
            archivedAtMillis = existingSub?.archivedAtMillis ?: 0L,
            isPreRenewedForNextMonth = resolvedPreRenewed,
            preRenewedAmount = resolvedPreRenewedAmount,
            overdueMonthsCount = resolvedOverdueMonths,
            overdueSinceMillis = resolvedOverdueSince,
            paymentHistory = resolvedHistory,
            overdueRolloverType = existingSub?.overdueRolloverType ?: "none",
            subscriptionNumber = resolvedSubscriptionNumber
        )

        val lineRenewalDay = _uiState.value.lines.find { it.id == lineId }?.renewalDay ?: savedSub.renewalDay
        val triggerTime = com.example.util.ReminderScheduler.scheduleSubscriberReminder(
            context,
            savedSub.copy(renewalDay = lineRenewalDay)
        )
        val dateStr = com.example.util.ReminderScheduler.formatReminderDateArabic(triggerTime)
        val nextMonthStatusNote = if (resolvedPreRenewed) {
            " • 💰 دفع الشهر الجديد: +$resolvedPreRenewedAmount ج.م مضافة للأرباح"
        } else if (!finalPaid) {
            " • ⏳ ${savedSub.formatOverdueDurationAr(now, lineRenewalDay)}"
        } else {
            ""
        }
        val reminderStatusNote = "$nextMonthStatusNote 📅 (تنبيه قبل يومين: $dateStr)"

        val actionTitle = if (existingId != null) "تعديل مشترك" else "إضافة مشترك"
        logActivity(
            actionType = "subscriber",
            title = actionTitle,
            details = "$cleanName ($resolvedCategory) - مطلوب: $price ج.م" +
                (if (resolvedPreRenewed) " + دفع الشهر الجديد ($resolvedPreRenewedAmount ج.م)" else "") +
                (if (!finalPaid) " — ${savedSub.formatOverdueDurationAr(now, lineRenewalDay)}" else "")
        )

        _uiState.update { state ->
            val updatedList = if (existingId != null) {
                state.subscribers.map { s ->
                    if (s.id == existingId) savedSub else s
                }
            } else {
                state.subscribers + savedSub
            }
            state.copy(
                subscribers = updatedList,
                showSubscriberModal = false,
                editingSubscriber = null,
                toastMessage = if (existingId != null) {
                    "تم تعديل بيانات المشترك: $cleanName$reminderStatusNote"
                } else {
                    "تمت إضافة المشترك: $cleanName بنجاح!$reminderStatusNote"
                }
            )
        }
        persistLocal(context)
        if (currentUserId.isNotBlank()) {
            viewModelScope.launch {
                repository.saveSubscriber(currentUserId, savedSub)
                if (_uiState.value.settings.isAutoCloudBackupEnabled) {
                    repository.backupFullStateToCloud(
                        userId = currentUserId,
                        email = userEmail,
                        displayName = userDisplayName,
                        phone = _uiState.value.userPhone,
                        settings = _uiState.value.settings,
                        lines = _uiState.value.lines,
                        subscribers = _uiState.value.subscribers
                    )
                }
                _uiState.update { it.copy(lastCloudSyncStatus = "تم حفظ ونسخ المشترك (${savedSub.name}) تلقائياً بالسحابة ☁️") }
            }
        }
    }

    fun archiveSubscriber(context: Context, subscriber: Subscriber) {
        pushUndoSnapshot("أرشفة ${subscriber.name}")
        com.example.util.ReminderScheduler.cancelSubscriberReminder(context, subscriber.id)
        val archivedSub = subscriber.copy(
            isArchived = true,
            archivedAtMillis = System.currentTimeMillis()
        )
        logActivity(
            actionType = "archive",
            title = "أرشفة مشترك (إلغاء اشتراك)",
            details = "تم نقل ${subscriber.name} (${subscriber.effectiveQuotaCategory}) إلى قائمة المشتركين المؤرشفين"
        )
        _uiState.update { state ->
            state.copy(
                subscribers = state.subscribers.map { s ->
                    if (s.id == subscriber.id) archivedSub else s
                },
                confirmDialog = null,
                toastMessage = "📦 تم أرشفة المشترك «${subscriber.name}» بنجاح (يمكنك استعادته من قائمة المشتركين المؤرشفين)"
            )
        }
        persistLocal(context)
        if (currentUserId.isNotBlank()) {
            viewModelScope.launch {
                repository.saveSubscriber(currentUserId, archivedSub)
                _uiState.update { s -> s.copy(lastCloudSyncStatus = "تم حفظ أرشفة المشترك (${subscriber.name}) في السحابة ☁️") }
            }
        }
    }

    fun restoreArchivedSubscriber(context: Context, subscriber: Subscriber) {
        pushUndoSnapshot("استعادة ${subscriber.name}")
        val restoredSub = subscriber.copy(
            isArchived = false,
            archivedAtMillis = 0L,
            reminderEnabled = true
        )
        com.example.util.ReminderScheduler.scheduleSubscriberReminder(context, restoredSub)
        logActivity(
            actionType = "restore",
            title = "استعادة مشترك من الأرشيف",
            details = "تمت استعادة المشترك ${subscriber.name} (${subscriber.effectiveQuotaCategory}) للقائمة النشطة"
        )
        _uiState.update { state ->
            state.copy(
                subscribers = state.subscribers.map { s ->
                    if (s.id == subscriber.id) restoredSub else s
                },
                toastMessage = "♻️ تمت استعادة المشترك «${subscriber.name}» إلى المشتركين النشطين بنجاح!"
            )
        }
        persistLocal(context)
        if (currentUserId.isNotBlank()) {
            viewModelScope.launch {
                repository.saveSubscriber(currentUserId, restoredSub)
                _uiState.update { s -> s.copy(lastCloudSyncStatus = "تمت استعادة المشترك (${subscriber.name}) وتحديث السحابة ☁️") }
            }
        }
    }

    fun requestDeleteSubscriber(context: Context, subscriber: Subscriber) {
        _uiState.update {
            it.copy(
                confirmDialog = ConfirmDialogState(
                    title = "حذف المشترك نهائياً",
                    message = "هل أنت متأكد من حذف المشترك \"${subscriber.name}\" نهائياً؟ (يفضل استخدام زر الأرشفة 📦 للاحتفاظ ببياناته واستعادته لاحقاً)",
                    onConfirm = {
                        pushUndoSnapshot("حذف ${subscriber.name}")
                        com.example.util.ReminderScheduler.cancelSubscriberReminder(context, subscriber.id)
                        _uiState.update { s ->
                            s.copy(
                                subscribers = s.subscribers.filterNot { item -> item.id == subscriber.id },
                                confirmDialog = null,
                                toastMessage = "تم حذف المشترك ${subscriber.name} نهائياً"
                            )
                        }
                        persistLocal(context)
                        if (currentUserId.isNotBlank()) {
                            viewModelScope.launch {
                                repository.deleteSubscriber(currentUserId, subscriber.id)
                                _uiState.update { s -> s.copy(lastCloudSyncStatus = "تم حذف المشترك من السحابة ☁️") }
                            }
                        }
                    }
                )
            )
        }
    }

    fun openAddLineModal() {
        _uiState.update {
            it.copy(
                showLineModal = true,
                editingLine = null
            )
        }
    }

    fun openEditLineModal(line: RouterLine) {
        _uiState.update {
            it.copy(
                showLineModal = true,
                editingLine = line
            )
        }
    }

    fun closeLineModal() {
        _uiState.update {
            it.copy(
                showLineModal = false,
                editingLine = null
            )
        }
    }

    fun saveLine(
        context: Context,
        existingId: String?,
        name: String,
        quota: Int,
        cost: Int,
        renewalDay: Int,
        packageGroupId: String = "pg_home"
    ) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) return
        val safeDay = renewalDay.coerceIn(1, 31)
        val now = System.currentTimeMillis()
        val realSchedule = com.example.util.ReminderScheduler.calculateRealTimeRenewalSchedule(safeDay, now)

        pushUndoSnapshot(if (existingId != null) "تعديل خط $cleanName" else "إضافة خط $cleanName")
        var savedLine: RouterLine? = null
        var updatedLineSubscribers: List<Subscriber> = emptyList()
        _uiState.update { state ->
            if (existingId != null) {
                val updatedLines = state.lines.map { l ->
                    if (l.id == existingId) {
                        val modified = l.copy(
                            name = cleanName,
                            quota = quota,
                            cost = cost,
                            renewalDay = safeDay,
                            packageGroupId = packageGroupId
                        )
                        savedLine = modified
                        modified
                    } else l
                }
                val updatedSubs = state.subscribers.map { sub ->
                    if (sub.lineId == existingId && sub.renewalDay != safeDay) {
                        val modifiedSub = sub.copy(renewalDay = safeDay)
                        updatedLineSubscribers = updatedLineSubscribers + modifiedSub
                        modifiedSub
                    } else sub
                }
                state.copy(
                    lines = updatedLines,
                    subscribers = updatedSubs,
                    showLineModal = false,
                    editingLine = null,
                    lastTimeSyncMillis = now,
                    toastMessage = "تم تحديث الخط ومزامنة التجديد (${realSchedule.shortNextDateAr} • ${realSchedule.countdownLabelAr}) ✓"
                )
            } else {
                val newId = "l_${now}"
                val newLine = RouterLine(
                    id = newId,
                    name = cleanName,
                    quota = quota,
                    cost = cost,
                    renewalDay = safeDay,
                    packageGroupId = packageGroupId
                )
                savedLine = newLine
                state.copy(
                    lines = state.lines + newLine,
                    selectedLineId = newId,
                    paymentFilter = PaymentFilter.ALL,
                    searchQuery = "",
                    showLineModal = false,
                    editingLine = null,
                    lastTimeSyncMillis = now,
                    toastMessage = "تمت إضافة $cleanName! التجديد القادم: ${realSchedule.shortNextDateAr} (${realSchedule.countdownLabelAr})"
                )
            }
        }
        val latestState = _uiState.value
        com.example.util.ReminderScheduler.scheduleMonthlyCycleBackgroundJobs(
            context.applicationContext,
            customDays = latestState.lines.map { it.renewalDay }
        )
        com.example.util.ReminderScheduler.scheduleAllSubscribersTwoDayReminders(
            context.applicationContext,
            latestState.subscribers,
            latestState.lines
        )
        persistLocal(context)
        if (currentUserId.isNotBlank()) {
            savedLine?.let { line ->
                viewModelScope.launch {
                    repository.saveRouterLine(currentUserId, line)
                    updatedLineSubscribers.forEach { sub ->
                        repository.saveSubscriber(currentUserId, sub)
                    }
                    _uiState.update { it.copy(lastCloudSyncStatus = "تم حفظ الخط (${line.name}) في السحابة ☁️") }
                }
            }
        }
    }

    fun updateSubscriberExtraPackage(
        context: Context,
        subscriberId: String,
        extraQuota: Int,
        extraPrice: Int,
        markUnpaidIfAdded: Boolean
    ) {
        val safeQuota = extraQuota.coerceAtLeast(0)
        val safePrice = extraPrice.coerceAtLeast(0)
        val targetName = _uiState.value.subscribers.find { it.id == subscriberId }?.name ?: "مشترك"
        pushUndoSnapshot("باقة إضافية لـ $targetName")
        val now = System.currentTimeMillis()
        var updatedSub: Subscriber? = null
        _uiState.update { state ->
            val updatedList = state.subscribers.map { sub ->
                if (sub.id == subscriberId) {
                    val newPaid = if (markUnpaidIfAdded && (safePrice > 0 || safeQuota > 0)) false else sub.paid
                    val modified = sub.copy(
                        extraQuota = safeQuota,
                        extraPrice = safePrice,
                        paid = newPaid,
                        overdueMonthsCount = if (!newPaid) sub.overdueMonthsCount.coerceAtLeast(1) else 0,
                        overdueSinceMillis = if (!newPaid) {
                            if (sub.overdueSinceMillis > 0L) sub.overdueSinceMillis else now
                        } else 0L
                    )
                    updatedSub = modified
                    modified
                } else sub
            }
            val subName = updatedSub?.name ?: "المشترك"
            val msg = if (safePrice == 0 && safeQuota == 0) {
                "تم إلغاء الباقة الإضافية للمشترك: $subName"
            } else {
                "➕ تم إضافة باقة إضافية لـ $subName (${if (safeQuota > 0) "+$safeQuota GB • " else ""}$safePrice ج.م) — المبلغ غير المسدد: $safePrice ج.م فقط"
            }
            state.copy(
                subscribers = updatedList,
                toastMessage = msg
            )
        }
        persistLocal(context)
        if (currentUserId.isNotBlank()) {
            updatedSub?.let { sub ->
                viewModelScope.launch {
                    repository.saveSubscriber(currentUserId, sub)
                    _uiState.update { it.copy(lastCloudSyncStatus = "تم حفظ الباقة الإضافية للمشترك (${sub.name}) بالسحابة ☁️") }
                }
            }
        }
    }

    fun updateLineExtraPackage(
        context: Context,
        lineId: String,
        extraQuota: Int,
        extraCost: Int
    ) {
        val safeQuota = extraQuota.coerceAtLeast(0)
        val safeCost = extraCost.coerceAtLeast(0)
        val targetName = _uiState.value.lines.find { it.id == lineId }?.name ?: "خط"
        pushUndoSnapshot("باقة إضافية لـ $targetName")
        var updatedLine: RouterLine? = null
        _uiState.update { state ->
            val updatedLines = state.lines.map { line ->
                if (line.id == lineId) {
                    val modified = line.copy(
                        extraQuota = safeQuota,
                        extraCost = safeCost
                    )
                    updatedLine = modified
                    modified
                } else line
            }
            val lineName = updatedLine?.name ?: "الخط"
            val msg = if (safeCost == 0 && safeQuota == 0) {
                "تم إلغاء الباقة الإضافية لـ $lineName"
            } else {
                "➕ تم إضافة باقة إضافية لـ $lineName (${if (safeQuota > 0) "+$safeQuota GB • " else ""}$safeCost ج.م)"
            }
            state.copy(
                lines = updatedLines,
                toastMessage = msg
            )
        }
        persistLocal(context)
        if (currentUserId.isNotBlank()) {
            updatedLine?.let { line ->
                viewModelScope.launch {
                    repository.saveRouterLine(currentUserId, line)
                    _uiState.update { it.copy(lastCloudSyncStatus = "تم حفظ الباقة الإضافية للخط (${line.name}) بالسحابة ☁️") }
                }
            }
        }
    }

    fun setShowPackageGroupsModal(show: Boolean) {
        _uiState.update { it.copy(showPackageGroupsModal = show) }
    }

    fun savePackageGroup(
        context: Context,
        existingId: String?,
        name: String,
        colorHex: Long
    ) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) return
        pushUndoSnapshot(if (existingId != null) "تعديل مجموعة $cleanName" else "إضافة مجموعة $cleanName")
        var savedGroup: PackageGroup? = null
        _uiState.update { state ->
            val currentGroups = state.settings.packageGroups
            val updatedGroups = if (existingId != null) {
                currentGroups.map { g ->
                    if (g.id == existingId) {
                        val modified = g.copy(name = cleanName, colorHex = colorHex)
                        savedGroup = modified
                        modified
                    } else g
                }
            } else {
                val newGroup = PackageGroup(
                    id = "pg_${System.currentTimeMillis()}",
                    name = cleanName,
                    colorHex = colorHex
                )
                savedGroup = newGroup
                currentGroups + newGroup
            }
            state.copy(
                settings = state.settings.copy(packageGroups = updatedGroups),
                toastMessage = if (existingId != null) "تم تعديل مجموعة الباقات ($cleanName)" else "تمت إضافة مجموعة الباقات ($cleanName) بنجاح!"
            )
        }
        persistLocal(context)
        if (currentUserId.isNotBlank()) {
            savedGroup?.let { group ->
                viewModelScope.launch {
                    repository.savePackageGroup(currentUserId, group)
                    _uiState.update { it.copy(lastCloudSyncStatus = "تم حفظ مجموعة الباقات (${group.name}) بالسحابة ☁️") }
                }
            }
        }
    }

    fun deletePackageGroup(context: Context, groupId: String) {
        if (_uiState.value.settings.packageGroups.size <= 1) {
            _uiState.update { it.copy(toastMessage = "يجب الاحتفاظ بمجموعة باقات واحدة على الأقل") }
            return
        }
        pushUndoSnapshot("حذف مجموعة باقات")
        var affectedLines: List<RouterLine> = emptyList()
        _uiState.update { state ->
            val currentGroups = state.settings.packageGroups
            if (currentGroups.size <= 1) {
                return@update state.copy(toastMessage = "يجب الاحتفاظ بمجموعة باقات واحدة على الأقل")
            }
            val remainingGroups = currentGroups.filterNot { it.id == groupId }
            val fallbackId = remainingGroups.first().id
            val updatedLines = state.lines.map { line ->
                if (line.packageGroupId == groupId) line.copy(packageGroupId = fallbackId) else line
            }
            affectedLines = updatedLines.filter { it.packageGroupId == fallbackId }
            state.copy(
                settings = state.settings.copy(packageGroups = remainingGroups),
                lines = updatedLines,
                toastMessage = "تم حذف مجموعة الباقات ونقل خطوطها للمجموعة الافتراضية"
            )
        }
        persistLocal(context)
        if (currentUserId.isNotBlank()) {
            viewModelScope.launch {
                repository.deletePackageGroup(currentUserId, groupId)
                affectedLines.forEach { repository.saveRouterLine(currentUserId, it) }
            }
        }
    }

    fun assignLineToPackageGroup(context: Context, lineId: String, packageGroupId: String) {
        pushUndoSnapshot("تغيير مجموعة خط")
        var modifiedLine: RouterLine? = null
        _uiState.update { state ->
            val groupName = state.settings.packageGroups.find { it.id == packageGroupId }?.name ?: "المجموعة"
            val updatedLines = state.lines.map { line ->
                if (line.id == lineId) {
                    val updated = line.copy(packageGroupId = packageGroupId)
                    modifiedLine = updated
                    updated
                } else line
            }
            state.copy(
                lines = updatedLines,
                toastMessage = "تم تصنيف الخط تحت مجموعة: $groupName"
            )
        }
        persistLocal(context)
        if (currentUserId.isNotBlank()) {
            modifiedLine?.let { line ->
                viewModelScope.launch {
                    repository.saveRouterLine(currentUserId, line)
                }
            }
        }
    }

    fun requestDeleteLine(context: Context, line: RouterLine) {
        val subsCount = _uiState.value.subscribers.count { it.lineId == line.id }
        _uiState.update {
            it.copy(
                confirmDialog = ConfirmDialogState(
                    title = "حذف الخط الأساسي",
                    message = "هل أنت متأكد من حذف \"${line.name}\"؟ سيتم نقل المشتركين ($subsCount مشترك) إلى الخط الأول.",
                    onConfirm = {
                        pushUndoSnapshot("حذف خط ${line.name}")
                        var reassignedSubs: List<Subscriber> = emptyList()
                        _uiState.update { s ->
                            val remainingLines = s.lines.filterNot { l -> l.id == line.id }
                            val fallbackLineId = remainingLines.firstOrNull()?.id ?: "l1"
                            val updatedSubs = s.subscribers.map { sub ->
                                if (sub.lineId == line.id) {
                                    val moved = sub.copy(lineId = fallbackLineId)
                                    reassignedSubs = reassignedSubs + moved
                                    moved
                                } else sub
                            }
                            s.copy(
                                lines = remainingLines,
                                subscribers = updatedSubs,
                                selectedLineId = "all",
                                showLineModal = false,
                                editingLine = null,
                                confirmDialog = null,
                                toastMessage = "تم حذف الخط ${line.name}"
                            )
                        }
                        persistLocal(context)
                        if (currentUserId.isNotBlank()) {
                            viewModelScope.launch {
                                repository.deleteRouterLine(currentUserId, line.id)
                                reassignedSubs.forEach { repository.saveSubscriber(currentUserId, it) }
                            }
                        }
                    }
                )
            )
        }
    }

    fun requestClearAllData(context: Context) {
        _uiState.update {
            it.copy(
                confirmDialog = ConfirmDialogState(
                    title = "بدء البرنامج فارغاً",
                    message = "هل تريد مسح جميع المشتركين والخطوط لتبدأ البرنامج فارغاً تماماً وتقوم بإضافة خطوطك ومشتركيك بنفسك؟",
                    onConfirm = {
                        pushUndoSnapshot("تصفير جميع البيانات")
                        val emptySettings = _uiState.value.settings
                        _uiState.update { s ->
                            s.copy(
                                lines = emptyList(),
                                subscribers = emptyList(),
                                selectedLineId = "all",
                                paymentFilter = PaymentFilter.ALL,
                                dayFilter = null,
                                searchQuery = "",
                                confirmDialog = null,
                                toastMessage = "تم تصفير البرنامج بالكامل! يمكنك الآن إضافة الخطوط والمشتركين بنفسك 🚀"
                            )
                        }
                        DefaultDatabase.saveState(context, emptySettings, emptyList(), emptyList())
                        if (currentUserId.isNotBlank()) {
                            viewModelScope.launch {
                                repository.backupFullStateToCloud(
                                    userId = currentUserId,
                                    email = userEmail,
                                    displayName = userDisplayName,
                                    phone = _uiState.value.userPhone,
                                    settings = emptySettings,
                                    lines = emptyList(),
                                    subscribers = emptyList()
                                )
                                _uiState.update { s -> s.copy(lastCloudSyncStatus = "تم تصفير الداتا بالسحابة وجعل الحساب فارغاً ☁️") }
                            }
                        }
                    }
                )
            )
        }
    }



    fun setShowMsgSettingsModal(show: Boolean) {
        _uiState.update { it.copy(showMsgSettingsModal = show) }
    }

    fun setShowUnpaidBroadcastModal(show: Boolean) {
        _uiState.update { it.copy(showUnpaidBroadcastModal = show) }
    }

    fun setShowApkCodeGuideModal(show: Boolean) {
        _uiState.update { it.copy(showApkCodeGuideModal = show) }
    }

    fun setShowBackupRestoreModal(show: Boolean) {
        _uiState.update { it.copy(showBackupRestoreModal = show) }
    }

    fun setShowCashFlowModal(show: Boolean) {
        _uiState.update { it.copy(showCashFlowModal = show) }
    }

    fun exportBackupJson(): String {
        val state = _uiState.value
        return DefaultDatabase.serializeStateToJson(
            settings = state.settings,
            lines = state.lines,
            subscribers = state.subscribers
        )
    }

    fun importBackupJson(context: Context, jsonString: String): Boolean {
        val parsed = DefaultDatabase.parseStateFromJson(jsonString.trim())
        if (parsed == null) {
            _uiState.update {
                it.copy(toastMessage = "❌ ملف أو كود JSON غير صالح! تأكد من صحة محتوى النسخة الاحتياطية.")
            }
            return false
        }
        val (newSettings, newLines, newSubs) = parsed
        pushUndoSnapshot("استيراد نسخة احتياطية")
        _uiState.update {
            it.copy(
                settings = newSettings,
                lines = newLines,
                subscribers = newSubs,
                selectedLineId = "all",
                paymentFilter = PaymentFilter.ALL,
                dayFilter = null,
                searchQuery = "",
                showBackupRestoreModal = false,
                toastMessage = "✅ تم استعادة النسخة الاحتياطية ومزامنتها سحابياً (${newLines.size} خط و ${newSubs.size} مشترك)!"
            )
        }
        backupToCloudNow(context)
        return true
    }

    fun logActivity(actionType: String, title: String, details: String) {
        _uiState.update { state ->
            val newItem = ActivityLogItem(
                actionType = actionType,
                title = title,
                details = details,
                timestampMs = System.currentTimeMillis()
            )
            val updated = (listOf(newItem) + state.activityLogs).take(100)
            state.copy(activityLogs = updated)
        }
    }

    fun setLanguage(context: Context, language: String) {
        _uiState.update { state ->
            val newSettings = state.settings.copy(language = language)
            state.copy(settings = newSettings)
        }
        logActivity("settings", if (language == "en") "Language Changed" else "تغيير اللغة", "Language set to $language")
        persistLocal(context)
    }

    fun setBiometricEnabled(context: Context, enabled: Boolean) {
        val appContext = context.applicationContext
        DefaultDatabase.saveBiometricEnabled(appContext, enabled)
        _uiState.update { state ->
            val newSettings = state.settings.copy(isBiometricEnabled = enabled)
            state.copy(
                settings = newSettings,
                isUnlocked = true,
                toastMessage = if (enabled) {
                    "🔒 تم تفعيل قفل البصمة الدائم! سيُطلب منك البصمة في كل مرة تفتح فيها البرنامج"
                } else {
                    "🔓 تم إلغاء قفل البصمة"
                }
            )
        }
        val label = if (enabled) "تفعيل قفل البصمة" else "إلغاء قفل البصمة"
        logActivity("security", label, "تم $label لضمان الحماية")
        persistLocal(appContext)
        if (currentUserId.isNotBlank()) {
            val state = _uiState.value
            viewModelScope.launch {
                repository.saveUserProfile(
                    userId = currentUserId,
                    email = userEmail,
                    displayName = userDisplayName,
                    phone = state.userPhone,
                    settings = state.settings
                )
            }
        }
    }

    fun lockAppIfBiometricEnabled(context: Context) {
        val appContext = context.applicationContext
        val bioEnabled = DefaultDatabase.getSavedBiometricEnabled(
            appContext,
            _uiState.value.settings.isBiometricEnabled
        )
        if (bioEnabled) {
            _uiState.update { state ->
                state.copy(
                    settings = state.settings.copy(isBiometricEnabled = true),
                    isUnlocked = false
                )
            }
        }
    }

    fun setUnlocked(unlocked: Boolean) {
        _uiState.update { it.copy(isUnlocked = unlocked) }
    }

    fun postponeSubscriberPayment(context: Context, subscriberId: String, daysToPostpone: Int = 3) {
        val targetName = _uiState.value.subscribers.find { it.id == subscriberId }?.name ?: "مشترك"
        pushUndoSnapshot("تأجيل دفع $targetName")
        var updatedSubscriber: Subscriber? = null
        var toastText = ""
        val cal = Calendar.getInstance().apply {
            add(Calendar.DAY_OF_MONTH, daysToPostpone.coerceAtLeast(1))
        }
        val dateFormat = SimpleDateFormat("yyyy/MM/dd", Locale.US)
        val nextReminderDateStr = dateFormat.format(cal.time)
        val postponeTag = "⏳ مؤجل للتذكير يوم $nextReminderDateStr"

        _uiState.update { state ->
            val updatedList = state.subscribers.map { sub ->
                if (sub.id == subscriberId) {
                    val cleanedExistingNotes = sub.notes
                        .replace(Regex("⏳\\s*مؤجل للتذكير يوم\\s*[0-9/\\-]+\\s*[•|\\-]?\\s*"), "")
                        .replace("⏳", "")
                        .replace("مؤجل", "")
                        .trim()

                    val modified = if (sub.isPostponed) {
                        toastText = "تم إلغاء تأجيل الدفع للمشترك: ${sub.name}"
                        sub.copy(notes = cleanedExistingNotes)
                    } else {
                        val mergedNotes = if (cleanedExistingNotes.isBlank()) {
                            postponeTag
                        } else {
                            "$postponeTag • $cleanedExistingNotes"
                        }
                        toastText = "⏳ تم تأجيل الدفع لـ ${sub.name} وإضافة تذكير بتاريخ $nextReminderDateStr"
                        sub.copy(
                            notes = mergedNotes,
                            reminderEnabled = true
                        )
                    }
                    updatedSubscriber = modified
                    modified
                } else sub
            }
            state.copy(
                subscribers = updatedList,
                toastMessage = toastText
            )
        }
        updatedSubscriber?.let { sub ->
            if (sub.reminderEnabled) {
                com.example.util.ReminderScheduler.scheduleSubscriberReminder(context, sub)
            }
            logActivity(
                actionType = "postpone",
                title = if (sub.isPostponed) "تأجيل دفع مشترك ⏳" else "إلغاء تأجيل الدفع",
                details = "${sub.name} — ${sub.notes}"
            )
        }
        persistLocal(context)
        if (currentUserId.isNotBlank()) {
            updatedSubscriber?.let { sub ->
                viewModelScope.launch {
                    repository.saveSubscriber(currentUserId, sub)
                    _uiState.update { it.copy(lastCloudSyncStatus = "تم مزامنة حالة تأجيل الدفع لـ ${sub.name} ☁️") }
                }
            }
        }
    }

    fun setShowEarlyRenewalRolloverModal(show: Boolean) {
        _uiState.update { it.copy(showEarlyRenewalRolloverModal = show) }
    }

    /**
     * أيقونة «متأخر شهرين 🚨» (متأخر الشهر اللي فات ولم يدفع الشهر ده):
     * - عند تفعيلها يتحول المشترك فوراً إلى غير مسدد لمدة شهرين متراكمين (الشهر السابق + الشهر الحالي).
     * - عند الضغط عليها مرة أخرى وهو متأخر شهرين تعيده إلى متأخر شهر واحد فقط.
     */
    fun toggleSubscriberTwoMonthsOverdue(context: Context, subscriberId: String) {
        val targetName = _uiState.value.subscribers.find { it.id == subscriberId }?.name ?: "مشترك"
        pushUndoSnapshot("متأخر شهرين لـ $targetName")
        val now = System.currentTimeMillis()
        var updatedSubscriber: Subscriber? = null
        var toastText = ""
        var becameTwoMonths = false

        _uiState.update { state ->
            val updatedList = state.subscribers.map { sub ->
                if (sub.id == subscriberId) {
                    val cleanedNotes = sub.notes
                        .replace(Regex("🚨\\s*متأخر شهرين[^•|]*[•|\\-]?\\s*"), "")
                        .replace(Regex("🚀\\s*مجدد للشهر الجديد[^•|]*[•|\\-]?\\s*"), "")
                        .replace(Regex("🚀\\s*دفع الشهر الجديد[^•|]*[•|\\-]?\\s*"), "")
                        .replace("🚀", "")
                        .trim()

                    val isCurrentlyTwoMonths = !sub.paid && sub.effectiveOverdueMonths(now) >= 2
                    val modified = if (isCurrentlyTwoMonths) {
                        becameTwoMonths = false
                        toastText = "تم تعديل حالة ${sub.name} إلى متأخر شهر واحد فقط (المطلوب: ${sub.unpaidAmount} ج.م)"
                        sub.copy(
                            paid = false,
                            isPreRenewedForNextMonth = false,
                            preRenewedAmount = 0,
                            overdueMonthsCount = 1,
                            overdueSinceMillis = now,
                            notes = cleanedNotes
                        )
                    } else {
                        becameTwoMonths = true
                        val twoMonthTag = "🚨 متأخر شهرين (الشهر السابق + الحالي)"
                        val mergedNotes = if (cleanedNotes.isBlank()) twoMonthTag else "$twoMonthTag • $cleanedNotes"
                        val twoMonthsSince = now - (30L * 86_400_000L)
                        val tmpSub = sub.copy(
                            paid = false,
                            isPreRenewedForNextMonth = false,
                            preRenewedAmount = 0,
                            overdueMonthsCount = 2,
                            overdueSinceMillis = twoMonthsSince,
                            notes = mergedNotes
                        )
                        val accum = tmpSub.accumulatedOverdueEstimate(now)
                        toastText = "🚨 تم تحديد ${sub.name} كـ «متأخر شهرين» (متأخر الشهر اللي فات + لم يدفع الشهر ده • إجمالي تراكمي: ~$accum ج.م)"
                        tmpSub
                    }
                    updatedSubscriber = modified
                    modified
                } else sub
            }
            state.copy(
                subscribers = updatedList,
                toastMessage = toastText
            )
        }

        updatedSubscriber?.let { sub ->
            logActivity(
                actionType = "overdue_two_months",
                title = if (becameTwoMonths) "تحديد مشترك متأخر شهرين 🚨" else "تعديل تأخير إلى شهر واحد",
                details = "${sub.name} — ${if (becameTwoMonths) "متأخر الشهر السابق + الشهر الحالي (~${sub.accumulatedOverdueEstimate(now)} ج.م)" else "شهر واحد (${sub.unpaidAmount} ج.م)"}"
            )
        }
        persistLocal(context)
        if (currentUserId.isNotBlank()) {
            updatedSubscriber?.let { sub ->
                viewModelScope.launch {
                    repository.saveSubscriber(currentUserId, sub)
                    _uiState.update { it.copy(lastCloudSyncStatus = "تم مزامنة حالة التأخير لـ ${sub.name} ☁️") }
                }
            }
        }
    }

    /**
     * ترحيل المتأخر في قسم المتأخرين مع تحديد نوع الترحيل:
     * - "extra_only": ترحيل باقة إضافية فقط (الأساسية مسددة والمتأخر المرحّل هو الباقة الإضافية فقط).
     * - "basic_and_extra": ترحيل باقة إضافية وأساسية معاً (المتأخر المرحّل يشمل ثمن الباقة الأساسية + الإضافية).
     * - "none": إلغاء الترحيل والعودة للوضع العادي.
     */
    fun rolloverOverdueSubscriber(
        context: Context,
        subscriberId: String,
        rolloverMode: String,
        customExtraPrice: Int? = null,
        customExtraQuota: Int? = null
    ) {
        val targetName = _uiState.value.subscribers.find { it.id == subscriberId }?.name ?: "مشترك"
        pushUndoSnapshot("ترحيل متأخر لـ $targetName")
        var updatedSubscriber: Subscriber? = null
        var toastText = ""

        _uiState.update { state ->
            val updatedList = state.subscribers.map { sub ->
                if (sub.id == subscriberId) {
                    val cleanedNotes = sub.notes
                        .replace(Regex("↪\\s*ترحيل:\\s*[^•|]*[•|\\-]?\\s*"), "")
                        .trim()

                    val modified = when (rolloverMode) {
                        "extra_only" -> {
                            val newExtraPrice = when {
                                customExtraPrice != null && customExtraPrice > 0 -> customExtraPrice
                                sub.extraPrice > 0 -> sub.extraPrice
                                else -> 100
                            }
                            val newExtraQuota = when {
                                customExtraQuota != null && customExtraQuota > 0 -> customExtraQuota
                                sub.extraQuota > 0 -> sub.extraQuota
                                else -> 10
                            }
                            val tag = "↪ ترحيل: إضافية فقط ($newExtraPrice ج.م)"
                            val mergedNotes = if (cleanedNotes.isBlank()) tag else "$tag • $cleanedNotes"
                            toastText = "↪ تم ترحيل متأخر ${sub.name} كـ «باقة إضافية فقط» بمبلغ $newExtraPrice ج.م (الأساسية ${sub.price} ج مسددة ✓)"
                            sub.copy(
                                paid = false,
                                extraPrice = newExtraPrice,
                                extraQuota = newExtraQuota,
                                overdueRolloverType = "extra_only",
                                notes = mergedNotes
                            )
                        }
                        "basic_and_extra" -> {
                            val newExtraPrice = when {
                                customExtraPrice != null && customExtraPrice >= 0 -> customExtraPrice
                                sub.extraPrice > 0 -> sub.extraPrice
                                else -> 100
                            }
                            val newExtraQuota = when {
                                customExtraQuota != null && customExtraQuota >= 0 -> customExtraQuota
                                sub.extraQuota > 0 -> sub.extraQuota
                                else -> 10
                            }
                            val totalRolledOver = sub.price + newExtraPrice
                            val tag = "↪ ترحيل: إضافية وأساسية ($totalRolledOver ج.م)"
                            val mergedNotes = if (cleanedNotes.isBlank()) tag else "$tag • $cleanedNotes"
                            toastText = "↪ تم ترحيل متأخر ${sub.name} كـ «باقة إضافية وأساسية معاً» بإجمالي $totalRolledOver ج.م (${sub.price} أساسية + $newExtraPrice إضافية)"
                            sub.copy(
                                paid = false,
                                extraPrice = newExtraPrice,
                                extraQuota = newExtraQuota,
                                overdueRolloverType = "basic_and_extra",
                                notes = mergedNotes
                            )
                        }
                        else -> {
                            toastText = "تم إلغاء وضع ترحيل المتأخر للمشترك: ${sub.name}"
                            sub.copy(
                                overdueRolloverType = "none",
                                notes = cleanedNotes
                            )
                        }
                    }
                    updatedSubscriber = modified
                    modified
                } else sub
            }
            state.copy(
                subscribers = updatedList,
                toastMessage = toastText
            )
        }

        updatedSubscriber?.let { sub ->
            logActivity(
                actionType = "rollover_overdue",
                title = when (sub.effectiveRolloverType) {
                    "extra_only" -> "ترحيل متأخر (باقة إضافية فقط) ↪"
                    "basic_and_extra" -> "ترحيل متأخر (باقة إضافية وأساسية) ↪"
                    else -> "إلغاء ترحيل متأخر"
                },
                details = "${sub.name} — المطلوب حالياً: ${sub.unpaidAmount} ج.م"
            )
        }
        persistLocal(context)
        if (currentUserId.isNotBlank()) {
            updatedSubscriber?.let { sub ->
                viewModelScope.launch {
                    repository.saveSubscriber(currentUserId, sub)
                    _uiState.update { it.copy(lastCloudSyncStatus = "تم مزامنة ترحيل المتأخر لـ ${sub.name} ☁️") }
                }
            }
        }
    }

    /**
     * تفعيل أو إلغاء «التجديد المبكر للشهر الجديد 🚀» لمشترك يجدد ويدفع قبل بدء الشهر الجديد:
     * - يتم اعتباره مسدداً ويُحفظ مبلغه في حصالة التجديد المبكر المرحّل للشهر الجديد.
     * - عند قدوم الشهر الجديد أو تشغيل الترحيل، يظل هذا المشترك مسدداً (paid = true) وتنتقل فلوسه للشهر الجديد تلقائياً.
     */
    fun toggleSubscriberEarlyRenewalForNextMonth(context: Context, subscriberId: String) {
        val targetName = _uiState.value.subscribers.find { it.id == subscriberId }?.name ?: "مشترك"
        pushUndoSnapshot("دفع الشهر الجديد لـ $targetName")
        val now = System.currentTimeMillis()
        var updatedSubscriber: Subscriber? = null
        var toastText = ""
        var priorDelayNote = ""

        _uiState.update { state ->
            val lineMap = state.lines.associateBy { it.id }
            val updatedList = state.subscribers.map { sub ->
                if (sub.id == subscriberId) {
                    val cleanedNotes = sub.notes
                        .replace(Regex("🚀\\s*مجدد للشهر الجديد[^•|]*[•|\\-]?\\s*"), "")
                        .replace(Regex("🚀\\s*دفع الشهر الجديد[^•|]*[•|\\-]?\\s*"), "")
                        .replace(Regex("✅\\s*مرحّل من التجديد المبكر\\s*[•|\\-]?\\s*"), "")
                        .replace("🚀", "")
                        .trim()

                    val modified = if (sub.isPreRenewed) {
                        toastText = "تم إلغاء دفعة الشهر الجديد المسبقة للمشترك: ${sub.name}"
                        sub.copy(
                            isPreRenewedForNextMonth = false,
                            preRenewedAmount = 0,
                            notes = cleanedNotes
                        )
                    } else {
                        val effDay = lineMap[sub.lineId]?.renewalDay ?: sub.renewalDay
                        if (!sub.paid && (sub.overdueMonthsCount > 0 || sub.overdueSinceMillis > 0L)) {
                            priorDelayNote = sub.formatOverdueDurationAr(now, effDay)
                        }
                        val preTag = "🚀 دفع الشهر الجديد (${sub.totalPrice} ج)"
                        val mergedNotes = if (cleanedNotes.isBlank()) preTag else "$preTag • $cleanedNotes"
                        val delayMsg = if (priorDelayNote.isNotBlank()) " (كان $priorDelayNote وتمت تصفيته ✓)" else ""
                        toastText = "💰 تم تسجيل «دفع الشهر الجديد» لـ ${sub.name} بمبلغ (${sub.totalPrice} ج.م)$delayMsg!"
                        sub.withRecordedPayment(now).copy(
                            paid = true,
                            isPreRenewedForNextMonth = true,
                            preRenewedAmount = sub.totalPrice,
                            overdueMonthsCount = 0,
                            overdueSinceMillis = 0L,
                            notes = mergedNotes
                        )
                    }
                    updatedSubscriber = modified
                    modified
                } else sub
            }
            state.copy(
                subscribers = updatedList,
                toastMessage = toastText
            )
        }

        updatedSubscriber?.let { sub ->
            val delayLog = if (priorDelayNote.isNotBlank()) " — كان: $priorDelayNote" else ""
            logActivity(
                actionType = "early_renewal",
                title = if (sub.isPreRenewed) "دفع الشهر الجديد 💰🚀" else "إلغاء دفع الشهر الجديد",
                details = "${sub.name} — ${sub.totalPrice} ج.م (${sub.effectiveQuotaCategory})$delayLog"
            )
        }
        persistLocal(context)
        if (currentUserId.isNotBlank()) {
            updatedSubscriber?.let { sub ->
                viewModelScope.launch {
                    repository.saveSubscriber(currentUserId, sub)
                    _uiState.update { it.copy(lastCloudSyncStatus = "تم مزامنة حالة التجديد المبكر لـ ${sub.name} ☁️") }
                }
            }
        }
    }

    /**
     * ترحيل الفلوس والباقات والمجددين مبكراً وبدء الشهر الجديد (إما لكل المشتركين أو لجروب يوم 1 أو يوم 16):
     * 1) يحفظ إحصائيات التحصيل والمتأخرات الحالية مع حساب مدة التأخير المتراكمة (شهر / شهرين / 3+ شهور) والأيام.
     * 2) يرحّل جميع المشتركين الذين جددوا قبل الشهر (🚀) وأموالهم إلى الشهر الجديد كمسددين تلقائياً (paid = true).
     * 3) يحوّل باقي المشتركين العاديين إلى «لم يدفع» لبدء تحصيل الشهر الجديد (مع استثناء المؤجلين ⏳).
     */
    fun executeNewMonthRollover(
        context: Context,
        targetGroupDay: Int? = null,
        clearExtraPackages: Boolean = true
    ) {
        val appContext = context.applicationContext
        val state = _uiState.value
        val lineMap = state.lines.associateBy { it.id }
        val activeSubs = state.subscribers.filter { !it.isArchived }
        val now = System.currentTimeMillis()

        val targetSubs = if (targetGroupDay == null) {
            activeSubs
        } else {
            activeSubs.filter { sub ->
                val effDay = lineMap[sub.lineId]?.renewalDay ?: sub.renewalDay
                effDay == targetGroupDay
            }
        }

        if (targetSubs.isEmpty()) {
            showToast("لا يوجد مشتركون نشطون لترحيلهم حالياً")
            return
        }
        pushUndoSnapshot("ترحيل للشهر الجديد")

        val preRenewedSubs = targetSubs.filter { it.isPreRenewed }
        val preRenewedMoney = preRenewedSubs.sumOf { it.effectivePreRenewedAmount }
        val postponedSubs = targetSubs.filter { it.isPostponed && !it.isPreRenewed }
        val previousUnpaidIds = targetSubs.filter { !it.paid && !it.isPreRenewed }.map { it.id }.toSet()
        val currentNormalCollected = targetSubs.filter { it.paid && !it.isPreRenewed }.sumOf { it.collectedAmount }
        val renewedToUnpaidCount = (targetSubs.size - preRenewedSubs.size - postponedSubs.size).coerceAtLeast(0)

        val cal = Calendar.getInstance().apply { timeInMillis = now }
        val nextMonthCal = (cal.clone() as Calendar).apply { add(Calendar.MONTH, 1) }
        val newMonthLabel = "شهر ${nextMonthCal.get(Calendar.MONTH) + 1}/${nextMonthCal.get(Calendar.YEAR) % 100}"
        val todayStr = SimpleDateFormat("yyyy/MM/dd", Locale.US).format(Date(now))
        val scopeLabel = when (targetGroupDay) {
            1 -> "جروب يوم 1"
            16 -> "جروب يوم 16"
            else -> if (targetGroupDay != null) "جروب يوم $targetGroupDay" else "جميع المشتركين"
        }

        val updatedSubs = state.subscribers.map { sub ->
            if (sub.isArchived) return@map sub
            val effDay = lineMap[sub.lineId]?.renewalDay ?: sub.renewalDay
            val inTarget = targetGroupDay == null || effDay == targetGroupDay
            if (!inTarget) return@map sub

            val newExtraQuota = if (clearExtraPackages) 0 else sub.extraQuota
            val newExtraPrice = if (clearExtraPackages) 0 else sub.extraPrice

            when {
                sub.isPreRenewed -> {
                    val cleanNote = sub.notes
                        .replace(Regex("🚀\\s*مجدد للشهر الجديد[^•|]*[•|\\-]?\\s*"), "")
                        .replace(Regex("🚀\\s*دفع الشهر الجديد[^•|]*[•|\\-]?\\s*"), "")
                        .replace("🚀", "")
                        .trim()
                    sub.copy(
                        paid = true,
                        isPreRenewedForNextMonth = false,
                        preRenewedAmount = 0,
                        overdueMonthsCount = 0,
                        overdueSinceMillis = 0L,
                        extraQuota = newExtraQuota,
                        extraPrice = newExtraPrice,
                        notes = if (cleanNote.isBlank()) "✅ مرحّل من التجديد المبكر" else "$cleanNote • ✅ مرحّل من التجديد المبكر"
                    )
                }
                sub.isPostponed -> {
                    val nextMonths = if (!sub.paid) maxOf(sub.overdueMonthsCount, 1) + 1 else sub.overdueMonthsCount
                    val sinceMs = if (!sub.paid) {
                        if (sub.overdueSinceMillis > 0L) sub.overdueSinceMillis else now - (30L * 86_400_000L)
                    } else 0L
                    sub.copy(
                        extraQuota = newExtraQuota,
                        extraPrice = newExtraPrice,
                        overdueMonthsCount = nextMonths,
                        overdueSinceMillis = sinceMs
                    )
                }
                !sub.paid -> {
                    val nextMonths = maxOf(sub.overdueMonthsCount, 1) + 1
                    val sinceMs = if (sub.overdueSinceMillis > 0L) sub.overdueSinceMillis else now - (30L * 86_400_000L)
                    sub.copy(
                        paid = false,
                        extraQuota = newExtraQuota,
                        extraPrice = newExtraPrice,
                        overdueMonthsCount = nextMonths,
                        overdueSinceMillis = sinceMs,
                        notes = sub.notes.replace(Regex("✅\\s*مرحّل من التجديد المبكر\\s*[•|\\-]?\\s*"), "").trim()
                    )
                }
                else -> sub.copy(
                    paid = false,
                    extraQuota = newExtraQuota,
                    extraPrice = newExtraPrice,
                    overdueMonthsCount = 1,
                    overdueSinceMillis = now,
                    notes = sub.notes.replace(Regex("✅\\s*مرحّل من التجديد المبكر\\s*[•|\\-]?\\s*"), "").trim()
                )
            }
        }

        val updatedPreviousUnpaid = updatedSubs.filter { it.id in previousUnpaidIds }
            .sortedByDescending { it.effectiveOverdueMonths(now) }
        val totalUnpaidAmount = updatedPreviousUnpaid.sumOf { it.unpaidAmount }

        val sb = StringBuilder()
        sb.appendLine("🚀 *تقرير We Gold لترحيل الفلوس والباقات للشهر الجديد ($scopeLabel)*")
        sb.appendLine("📅 تاريخ الترحيل المتزامن: $todayStr • الدورة الجديدة: $newMonthLabel")
        sb.appendLine("💰 *الفلوس المرحّلة من التجديد المبكر للشهر الجديد:* $preRenewedMoney ج.م (${preRenewedSubs.size} مشترك مسدد مقدماً ✓)")
        sb.appendLine("📦 *المشتركون الذين فُتحت لهم دورة تحصيل جديدة:* $renewedToUnpaidCount مشترك")
        if (postponedSubs.isNotEmpty()) {
            sb.appendLine("⏳ *المستثنون لتأجيل الدفع:* ${postponedSubs.size} مشترك")
        }
        sb.appendLine("━━━━━━━━━━━━━━━━━━━━")
        if (preRenewedSubs.isNotEmpty()) {
            sb.appendLine("🚀 *قائمة المشتركين المرحّلين للشهر الجديد (مسددين تلقائياً):*")
            preRenewedSubs.forEachIndexed { idx, sub ->
                val lineName = lineMap[sub.lineId]?.name ?: "خط أساسي"
                sb.appendLine("${idx + 1}. *${sub.name}* — مرحّل: *${sub.effectivePreRenewedAmount} ج.م* ✓ ($lineName)")
            }
            sb.appendLine("━━━━━━━━━━━━━━━━━━━━")
        }
        if (updatedPreviousUnpaid.isEmpty()) {
            sb.appendLine("✅ *لا توجد متأخرات غير مسددة من الشهر المنتهي!*")
        } else {
            sb.appendLine("⚠️ *المتأخرون المجدَّد لهم مع مدة التأخير (${updatedPreviousUnpaid.size} مشترك - مطلوب الدورة: $totalUnpaidAmount ج.م):*")
            updatedPreviousUnpaid.forEachIndexed { idx, sub ->
                val lineName = lineMap[sub.lineId]?.name ?: "خط أساسي"
                val effDay = lineMap[sub.lineId]?.renewalDay ?: sub.renewalDay
                val delayDesc = sub.formatOverdueDurationAr(now, effDay)
                val estAccum = sub.accumulatedOverdueEstimate(now)
                sb.appendLine("${idx + 1}. *${sub.name}* — ⏳ *$delayDesc* — الشهرية: *${sub.unpaidAmount} ج.م* (تراكمي: ~$estAccum ج.م) — 📞 ${sub.phone} ($lineName)")
            }
        }

        val reportText = sb.toString().trim()

        val updatedLines = if (clearExtraPackages && targetGroupDay == null) {
            state.lines.map { it.copy(extraQuota = 0, extraCost = 0) }
        } else {
            state.lines
        }

        val updatedSettings = state.settings.copy(
            previousMonth = state.settings.currentMonth,
            currentMonth = newMonthLabel,
            previousMonthCollected = currentNormalCollected,
            previousMonthUnpaid = totalUnpaidAmount,
            rolledOverEarlyRenewalMoney = preRenewedMoney,
            rolledOverEarlyRenewalCount = preRenewedSubs.size
        )

        val multiMonthCount = updatedPreviousUnpaid.count { it.effectiveOverdueMonths(now) >= 2 }
        val delaySummary = if (multiMonthCount > 0) " • ⚠️ $multiMonthCount مشترك متأخر شهرين+" else ""
        val alertMsg = "🚀 تم الترحيل لـ $newMonthLabel ($scopeLabel): ترحيل ${preRenewedSubs.size} مشترك بمبلغ ($preRenewedMoney ج.م) ✓$delaySummary"
        DefaultDatabase.saveCycleAlertBanner(appContext, alertMsg)

        val reportObj = CycleRenewalReport(
            groupDay = targetGroupDay ?: 1,
            cycleTitle = "ترحيل $scopeLabel إلى $newMonthLabel ($todayStr)",
            renewedSubscribersCount = renewedToUnpaidCount,
            excludedPostponedCount = postponedSubs.size + preRenewedSubs.size,
            previousUnpaidSubscribers = updatedPreviousUnpaid,
            totalUnpaidAmount = totalUnpaidAmount,
            reportText = reportText,
            isAutoTriggered = false
        )
        DefaultDatabase.savePendingPopupReport(appContext, reportObj)

        _uiState.update { s ->
            s.copy(
                settings = updatedSettings,
                lines = updatedLines,
                subscribers = updatedSubs,
                showEarlyRenewalRolloverModal = false,
                cycleRenewalReport = reportObj,
                cycleAlertBanner = alertMsg,
                lastTimeSyncMillis = now,
                toastMessage = "🚀 تم ترحيل ($preRenewedMoney ج.م لعدد ${preRenewedSubs.size} مشترك) ورصد مدد التأخير للشهر الجديد!"
            )
        }

        logActivity(
            actionType = "rollover",
            title = "ترحيل للشهر الجديد 🚀 ($scopeLabel)",
            details = "مرحّل مبكراً: ${preRenewedSubs.size} مشترك ($preRenewedMoney ج.م) • تجديد عادي: $renewedToUnpaidCount • متأخرون شهرين+: $multiMonthCount"
        )

        persistLocal(appContext)
        if (currentUserId.isNotBlank()) {
            backupToCloudNow(appContext)
        }
    }

    private fun checkAndRunAutomaticCycleRenewal(context: Context) {
        val cal = Calendar.getInstance()
        val todayDay = cal.get(Calendar.DAY_OF_MONTH)
        val trackedDays = (listOf(1, 16) + _uiState.value.lines.map { line ->
            com.example.util.ReminderScheduler.clampedDayInMonth(
                line.renewalDay,
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH)
            )
        }).distinct()
        if (todayDay !in trackedDays) return

        val cycleKey = SimpleDateFormat("yyyy-MM", Locale.US).format(cal.time)
        val lastRenewed = DefaultDatabase.getLastRenewedCycle(context, todayDay)
        if (lastRenewed != cycleKey) {
            runGroupCycleRenewalAndReport(context, groupDay = todayDay, isAutomatic = true)
        }
    }

    fun runGroupCycleRenewalAndReport(
        context: Context,
        groupDay: Int,
        isAutomatic: Boolean = false
    ) {
        val appContext = context.applicationContext
        val state = _uiState.value
        val lineMap = state.lines.associateBy { it.id }
        val now = System.currentTimeMillis()
        val cal = Calendar.getInstance().apply { timeInMillis = now }
        val curYear = cal.get(Calendar.YEAR)
        val curMonth = cal.get(Calendar.MONTH)

        val groupSubscribers = state.subscribers.filter { sub ->
            if (sub.isArchived) return@filter false
            val rawDay = lineMap[sub.lineId]?.renewalDay ?: sub.renewalDay
            val clamped = com.example.util.ReminderScheduler.clampedDayInMonth(rawDay, curYear, curMonth)
            rawDay == groupDay || clamped == groupDay
        }
        if (groupSubscribers.isEmpty()) {
            if (!isAutomatic) {
                showToast("لا يوجد مشتركون مسجلون في جروب يوم $groupDay حالياً")
            }
            return
        }
        if (!isAutomatic) {
            pushUndoSnapshot("تجديد جروب يوم $groupDay")
        }

        val previousUnpaidIds = groupSubscribers.filter { !it.paid && !it.isPreRenewed }.map { it.id }.toSet()
        val postponedSubs = groupSubscribers.filter { it.isPostponed }
        val preRenewedSubs = groupSubscribers.filter { it.isPreRenewed }
        val preRenewedMoney = preRenewedSubs.sumOf { it.effectivePreRenewedAmount }
        val renewedCount = (groupSubscribers.size - postponedSubs.size - preRenewedSubs.size).coerceAtLeast(0)
        val dateFormat = SimpleDateFormat("yyyy/MM/dd", Locale.US)
        val todayStr = dateFormat.format(Date(now))
        val cycleKey = SimpleDateFormat("yyyy-MM", Locale.US).format(Date(now))

        // تحديث حالة الدفع مع حساب وتحديث مدة التأخير (شهر / شهرين / 3+ شهور) للمشتركين غير المسددين
        val updatedSubs = state.subscribers.map { sub ->
            if (sub.isArchived) return@map sub
            val rawDay = lineMap[sub.lineId]?.renewalDay ?: sub.renewalDay
            val clamped = com.example.util.ReminderScheduler.clampedDayInMonth(rawDay, curYear, curMonth)
            if (rawDay == groupDay || clamped == groupDay) {
                when {
                    sub.isPreRenewed -> {
                        val cleanNote = sub.notes
                            .replace(Regex("🚀\\s*مجدد للشهر الجديد[^•|]*[•|\\-]?\\s*"), "")
                            .replace(Regex("🚀\\s*دفع الشهر الجديد[^•|]*[•|\\-]?\\s*"), "")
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
                            val sinceMs = if (sub.overdueSinceMillis > 0L) sub.overdueSinceMillis else now - (30L * 86_400_000L)
                            sub.copy(overdueMonthsCount = nextMonths, overdueSinceMillis = sinceMs)
                        } else sub
                    }
                    !sub.paid -> {
                        val nextMonths = maxOf(sub.overdueMonthsCount, 1) + 1
                        val sinceMs = if (sub.overdueSinceMillis > 0L) sub.overdueSinceMillis else now - (30L * 86_400_000L)
                        sub.copy(
                            paid = false,
                            overdueMonthsCount = nextMonths,
                            overdueSinceMillis = sinceMs
                        )
                    }
                    else -> sub.copy(
                        paid = false,
                        overdueMonthsCount = 1,
                        overdueSinceMillis = now
                    )
                }
            } else {
                sub
            }
        }

        val updatedPreviousUnpaid = updatedSubs.filter { it.id in previousUnpaidIds }
            .sortedByDescending { it.effectiveOverdueMonths(now) }
        val totalUnpaidAmount = updatedPreviousUnpaid.sumOf { it.unpaidAmount }

        val sb = StringBuilder()
        sb.appendLine("👑 *تقرير We Gold لدورة يوم $groupDay وتجديد الباقات*")
        sb.appendLine("📅 تاريخ التقرير المتزامن: $todayStr")
        sb.appendLine("🔄 تم بدء دورة تحصيل جديدة لعدد ($renewedCount) مشترك في جروب يوم $groupDay.")
        if (preRenewedSubs.isNotEmpty()) {
            sb.appendLine("🚀 تم ترحيل (${preRenewedSubs.size}) مشترك مجدد مبكراً للشهر الجديد بمبلغ إجمالي ($preRenewedMoney ج.م) كمسددين تلقائياً ✓.")
        }
        if (postponedSubs.isNotEmpty()) {
            sb.appendLine("⏳ تم استثناء (${postponedSubs.size}) مشترك مؤشر عليهم بـ «تأجيل دفع» من التصفير التلقائي.")
        }
        sb.appendLine("━━━━━━━━━━━━━━━━━━━━")
        if (updatedPreviousUnpaid.isEmpty()) {
            sb.appendLine("✅ *جميع مشتركي جروب يوم $groupDay قاموا بسداد الباقات السابقة بالكامل!*")
        } else {
            sb.appendLine("⚠️ *المتأخرون المجدَّد لهم ومدد التأخير (${updatedPreviousUnpaid.size} مشترك - المطلوب: $totalUnpaidAmount ج.م):*")
            updatedPreviousUnpaid.forEachIndexed { idx, sub ->
                val lineName = lineMap[sub.lineId]?.name ?: "خط غير محدد"
                val effDay = lineMap[sub.lineId]?.renewalDay ?: sub.renewalDay
                val delayDesc = sub.formatOverdueDurationAr(now, effDay)
                val estAccum = sub.accumulatedOverdueEstimate(now)
                val postponeBadge = if (sub.isPostponed) " ⏳(مؤجل)" else ""
                sb.appendLine("${idx + 1}. *${sub.name}*$postponeBadge — [$delayDesc] — المطلوب: *${sub.unpaidAmount} ج.م* (تراكمي: ~$estAccum ج.م) — 📞 ${sub.phone} ($lineName)")
            }
        }
        sb.appendLine("━━━━━━━━━━━━━━━━━━━━")
        sb.appendLine("✨ تم تحديث مدد التأخير وحالة التحصيل مع ترحيل المجددين مبكراً 🚀.")

        val reportText = sb.toString().trim()

        DefaultDatabase.setLastRenewedCycle(appContext, groupDay, cycleKey)

        val multiMonthCount = updatedPreviousUnpaid.count { it.effectiveOverdueMonths(now) >= 2 }
        val alertMsg = buildString {
            append("🔔 دورة يوم $groupDay ($todayStr): تحويل $renewedCount مشترك لبدء التحصيل")
            if (multiMonthCount > 0) {
                append(" • ⚠️ $multiMonthCount متأخر شهرين+")
            }
            if (preRenewedSubs.isNotEmpty()) {
                append(" • 🚀 ترحيل ${preRenewedSubs.size} ($preRenewedMoney ج.م)")
            }
            if (postponedSubs.isNotEmpty()) {
                append(" • استثناء ${postponedSubs.size} مؤجل ⏳")
            }
        }
        DefaultDatabase.saveCycleAlertBanner(appContext, alertMsg)

        val reportObj = CycleRenewalReport(
            groupDay = groupDay,
            cycleTitle = "دورة يوم $groupDay ($todayStr)",
            renewedSubscribersCount = renewedCount,
            excludedPostponedCount = postponedSubs.size + preRenewedSubs.size,
            previousUnpaidSubscribers = updatedPreviousUnpaid,
            totalUnpaidAmount = totalUnpaidAmount,
            reportText = reportText,
            isAutoTriggered = isAutomatic
        )
        DefaultDatabase.savePendingPopupReport(appContext, reportObj)

        _uiState.update { s ->
            s.copy(
                settings = s.settings.copy(
                    rolledOverEarlyRenewalMoney = preRenewedMoney,
                    rolledOverEarlyRenewalCount = preRenewedSubs.size
                ),
                subscribers = updatedSubs,
                cycleRenewalReport = reportObj,
                cycleAlertBanner = alertMsg,
                lastTimeSyncMillis = now,
                toastMessage = if (isAutomatic) {
                    "📅 اليوم يوم $groupDay! تم بدء دورة تحصيل جديدة وحساب مدد التأخير تلقائياً"
                } else {
                    "🔄 تم تجديد جروب يوم $groupDay ورصد مدد التأخير ($multiMonthCount متأخر شهرين+)"
                }
            )
        }

        logActivity(
            actionType = "renewal",
            title = "بدء دورة تحصيل جروب يوم $groupDay",
            details = "تم تجديد $renewedCount مشترك — المتأخرون: ${updatedPreviousUnpaid.size} (منهم $multiMonthCount شهرين+)"
        )

        persistLocal(appContext)
        if (currentUserId.isNotBlank()) {
            viewModelScope.launch {
                updatedSubs.filter { sub ->
                    val rawDay = lineMap[sub.lineId]?.renewalDay ?: sub.renewalDay
                    val clamped = com.example.util.ReminderScheduler.clampedDayInMonth(rawDay, curYear, curMonth)
                    rawDay == groupDay || clamped == groupDay
                }.forEach { sub ->
                    repository.saveSubscriber(currentUserId, sub)
                }
                _uiState.update { it.copy(lastCloudSyncStatus = "تم مزامنة تجديد جروب يوم $groupDay مع السحابة ☁️") }
            }
        }
    }

    fun dismissCycleRenewalReport(context: Context? = null) {
        context?.applicationContext?.let { DefaultDatabase.clearPendingPopupReport(it) }
        _uiState.update { it.copy(cycleRenewalReport = null) }
    }

    fun dismissCycleAlertBanner(context: Context) {
        DefaultDatabase.saveCycleAlertBanner(context.applicationContext, "")
        _uiState.update { it.copy(cycleAlertBanner = "") }
    }

    fun reopenLatestCycleReport(context: Context, groupDay: Int? = null) {
        val appContext = context.applicationContext
        val savedReport = DefaultDatabase.getPendingPopupReport(appContext)
        if (savedReport != null) {
            _uiState.update { it.copy(cycleRenewalReport = savedReport) }
            return
        }
        val targetDay = groupDay ?: if (_uiState.value.cycleAlertBanner.contains("16")) 16 else 1
        val state = _uiState.value
        val lineMap = state.lines.associateBy { it.id }
        val now = System.currentTimeMillis()
        val groupSubscribers = state.subscribers.filter { sub ->
            if (sub.isArchived) return@filter false
            val effectiveDay = lineMap[sub.lineId]?.renewalDay ?: sub.renewalDay
            effectiveDay == targetDay
        }
        val previousUnpaid = groupSubscribers.filter { !it.paid }
            .sortedByDescending { it.effectiveOverdueMonths(now) }
        val postponedSubs = groupSubscribers.filter { it.isPostponed }
        val totalUnpaidAmount = previousUnpaid.sumOf { it.unpaidAmount }
        val todayStr = SimpleDateFormat("yyyy/MM/dd", Locale.US).format(Date(now))

        val sb = StringBuilder()
        sb.appendLine("👑 *تقرير We Gold لنهاية يوم $targetDay وتجديد الباقات*")
        sb.appendLine("📅 تاريخ التقرير: $todayStr")
        sb.appendLine("🔄 المشتركون في جروب يوم $targetDay: (${groupSubscribers.size}) مشترك (المؤجلون ⏳: ${postponedSubs.size}).")
        sb.appendLine("━━━━━━━━━━━━━━━━━━━━")
        if (previousUnpaid.isEmpty()) {
            sb.appendLine("✅ *جميع مشتركي جروب يوم $targetDay قاموا بالسداد بالكامل!*")
        } else {
            sb.appendLine("⚠️ *المتأخرون عن السداد (${previousUnpaid.size} مشترك - المطلوب: $totalUnpaidAmount ج.م):*")
            previousUnpaid.forEachIndexed { idx, sub ->
                val lineName = lineMap[sub.lineId]?.name ?: "خط غير محدد"
                val effDay = lineMap[sub.lineId]?.renewalDay ?: sub.renewalDay
                val delayDesc = sub.formatOverdueDurationAr(now, effDay)
                val postponeBadge = if (sub.isPostponed) " ⏳(مؤجل)" else ""
                sb.appendLine("${idx + 1}. *${sub.name}*$postponeBadge — [$delayDesc] — المطلوب: *${sub.unpaidAmount} ج.م* — 📞 ${sub.phone} ($lineName)")
            }
        }
        val reportObj = CycleRenewalReport(
            groupDay = targetDay,
            cycleTitle = "دورة يوم $targetDay ($todayStr)",
            renewedSubscribersCount = (groupSubscribers.size - postponedSubs.size).coerceAtLeast(0),
            excludedPostponedCount = postponedSubs.size,
            previousUnpaidSubscribers = previousUnpaid,
            totalUnpaidAmount = totalUnpaidAmount,
            reportText = sb.toString().trim(),
            isAutoTriggered = true
        )
        _uiState.update { it.copy(cycleRenewalReport = reportObj) }
    }

    fun setShowActivityLogModal(show: Boolean) {
        _uiState.update { it.copy(showActivityLogModal = show) }
    }

    fun clearActivityLogs(context: Context) {
        _uiState.update { it.copy(activityLogs = emptyList()) }
        persistLocal(context)
    }

    fun setQuotaCategoryFilter(category: String?) {
        _uiState.update { it.copy(quotaCategoryFilter = category) }
    }

    fun setShowSettingsModal(show: Boolean) {
        _uiState.update { it.copy(showSettingsModal = show) }
    }



    fun setReadOnlyMode(context: Context, enabled: Boolean) {
        _uiState.update { state ->
            val newSettings = state.settings.copy(isReadOnlyMode = enabled)
            state.copy(settings = newSettings)
        }
        val label = if (enabled) "تفعيل وضع العرض (القراءة فقط)" else "إلغاء وضع العرض (تمكين التعديل)"
        logActivity("mode", label, "تم $label لمنع الأخطاء غير المقصودة")
        persistLocal(context)
        showToast(if (enabled) "تم تفعيل وضع العرض (القراءة فقط) 👁️" else "تم إلغاء وضع العرض (أزرار التعديل متاحة الآن) ✏️")
    }

    fun setAutoCloudBackupEnabled(context: Context, enabled: Boolean) {
        _uiState.update { state ->
            val newSettings = state.settings.copy(isAutoCloudBackupEnabled = enabled)
            state.copy(settings = newSettings)
        }
        val label = if (enabled) "تفعيل النسخ الاحتياطي التلقائي للسحابة" else "تعطيل النسخ الاحتياطي التلقائي"
        logActivity("cloud", label, "تم $label لضمان سلامة البيانات")
        persistLocal(context)
        if (enabled && currentUserId.isNotBlank()) {
            backupToCloudNow(context)
        }
    }



    fun dismissConfirmDialog() {
        _uiState.update { it.copy(confirmDialog = null) }
    }

    fun showToast(msg: String) {
        _uiState.update { it.copy(toastMessage = msg) }
    }

    fun clearToast() {
        _uiState.update { it.copy(toastMessage = null) }
    }
}

fun sortSubscribersList(
    subscribers: List<Subscriber>,
    sortBy: SubscriberSortBy,
    direction: SortDirection,
    lines: List<RouterLine> = emptyList(),
    nowMillis: Long = System.currentTimeMillis()
): List<Subscriber> {
    if (sortBy == SubscriberSortBy.DEFAULT) return subscribers
    val arabicCollator = Collator.getInstance(Locale("ar")).apply {
        strength = Collator.PRIMARY
    }
    val nameComparator = Comparator<Subscriber> { a, b ->
        val primary = arabicCollator.compare(a.name.trim(), b.name.trim())
        if (primary != 0) primary else String.CASE_INSENSITIVE_ORDER.compare(a.name.trim(), b.name.trim())
    }
    val sorted = when (sortBy) {
        SubscriberSortBy.DEFAULT -> subscribers
        SubscriberSortBy.NAME -> subscribers.sortedWith(nameComparator)
        SubscriberSortBy.RENEWAL_DAY -> {
            val lineMap = lines.associateBy { it.id }
            subscribers.sortedWith(
                Comparator { a, b ->
                    val dayA = lineMap[a.lineId]?.renewalDay ?: a.renewalDay
                    val dayB = lineMap[b.lineId]?.renewalDay ?: b.renewalDay
                    val daysLeftA = com.example.util.ReminderScheduler.calculateDaysUntilRenewal(dayA, nowMillis)
                    val daysLeftB = com.example.util.ReminderScheduler.calculateDaysUntilRenewal(dayB, nowMillis)
                    val cmpDays = daysLeftA.compareTo(daysLeftB)
                    if (cmpDays != 0) cmpDays else nameComparator.compare(a, b)
                }
            )
        }
        SubscriberSortBy.PAYMENT_STATUS -> subscribers.sortedWith(
            compareBy<Subscriber> { it.paid } // false (unpaid) comes first in ASC
                .thenByDescending { it.unpaidAmount }
        )
        SubscriberSortBy.AMOUNT -> subscribers.sortedBy { it.totalPrice }
        SubscriberSortBy.REQUIRED_AMOUNT -> subscribers.sortedByDescending { it.unpaidAmount }
    }
    return if (sortBy == SubscriberSortBy.REQUIRED_AMOUNT) {
        if (direction == SortDirection.ASC) sorted.reversed() else sorted
    } else {
        if (direction == SortDirection.DESC) sorted.reversed() else sorted
    }
}
