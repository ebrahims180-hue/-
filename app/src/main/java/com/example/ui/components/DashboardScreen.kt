package com.example.ui.components

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Redo
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Router
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.CloudDone
import androidx.compose.material.icons.outlined.CloudQueue
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material.icons.outlined.PieChart
import androidx.compose.material.icons.outlined.Router
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.model.PackageGroup
import com.example.model.RouterLine
import com.example.model.Subscriber
import com.example.model.SubscriberLabels
import com.example.ui.theme.Amber300
import com.example.ui.theme.Amber400
import com.example.ui.theme.Amber500
import com.example.ui.theme.Gold300
import com.example.ui.theme.Gold400
import com.example.ui.theme.Gold500
import com.example.ui.theme.Gold600
import com.example.ui.theme.Gold950
import com.example.ui.theme.GoldBadgeDarkText
import com.example.ui.theme.GoldMetallicDark
import com.example.ui.theme.GoldMetallicLight
import com.example.ui.theme.Cyan300
import com.example.ui.theme.Cyan400
import com.example.ui.theme.Cyan500
import com.example.ui.theme.Cyan600
import com.example.ui.theme.Cyan950
import com.example.ui.theme.Blue400
import com.example.ui.theme.Emerald300
import com.example.ui.theme.Emerald400
import com.example.ui.theme.Emerald500
import com.example.ui.theme.Emerald600
import com.example.ui.theme.Emerald950
import com.example.ui.theme.Indigo300
import com.example.ui.theme.Indigo400
import com.example.ui.theme.Indigo500
import com.example.ui.theme.Indigo600
import com.example.ui.theme.Indigo950
import com.example.viewmodel.SubscriberSortBy
import com.example.viewmodel.SortDirection
import com.example.viewmodel.sortSubscribersList
import com.example.ui.theme.Rose300
import com.example.ui.theme.Rose400
import com.example.ui.theme.Rose500
import com.example.ui.theme.Rose600
import com.example.ui.theme.Rose950
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate400
import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.Offset
import com.example.ui.theme.AppColorThemePreset
import com.example.ui.theme.BankingCardHighlight
import com.example.ui.theme.BankingHairline
import com.example.ui.theme.DarkCardSurface
import com.example.ui.theme.DarkElevatedControl
import com.example.ui.theme.PrimaryAccent
import com.example.ui.theme.PrimaryAccentDark
import com.example.ui.theme.PrimaryAccentSoft
import com.example.ui.theme.PrimaryTextColor
import com.example.ui.theme.StatusDotGreen
import com.example.ui.theme.StatusDotRed
import com.example.ui.theme.StatusDotYellow
import com.example.ui.theme.applyAppColorThemePreset
import com.example.ui.theme.currentAppThemePreset
import com.example.ui.theme.isLightThemeMode
import com.example.ui.theme.toggleLightDarkThemeMode
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate900
import com.example.ui.theme.Slate950
import com.example.ui.theme.Teal300
import com.example.ui.theme.Teal400
import com.example.model.AppSettings
import com.example.model.WhatsAppMessageType
import com.example.util.ExternalIntentHelper
import com.example.util.ReminderScheduler
import com.example.viewmodel.NetManagerUiState
import com.example.viewmodel.NetManagerViewModel
import com.example.viewmodel.PaymentFilter
import kotlinx.coroutines.delay
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private fun fmt(value: Int): String =
    NumberFormat.getNumberInstance(Locale.US).format(value)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DashboardScreen(
    uiState: NetManagerUiState,
    viewModel: NetManagerViewModel,
    onSignOut: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var extraPackageTargetSubscriber by remember { mutableStateOf<Subscriber?>(null) }
    var extraPackageTargetLine by remember { mutableStateOf<RouterLine?>(null) }
    var selectedBottomTab by remember { mutableStateOf(0) }
    var nowMillis by remember(uiState.lastTimeSyncMillis) {
        mutableLongStateOf(System.currentTimeMillis())
    }
    var undoToastSubscriberName by remember { mutableStateOf<String?>(null) }
    var undoToastTrigger by remember { mutableIntStateOf(0) }
    var weGoldProfiles by remember { mutableStateOf(WeGoldProfileStore.load(context)) }
    var showWeGoldProfileModal by remember { mutableStateOf(false) }
    var quickProfileTargetSubscriber by remember { mutableStateOf<Subscriber?>(null) }
    var showWeGoldRenewalReportModal by remember { mutableStateOf(false) }
    var showCalculatorModal by remember { mutableStateOf(false) }
    var highlightedSubscriberId by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(uiState.selectedLineId) {
        if (uiState.selectedLineId == "all") {
            highlightedSubscriberId = null
        }
    }

    LaunchedEffect(highlightedSubscriberId) {
        if (highlightedSubscriberId != null) {
            delay(4_500L)
            highlightedSubscriberId = null
        }
    }

    LaunchedEffect(undoToastTrigger) {
        if (undoToastSubscriberName != null) {
            delay(4_000L)
            undoToastSubscriberName = null
        }
    }

    val togglePaidWithUndoToast: (Subscriber) -> Unit = { sub ->
        val wasUnpaid = !sub.paid
        viewModel.toggleSubscriberPaid(context, sub.id)
        if (wasUnpaid) {
            undoToastSubscriberName = sub.name
            undoToastTrigger++
        }
    }

    LaunchedEffect(Unit) {
        while (true) {
            delay(15_000L)
            nowMillis = System.currentTimeMillis()
        }
    }

    LaunchedEffect(uiState.toastMessage) {
        uiState.toastMessage?.let { msg ->
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            viewModel.clearToast()
        }
    }

    val copyPhoneAction: (Subscriber) -> Unit = { sub ->
        val phone = sub.phone.trim()
        if (phone.isNotBlank()) {
            ExternalIntentHelper.copyToClipboard(context, "رقم هاتف ${sub.name}", phone)
            viewModel.showToast("تم نسخ الرقم: $phone 📋")
        } else {
            viewModel.showToast("لا يوجد رقم هاتف مسجل لـ ${sub.name}")
        }
    }

    val copyUnpaidAction = {
        val unpaid = uiState.subscribers.filter { !it.paid && !it.isArchived }
        if (unpaid.isEmpty()) {
            viewModel.showToast("الجميع مسددين بالفعل!")
        } else {
            val lineMap = uiState.lines.associateBy { it.id }
            val sb = StringBuilder("📋 كشف المشتركين المتأخرين عن السداد (We Gold):\n")
            unpaid.forEachIndexed { idx, s ->
                val effDay = lineMap[s.lineId]?.renewalDay ?: s.renewalDay
                val delayTag = s.formatOverdueDurationAr(nowMillis, effDay)
                val extraNote = if (s.extraPrice > 0) " [ثمن باقة إضافية فقط]" else ""
                sb.append("${idx + 1}. ${s.name} [$delayTag] - مطلوب: ${s.unpaidAmount} ج (${s.totalQuota} GB)$extraNote - هاتف: ${s.phone}\n")
            }
            val total = unpaid.sumOf { it.unpaidAmount }
            sb.append("\nإجمالي المتأخرات: $total ج.م\nللسداد على: ${uiState.settings.cashNumber}")
            ExternalIntentHelper.copyToClipboard(context, "كشف المتأخرين", sb.toString())
            viewModel.showToast("تم نسخ كشف المتأخرين مع مدد التأخير للحافظة!")
        }
    }

    val isEnglish = uiState.settings.language == "en"
    val layoutDir = if (isEnglish) LayoutDirection.Ltr else LayoutDirection.Rtl

    CompositionLocalProvider(LocalLayoutDirection provides layoutDir) {
        if (uiState.settings.isBiometricEnabled && !uiState.isUnlocked) {
            val activity = context as? androidx.fragment.app.FragmentActivity
            LaunchedEffect(activity) {
                if (activity != null && com.example.util.BiometricAuthHelper.isBiometricAvailable(activity)) {
                    com.example.util.BiometricAuthHelper.promptBiometric(
                        activity = activity,
                        title = if (isEnglish) "Unlock We Gold" else "فتح قفل We Gold بالبصمة",
                        subtitle = if (isEnglish) "Verify fingerprint to continue" else "تأكيد البصمة للدخول إلى البرنامج",
                        onSuccess = { viewModel.setUnlocked(true) },
                        onError = { err -> viewModel.showToast(err) }
                    )
                }
            }
            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                WeGoldBlurredBackground()
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(88.dp)
                            .background(Gold500.copy(alpha = 0.2f), CircleShape)
                            .border(2.dp, Gold400, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🔒", fontSize = 38.sp)
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = if (isEnglish) "We Gold Locked with Fingerprint" else "برنامج We Gold مقفل بالبصمة",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        color = Gold300,
                        maxLines = 1,
                        softWrap = false
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = if (isEnglish) "Scan your fingerprint or enter device PIN to access data" else "يرجى مسح البصمة أو إدخال رمز حماية الجهاز للوصول للبيانات",
                        fontSize = 12.sp,
                        color = Slate300,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    Button(
                        onClick = {
                            if (activity != null && com.example.util.BiometricAuthHelper.isBiometricAvailable(activity)) {
                                com.example.util.BiometricAuthHelper.promptBiometric(
                                    activity = activity,
                                    title = if (isEnglish) "Unlock We Gold" else "فتح قفل We Gold بالبصمة",
                                    subtitle = if (isEnglish) "Verify fingerprint to continue" else "تأكيد البصمة للمتابعة",
                                    onSuccess = { viewModel.setUnlocked(true) },
                                    onError = { err -> viewModel.showToast(err) }
                                )
                            } else {
                                viewModel.setUnlocked(true)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Gold500,
                            contentColor = Slate950
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth(0.85f)
                            .height(52.dp)
                            .testTag("btn_unlock_biometric")
                    ) {
                        Text(
                            text = if (isEnglish) "Unlock with Fingerprint 🔓" else "فتح القفل بالبصمة الآن 🔓",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Black,
                            color = Slate950,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            }
        } else if (uiState.isWebViewMode) {
            WebViewScreen(
                onSwitchToNative = { viewModel.toggleWebViewMode(false) },
                onOpenCodeGuide = { viewModel.setShowApkCodeGuideModal(true) },
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .navigationBarsPadding()
            )
        } else {
            val activeSubscribers = remember(uiState.subscribers) {
                uiState.subscribers.filter { !it.isArchived }
            }
            val archivedSubscribers = remember(uiState.subscribers) {
                uiState.subscribers.filter { it.isArchived }
            }

            val filteredSubscribers = remember(
                activeSubscribers,
                uiState.paymentFilter,
                uiState.dayFilter,
                uiState.selectedLineId,
                uiState.selectedPackageGroupId,
                uiState.quotaCategoryFilter,
                uiState.searchQuery,
                uiState.lines
            ) {
                activeSubscribers.filter { sub ->
                    val lineObj = uiState.lines.find { it.id == sub.lineId }
                    val effectiveRenewalDay = lineObj?.renewalDay ?: sub.renewalDay
                    val statusMatch = when (uiState.paymentFilter) {
                        PaymentFilter.ALL -> true
                        PaymentFilter.PAID -> sub.paid
                        PaymentFilter.UNPAID -> !sub.paid
                        PaymentFilter.OVERDUE_TWO_MONTHS -> sub.isTwoMonthsOrMoreOverdue(nowMillis)
                        PaymentFilter.PAID_NEXT_MONTH -> sub.isPreRenewed
                        PaymentFilter.VIP -> sub.labelColor.contains("vip", ignoreCase = true) ||
                            sub.labelColor.contains("مميز", ignoreCase = true) ||
                            sub.notes.contains("مميز", ignoreCase = true) ||
                            sub.notes.contains("vip", ignoreCase = true)
                        PaymentFilter.EXPIRING_SOON -> {
                            val daysLeft = ReminderScheduler.calculateDaysUntilRenewal(effectiveRenewalDay, nowMillis)
                            daysLeft in 0..3 || sub.reminderEnabled
                        }
                    }
                    val dayMatch = uiState.dayFilter == null || effectiveRenewalDay == uiState.dayFilter
                    val lineMatch = uiState.selectedLineId == "all" || sub.lineId == uiState.selectedLineId
                    val pkgGroupMatch = uiState.selectedPackageGroupId == "all" ||
                        lineObj?.packageGroupId == uiState.selectedPackageGroupId
                    val categoryMatch = uiState.quotaCategoryFilter == "all" ||
                        sub.quotaCategory == uiState.quotaCategoryFilter ||
                        sub.effectiveQuotaCategory == uiState.quotaCategoryFilter
                    val query = uiState.searchQuery.trim().lowercase()
                    val queryMatch = if (query.isEmpty()) {
                        true
                    } else {
                        val lineName = lineObj?.name?.lowercase().orEmpty()
                        sub.name.lowercase().contains(query) ||
                            sub.phone.lowercase().contains(query) ||
                            sub.subscriptionNumber.lowercase().contains(query) ||
                            lineName.contains(query) ||
                            sub.notes.lowercase().contains(query)
                    }
                    statusMatch && dayMatch && lineMatch && pkgGroupMatch && categoryMatch && queryMatch
                }
            }

            val groupedByLine = remember(filteredSubscribers, uiState.lines) {
                filteredSubscribers.groupBy { it.lineId }
            }

            val isSpecificLineSelected = uiState.selectedLineId != "all"
            val isAnyGroupOrLineOpen = uiState.dayFilter != null || isSpecificLineSelected

            if (isAnyGroupOrLineOpen || selectedBottomTab != 0) {
                BackHandler {
                    when {
                        isSpecificLineSelected -> viewModel.setSelectedLineId("all")
                        selectedBottomTab != 0 -> {
                            selectedBottomTab = 0
                            viewModel.setPaymentFilter(PaymentFilter.ALL)
                        }
                        else -> {
                            viewModel.setSelectedPackageGroupId("all")
                            viewModel.setDayFilter(null)
                        }
                    }
                }
            }

            val listState = rememberLazyListState()
            LaunchedEffect(selectedBottomTab, uiState.selectedLineId) {
                listState.scrollToItem(0)
            }
            var previousIndex by remember { mutableIntStateOf(0) }
            var previousScrollOffset by remember { mutableIntStateOf(0) }
            val isScrollingUpOrAtTop by remember {
                derivedStateOf {
                    val currentIndex = listState.firstVisibleItemIndex
                    val currentOffset = listState.firstVisibleItemScrollOffset
                    val scrollingUp = if (currentIndex != previousIndex) {
                        currentIndex < previousIndex
                    } else {
                        currentOffset <= previousScrollOffset
                    }
                    previousIndex = currentIndex
                    previousScrollOffset = currentOffset
                    (currentIndex == 0 && currentOffset < 80) || scrollingUp
                }
            }

            Box(modifier = modifier.fillMaxSize()) {
                // خلفية بنكية هادئة وحديثة تدعم السلاسة 120Hz
                WeGoldBlurredBackground()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.Transparent,
                    contentWindowInsets = WindowInsets.safeDrawing,
                    bottomBar = {
                        WeGoldBottomNavigationBar(
                            selectedTab = selectedBottomTab,
                            unpaidCount = activeSubscribers.count { !it.paid },
                            linesCount = uiState.lines.size,
                            onSelectTab = { tab ->
                                selectedBottomTab = tab
                                viewModel.setShowCashFlowModal(false)
                                when (tab) {
                                    0 -> {
                                        viewModel.setSelectedLineId("all")
                                        viewModel.setPaymentFilter(PaymentFilter.ALL)
                                    }
                                    1 -> {
                                        viewModel.setSelectedLineId("all")
                                        viewModel.setPaymentFilter(PaymentFilter.ALL)
                                        if (uiState.dayFilter == null) {
                                            viewModel.setDayFilter(1)
                                        }
                                    }
                                    2 -> {
                                        viewModel.setSelectedLineId("all")
                                        viewModel.setPaymentFilter(PaymentFilter.UNPAID)
                                    }
                                    3 -> {
                                        viewModel.setSelectedLineId("all")
                                        viewModel.setPaymentFilter(PaymentFilter.ALL)
                                    }
                                }
                            },
                            onOpenCashFlow = {
                                selectedBottomTab = 3
                                viewModel.setSelectedLineId("all")
                                viewModel.setShowCashFlowModal(false)
                            }
                        )
                    }
                ) { innerPadding ->
                val preRenewedCount = remember(activeSubscribers) { activeSubscribers.count { it.isPreRenewed } }
                val unpaidSubsList = remember(activeSubscribers) { activeSubscribers.filter { !it.paid } }
                val totalUnpaidHomeAmount = remember(unpaidSubsList) { unpaidSubsList.sumOf { it.unpaidAmount } }
                val dueProfilesCount = remember(weGoldProfiles, nowMillis) {
                    weGoldProfiles.count { WeGoldProfileStore.isDueOrOverdue(it, nowMillis) }
                }
                val totalReportCount = dueProfilesCount + unpaidSubsList.size
                val totalCollectedAmount = remember(activeSubscribers) {
                    activeSubscribers.sumOf { it.collectedAmount }
                }
                val totalExpectedAmount = remember(activeSubscribers) {
                    activeSubscribers.sumOf { it.totalExpectedWithNextMonth }
                }

                LazyColumn(
                    state = listState,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .testTag("subscribers_lazy_column"),
                    contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 10.dp, bottom = 140.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (isSpecificLineSelected) {
                        // =========================================================
                        // وضع التركيز الكامل: يظهر فقط الخط الذي ضغط عليه المستخدم!
                        // =========================================================
                        val selectedLine = uiState.lines.find { it.id == uiState.selectedLineId }
                            ?: RouterLine(
                                id = uiState.selectedLineId,
                                name = "خط محدد",
                                quota = 100,
                                cost = 1000,
                                renewalDay = uiState.dayFilter ?: 1
                            )
                        val allLineSubs = activeSubscribers.filter { sub ->
                            sub.lineId == selectedLine.id ||
                                sub.lineId.trim() == selectedLine.id.trim() ||
                                sub.lineId.trim() == selectedLine.name.trim()
                        }
                        val lineFilteredSubs = allLineSubs.filter { sub ->
                            val statusMatch = when (uiState.paymentFilter) {
                                PaymentFilter.ALL -> true
                                PaymentFilter.PAID -> sub.paid
                                PaymentFilter.UNPAID -> !sub.paid
                                PaymentFilter.OVERDUE_TWO_MONTHS -> sub.isTwoMonthsOrMoreOverdue(nowMillis)
                                PaymentFilter.PAID_NEXT_MONTH -> sub.isPreRenewed
                                PaymentFilter.VIP -> sub.labelColor.contains("vip", ignoreCase = true) ||
                                    sub.labelColor.contains("مميز", ignoreCase = true) ||
                                    sub.notes.contains("مميز", ignoreCase = true) ||
                                    sub.notes.contains("vip", ignoreCase = true)
                                PaymentFilter.EXPIRING_SOON -> {
                                    val daysLeft = ReminderScheduler.calculateDaysUntilRenewal(selectedLine.renewalDay, nowMillis)
                                    daysLeft in 0..3 || sub.reminderEnabled
                                }
                            }
                            val query = uiState.searchQuery.trim().lowercase()
                            val queryMatch = if (query.isEmpty()) {
                                true
                            } else {
                                sub.name.lowercase().contains(query) ||
                                    sub.phone.lowercase().contains(query) ||
                                    sub.subscriptionNumber.lowercase().contains(query) ||
                                    sub.notes.lowercase().contains(query)
                            }
                            statusMatch && queryMatch
                        }

                        item(key = "selected_line_back_header_${selectedLine.id}") {
                            BankingSectionHeader(
                                title = selectedLine.name,
                                subtitle = "تجديد يوم ${selectedLine.renewalDay} • ${allLineSubs.size} مشترك • ${selectedLine.totalQuota} GB",
                                actionLabel = "+ مشترك",
                                onActionClick = { viewModel.openAddSubscriberModal() },
                                onBackClick = { viewModel.setSelectedLineId("all") },
                                backLabel = "رجوع",
                                canUndo = uiState.canUndo,
                                canRedo = uiState.canRedo,
                                lastUndoLabel = uiState.lastUndoLabel,
                                lastRedoLabel = uiState.lastRedoLabel,
                                isEnglish = isEnglish,
                                onUndo = { viewModel.undo(context) },
                                onRedo = { viewModel.redo(context) }
                            )
                        }

                        item(key = "selected_line_view_${selectedLine.id}") {
                            RouterLineGroupCard(
                                line = selectedLine,
                                packageGroup = null,
                                subscribers = lineFilteredSubs,
                                allLineSubscribers = allLineSubs,
                                settings = uiState.settings,
                                nowMillis = nowMillis,
                                highlightedSubscriberId = highlightedSubscriberId,
                                searchQuery = uiState.searchQuery,
                                onSearchChange = { viewModel.setSearchQuery(it) },
                                paymentFilter = uiState.paymentFilter,
                                onPaymentFilterChange = { viewModel.setPaymentFilter(it) },
                                sortBy = uiState.sortBy,
                                sortDirection = uiState.sortDirection,
                                onSortByChange = { viewModel.setSortBy(it, context) },
                                onToggleSortDirection = { viewModel.toggleSortDirection(context) },
                                onEditLine = { viewModel.openEditLineModal(selectedLine) },
                                onAddExtraPackageLine = { extraPackageTargetLine = selectedLine },
                                onTogglePaid = { sub ->
                                    togglePaidWithUndoToast(sub)
                                },
                                onCopyPhoneSubscriber = copyPhoneAction,
                                onEditSubscriber = { sub ->
                                    viewModel.openEditSubscriberModal(sub)
                                },
                                onOpenQuickProfile = { sub ->
                                    quickProfileTargetSubscriber = sub
                                },
                                onAddExtraPackageSubscriber = { sub ->
                                    extraPackageTargetSubscriber = sub
                                },
                                onPostponeSubscriber = { sub ->
                                    viewModel.postponeSubscriberPayment(context, sub.id)
                                },
                                onToggleTwoMonthsOverdueSubscriber = { sub ->
                                    viewModel.toggleSubscriberTwoMonthsOverdue(context, sub.id)
                                },
                                onRolloverOverdueSubscriber = { sub, mode, extraP, extraQ ->
                                    viewModel.rolloverOverdueSubscriber(context, sub.id, mode, extraP, extraQ)
                                },
                                onEarlyRenewSubscriber = { sub ->
                                    viewModel.toggleSubscriberEarlyRenewalForNextMonth(context, sub.id)
                                },
                                onArchiveSubscriber = { sub ->
                                    viewModel.archiveSubscriber(context, sub)
                                },
                                onDeleteSubscriber = { sub ->
                                    viewModel.requestDeleteSubscriber(context, sub)
                                }
                            )
                        }
                    } else {
                        when (selectedBottomTab) {
                            // =========================================================
                            // 0. الصفحة الرئيسية (واجهة بنكية راقية ومختصرة)
                            // =========================================================
                            0 -> {
                                item(key = "scrollable_top_header_section") {
                                    TopAppBarSection(
                                        unpaidCount = unpaidSubsList.size,
                                        isSignedIn = uiState.currentUserId.isNotBlank(),
                                        userEmailOrPhone = uiState.userEmail.ifBlank { uiState.userPhone },
                                        language = uiState.settings.language,
                                        isBiometricEnabled = uiState.settings.isBiometricEnabled,
                                        canUndo = uiState.canUndo,
                                        canRedo = uiState.canRedo,
                                        lastUndoLabel = uiState.lastUndoLabel,
                                        lastRedoLabel = uiState.lastRedoLabel,
                                        onUndo = { viewModel.undo(context) },
                                        onRedo = { viewModel.redo(context) },
                                        onOpenSettings = { viewModel.setShowSettingsModal(true) },
                                        onOpenUnpaidBroadcast = { viewModel.setShowUnpaidBroadcastModal(true) },
                                        onOpenAddSubscriber = { viewModel.openAddSubscriberModal() },
                                        onOpenAddLine = { viewModel.openAddLineModal() },
                                        onOpenCloudAccount = { viewModel.setShowCloudAccountModal(true) },
                                        onOpenCalculator = { showCalculatorModal = true },
                                        onToggleLanguage = {
                                            val newLang = if (uiState.settings.language == "en") "ar" else "en"
                                            viewModel.setLanguage(context, newLang)
                                        },
                                        onOpenNewProfile = { showWeGoldProfileModal = true },
                                        onOpenRenewalReport = {
                                            if (totalReportCount > 0) {
                                                showWeGoldRenewalReportModal = true
                                            } else {
                                                viewModel.showToast("لا يوجد مشتركون مستحقون للتجديد في الوقت الحالي.")
                                            }
                                        },
                                        onOpenWebView = { viewModel.toggleWebViewMode(true) },
                                        onOpenActivityLog = { viewModel.setShowActivityLogModal(true) },
                                        nowMillis = nowMillis,
                                        onSyncRealTime = { viewModel.syncRealTimeAndSchedules(context, true) }
                                    )
                                }

                                if (uiState.cycleAlertBanner.isNotBlank()) {
                                    item(key = "cycle_start_alert_banner") {
                                        Surface(
                                            color = if (isLightThemeMode) Color(0xFFFEF3C7) else Slate900,
                                            shape = RoundedCornerShape(16.dp),
                                            border = BorderStroke(
                                                1.dp,
                                                if (isLightThemeMode) Color(0xFFFDE68A) else Amber500.copy(alpha = 0.4f)
                                            ),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .testTag("cycle_start_alert_banner")
                                        ) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Text(
                                                    text = uiState.cycleAlertBanner,
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = PrimaryTextColor,
                                                    maxLines = 2,
                                                    overflow = TextOverflow.Ellipsis,
                                                    modifier = Modifier.weight(1f)
                                                )
                                                Surface(
                                                    onClick = { viewModel.reopenLatestCycleReport(context) },
                                                    color = PrimaryAccent,
                                                    shape = RoundedCornerShape(50),
                                                    modifier = Modifier.testTag("btn_open_cycle_report_from_banner")
                                                ) {
                                                    Text(
                                                        text = "التقرير",
                                                        fontSize = 11.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        color = Color.White,
                                                        maxLines = 1,
                                                        softWrap = false,
                                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                                    )
                                                }
                                                Surface(
                                                    onClick = { viewModel.dismissCycleAlertBanner(context) },
                                                    color = Slate800,
                                                    shape = CircleShape,
                                                    modifier = Modifier
                                                        .size(28.dp)
                                                        .testTag("btn_dismiss_cycle_alert_banner")
                                                ) {
                                                    Box(contentAlignment = Alignment.Center) {
                                                        Icon(
                                                            imageVector = Icons.Default.Close,
                                                            contentDescription = "إغلاق التنبيه",
                                                            tint = Slate400,
                                                            modifier = Modifier.size(14.dp)
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                // بطاقة التحصيل الرئيسية وتنبيه موعد التجديد
                                item(key = "home_hero_collection_kpi_card") {
                                    HeroCollectionKpiCard(
                                        paidCount = activeSubscribers.count { it.paid },
                                        totalCount = activeSubscribers.size,
                                        collectedAmount = totalCollectedAmount,
                                        expectedAmount = totalExpectedAmount,
                                        nowMillis = nowMillis,
                                        onClickAlert = { groupDay ->
                                            viewModel.setSelectedLineId("all")
                                            viewModel.setDayFilter(groupDay)
                                        },
                                        onRenewGroupCycle = { groupDay ->
                                            viewModel.runGroupCycleRenewalAndReport(context, groupDay, isAutomatic = false)
                                        }
                                    )
                                }

                                // 4 اختصارات كبيرة: إضافة مشترك، إضافة خط، دفع الشهر، الأرشيف
                                item(key = "banking_quick_actions_dock") {
                                    BankingQuickActionsDock(
                                        preRenewedCount = preRenewedCount,
                                        archivedCount = archivedSubscribers.size,
                                        onAddSubscriber = { viewModel.openAddSubscriberModal() },
                                        onAddLine = { viewModel.openAddLineModal() },
                                        onOpenEarlyRenewal = { viewModel.setShowEarlyRenewalRolloverModal(true) },
                                        onOpenArchived = { viewModel.setShowArchivedSubscribersModal(true) }
                                    )
                                }

                                item(key = "home_renewal_day_groups") {
                                    RenewalDayGroupsSection(
                                        lines = uiState.lines,
                                        subscribers = activeSubscribers,
                                        packageGroups = uiState.settings.packageGroups,
                                        selectedLineId = uiState.selectedLineId,
                                        selectedDayFilter = uiState.dayFilter,
                                        onSelectLineId = { viewModel.setSelectedLineId(it) },
                                        onSelectDayFilter = { day ->
                                            viewModel.setSelectedLineId("all")
                                            viewModel.setDayFilter(day)
                                        },
                                        onAddExtraPackageToLine = { line ->
                                            extraPackageTargetLine = line
                                        },
                                        onRenewGroupCycle = { groupDay ->
                                            viewModel.runGroupCycleRenewalAndReport(context, groupDay, isAutomatic = false)
                                        },
                                        onOpenAddLine = { viewModel.openAddLineModal() },
                                        showEmptyLineCard = false,
                                        nowMillis = nowMillis
                                    )
                                }

                                if (unpaidSubsList.isNotEmpty()) {
                                    item(key = "home_compact_overdue_banner") {
                                        Surface(
                                            onClick = {
                                                showWeGoldRenewalReportModal = true
                                            },
                                            color = if (isLightThemeMode) Color(0xFFFFF1F2) else Rose950.copy(alpha = 0.55f),
                                            shape = RoundedCornerShape(16.dp),
                                            border = BorderStroke(1.dp, Rose500.copy(alpha = 0.25f)),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .testTag("home_compact_overdue_summary_card")
                                        ) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Text(
                                                    text = "متأخرات الشهر: ${unpaidSubsList.size} مشترك • ${fmt(totalUnpaidHomeAmount)} ج.م",
                                                    fontSize = 13.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = PrimaryTextColor,
                                                    style = TextStyle(fontFeatureSettings = "tnum"),
                                                    maxLines = 1,
                                                    softWrap = false,
                                                    overflow = TextOverflow.Ellipsis,
                                                    modifier = Modifier
                                                        .weight(1f)
                                                        .padding(end = 8.dp)
                                                )

                                                Box(
                                                    modifier = Modifier
                                                        .clip(RoundedCornerShape(50))
                                                        .background(PrimaryAccent)
                                                        .clickable {
                                                            selectedBottomTab = 2
                                                            viewModel.setSelectedLineId("all")
                                                            viewModel.setPaymentFilter(PaymentFilter.UNPAID)
                                                        }
                                                        .padding(horizontal = 18.dp, vertical = 7.dp),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Text(
                                                        text = "عرض",
                                                        fontSize = 12.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        color = Color.White,
                                                        maxLines = 1,
                                                        softWrap = false
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }

                                item(key = "home_compact_search") {
                                    CompactHomeSubscriberSearchSection(
                                        searchQuery = uiState.searchQuery,
                                        onSearchChange = { viewModel.setSearchQuery(it) },
                                        paymentFilter = uiState.paymentFilter,
                                        onPaymentFilterChange = { viewModel.setPaymentFilter(it) },
                                        sortBy = uiState.sortBy,
                                        sortDirection = uiState.sortDirection,
                                        onSortByChange = { viewModel.setSortBy(it, context) },
                                        onToggleSortDirection = { viewModel.toggleSortDirection(context) },
                                        subscribers = activeSubscribers,
                                        lines = uiState.lines,
                                        settings = uiState.settings,
                                        onTogglePaid = { sub ->
                                            togglePaidWithUndoToast(sub)
                                        },
                                        onCopyPhoneSubscriber = copyPhoneAction,
                                        onEditSubscriber = { sub ->
                                            viewModel.openEditSubscriberModal(sub)
                                        },
                                        onOpenQuickProfile = { sub ->
                                            quickProfileTargetSubscriber = sub
                                        },
                                        onAddExtraPackageSubscriber = { sub ->
                                            extraPackageTargetSubscriber = sub
                                        },
                                        onPostponeSubscriber = { sub ->
                                            viewModel.postponeSubscriberPayment(context, sub.id)
                                        },
                                        onToggleTwoMonthsOverdueSubscriber = { sub ->
                                            viewModel.toggleSubscriberTwoMonthsOverdue(context, sub.id)
                                        },
                                        onRolloverOverdueSubscriber = { sub, mode, extraP, extraQ ->
                                            viewModel.rolloverOverdueSubscriber(context, sub.id, mode, extraP, extraQ)
                                        },
                                        onOpenSubscriberLine = { lineId ->
                                            highlightedSubscriberId = null
                                            viewModel.setSearchQuery("")
                                            viewModel.setPaymentFilter(PaymentFilter.ALL)
                                            selectedBottomTab = 0
                                            viewModel.setSelectedLineId(lineId)
                                        },
                                        onOpenSubscriberInGroup = { sub, lineId ->
                                            highlightedSubscriberId = sub.id
                                            viewModel.setSearchQuery("")
                                            viewModel.setPaymentFilter(PaymentFilter.ALL)
                                            selectedBottomTab = 0
                                            viewModel.setSelectedLineId(lineId)
                                        }
                                    )
                                }

                                if (uiState.lines.isEmpty() && uiState.subscribers.isEmpty()) {
                                    item(key = "empty_state_guide") {
                                        Surface(
                                            color = Slate900,
                                            shape = RoundedCornerShape(20.dp),
                                            border = BorderStroke(1.dp, BankingHairline),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(horizontal = 20.dp, vertical = 26.dp),
                                                horizontalAlignment = Alignment.CenterHorizontally,
                                                verticalArrangement = Arrangement.spacedBy(12.dp)
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(56.dp)
                                                        .background(PrimaryAccentSoft, RoundedCornerShape(16.dp)),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Outlined.Router,
                                                        contentDescription = null,
                                                        tint = PrimaryAccent,
                                                        modifier = Modifier.size(26.dp)
                                                    )
                                                }
                                                Text(
                                                    text = "ابدأ بإعداد شبكتك",
                                                    fontSize = 17.sp,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    color = PrimaryTextColor
                                                )
                                                Text(
                                                    text = "أضف أول خط راوتر أساسي ثم أضف المشتركين، والأرباح والجيجات بتتحسب تلقائيًا.",
                                                    fontSize = 12.sp,
                                                    color = Slate400,
                                                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                                                )
                                                Button(
                                                    onClick = { viewModel.openAddLineModal() },
                                                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryAccent),
                                                    shape = RoundedCornerShape(12.dp),
                                                    contentPadding = PaddingValues(horizontal = 24.dp, vertical = 10.dp)
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Default.Add,
                                                        contentDescription = null,
                                                        tint = Color.White,
                                                        modifier = Modifier.size(16.dp)
                                                    )
                                                    Spacer(modifier = Modifier.width(6.dp))
                                                    Text(
                                                        text = "إضافة خط",
                                                        color = Color.White,
                                                        fontWeight = FontWeight.Bold,
                                                        fontSize = 14.sp
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            // =========================================================
                            // 1. تبويب الخطوط والباقات فقط
                            // =========================================================
                            1 -> {
                                item(key = "lines_tab_header") {
                                    BankingSectionHeader(
                                        title = "الخطوط والباقات",
                                        subtitle = "${uiState.lines.size} خطوط أساسية • جروبات التجديد",
                                        actionLabel = "+ خط جديد",
                                        onActionClick = { viewModel.openAddLineModal() },
                                        onBackClick = {
                                            selectedBottomTab = 0
                                            viewModel.setPaymentFilter(PaymentFilter.ALL)
                                        },
                                        backLabel = "الرئيسية",
                                        canUndo = uiState.canUndo,
                                        canRedo = uiState.canRedo,
                                        lastUndoLabel = uiState.lastUndoLabel,
                                        lastRedoLabel = uiState.lastRedoLabel,
                                        isEnglish = isEnglish,
                                        onUndo = { viewModel.undo(context) },
                                        onRedo = { viewModel.redo(context) }
                                    )
                                }
                                item(key = "lines_tab_groups_section") {
                                    RenewalDayGroupsSection(
                                        lines = uiState.lines,
                                        subscribers = activeSubscribers,
                                        packageGroups = uiState.settings.packageGroups,
                                        selectedLineId = uiState.selectedLineId,
                                        selectedDayFilter = uiState.dayFilter,
                                        onSelectLineId = { viewModel.setSelectedLineId(it) },
                                        onSelectDayFilter = { day ->
                                            viewModel.setSelectedLineId("all")
                                            viewModel.setDayFilter(day)
                                        },
                                        onAddExtraPackageToLine = { line ->
                                            extraPackageTargetLine = line
                                        },
                                        onRenewGroupCycle = { groupDay ->
                                            viewModel.runGroupCycleRenewalAndReport(context, groupDay, isAutomatic = false)
                                        },
                                        onOpenAddLine = { viewModel.openAddLineModal() },
                                        showEmptyLineCard = true,
                                        nowMillis = nowMillis
                                    )
                                }
                            }

                            // =========================================================
                            // 2. تبويب المتأخرين فقط (بنفس تصميم Apple Wallet & Revolut المرفق)
                            // =========================================================
                            2 -> {
                                item(key = "unpaid_tab_list") {
                                    HomeAllPackagesUnpaidSection(
                                        subscribers = uiState.subscribers.filter { !it.isArchived },
                                        lines = uiState.lines,
                                        packageGroups = uiState.settings.packageGroups,
                                        settings = uiState.settings,
                                        userEmailOrPhone = uiState.userEmail.ifBlank { uiState.userPhone },
                                        canUndo = uiState.canUndo,
                                        onUndo = { viewModel.undo(context) },
                                        onOpenSettings = { viewModel.setShowSettingsModal(true) },
                                        onTogglePaid = { subId ->
                                            val targetSub = activeSubscribers.find { it.id == subId }
                                            if (targetSub != null) {
                                                togglePaidWithUndoToast(targetSub)
                                            } else {
                                                viewModel.toggleSubscriberPaid(context, subId)
                                            }
                                        },
                                        onCopyPhone = copyPhoneAction,
                                        onEditSubscriber = { sub ->
                                            viewModel.openEditSubscriberModal(sub)
                                        },
                                        onOpenQuickProfile = { sub ->
                                            quickProfileTargetSubscriber = sub
                                        },
                                        onAddExtraPackage = { sub ->
                                            extraPackageTargetSubscriber = sub
                                        },
                                        onPostponePayment = { sub ->
                                            viewModel.postponeSubscriberPayment(context, sub.id)
                                        },
                                        onToggleTwoMonthsOverdue = { sub ->
                                            viewModel.toggleSubscriberTwoMonthsOverdue(context, sub.id)
                                        },
                                        onRolloverOverdue = { subId, mode, extraP, extraQ ->
                                            viewModel.rolloverOverdueSubscriber(context, subId, mode, extraP, extraQ)
                                        },
                                        onCopyUnpaidList = copyUnpaidAction,
                                        onOpenUnpaidBroadcast = {
                                            viewModel.setShowUnpaidBroadcastModal(true)
                                        },
                                        onOpenSubscriberLine = { lineId ->
                                            viewModel.setSearchQuery("")
                                            viewModel.setPaymentFilter(PaymentFilter.ALL)
                                            selectedBottomTab = 0
                                            viewModel.setSelectedLineId(lineId)
                                        },
                                        sortBy = uiState.sortBy,
                                        sortDirection = uiState.sortDirection,
                                        onSortByChange = { viewModel.setSortBy(it, context) },
                                        onToggleSortDirection = { viewModel.toggleSortDirection(context) },
                                        nowMillis = nowMillis
                                    )
                                }
                            }

                            // =========================================================
                            // 3. تبويب الميزانية والمحفظة والأرباح + الرسوم البيانية الذكية
                            // =========================================================
                            3 -> {
                                item(key = "budget_tab_header") {
                                    BankingSectionHeader(
                                        title = "الميزانية",
                                        subtitle = "الأرباح الشهرية والتدفق المالي",
                                        actionLabel = "دفع الشهر الجديد",
                                        onActionClick = { viewModel.setShowEarlyRenewalRolloverModal(true) },
                                        onBackClick = {
                                            selectedBottomTab = 0
                                            viewModel.setPaymentFilter(PaymentFilter.ALL)
                                        },
                                        backLabel = "الرئيسية",
                                        canUndo = uiState.canUndo,
                                        canRedo = uiState.canRedo,
                                        lastUndoLabel = uiState.lastUndoLabel,
                                        lastRedoLabel = uiState.lastRedoLabel,
                                        isEnglish = isEnglish,
                                        onUndo = { viewModel.undo(context) },
                                        onRedo = { viewModel.redo(context) }
                                    )
                                }
                                item(key = "budget_tab_cash_flow_body") {
                                    CashFlowDashboardBody(
                                        lines = uiState.lines,
                                        subscribers = activeSubscribers,
                                        onSelectLine = { lineId ->
                                            viewModel.setSelectedLineId(lineId)
                                        },
                                        interactiveChartsContent = {
                                            MonthlyExpensesAndCollectionsChartSection(
                                                lines = uiState.lines,
                                                subscribers = activeSubscribers,
                                                paymentFilter = uiState.paymentFilter,
                                                onPaymentFilterChange = { viewModel.setPaymentFilter(it) }
                                            )
                                        }
                                    )
                                }
                            }
                        }
                    }

                    // حقوق التصميم — سطر واحد أنيق وواضح كما في التصميم المرفق
                    item(key = "designer_copyright_footer") {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp, bottom = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "We Gold • تصميم إبراهيم صبحي • جميع الحقوق محفوظة ©",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }

                    // سماحية إضافية للسكرول في نهاية الشاشة لضمان ظهور كافة العناصر بوضوح تام فوق شريط التنقل العائم
                    item(key = "bottom_scroll_allowance_spacer") {
                        Spacer(modifier = Modifier.height(110.dp))
                    }
                }
                }

                // شريط تنبيه سفلي (Toast) لمدة 4 ثوانٍ مع زر "تراجع" عند تأكيد السداد
                AnimatedVisibility(
                    visible = undoToastSubscriberName != null,
                    enter = slideInVertically(initialOffsetY = { it }),
                    exit = slideOutVertically(targetOffsetY = { it }),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(horizontal = 16.dp, vertical = 92.dp)
                ) {
                    Surface(
                        color = Slate900,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, Gold500.copy(alpha = 0.55f)),
                        shadowElevation = 10.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("payment_undo_toast_bar")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(26.dp)
                                        .background(Emerald500.copy(alpha = 0.2f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = Emerald400,
                                        modifier = Modifier.size(15.dp)
                                    )
                                }
                                Text(
                                    text = "تم تأكيد سداد ${undoToastSubscriberName.orEmpty()} بنجاح",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryTextColor,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Surface(
                                onClick = {
                                    viewModel.undo(context)
                                    undoToastSubscriberName = null
                                },
                                color = Gold500.copy(alpha = 0.18f),
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, Gold500),
                                modifier = Modifier.testTag("btn_toast_undo_payment")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.Undo,
                                        contentDescription = "تراجع",
                                        tint = Gold400,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = "تراجع",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Gold400,
                                        maxLines = 1,
                                        softWrap = false
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // تمت إزالة نافذة التقويم بالكامل بناءً على طلب المستخدم

        // نافذة قائمة المشتركين المؤرشفين مع إمكانية استعادتهم
        if (uiState.showArchivedSubscribersModal) {
            ArchivedSubscribersModal(
                archivedSubscribers = uiState.subscribers.filter { it.isArchived },
                lines = uiState.lines,
                onRestoreSubscriber = { sub -> viewModel.restoreArchivedSubscriber(context, sub) },
                onPermanentDeleteSubscriber = { sub -> viewModel.requestDeleteSubscriber(context, sub) },
                onDismiss = { viewModel.setShowArchivedSubscribersModal(false) }
            )
        }

        // نافذة التجديد المبكر قبل بداية الشهر وترحيل الفلوس والباقات للشهر الجديد
        if (uiState.showEarlyRenewalRolloverModal) {
            EarlyRenewalAndRolloverModal(
                subscribers = uiState.subscribers.filter { !it.isArchived },
                lines = uiState.lines,
                settings = uiState.settings,
                onToggleEarlyRenewal = { sub ->
                    viewModel.toggleSubscriberEarlyRenewalForNextMonth(context, sub.id)
                },
                onExecuteRollover = { targetGroupDay, clearExtra ->
                    viewModel.executeNewMonthRollover(context, targetGroupDay, clearExtra)
                },
                onCopyPhoneSubscriber = copyPhoneAction,
                onDismiss = { viewModel.setShowEarlyRenewalRolloverModal(false) },
                nowMillis = nowMillis
            )
        }

        // Modals
        if (uiState.showMsgSettingsModal) {
            MessageSettingsModal(
                settings = uiState.settings,
                onDismiss = { viewModel.setShowMsgSettingsModal(false) },
                onSave = { num, instapay, owner, remTpl, renTpl, paidTpl, pre48Tpl, closeModal, customToast ->
                    viewModel.saveSettings(
                        context = context,
                        cashNumber = num,
                        instapayAccount = instapay,
                        cashOwnerName = owner,
                        msgTemplate = remTpl,
                        renewalConfirmationTemplate = renTpl,
                        paymentConfirmationTemplate = paidTpl,
                        preRenewal48hTemplate = pre48Tpl,
                        closeModal = closeModal,
                        customToast = customToast
                    )
                }
            )
        }

        if (uiState.showUnpaidBroadcastModal) {
            UnpaidBroadcastModal(
                unpaidSubscribers = uiState.subscribers.filter { !it.paid && !it.isArchived },
                lines = uiState.lines,
                settings = uiState.settings,
                onDismiss = { viewModel.setShowUnpaidBroadcastModal(false) },
                onCopyPhone = copyPhoneAction,
                onTogglePaid = { sub ->
                    viewModel.toggleSubscriberPaid(context, sub.id)
                },
                onCopyUnpaidList = copyUnpaidAction
            )
        }

        if (uiState.showSubscriberModal) {
            SubscriberFormModal(
                editingSubscriber = uiState.editingSubscriber,
                lines = uiState.lines,
                onDismiss = { viewModel.closeSubscriberModal() },
                onSave = { id, name, subscriptionNumber, phone, lineId, quota, price, renewalDay, paid, notes, reminderEnabled, labelColor, quotaCategory, isPaidForNextMonth, nextMonthAdvanceAmount, overdueMonthsCount, paymentHistory ->
                    viewModel.saveSubscriber(
                        context = context,
                        existingId = id,
                        name = name,
                        phone = phone,
                        lineId = lineId,
                        quota = quota,
                        price = price,
                        renewalDay = renewalDay,
                        paid = paid,
                        notes = notes,
                        reminderEnabled = reminderEnabled,
                        labelColor = labelColor,
                        quotaCategory = quotaCategory,
                        isPreRenewedForNextMonth = isPaidForNextMonth,
                        preRenewedAmountInput = nextMonthAdvanceAmount,
                        overdueMonthsCountInput = overdueMonthsCount,
                        paymentHistoryOverride = paymentHistory,
                        subscriptionNumber = subscriptionNumber
                    )
                }
            )
        }

        if (uiState.showLineModal) {
            LineFormModal(
                editingLine = uiState.editingLine,
                subscribers = uiState.subscribers,
                packageGroups = uiState.settings.packageGroups,
                onDismiss = { viewModel.closeLineModal() },
                onSave = { id, name, quota, cost, renewalDay, packageGroupId ->
                    viewModel.saveLine(
                        context = context,
                        existingId = id,
                        name = name,
                        quota = quota,
                        cost = cost,
                        renewalDay = renewalDay,
                        packageGroupId = packageGroupId
                    )
                },
                onDeleteLine = { line ->
                    viewModel.requestDeleteLine(context, line)
                }
            )
        }

        if (uiState.showApkCodeGuideModal) {
            ApkAndCodeGuideModal(
                onDismiss = { viewModel.setShowApkCodeGuideModal(false) },
                onSwitchToWebView = { viewModel.toggleWebViewMode(true) }
            )
        }

        if (uiState.showBackupRestoreModal) {
            BackupRestoreModal(
                linesCount = uiState.lines.size,
                subscribersCount = uiState.subscribers.size,
                paidCount = uiState.subscribers.count { it.paid },
                onExportJsonString = { viewModel.exportBackupJson() },
                onImportJsonString = { json -> viewModel.importBackupJson(context, json) },
                onDismiss = { viewModel.setShowBackupRestoreModal(false) }
            )
        }

        if (uiState.showCloudAccountModal) {
            CloudAccountModal(
                isSignedIn = uiState.currentUserId.isNotBlank(),
                userEmail = uiState.userEmail,
                userDisplayName = uiState.userDisplayName,
                userPhone = uiState.userPhone,
                isSyncing = uiState.isCloudSyncing,
                lastSyncStatus = uiState.lastCloudSyncStatus,
                linesCount = uiState.lines.size,
                subscribersCount = uiState.subscribers.size,
                onUpdatePhone = { newPhone -> viewModel.updateAccountPhone(context, newPhone) },
                onBackupNow = { viewModel.backupToCloudNow(context) },
                onRestoreNow = { viewModel.restoreFromCloudNow(context) },
                onImportBackupJson = { json -> viewModel.importBackupJson(context, json) },
                onOpenJsonBackupModal = { viewModel.setShowBackupRestoreModal(true) },
                onSignOut = {
                    viewModel.setShowCloudAccountModal(false)
                    onSignOut()
                },
                onDismiss = { viewModel.setShowCloudAccountModal(false) }
            )
        }

        // Extra Package Modal for Subscriber
        extraPackageTargetSubscriber?.let { sub ->
            ExtraPackageModal(
                title = "إضافة باقة إضافية للمشترك: ${sub.name}",
                subtitle = "الباقة الأساسية الحالية: ${sub.quota} GB بسعر ${sub.price} ج.م",
                initialExtraQuota = sub.extraQuota,
                initialExtraPrice = sub.extraPrice,
                priceLabel = "سعر الباقة الإضافية للمشترك (تحدده بنفسك ج.م):",
                isSubscriber = true,
                onDismiss = { extraPackageTargetSubscriber = null },
                onSave = { extraGb, extraPrice, markUnpaid ->
                    viewModel.updateSubscriberExtraPackage(
                        context = context,
                        subscriberId = sub.id,
                        extraQuota = extraGb,
                        extraPrice = extraPrice,
                        markUnpaidIfAdded = markUnpaid
                    )
                    extraPackageTargetSubscriber = null
                }
            )
        }

        // Extra Package Modal for Router Line
        extraPackageTargetLine?.let { line ->
            ExtraPackageModal(
                title = "إضافة باقة إضافية للخط: ${line.name}",
                subtitle = "سعة الخط الأساسية: ${line.quota} GB بتكلفة ${line.cost} ج.م",
                initialExtraQuota = line.extraQuota,
                initialExtraPrice = line.extraCost,
                priceLabel = "سعر / تكلفة الباقة الإضافية للخط (تحدده بنفسك ج.م):",
                isSubscriber = false,
                onDismiss = { extraPackageTargetLine = null },
                onSave = { extraGb, extraCost, _ ->
                    viewModel.updateLineExtraPackage(
                        context = context,
                        lineId = line.id,
                        extraQuota = extraGb,
                        extraCost = extraCost
                    )
                    extraPackageTargetLine = null
                }
            )
        }

        if (uiState.showActivityLogModal) {
            ActivityLogModal(
                activityLogs = uiState.activityLogs,
                isEnglish = isEnglish,
                onClearLogs = { viewModel.clearActivityLogs(context) },
                onDismiss = { viewModel.setShowActivityLogModal(false) }
            )
        }

        if (uiState.showSettingsModal) {
            SettingsModal(
                settings = uiState.settings,
                isSignedIn = uiState.currentUserId.isNotBlank(),
                userEmailOrPhone = uiState.userEmail.ifBlank { uiState.userPhone },
                onDismiss = { viewModel.setShowSettingsModal(false) },
                onToggleReadOnlyMode = { viewModel.setReadOnlyMode(context, !uiState.settings.isReadOnlyMode) },
                onToggleAutoCloudBackup = { viewModel.setAutoCloudBackupEnabled(context, !uiState.settings.isAutoCloudBackupEnabled) },
                onToggleBiometric = {
                    val targetState = !uiState.settings.isBiometricEnabled
                    viewModel.setBiometricEnabled(context, targetState)
                },
                onToggleLanguage = {
                    val newLang = if (uiState.settings.language == "en") "ar" else "en"
                    viewModel.setLanguage(context, newLang)
                },
                onOpenMsgSettings = {
                    viewModel.setShowSettingsModal(false)
                    viewModel.setShowMsgSettingsModal(true)
                },
                onSaveWhatsAppTemplate = { newTemplate ->
                    viewModel.saveSettings(
                        context = context,
                        cashNumber = uiState.settings.cashNumber,
                        instapayAccount = uiState.settings.instapayAccount,
                        cashOwnerName = uiState.settings.cashOwnerName,
                        msgTemplate = newTemplate,
                        renewalConfirmationTemplate = uiState.settings.renewalConfirmationTemplate,
                        paymentConfirmationTemplate = uiState.settings.paymentConfirmationTemplate,
                        preRenewal48hTemplate = uiState.settings.preRenewal48hTemplate,
                        closeModal = false,
                        customToast = "✅ تم حفظ قالب رسالة الواتساب بنجاح!"
                    )
                },
                onOpenActivityLog = {
                    viewModel.setShowSettingsModal(false)
                    viewModel.setShowActivityLogModal(true)
                },
                onOpenCloudAccount = {
                    viewModel.setShowSettingsModal(false)
                    viewModel.setShowCloudAccountModal(true)
                },
                onOpenBackupRestore = {
                    viewModel.setShowSettingsModal(false)
                    viewModel.setShowBackupRestoreModal(true)
                },
                onClearAllData = {
                    viewModel.setShowSettingsModal(false)
                    viewModel.requestClearAllData(context)
                }
            )
        }

        if (uiState.showCashFlowModal) {
            MonthlyCashFlowModal(
                lines = uiState.lines,
                subscribers = uiState.subscribers,
                onSelectLine = { lineId ->
                    val targetLine = uiState.lines.find { it.id == lineId }
                    if (targetLine != null) {
                        viewModel.setDayFilter(if (targetLine.renewalDay == 1) 1 else 16)
                    }
                    viewModel.setSelectedLineId(lineId)
                },
                onDismiss = { viewModel.setShowCashFlowModal(false) }
            )
        }

        uiState.cycleRenewalReport?.let { report ->
            CycleRenewalReportModal(
                report = report,
                onDismiss = { viewModel.dismissCycleRenewalReport(context) },
                onCopyReport = { reportText ->
                    ExternalIntentHelper.copyToClipboard(
                        context,
                        "تقرير تجديد جروب يوم ${report.groupDay}",
                        reportText
                    )
                    viewModel.showToast("تم نسخ تقرير جروب يوم ${report.groupDay} للحافظة 📋")
                }
            )
        }

        uiState.confirmDialog?.let { dialogState ->
            ConfirmActionModal(
                state = dialogState,
                onDismiss = { viewModel.dismissConfirmDialog() }
            )
        }

        if (showWeGoldProfileModal || quickProfileTargetSubscriber != null) {
            WeGoldSubscriberProfileModal(
                editingSubscriber = quickProfileTargetSubscriber,
                onDismiss = {
                    showWeGoldProfileModal = false
                    quickProfileTargetSubscriber = null
                },
                onSaveNewProfile = { name, subNum, date, whatsapp, overdueMonths, basePrice, extraPrice, includeBase, includeExtra ->
                    val newProfile = WeGoldProfileItem(
                        id = System.currentTimeMillis(),
                        name = name,
                        subNum = subNum,
                        date = date,
                        whatsapp = whatsapp,
                        status = "active",
                        paid = overdueMonths == 0,
                        overdueMonths = overdueMonths,
                        basePrice = basePrice,
                        extraPrice = extraPrice,
                        includeBasePackage = includeBase,
                        includeExtraPackage = includeExtra
                    )
                    val updated = weGoldProfiles + newProfile
                    weGoldProfiles = updated
                    WeGoldProfileStore.save(context, updated)
                    showWeGoldProfileModal = false
                    viewModel.showToast("تم حفظ ملف المشترك ($name) بنجاح!")
                },
                onSaveExistingSubscriber = { sub, updatedName, updatedSubNum, updatedRenewalDay, updatedWhatsapp, isPaid, overdueMonths, basePrice, extraPrice, includeBase, includeExtra, updatedLabelColor ->
                    val finalBasePrice = if (includeBase) basePrice else 0
                    val finalExtraPrice = if (includeExtra) extraPrice else 0
                    val finalPhone = updatedWhatsapp.trim().ifBlank { sub.phone }.ifBlank { updatedSubNum.trim() }
                    viewModel.saveSubscriber(
                        context = context,
                        existingId = sub.id,
                        name = updatedName.ifBlank { sub.name },
                        phone = finalPhone,
                        lineId = sub.lineId,
                        quota = sub.quota,
                        price = finalBasePrice,
                        renewalDay = updatedRenewalDay.coerceIn(1, 31),
                        paid = isPaid,
                        notes = sub.notes,
                        reminderEnabled = sub.reminderEnabled,
                        labelColor = updatedLabelColor,
                        quotaCategory = sub.quotaCategory,
                        isPreRenewedForNextMonth = sub.isPreRenewedForNextMonth,
                        preRenewedAmountInput = sub.preRenewedAmount,
                        overdueMonthsCountInput = overdueMonths,
                        paymentHistoryOverride = sub.paymentHistory,
                        subscriptionNumber = updatedSubNum
                    )
                    if (finalExtraPrice != sub.extraPrice) {
                        viewModel.updateSubscriberExtraPackage(
                            context = context,
                            subscriberId = sub.id,
                            extraQuota = if (includeExtra) sub.extraQuota else 0,
                            extraPrice = finalExtraPrice,
                            markUnpaidIfAdded = !isPaid
                        )
                    }
                    quickProfileTargetSubscriber = null
                    viewModel.showToast("تم حفظ بيانات (${updatedName.ifBlank { sub.name }}) بنجاح ✓")
                },
                onOpenFullSubscriberEditor = { sub ->
                    viewModel.openEditSubscriberModal(sub)
                }
            )
        }

        if (showWeGoldRenewalReportModal) {
            val dueProfiles = remember(weGoldProfiles, nowMillis) {
                weGoldProfiles.filter { WeGoldProfileStore.isDueOrOverdue(it, nowMillis) }
            }
            val unpaidAppSubs = remember(uiState.subscribers) {
                uiState.subscribers.filter { !it.paid && !it.isArchived }
            }
            WeGoldRenewalReportModal(
                weGoldProfiles = dueProfiles,
                appUnpaidSubscribers = unpaidAppSubs,
                onDismiss = { showWeGoldRenewalReportModal = false },
                onMarkWeGoldPaid = { profileId ->
                    val updated = weGoldProfiles.map { item ->
                        if (item.id == profileId) item.copy(paid = true, overdueMonths = 0) else item
                    }
                    weGoldProfiles = updated
                    WeGoldProfileStore.save(context, updated)
                    viewModel.showToast("تم تأكيد السداد وتصفير التأخير ✓")
                    val remainingDue = updated.count { WeGoldProfileStore.isDueOrOverdue(it, nowMillis) }
                    if (remainingDue == 0 && unpaidAppSubs.isEmpty()) {
                        showWeGoldRenewalReportModal = false
                    }
                },
                onMarkAppSubscriberPaid = { sub ->
                    togglePaidWithUndoToast(sub)
                },
                onConfirmMonthlyRenewal = {
                    val rolled = weGoldProfiles.map { item ->
                        val nextDate = WeGoldProfileStore.addOneMonthIsoDate(item.date)
                        val wasDue = WeGoldProfileStore.isDueOrOverdue(item, nowMillis)
                        if (!item.paid) {
                            item.copy(
                                date = nextDate,
                                paid = false,
                                overdueMonths = if (wasDue) item.overdueMonths + 1 else item.overdueMonths
                            )
                        } else {
                            item.copy(
                                date = nextDate,
                                paid = false,
                                overdueMonths = 0
                            )
                        }
                    }
                    weGoldProfiles = rolled
                    WeGoldProfileStore.save(context, rolled)
                    showWeGoldRenewalReportModal = false
                    viewModel.showToast("تم تأكيد تجديد الشهر وترحيل المواعيد للجميع ✓")
                }
            )
        }

        if (showCalculatorModal) {
            WeGoldSubscriptionCalculatorModal(
                subscribers = uiState.subscribers,
                weGoldProfiles = weGoldProfiles,
                onDismiss = { showCalculatorModal = false }
            )
        }
    }
}

@Composable
fun WeGoldBlurredBackground(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Slate950)
    ) {
        if (!isLightThemeMode) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Gold500.copy(alpha = 0.14f),
                            Color.Transparent
                        ),
                        center = Offset(size.width * 0.85f, size.height * 0.06f),
                        radius = size.minDimension * 0.72f
                    ),
                    center = Offset(size.width * 0.85f, size.height * 0.06f),
                    radius = size.minDimension * 0.72f
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Emerald500.copy(alpha = 0.08f),
                            Color.Transparent
                        ),
                        center = Offset(size.width * 0.15f, size.height * 0.75f),
                        radius = size.minDimension * 0.70f
                    ),
                    center = Offset(size.width * 0.15f, size.height * 0.75f),
                    radius = size.minDimension * 0.70f
                )
            }
        }
    }
}

@Composable
private fun TopAppBarSection(
    unpaidCount: Int,
    isSignedIn: Boolean,
    userEmailOrPhone: String,
    language: String,
    isBiometricEnabled: Boolean,
    canUndo: Boolean,
    canRedo: Boolean,
    lastUndoLabel: String,
    lastRedoLabel: String,
    onUndo: () -> Unit,
    onRedo: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenUnpaidBroadcast: () -> Unit,
    onOpenAddSubscriber: () -> Unit,
    onOpenAddLine: () -> Unit,
    onOpenCloudAccount: () -> Unit,
    onOpenCalculator: () -> Unit = {},
    onToggleLanguage: () -> Unit = {},
    onOpenNewProfile: () -> Unit = {},
    onOpenRenewalReport: () -> Unit = {},
    onOpenWebView: () -> Unit = {},
    onOpenActivityLog: () -> Unit = {},
    nowMillis: Long = System.currentTimeMillis(),
    onSyncRealTime: () -> Unit = {}
) {
    val context = LocalContext.current
    val isEnglish = language == "en"
    var showOverflowMenu by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Right in RTL: Indigo rounded-square WE badge + We Gold + connected dot & phone/email
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f)
        ) {
            Surface(
                onClick = onOpenCloudAccount,
                color = PrimaryAccent,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "WE",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = "We Gold",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    color = PrimaryTextColor,
                    maxLines = 1,
                    softWrap = false
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    modifier = Modifier
                        .clickable { onOpenCloudAccount() }
                        .testTag("top_cloud_status_pill")
                ) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .background(Emerald500, CircleShape)
                    )
                    Text(
                        text = "${if (isSignedIn) "متصل" else "متصل"} • ${userEmailOrPhone.ifBlank { "ebrahims180@gmail.com" }}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = Slate400,
                        style = TextStyle(fontFeatureSettings = "tnum"),
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // Left in RTL: only 2 clean white rounded-square buttons (Settings + "...")
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                onClick = onOpenSettings,
                color = Slate900,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, BankingHairline),
                modifier = Modifier
                    .size(40.dp)
                    .testTag("btn_open_settings_modal")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Outlined.Settings,
                        contentDescription = "الإعدادات",
                        tint = PrimaryTextColor,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Box {
                Surface(
                    onClick = { showOverflowMenu = true },
                    color = Slate900,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, BankingHairline),
                    modifier = Modifier
                        .size(40.dp)
                        .testTag("btn_home_more_menu")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.MoreHoriz,
                            contentDescription = "المزيد",
                            tint = PrimaryTextColor,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                DropdownMenu(
                    expanded = showOverflowMenu,
                    onDismissRequest = { showOverflowMenu = false },
                    modifier = Modifier
                        .background(Slate900)
                        .border(1.dp, BankingHairline, RoundedCornerShape(12.dp))
                ) {
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = "حاسبة الاشتراكات",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryTextColor
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Calculate,
                                contentDescription = null,
                                tint = PrimaryAccent,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        onClick = {
                            showOverflowMenu = false
                            onOpenCalculator()
                        },
                        modifier = Modifier.testTag("btn_open_subscription_calculator")
                    )
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = "ملف مشترك جديد",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryTextColor
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.PersonAdd,
                                contentDescription = null,
                                tint = PrimaryAccent,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        onClick = {
                            showOverflowMenu = false
                            onOpenNewProfile()
                        }
                    )
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = "تقرير المتأخرين ($unpaidCount)",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryTextColor
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.WarningAmber,
                                contentDescription = null,
                                tint = Rose500,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        onClick = {
                            showOverflowMenu = false
                            onOpenRenewalReport()
                        }
                    )
                    HorizontalDivider(color = BankingHairline)
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = if (canUndo && lastUndoLabel.isNotBlank()) "تراجع: $lastUndoLabel" else if (isEnglish) "Undo" else "تراجع",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (canUndo) PrimaryTextColor else Slate400
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Undo,
                                contentDescription = null,
                                tint = if (canUndo) PrimaryAccent else Slate400,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        onClick = {
                            showOverflowMenu = false
                            onUndo()
                        },
                        modifier = Modifier.testTag("btn_undo_action")
                    )
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = if (canRedo && lastRedoLabel.isNotBlank()) "إعادة: $lastRedoLabel" else if (isEnglish) "Redo" else "إعادة",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (canRedo) PrimaryTextColor else Slate400
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Redo,
                                contentDescription = null,
                                tint = if (canRedo) PrimaryAccent else Slate400,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        onClick = {
                            showOverflowMenu = false
                            onRedo()
                        },
                        modifier = Modifier.testTag("btn_redo_action")
                    )
                    HorizontalDivider(color = BankingHairline)
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = if (isEnglish) "تبديل للعربية" else "تبديل اللغة (EN / AR)",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryTextColor
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Language,
                                contentDescription = null,
                                tint = PrimaryAccent,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        onClick = {
                            showOverflowMenu = false
                            onToggleLanguage()
                        },
                        modifier = Modifier.testTag("btn_toggle_language_menu")
                    )
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = if (isLightThemeMode) "الوضع الليلي" else "الوضع الفاتح",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryTextColor
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = if (isLightThemeMode) Icons.Filled.DarkMode else Icons.Filled.LightMode,
                                contentDescription = null,
                                tint = PrimaryAccent,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        onClick = {
                            showOverflowMenu = false
                            toggleLightDarkThemeMode(context)
                        },
                        modifier = Modifier.testTag("btn_toggle_light_dark_theme")
                    )
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = "سجل النشاطات",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryTextColor
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.History,
                                contentDescription = null,
                                tint = Slate400,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        onClick = {
                            showOverflowMenu = false
                            onOpenActivityLog()
                        }
                    )
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = "واجهة الويب",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryTextColor
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Visibility,
                                contentDescription = null,
                                tint = Slate400,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        onClick = {
                            showOverflowMenu = false
                            onOpenWebView()
                        }
                    )
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = "تحديث التاريخ والوقت",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryTextColor
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Refresh,
                                contentDescription = null,
                                tint = Emerald500,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        onClick = {
                            showOverflowMenu = false
                            onSyncRealTime()
                        },
                        modifier = Modifier.testTag("btn_sync_realtime_clock")
                    )
                }
            }
        }
    }
}

@Composable
private fun HeroCollectionKpiCard(
    paidCount: Int,
    totalCount: Int,
    collectedAmount: Int,
    expectedAmount: Int,
    nowMillis: Long,
    onClickAlert: (Int) -> Unit,
    onRenewGroupCycle: (Int) -> Unit = {}
) {
    val safeExpected = expectedAmount.coerceAtLeast(1)
    val progressFraction = if (expectedAmount > 0) {
        (collectedAmount.toFloat() / safeExpected.toFloat()).coerceIn(0f, 1f)
    } else if (totalCount > 0) {
        (paidCount.toFloat() / totalCount.toFloat()).coerceIn(0f, 1f)
    } else {
        0f
    }
    val shortArabicDate = remember(nowMillis) {
        try {
            SimpleDateFormat("EEEE d MMMM", Locale("ar", "EG")).format(Date(nowMillis))
        } catch (_: Exception) {
            ReminderScheduler.formatLiveClockSummaryAr(nowMillis)
        }
    }
    val day1Left = remember(nowMillis) { ReminderScheduler.calculateDaysUntilRenewal(1, nowMillis) }
    val day16Left = remember(nowMillis) { ReminderScheduler.calculateDaysUntilRenewal(16, nowMillis) }
    val alertGroupDay = if (day16Left <= day1Left) 16 else 1
    val alertText = when {
        day16Left == 0 -> "موعد تجديد جروب يوم 16 اليوم"
        day1Left == 0 -> "موعد تجديد جروب يوم 1 اليوم"
        else -> "موعد تجديد جروب يوم $alertGroupDay القادم"
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Surface(
            color = Slate900,
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.dp, BankingHairline),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("hero_collection_kpi_card")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "إجمالي التحصيل • $shortArabicDate",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Slate400,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "$paidCount / $totalCount مشترك",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate400,
                        style = TextStyle(fontFeatureSettings = "tnum"),
                        maxLines = 1,
                        softWrap = false
                    )
                }

                Row(
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "${fmt(collectedAmount)} / ${fmt(expectedAmount)}",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PrimaryTextColor,
                        style = TextStyle(fontFeatureSettings = "tnum"),
                        maxLines = 1,
                        softWrap = false
                    )
                    Text(
                        text = "ج.م",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate400,
                        modifier = Modifier.padding(bottom = 3.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Slate800)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(progressFraction.coerceIn(0.03f, 1f))
                            .height(7.dp)
                            .clip(RoundedCornerShape(50))
                            .background(PrimaryAccent)
                    )
                }
            }
        }

        // تنبيه موعد التجديد بخلفية صفراء فاتحة وزر أزرق "تجديد وتقرير"
        Surface(
            color = if (isLightThemeMode) Color(0xFFFEF3C7) else Amber500.copy(alpha = 0.14f),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(
                1.dp,
                if (isLightThemeMode) Color(0xFFFDE68A) else Amber500.copy(alpha = 0.35f)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClickAlert(alertGroupDay) }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = alertText,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isLightThemeMode) Color(0xFF78350F) else PrimaryTextColor,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp)
                )

                Surface(
                    onClick = { onRenewGroupCycle(alertGroupDay) },
                    color = PrimaryAccent,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "تجديد وتقرير",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun BankingQuickActionsDock(
    preRenewedCount: Int,
    archivedCount: Int,
    onAddSubscriber: () -> Unit,
    onAddLine: () -> Unit,
    onOpenEarlyRenewal: () -> Unit,
    onOpenArchived: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        BankingCircularGoldActionItem(
            label = "إضافة مشترك",
            icon = Icons.Outlined.PersonAdd,
            badgeText = null,
            onClick = onAddSubscriber,
            modifier = Modifier
                .weight(1f)
                .testTag("btn_open_add_sub")
        )
        BankingCircularGoldActionItem(
            label = "إضافة خط",
            icon = Icons.Outlined.Router,
            badgeText = null,
            onClick = onAddLine,
            modifier = Modifier
                .weight(1f)
                .testTag("btn_open_add_line")
        )
        BankingCircularGoldActionItem(
            label = "دفع الشهر",
            icon = Icons.Outlined.AccountBalanceWallet,
            badgeText = if (preRenewedCount > 0) preRenewedCount.toString() else null,
            onClick = onOpenEarlyRenewal,
            modifier = Modifier
                .weight(1f)
                .testTag("btn_open_early_renewal_rollover_modal")
        )
        BankingCircularGoldActionItem(
            label = "الأرشيف",
            icon = Icons.Outlined.Inventory2,
            badgeText = if (archivedCount > 0) archivedCount.toString() else null,
            isAlertBadge = true,
            onClick = onOpenArchived,
            modifier = Modifier
                .weight(1f)
                .testTag("btn_open_archived_subscribers_modal")
        )
    }
}

@Composable
private fun BankingCircularGoldActionItem(
    label: String,
    icon: ImageVector,
    badgeText: String?,
    isAlertBadge: Boolean = false,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Surface(
            onClick = onClick,
            color = Slate900,
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.dp, BankingHairline),
            modifier = Modifier
                .fillMaxWidth()
                .height(84.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 4.dp, vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(PrimaryAccentSoft),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        tint = PrimaryAccent,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = label,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryTextColor,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        if (!badgeText.isNullOrBlank()) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 4.dp, end = 4.dp)
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(if (isAlertBadge) Rose600 else PrimaryAccent),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = badgeText,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    style = TextStyle(fontFeatureSettings = "tnum"),
                    maxLines = 1,
                    softWrap = false
                )
            }
        }
    }
}

@Composable
private fun BankingSectionHeader(
    title: String,
    subtitle: String,
    actionLabel: String?,
    onActionClick: () -> Unit,
    onBackClick: () -> Unit,
    backLabel: String = "الرئيسية",
    canUndo: Boolean = false,
    canRedo: Boolean = false,
    lastUndoLabel: String = "",
    lastRedoLabel: String = "",
    isEnglish: Boolean = false,
    onUndo: () -> Unit = {},
    onRedo: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = title,
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color = PrimaryTextColor,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = Slate400,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                onClick = onUndo,
                color = Slate900,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, BankingHairline),
                modifier = Modifier
                    .size(40.dp)
                    .testTag("btn_undo_action")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Undo,
                        contentDescription = if (isEnglish) "Undo" else "تراجع",
                        tint = if (canUndo) PrimaryTextColor else Slate400,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            if (!actionLabel.isNullOrBlank()) {
                Surface(
                    onClick = onActionClick,
                    color = PrimaryAccent,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = actionLabel,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                    )
                }
            } else {
                Surface(
                    onClick = onBackClick,
                    color = Slate900,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, BankingHairline)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = backLabel,
                            tint = PrimaryAccent,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = backLabel,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryTextColor
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BankingUndoRedoControl(
    canUndo: Boolean,
    canRedo: Boolean,
    lastUndoLabel: String,
    lastRedoLabel: String,
    isEnglish: Boolean,
    onUndo: () -> Unit,
    onRedo: () -> Unit
) {
    Surface(
        color = Slate950.copy(alpha = 0.85f),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, BankingHairline),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("banking_undo_redo_strip")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // تراجع (السهم لليمين في العربية)
            Surface(
                onClick = onUndo,
                color = if (canUndo) Gold500.copy(alpha = 0.14f) else Color.Transparent,
                shape = RoundedCornerShape(11.dp),
                border = if (canUndo) BorderStroke(1.dp, Gold400.copy(alpha = 0.35f)) else null,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("btn_undo_action")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Undo,
                        contentDescription = if (isEnglish) "Undo" else "تراجع",
                        tint = if (canUndo) Gold300 else Slate400.copy(alpha = 0.45f),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Column(
                        horizontalAlignment = Alignment.Start,
                        modifier = Modifier.weight(1f, fill = false)
                    ) {
                        Text(
                            text = if (isEnglish) "Undo" else "تراجع",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (canUndo) Color.White else Slate400.copy(alpha = 0.55f),
                            maxLines = 1,
                            softWrap = false
                        )
                        if (canUndo && lastUndoLabel.isNotBlank()) {
                            Text(
                                text = lastUndoLabel,
                                fontSize = 9.sp,
                                color = Gold300,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(26.dp)
                    .background(BankingHairline)
            )

            // عدم تراجع / إعادة (السهم للشمال في العربية)
            Surface(
                onClick = onRedo,
                color = if (canRedo) Cyan500.copy(alpha = 0.14f) else Color.Transparent,
                shape = RoundedCornerShape(11.dp),
                border = if (canRedo) BorderStroke(1.dp, Cyan400.copy(alpha = 0.35f)) else null,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("btn_redo_action")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.End,
                        modifier = Modifier.weight(1f, fill = false)
                    ) {
                        Text(
                            text = if (isEnglish) "Redo" else "عدم تراجع",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (canRedo) Color.White else Slate400.copy(alpha = 0.55f),
                            maxLines = 1,
                            softWrap = false
                        )
                        if (canRedo && lastRedoLabel.isNotBlank()) {
                            Text(
                                text = lastRedoLabel,
                                fontSize = 9.sp,
                                color = Cyan300,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Redo,
                        contentDescription = if (isEnglish) "Redo" else "عدم تراجع",
                        tint = if (canRedo) Cyan300 else Slate400.copy(alpha = 0.45f),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun HeaderActionButton(
    text: String,
    icon: ImageVector,
    containerColor: Color,
    contentColor: Color,
    borderColor: Color,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        onClick = onClick,
        color = containerColor,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, borderColor),
        modifier = Modifier.testTag(testTag)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = text,
                tint = contentColor,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = text,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = contentColor
            )
        }
    }
}

@Composable
private fun RenewalAlertBanner(
    day1Count: Int,
    day16Count: Int,
    onExportCalendarDay1: () -> Unit,
    onExportCalendarDay16: () -> Unit
) {
    val arabicDate = remember {
        try {
            SimpleDateFormat("EEEE، d MMMM yyyy", Locale("ar", "EG")).format(Date())
        } catch (_: Exception) {
            ""
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.horizontalGradient(listOf(Slate900, Slate900, Indigo950)),
                RoundedCornerShape(18.dp)
            )
            .border(1.dp, Slate800, RoundedCornerShape(18.dp))
            .padding(14.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(Indigo500.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                        .border(1.dp, Indigo500.copy(alpha = 0.35f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CalendarMonth,
                        contentDescription = "مواعيد التجديد",
                        tint = Indigo400
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .background(Indigo500, RoundedCornerShape(6.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "مواعيد التجديد القادمة",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White
                            )
                        }
                        if (arabicDate.isNotEmpty()) {
                            Text(
                                text = arabicDate,
                                fontSize = 11.sp,
                                color = Slate400,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Text(
                        text = "مواعيد التجديد الشهرية: يوم 1 ويوم 16 من كل شهر",
                        fontWeight = FontWeight.Black,
                        fontSize = 13.sp,
                        color = Color.White
                    )
                    Text(
                        text = "اضغط على باقات يوم 1 أو يوم 16 لحفظ ملف تذكير التقويم (.ics) أو اضغط واتساب بجوار أي مشترك.",
                        fontSize = 11.sp,
                        color = Slate400
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    onClick = onExportCalendarDay1,
                    color = Slate950,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Slate800),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("btn_calendar_day_1")
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 8.dp, horizontal = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "📅 باقات يوم 1 (تقويم .ics)",
                            fontSize = 10.sp,
                            color = Slate400,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "$day1Count مشترك",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black,
                            color = Emerald400
                        )
                    }
                }

                Surface(
                    onClick = onExportCalendarDay16,
                    color = Slate950,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Slate800),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("btn_calendar_day_16")
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 8.dp, horizontal = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "📅 باقات يوم 16 (تقويم .ics)",
                            fontSize = 10.sp,
                            color = Slate400,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "$day16Count مشترك",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black,
                            color = Amber400
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun KpiSummarySection(
    subscribers: List<Subscriber>,
    linesCount: Int
) {
    val totalSubs = subscribers.size
    val paidSubs = subscribers.filter { it.paid }
    val unpaidSubs = subscribers.filter { !it.paid }
    val paidRevenue = subscribers.sumOf { it.collectedAmount }
    val unpaidRevenue = subscribers.sumOf { it.unpaidAmount }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        KpiCard(
            title = "المشتركين ($linesCount خط)",
            value = fmt(totalSubs),
            subtitle = "مشترك مسجل",
            icon = Icons.Default.Group,
            valueColor = Color.White,
            iconColor = Blue400,
            modifier = Modifier.weight(1f)
        )
        KpiCard(
            title = "تم تحصيله",
            value = "${fmt(paidRevenue)} ج",
            subtitle = "${paidSubs.size} مشترك سددوا",
            icon = Icons.Default.CheckCircle,
            valueColor = Emerald400,
            iconColor = Emerald400,
            bgColor = Emerald950.copy(alpha = 0.28f),
            borderColor = Emerald500.copy(alpha = 0.35f),
            modifier = Modifier.weight(1f)
        )
        KpiCard(
            title = "المتبقي للتحصيل",
            value = "${fmt(unpaidRevenue)} ج",
            subtitle = "${unpaidSubs.size} لم يسددوا",
            icon = Icons.Default.Warning,
            valueColor = Rose300,
            iconColor = Rose400,
            bgColor = Rose950.copy(alpha = 0.3f),
            borderColor = Rose500.copy(alpha = 0.4f),
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun KpiCard(
    title: String,
    value: String,
    subtitle: String,
    icon: ImageVector,
    valueColor: Color,
    iconColor: Color,
    modifier: Modifier = Modifier,
    bgColor: Color = Slate900,
    borderColor: Color = Slate800
) {
    Column(
        modifier = modifier
            .background(bgColor, RoundedCornerShape(16.dp))
            .border(1.dp, borderColor, RoundedCornerShape(16.dp))
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Slate400,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = iconColor,
                modifier = Modifier.size(13.dp)
            )
        }
        Text(
            text = value,
            fontSize = 15.sp,
            fontWeight = FontWeight.Black,
            color = valueColor,
            maxLines = 1
        )
        Text(
            text = subtitle,
            fontSize = 9.sp,
            color = Slate400,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun SearchAndFiltersSection(
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    paymentFilter: PaymentFilter,
    onPaymentFilterChange: (PaymentFilter) -> Unit,
    dayFilter: Int?,
    onDayFilterChange: (Int?) -> Unit,
    totalCount: Int,
    unpaidCount: Int,
    paidCount: Int,
    lines: List<RouterLine>,
    selectedLineId: String,
    onSelectLineId: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Slate900, RoundedCornerShape(18.dp))
                .border(1.dp, Slate800, RoundedCornerShape(18.dp))
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchChange,
                placeholder = {
                    Text(
                        text = "بحث بالاسم أو رقم الهاتف أو اسم الخط...",
                        fontSize = 12.sp,
                        color = Slate400
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "بحث",
                        tint = Slate400
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchChange("") }) {
                            Icon(
                                imageVector = Icons.Default.Clear,
                                contentDescription = "مسح البحث",
                                tint = Slate400
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Indigo500,
                    unfocusedBorderColor = Slate800,
                    focusedContainerColor = Slate950,
                    unfocusedContainerColor = Slate950
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("search_input")
            )

            // Payment Status Filter Tabs
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .background(Slate950, RoundedCornerShape(12.dp))
                    .border(1.dp, Slate800, RoundedCornerShape(12.dp))
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                FilterSegmentButton(
                    text = "الكل ($totalCount)",
                    selected = paymentFilter == PaymentFilter.ALL,
                    selectedColor = Indigo600,
                    textColor = Color.White,
                    onClick = { onPaymentFilterChange(PaymentFilter.ALL) },
                    modifier = Modifier.testTag("filter_status_all")
                )
                FilterSegmentButton(
                    text = "لم يدفعوا ($unpaidCount)",
                    selected = paymentFilter == PaymentFilter.UNPAID,
                    selectedColor = Indigo600,
                    textColor = Rose300,
                    onClick = { onPaymentFilterChange(PaymentFilter.UNPAID) },
                    modifier = Modifier.testTag("filter_status_unpaid")
                )
                FilterSegmentButton(
                    text = "🚨 متأخر شهرين",
                    selected = paymentFilter == PaymentFilter.OVERDUE_TWO_MONTHS,
                    selectedColor = Rose600,
                    textColor = Rose300,
                    onClick = { onPaymentFilterChange(PaymentFilter.OVERDUE_TWO_MONTHS) },
                    modifier = Modifier.testTag("filter_status_overdue_two_months")
                )
                FilterSegmentButton(
                    text = "تم الدفع ($paidCount)",
                    selected = paymentFilter == PaymentFilter.PAID,
                    selectedColor = Indigo600,
                    textColor = Emerald300,
                    onClick = { onPaymentFilterChange(PaymentFilter.PAID) },
                    modifier = Modifier.testTag("filter_status_paid")
                )
                FilterSegmentButton(
                    text = "🚀 تم الدفع للشهر الجديد",
                    selected = paymentFilter == PaymentFilter.PAID_NEXT_MONTH,
                    selectedColor = Emerald600,
                    textColor = Cyan300,
                    onClick = { onPaymentFilterChange(PaymentFilter.PAID_NEXT_MONTH) },
                    modifier = Modifier.testTag("filter_status_paid_next_month")
                )
                FilterSegmentButton(
                    text = "⭐ المميزة",
                    selected = paymentFilter == PaymentFilter.VIP,
                    selectedColor = Amber500,
                    textColor = Amber300,
                    onClick = { onPaymentFilterChange(PaymentFilter.VIP) },
                    modifier = Modifier.testTag("filter_status_vip")
                )
                FilterSegmentButton(
                    text = "⏳ تنتهي قريباً",
                    selected = paymentFilter == PaymentFilter.EXPIRING_SOON,
                    selectedColor = Teal400,
                    textColor = Teal300,
                    onClick = { onPaymentFilterChange(PaymentFilter.EXPIRING_SOON) },
                    modifier = Modifier.testTag("filter_status_expiring_soon")
                )
            }
        }
    }
}

@Composable
private fun FilterSegmentButton(
    text: String,
    selected: Boolean,
    selectedColor: Color,
    textColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(9.dp))
            .background(if (selected) selectedColor else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 11.sp,
            fontWeight = FontWeight.Black,
            color = if (selected) Color.White else textColor,
            maxLines = 1,
            softWrap = false
        )
    }
}

/**
 * شريط خيارات ترتيب المشتركين (الاسم، تاريخ التجديد، حالة السداد، المبلغ) مع خيار تصاعدي / تنازلي
 */
@Composable
fun SortSelectorRow(
    sortBy: SubscriberSortBy,
    sortDirection: SortDirection,
    onSortByChange: (SubscriberSortBy) -> Unit,
    onToggleDirection: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "ترتيب",
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = Slate400,
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.padding(end = 2.dp)
        )

        SortChip(
            label = "تاريخ التجديد",
            selected = sortBy == SubscriberSortBy.RENEWAL_DAY,
            onClick = { onSortByChange(SubscriberSortBy.RENEWAL_DAY) },
            testTag = "sort_by_renewal_day"
        )

        SortChip(
            label = "الاسم",
            selected = sortBy == SubscriberSortBy.NAME,
            onClick = { onSortByChange(SubscriberSortBy.NAME) },
            testTag = "sort_by_name"
        )

        SortChip(
            label = "المبلغ",
            selected = sortBy == SubscriberSortBy.REQUIRED_AMOUNT,
            onClick = { onSortByChange(SubscriberSortBy.REQUIRED_AMOUNT) },
            testTag = "sort_by_required_amount"
        )

        Surface(
            onClick = onToggleDirection,
            color = Slate900,
            shape = RoundedCornerShape(50),
            border = BorderStroke(1.dp, BankingHairline),
            modifier = Modifier.testTag("btn_toggle_sort_direction")
        ) {
            Text(
                text = if (sortDirection == SortDirection.ASC) "تصاعدي" else "تنازلي",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryTextColor,
                maxLines = 1,
                softWrap = false,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
            )
        }

        SortChip(
            label = "حالة السداد",
            selected = sortBy == SubscriberSortBy.PAYMENT_STATUS,
            onClick = { onSortByChange(SubscriberSortBy.PAYMENT_STATUS) },
            testTag = "sort_by_payment_status"
        )

        SortChip(
            label = "إجمالي الباقة",
            selected = sortBy == SubscriberSortBy.AMOUNT,
            onClick = { onSortByChange(SubscriberSortBy.AMOUNT) },
            testTag = "sort_by_amount"
        )

        if (sortBy != SubscriberSortBy.DEFAULT) {
            Surface(
                onClick = { onSortByChange(SubscriberSortBy.DEFAULT) },
                color = Slate800,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, BankingHairline),
                modifier = Modifier.testTag("sort_by_default")
            ) {
                Text(
                    text = "الافتراضي",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Slate400,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                )
            }
        }
    }
}

@Composable
private fun SortChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        onClick = onClick,
        color = if (selected) PrimaryAccent else Slate900,
        shape = RoundedCornerShape(50),
        border = BorderStroke(
            1.dp,
            if (selected) PrimaryAccent else BankingHairline
        ),
        modifier = Modifier.testTag(testTag)
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = if (selected) Color.White else PrimaryTextColor,
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
        )
    }
}

@OptIn(ExperimentalLayoutApi::class, ExperimentalFoundationApi::class)
@Composable
private fun RouterLineGroupCard(
    line: RouterLine,
    packageGroup: PackageGroup?,
    subscribers: List<Subscriber>,
    allLineSubscribers: List<Subscriber> = subscribers,
    settings: AppSettings = AppSettings(),
    nowMillis: Long = System.currentTimeMillis(),
    highlightedSubscriberId: String? = null,
    searchQuery: String = "",
    onSearchChange: (String) -> Unit = {},
    paymentFilter: PaymentFilter = PaymentFilter.ALL,
    onPaymentFilterChange: (PaymentFilter) -> Unit = {},
    sortBy: SubscriberSortBy = SubscriberSortBy.DEFAULT,
    sortDirection: SortDirection = SortDirection.ASC,
    onSortByChange: (SubscriberSortBy) -> Unit = {},
    onToggleSortDirection: () -> Unit = {},
    onEditLine: () -> Unit,
    onAddExtraPackageLine: () -> Unit = {},
    onTogglePaid: (Subscriber) -> Unit,
    onCopyPhoneSubscriber: (Subscriber) -> Unit,
    onEditSubscriber: (Subscriber) -> Unit,
    onOpenQuickProfile: (Subscriber) -> Unit = onEditSubscriber,
    onAddExtraPackageSubscriber: (Subscriber) -> Unit = {},
    onPostponeSubscriber: (Subscriber) -> Unit = {},
    onToggleTwoMonthsOverdueSubscriber: (Subscriber) -> Unit = {},
    onRolloverOverdueSubscriber: (Subscriber, String, Int?, Int?) -> Unit = { _, _, _, _ -> },
    onEarlyRenewSubscriber: (Subscriber) -> Unit = {},
    onArchiveSubscriber: (Subscriber) -> Unit = {},
    onDeleteSubscriber: (Subscriber) -> Unit
) {
    Surface(
        color = Slate900,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, BankingHairline),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("single_line_card_${line.id}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
        // 1. Line Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.Top,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(PrimaryAccentSoft, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Router,
                        contentDescription = line.name,
                        tint = PrimaryAccent
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = line.name,
                            fontWeight = FontWeight.Black,
                            fontSize = 15.sp,
                            color = PrimaryTextColor
                        )
                        val isDay16 = line.renewalDay == 16
                        Box(
                            modifier = Modifier
                                .background(
                                    if (isDay16) Amber500.copy(alpha = 0.2f) else Emerald500.copy(alpha = 0.2f),
                                    RoundedCornerShape(50)
                                )
                                .border(
                                    1.dp,
                                    if (isDay16) Amber500.copy(alpha = 0.35f) else Emerald500.copy(alpha = 0.35f),
                                    RoundedCornerShape(50)
                                )
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "جروب يوم ${line.renewalDay}",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = if (isDay16) Amber300 else Emerald300
                            )
                        }
                        Box(
                            modifier = Modifier
                                .background(Slate950, RoundedCornerShape(6.dp))
                                .border(1.dp, Slate800, RoundedCornerShape(6.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "${allLineSubscribers.size} مشترك",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400
                            )
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .background(Slate950, RoundedCornerShape(8.dp))
                                .border(1.dp, Indigo500.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text("سعة الخط:", fontSize = 10.sp, color = Slate400)
                            Text(
                                text = "${line.totalQuota} GB" + if (line.extraQuota > 0) " (أساسي ${line.quota}+${line.extraQuota})" else "",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                color = Indigo300
                            )
                        }

                        Row(
                            modifier = Modifier
                                .background(Slate950, RoundedCornerShape(8.dp))
                                .border(1.dp, Amber500.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text("تكلفة الخط:", fontSize = 10.sp, color = Slate400)
                            Text(
                                text = "${fmt(line.totalCost)} ج.م" + if (line.extraCost > 0) " (+إضافية ${line.extraCost}ج)" else "",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                color = Amber300
                            )
                        }
                    }
                }
            }

            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Surface(
                    onClick = onEditLine,
                    color = Amber500.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, Amber500.copy(alpha = 0.4f)),
                    modifier = Modifier.testTag("btn_edit_line_${line.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "تعديل الخط",
                            tint = Amber300,
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = "تعديل الخط",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = Amber300
                        )
                    }
                }

                Surface(
                    onClick = onAddExtraPackageLine,
                    color = Indigo600.copy(alpha = 0.25f),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, Indigo400.copy(alpha = 0.6f)),
                    modifier = Modifier.testTag("btn_extra_pkg_line_${line.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "باقة إضافية للخط",
                            tint = Amber300,
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = if (line.extraCost > 0 || line.extraQuota > 0) "تعديل الباقة الإضافية" else "باقة إضافية للخط",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = Amber300
                        )
                    }
                }
            }
        }

        HorizontalDivider(color = Slate800)

        // 2. الرسم البياني الخاص بهذا الخط فقط (تكلفة الخط مقابل المحصل + الجيجا الموزعة مقابل الإجمالية)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "📊 الرسم البياني الخاص بـ ${line.name} فقط:",
                fontSize = 13.sp,
                fontWeight = FontWeight.Black,
                color = Indigo300
            )
            LineDualChartsSection(
                line = line,
                subscribers = allLineSubscribers,
                paymentFilter = paymentFilter,
                onPaymentFilterChange = onPaymentFilterChange
            )
        }

        val lineSchedule = remember(line.renewalDay, nowMillis) {
            ReminderScheduler.calculateRealTimeRenewalSchedule(line.renewalDay, nowMillis)
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Slate950, RoundedCornerShape(10.dp))
                .border(1.dp, Cyan400.copy(alpha = 0.3f), RoundedCornerShape(10.dp))
                .padding(horizontal = 10.dp, vertical = 7.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "📅 التجديد: ${lineSchedule.nextRenewalDateAr}",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Cyan300,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "⏳ ${lineSchedule.countdownLabelAr}",
                fontSize = 10.sp,
                fontWeight = FontWeight.Black,
                color = Gold300,
                maxLines = 1,
                softWrap = false
            )
        }

        HorizontalDivider(color = Slate800)

        val lineUnpaidCount = allLineSubscribers.count { !it.paid }
        val lineTwoMonthsCount = allLineSubscribers.count { it.isTwoMonthsOrMoreOverdue(nowMillis) }
        val linePaidCount = allLineSubscribers.count { it.paid }
        val lineVipCount = allLineSubscribers.count {
            it.labelColor.contains("vip", ignoreCase = true) ||
                it.labelColor.contains("مميز", ignoreCase = true) ||
                it.notes.contains("مميز", ignoreCase = true) ||
                it.notes.contains("vip", ignoreCase = true)
        }
        val lineExpiringCount = allLineSubscribers.count {
            val daysLeft = ReminderScheduler.calculateDaysUntilRenewal(line.renewalDay, nowMillis)
            daysLeft in 0..3 || it.reminderEnabled
        }

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "الأرقام الأساسية مع ${line.name} (${subscribers.size} من ${allLineSubscribers.size})",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Black,
                    color = PrimaryTextColor
                )
            }

            // فلترة سريعة للأرقام المشتركة في هذا الخط
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .background(Slate800, RoundedCornerShape(12.dp))
                    .border(1.dp, BankingHairline, RoundedCornerShape(12.dp))
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                FilterSegmentButton(
                    text = "الكل (${allLineSubscribers.size})",
                    selected = paymentFilter == PaymentFilter.ALL,
                    selectedColor = PrimaryAccent,
                    textColor = PrimaryTextColor,
                    onClick = { onPaymentFilterChange(PaymentFilter.ALL) },
                    modifier = Modifier.testTag("filter_status_all")
                )
                FilterSegmentButton(
                    text = "المتأخرين ($lineUnpaidCount)",
                    selected = paymentFilter == PaymentFilter.UNPAID,
                    selectedColor = Indigo600,
                    textColor = Rose300,
                    onClick = { onPaymentFilterChange(PaymentFilter.UNPAID) },
                    modifier = Modifier.testTag("filter_status_unpaid")
                )
                FilterSegmentButton(
                    text = "🚨 متأخر شهرين ($lineTwoMonthsCount)",
                    selected = paymentFilter == PaymentFilter.OVERDUE_TWO_MONTHS,
                    selectedColor = Rose600,
                    textColor = Rose300,
                    onClick = { onPaymentFilterChange(PaymentFilter.OVERDUE_TWO_MONTHS) },
                    modifier = Modifier.testTag("filter_status_overdue_two_months")
                )
                FilterSegmentButton(
                    text = "المسددين ($linePaidCount)",
                    selected = paymentFilter == PaymentFilter.PAID,
                    selectedColor = Indigo600,
                    textColor = Cyan300,
                    onClick = { onPaymentFilterChange(PaymentFilter.PAID) },
                    modifier = Modifier.testTag("filter_status_paid")
                )
                FilterSegmentButton(
                    text = "🚀 تم الدفع للشهر الجديد (${allLineSubscribers.count { it.isPreRenewed }})",
                    selected = paymentFilter == PaymentFilter.PAID_NEXT_MONTH,
                    selectedColor = Emerald600,
                    textColor = Emerald300,
                    onClick = { onPaymentFilterChange(PaymentFilter.PAID_NEXT_MONTH) },
                    modifier = Modifier.testTag("filter_status_paid_next_month")
                )
                FilterSegmentButton(
                    text = "⭐ المميزة ($lineVipCount)",
                    selected = paymentFilter == PaymentFilter.VIP,
                    selectedColor = Amber500,
                    textColor = Amber300,
                    onClick = { onPaymentFilterChange(PaymentFilter.VIP) },
                    modifier = Modifier.testTag("filter_status_vip")
                )
                FilterSegmentButton(
                    text = "⏳ ينتهي قريباً ($lineExpiringCount)",
                    selected = paymentFilter == PaymentFilter.EXPIRING_SOON,
                    selectedColor = Teal400,
                    textColor = Teal300,
                    onClick = { onPaymentFilterChange(PaymentFilter.EXPIRING_SOON) },
                    modifier = Modifier.testTag("filter_status_expiring_soon")
                )
            }

            // ميزة ترتيب المشتركين داخل الخط (الاسم، تاريخ التجديد، حالة السداد، المبلغ) مع خيار تصاعدي / تنازلي
            SortSelectorRow(
                sortBy = sortBy,
                sortDirection = sortDirection,
                onSortByChange = onSortByChange,
                onToggleDirection = onToggleSortDirection
            )

            CompactSearchField(
                value = searchQuery,
                onValueChange = onSearchChange,
                placeholder = "بحث سريع بالاسم أو الرقم داخل هذا الخط...",
                resultCount = if (searchQuery.isNotBlank()) subscribers.size else null,
                testTag = "search_input"
            )

            if (subscribers.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(12.dp))
                        .border(1.dp, Slate800, RoundedCornerShape(12.dp))
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (allLineSubscribers.isEmpty()) {
                            "لا توجد أرقام مشتركة مسجلة في هذا الخط حالياً"
                        } else {
                            "لا توجد أرقام مشتركة مطابقة للفلتر المحدد في هذا الخط"
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate400,
                        maxLines = 1,
                        softWrap = false
                    )
                    if (allLineSubscribers.isNotEmpty()) {
                        OutlinedButton(
                            onClick = {
                                onPaymentFilterChange(PaymentFilter.ALL)
                                onSearchChange("")
                            },
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, Indigo500)
                        ) {
                            Text(
                                text = "إظهار كل المشتركين (${allLineSubscribers.size})",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                color = Indigo300,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }
                }
            } else {
                val sortedSubscribers = remember(subscribers, sortBy, sortDirection, line, nowMillis) {
                    sortSubscribersList(subscribers, sortBy, sortDirection, listOf(line), nowMillis)
                }
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    sortedSubscribers.forEach { sub ->
                        val isHighlighted = highlightedSubscriberId == sub.id
                        val bringIntoViewRequester = remember(sub.id) { BringIntoViewRequester() }
                        LaunchedEffect(isHighlighted) {
                            if (isHighlighted) {
                                delay(120L)
                                bringIntoViewRequester.bringIntoView()
                            }
                        }
                        SubscriberItemCard(
                            sub = sub,
                            line = line,
                            settings = settings,
                            effectiveRenewalDay = line.renewalDay,
                            nowMillis = nowMillis,
                            isHighlighted = isHighlighted,
                            cardModifier = Modifier.bringIntoViewRequester(bringIntoViewRequester),
                            onTogglePaid = { onTogglePaid(sub) },
                            onCopyPhone = { onCopyPhoneSubscriber(sub) },
                            onEdit = { onEditSubscriber(sub) },
                            onOpenQuickProfile = { onOpenQuickProfile(sub) },
                            onAddExtraPackage = { onAddExtraPackageSubscriber(sub) },
                            onPostponePayment = { onPostponeSubscriber(sub) },
                            onToggleTwoMonthsOverdue = { onToggleTwoMonthsOverdueSubscriber(sub) },
                            onRolloverOverdue = { mode, extraP, extraQ ->
                                onRolloverOverdueSubscriber(sub, mode, extraP, extraQ)
                            },
                            onEarlyRenew = { onEarlyRenewSubscriber(sub) },
                            onArchive = { onArchiveSubscriber(sub) },
                            onDelete = { onDeleteSubscriber(sub) }
                        )
                    }
                }
            }
        }
    }
    }
}

enum class SubscriberVisualStatus(val labelAr: String) {
    PAID("مسدد"),
    EXPIRING_SOON("مشرف على الانتهاء"),
    OVERDUE("متأخر")
}

fun resolveSubscriberVisualStatus(
    sub: Subscriber,
    effectiveRenewalDay: Int,
    nowMillis: Long = System.currentTimeMillis()
): SubscriberVisualStatus {
    val daysLeft = ReminderScheduler.calculateDaysUntilRenewal(effectiveRenewalDay, nowMillis)
    return when {
        !sub.paid -> SubscriberVisualStatus.OVERDUE
        !sub.isPreRenewed && daysLeft in 0..3 -> SubscriberVisualStatus.EXPIRING_SOON
        else -> SubscriberVisualStatus.PAID
    }
}

@Composable
fun SubscriberStatusDot(
    status: SubscriberVisualStatus,
    size: Dp = 10.dp,
    modifier: Modifier = Modifier
) {
    val dotColor = when (status) {
        SubscriberVisualStatus.PAID -> StatusDotGreen
        SubscriberVisualStatus.OVERDUE -> StatusDotRed
        SubscriberVisualStatus.EXPIRING_SOON -> StatusDotYellow
    }
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(size + 6.dp)
            .background(dotColor.copy(alpha = 0.24f), CircleShape)
            .semantics { contentDescription = status.labelAr }
    ) {
        Box(
            modifier = Modifier
                .size(size)
                .background(dotColor, CircleShape)
                .border(1.dp, Color.White.copy(alpha = 0.35f), CircleShape)
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SubscriberItemCard(
    sub: Subscriber,
    line: RouterLine? = null,
    settings: AppSettings = AppSettings(),
    effectiveRenewalDay: Int = line?.renewalDay ?: sub.renewalDay,
    nowMillis: Long = System.currentTimeMillis(),
    isHighlighted: Boolean = false,
    cardModifier: Modifier = Modifier,
    onTogglePaid: () -> Unit,
    onCopyPhone: () -> Unit,
    onEdit: () -> Unit,
    onOpenQuickProfile: () -> Unit = onEdit,
    onOpenLine: (() -> Unit)? = null,
    onCardClick: (() -> Unit)? = null,
    onAddExtraPackage: () -> Unit = {},
    onPostponePayment: () -> Unit = {},
    onToggleTwoMonthsOverdue: () -> Unit = {},
    onRolloverOverdue: (mode: String, customExtraPrice: Int?, customExtraQuota: Int?) -> Unit = { _, _, _ -> },
    onEarlyRenew: () -> Unit = {},
    onArchive: () -> Unit = {},
    onDelete: () -> Unit
) {
    val context = LocalContext.current
    val isPaid = sub.paid
    val isTwoMonthsOverdue = sub.isTwoMonthsOrMoreOverdue(nowMillis)
    val visualStatus = remember(sub.paid, sub.isPreRenewed, effectiveRenewalDay, nowMillis) {
        resolveSubscriberVisualStatus(sub, effectiveRenewalDay, nowMillis)
    }
    val labelOption = remember(sub.labelColor) { SubscriberLabels.findById(sub.labelColor) }
    val normalizedLabel = remember(sub.labelColor) { sub.labelColor.substringBefore("|").lowercase() }
    val hasCustomLabel = normalizedLabel != "none" && normalizedLabel.isNotBlank()
    val isVip = normalizedLabel == "vip"
    val isUrgent = normalizedLabel == "urgent"
    val labelComposeColor = Color(labelOption.hexColor)
    val bgColor = when {
        isVip -> if (isLightThemeMode) Color(0xFFFEF9C3) else Color(0xFF2B210B)
        isUrgent -> if (isLightThemeMode) Color(0xFFFFE4E6) else Color(0xFF2F121D)
        isHighlighted && !isLightThemeMode -> Color(0xFF282110)
        isHighlighted && isLightThemeMode -> PrimaryAccentSoft
        else -> Slate900
    }

    val shortLineTag = remember(line, effectiveRenewalDay, onOpenLine) {
        val raw = line?.name.orEmpty()
            .replace(Regex("خط\\s*"), "")
            .replace(Regex("\\(.*?\\)"), "")
            .trim()
        val linePart = if (raw.isNotBlank()) "خط $raw" else "الخط الأساسي"
        val suffix = if (onOpenLine != null) " ↗" else ""
        "جروب $effectiveRenewalDay • $linePart$suffix"
    }

    val displayAmount = if (!isPaid) sub.unpaidAmount else sub.totalPrice

    val cardModifierWithTag = cardModifier
        .fillMaxWidth()
        .testTag("subscriber_card_${sub.id}")
    val cardBorder = when {
        isHighlighted -> BorderStroke(2.dp, PrimaryAccent)
        isVip -> BorderStroke(1.2.dp, Gold400.copy(alpha = 0.70f))
        isUrgent -> BorderStroke(1.2.dp, Rose400.copy(alpha = 0.72f))
        else -> BorderStroke(1.dp, BankingHairline)
    }

    val cardBodyContent: @Composable () -> Unit = {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // الجزء العلوي: يميناً نقطة الحالة البصرية واسم المشترك (قابل للضغط لفتح ملف المشترك) وأسفله رقم الهاتف وشارة الجروب والخط؛ ويساراً قيمة الاشتراك بالذهبي وشارة الحالة
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        SubscriberStatusDot(
                            status = visualStatus,
                            modifier = Modifier.testTag("subscriber_status_dot_${sub.id}")
                        )
                        Text(
                            text = sub.name,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = PrimaryTextColor,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = if (onCardClick == null) {
                                Modifier
                                    .weight(1f, fill = false)
                                    .clip(RoundedCornerShape(6.dp))
                                    .clickable { onOpenQuickProfile() }
                            } else {
                                Modifier.weight(1f, fill = false)
                            }
                        )
                    if (isHighlighted) {
                        Surface(
                            color = Gold400.copy(alpha = 0.24f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "المشترك المحدد",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Gold300,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    if (visualStatus == SubscriberVisualStatus.EXPIRING_SOON) {
                        Surface(
                            color = Amber500.copy(alpha = 0.24f),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.testTag("subscriber_expiring_soon_badge_${sub.id}")
                        ) {
                            Text(
                                text = "مشرف على الانتهاء",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Amber300,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    if (hasCustomLabel) {
                        Surface(
                            color = labelComposeColor.copy(alpha = 0.22f),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.testTag("subscriber_label_badge_${sub.id}")
                        ) {
                            Text(
                                text = when {
                                    isVip -> "★ VIP"
                                    isUrgent -> "⚡ مستعجل"
                                    else -> labelOption.title
                                },
                                fontSize = 9.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = when {
                                    isVip -> Gold300
                                    isUrgent -> Rose300
                                    else -> labelComposeColor
                                },
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    if (sub.isPostponed) {
                        Surface(
                            color = Amber500.copy(alpha = 0.20f),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.testTag("subscriber_hourglass_badge_${sub.id}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.HourglassTop,
                                    contentDescription = "مؤجل الدفع",
                                    tint = Amber300,
                                    modifier = Modifier.size(11.dp)
                                )
                                Text(
                                    text = "مؤجل",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Amber300
                                )
                            }
                        }
                    }
                    if (sub.isPreRenewed) {
                        Surface(
                            color = Emerald500.copy(alpha = 0.22f),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.testTag("subscriber_early_renew_badge_${sub.id}")
                        ) {
                            Text(
                                text = "الشهر الجديد (${sub.effectivePreRenewedAmount}ج)",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Emerald300,
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                // رقم الاشتراك بخط واضح وتنسيق tabular-nums (مع إظهار الرقم المحفوظ سابقاً إذا لم يُفصل بعد)
                val displaySubscriptionNumber = sub.effectiveSubscriptionNumber
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .clickable {
                            if (displaySubscriptionNumber.isNotBlank()) {
                                ExternalIntentHelper.copyToClipboard(
                                    context,
                                    "رقم اشتراك ${sub.name}",
                                    displaySubscriptionNumber
                                )
                                Toast.makeText(
                                    context,
                                    "تم نسخ رقم الاشتراك: $displaySubscriptionNumber 📋",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                onOpenQuickProfile()
                            }
                        }
                        .testTag("btn_copy_phone_row_${sub.id}"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text(
                        text = displaySubscriptionNumber.ifBlank { "لا يوجد رقم اشتراك" },
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (displaySubscriptionNumber.isNotBlank()) Slate300 else Slate400,
                        style = TextStyle(fontFeatureSettings = "tnum"),
                        maxLines = 1,
                        softWrap = false
                    )
                    Icon(
                        imageVector = Icons.Default.ContentCopy,
                        contentDescription = if (displaySubscriptionNumber.isNotBlank()) "نسخ رقم الاشتراك" else "إضافة رقم الاشتراك",
                        tint = Slate400,
                        modifier = Modifier.size(12.dp)
                    )
                }

                // شارة الجروب والخط والكبسولة الذهبية الممتلئة للجيجات
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Surface(
                        onClick = { onOpenLine?.invoke() },
                        enabled = onOpenLine != null,
                        color = if (onOpenLine != null) Gold400.copy(alpha = 0.18f) else Slate800,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("btn_open_line_group_${sub.id}")
                    ) {
                        Text(
                            text = shortLineTag,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Gold300,
                            style = TextStyle(fontFeatureSettings = "tnum"),
                            maxLines = 1,
                            softWrap = false,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 2.dp)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(GoldMetallicLight, GoldMetallicDark)
                                )
                            )
                            .padding(horizontal = 9.dp, vertical = 2.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${sub.totalQuota} GB",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = GoldBadgeDarkText,
                            style = TextStyle(fontFeatureSettings = "tnum"),
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                    if (isTwoMonthsOverdue) {
                        Surface(
                            onClick = onToggleTwoMonthsOverdue,
                            color = Rose500.copy(alpha = 0.22f),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("subscriber_two_months_icon_badge_${sub.id}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Warning,
                                    contentDescription = "متأخر شهرين",
                                    tint = Rose300,
                                    modifier = Modifier.size(11.dp)
                                )
                                Text(
                                    text = "متأخر شهرين",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Rose300
                                )
                            }
                        }
                    }
                    if (sub.extraPrice > 0 || sub.extraQuota > 0) {
                        Surface(
                            color = Amber500.copy(alpha = 0.20f),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("subscriber_extra_pkg_badge_${sub.id}")
                        ) {
                            Text(
                                text = "إضافية +${sub.extraQuota}GB (${sub.extraPrice}ج)",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Amber300,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }

            // اليسار: شارة الحالة ("متأخر" أو "مسدد") وبجانبها قيمة الاشتراك المطلوبة باللون الذهبي
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    onClick = onTogglePaid,
                    color = when (visualStatus) {
                        SubscriberVisualStatus.OVERDUE -> Rose500.copy(alpha = 0.25f)
                        SubscriberVisualStatus.EXPIRING_SOON -> Amber500.copy(alpha = 0.24f)
                        SubscriberVisualStatus.PAID -> Emerald500.copy(alpha = 0.24f)
                    },
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.testTag("btn_toggle_paid_${sub.id}")
                ) {
                    Text(
                        text = if (isPaid) "مسدد" else "متأخر",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = when (visualStatus) {
                            SubscriberVisualStatus.OVERDUE -> Rose300
                            SubscriberVisualStatus.EXPIRING_SOON -> Amber300
                            SubscriberVisualStatus.PAID -> Emerald300
                        },
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                Text(
                    text = "${fmt(displayAmount)} ج.م",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    color = Gold300,
                    style = TextStyle(fontFeatureSettings = "tnum"),
                    maxLines = 1,
                    softWrap = false
                )
            }
        }

        // الجزء السفلي (صف الإجراءات السريعة الأساسي): تذكير واتساب + تأكيد السداد ✓ + اتصال هاتفي مباشر
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1. زر "تذكير واتساب" بلون أخضر زمردي ممتلئ
            Surface(
                onClick = {
                    ExternalIntentHelper.sendSmartWhatsAppReminder(
                        context = context,
                        sub = sub,
                        line = line,
                        settings = settings
                    )
                },
                color = Emerald600,
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .weight(1.1f)
                    .height(40.dp)
                    .testTag("btn_whatsapp_reminder_${sub.id}")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Send,
                        contentDescription = "تذكير واتساب",
                        tint = Color.White,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "تذكير واتساب",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }

            // 2. زر "تأكيد السداد ✓" ممتلئ بالداكن المرتفع/الأخضر بدون إطار مفرغ
            Surface(
                onClick = onTogglePaid,
                color = if (isPaid) Emerald500.copy(alpha = 0.24f) else Slate800,
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .weight(1f)
                    .height(40.dp)
                    .testTag("btn_toggle_paid_action_${sub.id}")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = if (isPaid) "تم السداد ✓" else "تأكيد السداد ✓",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isPaid) Emerald300 else Gold300,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }

            // 3. زر أيقونة دائرية ممتلئة للاتصال الهاتفي المباشر (tel:)
            Surface(
                onClick = { ExternalIntentHelper.openDialer(context, sub.phone) },
                color = Slate800,
                shape = CircleShape,
                modifier = Modifier
                    .size(40.dp)
                    .testTag("btn_call_sub_${sub.id}")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Phone,
                        contentDescription = "اتصال هاتفي مباشر",
                        tint = Gold300,
                        modifier = Modifier.size(17.dp)
                    )
                }
            }
        }

        // شريط الأدوات الثانوية المدمج (بأزرار Squircle ممتلئة واضحة التباين)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Surface(
                onClick = onOpenQuickProfile,
                color = Gold400.copy(alpha = 0.20f),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.testTag("btn_sub_profile_${sub.id}")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Badge,
                        contentDescription = "ملف المشترك",
                        tint = Gold300,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = "ملف المشترك",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Gold300
                    )
                }
            }

            Surface(
                onClick = onEdit,
                color = Slate800,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.testTag("btn_edit_sub_${sub.id}")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "تعديل",
                        tint = Gold300,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = "تعديل",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryTextColor
                    )
                }
            }

            Surface(
                onClick = onCopyPhone,
                color = Slate800,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.testTag("btn_copy_phone_${sub.id}")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ContentCopy,
                        contentDescription = "نسخ الرقم",
                        tint = Gold300,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = "نسخ الرقم",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryTextColor
                    )
                }
            }

            Surface(
                onClick = onEarlyRenew,
                color = if (sub.isPreRenewed) Emerald500.copy(alpha = 0.24f) else Slate800,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.testTag("btn_early_renew_sub_${sub.id}")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Autorenew,
                        contentDescription = "دفع الشهر الجديد",
                        tint = if (sub.isPreRenewed) Emerald300 else Gold300,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = if (sub.isPreRenewed) "✓ دفع الشهر الجديد" else "دفع الشهر الجديد",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (sub.isPreRenewed) Emerald300 else PrimaryTextColor
                    )
                }
            }

            Surface(
                onClick = onToggleTwoMonthsOverdue,
                color = if (isTwoMonthsOverdue) Rose500.copy(alpha = 0.28f) else Slate800,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.testTag("btn_two_months_overdue_${sub.id}")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "متأخر شهرين",
                        tint = Rose300,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = if (isTwoMonthsOverdue) "✓ متأخر شهرين" else "متأخر شهرين",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Rose300
                    )
                }
            }

            Surface(
                onClick = onPostponePayment,
                color = if (sub.isPostponed) Amber500.copy(alpha = 0.24f) else Slate800,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.testTag("btn_postpone_payment_${sub.id}")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.HourglassTop,
                        contentDescription = "تأجيل الدفع",
                        tint = Amber300,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = if (sub.isPostponed) "إلغاء التأجيل" else "تأجيل الدفع",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Amber300
                    )
                }
            }

            if (!isPaid) {
                Surface(
                    onClick = {
                        val nextExtraPrice = if (sub.extraPrice > 0) sub.extraPrice else 120
                        onRolloverOverdue("extra_only", nextExtraPrice, null)
                    },
                    color = if (sub.isRolledOverExtraOnly) Amber500.copy(alpha = 0.25f) else Slate800,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.testTag("btn_sub_rollover_extra_only_${sub.id}")
                ) {
                    Text(
                        text = if (sub.isRolledOverExtraOnly) "✓ مرحّل: إضافية فقط" else "↪ ترحيل إضافية فقط",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Amber300,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                    )
                }

                Surface(
                    onClick = {
                        val nextExtraPrice = if (sub.extraPrice > 0) sub.extraPrice else 120
                        onRolloverOverdue("basic_and_extra", nextExtraPrice, null)
                    },
                    color = if (sub.isRolledOverBasicAndExtra) Cyan500.copy(alpha = 0.25f) else Slate800,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.testTag("btn_sub_rollover_basic_and_extra_${sub.id}")
                ) {
                    Text(
                        text = if (sub.isRolledOverBasicAndExtra) "✓ مرحّل: إضافية + أساسية" else "↪ ترحيل إضافية + أساسية",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Cyan300,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                    )
                }
            }

            Surface(
                onClick = onAddExtraPackage,
                color = Slate800,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.testTag("btn_extra_pkg_sub_${sub.id}")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "باقة إضافية",
                        tint = Gold300,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = "باقة إضافية",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryTextColor
                    )
                }
            }

            Surface(
                onClick = onArchive,
                color = Slate800,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.testTag("btn_archive_sub_${sub.id}")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Inventory2,
                        contentDescription = "أرشفة",
                        tint = Gold300,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = "أرشفة",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryTextColor
                    )
                }
            }

            Surface(
                onClick = onDelete,
                color = Rose500.copy(alpha = 0.14f),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.testTag("btn_delete_sub_${sub.id}")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "حذف",
                        tint = Rose400,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = "حذف",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Rose400
                    )
                }
            }
        }
        }
    }

    if (onCardClick != null) {
        Surface(
            onClick = onCardClick,
            color = bgColor,
            shape = RoundedCornerShape(18.dp),
            border = cardBorder,
            modifier = cardModifierWithTag
        ) {
            cardBodyContent()
        }
    } else {
        Surface(
            color = bgColor,
            shape = RoundedCornerShape(18.dp),
            border = cardBorder,
            modifier = cardModifierWithTag
        ) {
            cardBodyContent()
        }
    }
}

@Composable
private fun SmallIconBtn(
    icon: ImageVector,
    contentDescription: String,
    tint: Color,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        onClick = onClick,
        color = Slate800,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, Slate700),
        modifier = Modifier
            .size(30.dp)
            .testTag(testTag)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = tint,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}

@Composable
private fun BottomLineTabsBar(
    lines: List<RouterLine>,
    subscribers: List<Subscriber>,
    selectedLineId: String,
    onSelectLine: (String) -> Unit,
    onOpenAddLine: () -> Unit
) {
    Surface(
        color = Slate900.copy(alpha = 0.98f),
        border = BorderStroke(1.dp, Slate800),
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            LazyRow(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                item {
                    val isSelected = selectedLineId == "all"
                    Surface(
                        onClick = { onSelectLine("all") },
                        color = if (isSelected) Indigo600 else Slate950,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, if (isSelected) Indigo500 else Slate800),
                        modifier = Modifier.testTag("bottom_tab_all")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Text(
                                text = "الكل",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                color = if (isSelected) Color.White else Slate300
                            )
                            Box(
                                modifier = Modifier
                                    .background(Slate800, RoundedCornerShape(50))
                                    .padding(horizontal = 6.dp, vertical = 1.dp)
                            ) {
                                Text(
                                    text = subscribers.size.toString(),
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate300
                                )
                            }
                        }
                    }
                }

                items(lines, key = { it.id }) { line ->
                    val lineSubs = subscribers.filter { it.lineId == line.id }
                    val hasUnpaid = lineSubs.any { !it.paid }
                    val isSelected = selectedLineId == line.id
                    val shortName = line.name
                        .replace(Regex("خط\\s*"), "")
                        .replace(Regex("\\(يوم\\s*\\d+\\)"), "")
                        .trim()

                    Surface(
                        onClick = { onSelectLine(line.id) },
                        color = if (isSelected) Indigo600 else Slate950,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, if (isSelected) Indigo500 else Slate800),
                        modifier = Modifier.testTag("bottom_tab_${line.id}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Wifi,
                                contentDescription = null,
                                tint = if (isSelected) Color.White else Indigo400,
                                modifier = Modifier.size(12.dp)
                            )
                            Text(
                                text = shortName,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                color = if (isSelected) Color.White else Slate300
                            )
                            Box(
                                modifier = Modifier
                                    .background(
                                        if (hasUnpaid) Rose500 else Slate800,
                                        RoundedCornerShape(50)
                                    )
                                    .padding(horizontal = 6.dp, vertical = 1.dp)
                            ) {
                                Text(
                                    text = lineSubs.size.toString(),
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (hasUnpaid) Color.White else Slate400
                                )
                            }
                        }
                    }
                }
            }

            Surface(
                onClick = onOpenAddLine,
                color = Slate800,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Slate700),
                modifier = Modifier.testTag("btn_open_add_line")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "إضافة خط",
                        tint = Indigo300,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "إضافة خط",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Indigo300
                    )
                }
            }
        }
    }
}

@Composable
fun CompactSearchField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    resultCount: Int? = null,
    testTag: String = "compact_search_field",
    modifier: Modifier = Modifier
) {
    val isActive = value.isNotBlank()
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        textStyle = TextStyle(
            color = PrimaryTextColor,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            fontFeatureSettings = "tnum"
        ),
        cursorBrush = SolidColor(PrimaryAccent),
        modifier = modifier
            .fillMaxWidth()
            .testTag(testTag),
        decorationBox = { innerTextField ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .background(Slate900, RoundedCornerShape(16.dp))
                    .border(
                        width = 1.dp,
                        color = if (isActive) PrimaryAccent else BankingHairline,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "بحث",
                    tint = Slate400,
                    modifier = Modifier.size(18.dp)
                )
                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.CenterStart
                ) {
                    if (value.isEmpty()) {
                        Text(
                            text = placeholder,
                            fontSize = 13.sp,
                            color = Slate400,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    innerTextField()
                }
                if (resultCount != null) {
                    Box(
                        modifier = Modifier
                            .background(PrimaryAccentSoft, RoundedCornerShape(8.dp))
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = "$resultCount نتيجة",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryAccent
                        )
                    }
                }
                if (value.isNotEmpty()) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(CircleShape)
                            .background(Slate800)
                            .clickable { onValueChange("") }
                            .testTag("${testTag}_clear"),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Clear,
                            contentDescription = "مسح البحث",
                            tint = Slate400,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }
        }
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CompactHomeSubscriberSearchSection(
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    paymentFilter: PaymentFilter,
    onPaymentFilterChange: (PaymentFilter) -> Unit,
    sortBy: SubscriberSortBy = SubscriberSortBy.DEFAULT,
    sortDirection: SortDirection = SortDirection.ASC,
    onSortByChange: (SubscriberSortBy) -> Unit = {},
    onToggleSortDirection: () -> Unit = {},
    subscribers: List<Subscriber>,
    lines: List<RouterLine>,
    settings: AppSettings = AppSettings(),
    onTogglePaid: (Subscriber) -> Unit,
    onCopyPhoneSubscriber: (Subscriber) -> Unit,
    onEditSubscriber: (Subscriber) -> Unit,
    onOpenQuickProfile: (Subscriber) -> Unit = onEditSubscriber,
    onAddExtraPackageSubscriber: (Subscriber) -> Unit = {},
    onPostponeSubscriber: (Subscriber) -> Unit = {},
    onToggleTwoMonthsOverdueSubscriber: (Subscriber) -> Unit = {},
    onRolloverOverdueSubscriber: (Subscriber, String, Int?, Int?) -> Unit = { _, _, _, _ -> },
    onOpenSubscriberLine: (String) -> Unit,
    onOpenSubscriberInGroup: (Subscriber, String) -> Unit = { _, lineId -> onOpenSubscriberLine(lineId) }
) {
    val context = LocalContext.current
    val trimmedQuery = searchQuery.trim().lowercase()
    val isFilterActive = paymentFilter != PaymentFilter.ALL || trimmedQuery.isNotEmpty()

    val currentDay = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_MONTH)
    val unpaidCount = remember(subscribers) { subscribers.count { !it.paid } }
    val twoMonthsOverdueCount = remember(subscribers) { subscribers.count { it.isTwoMonthsOrMoreOverdue() } }
    val paidCount = remember(subscribers) { subscribers.count { it.paid } }
    val preRenewedCount = remember(subscribers) { subscribers.count { it.isPreRenewed } }

    val matchingSubscribers = remember(trimmedQuery, paymentFilter, subscribers, lines) {
        if (!isFilterActive) {
            emptyList()
        } else {
            subscribers.filter { sub ->
                val statusMatch = when (paymentFilter) {
                    PaymentFilter.ALL -> true
                    PaymentFilter.PAID -> sub.paid
                    PaymentFilter.UNPAID -> !sub.paid
                    PaymentFilter.OVERDUE_TWO_MONTHS -> sub.isTwoMonthsOrMoreOverdue()
                    PaymentFilter.PAID_NEXT_MONTH -> sub.isPreRenewed
                    PaymentFilter.VIP -> sub.labelColor.contains("vip", ignoreCase = true) ||
                        sub.labelColor.contains("مميز", ignoreCase = true) ||
                        sub.notes.contains("مميز", ignoreCase = true) ||
                        sub.notes.contains("vip", ignoreCase = true)
                    PaymentFilter.EXPIRING_SOON -> {
                        val diff = (sub.renewalDay - currentDay + 30) % 30
                        diff in 0..3 || sub.reminderEnabled
                    }
                }
                val lineName = lines.find { it.id == sub.lineId }?.name?.lowercase().orEmpty()
                val queryMatch = if (trimmedQuery.isEmpty()) {
                    true
                } else {
                    sub.name.lowercase().contains(trimmedQuery) ||
                        sub.phone.lowercase().contains(trimmedQuery) ||
                        sub.subscriptionNumber.lowercase().contains(trimmedQuery) ||
                        lineName.contains(trimmedQuery) ||
                        sub.notes.lowercase().contains(trimmedQuery)
                }
                statusMatch && queryMatch
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        CompactSearchField(
            value = searchQuery,
            onValueChange = onSearchChange,
            placeholder = "بحث بالاسم أو الرقم...",
            resultCount = if (isFilterActive) matchingSubscribers.size else null,
            testTag = "home_search_input"
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // الكل
            val isAllSelected = paymentFilter == PaymentFilter.ALL
            Surface(
                onClick = { onPaymentFilterChange(PaymentFilter.ALL) },
                color = if (isAllSelected) PrimaryAccent else Slate900,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, if (isAllSelected) PrimaryAccent else BankingHairline),
                modifier = Modifier.testTag("home_filter_all")
            ) {
                Text(
                    text = "الكل ${subscribers.size}",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isAllSelected) Color.White else PrimaryTextColor,
                    style = TextStyle(fontFeatureSettings = "tnum"),
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                )
            }

            // المتأخرين
            val isUnpaidSelected = paymentFilter == PaymentFilter.UNPAID
            Surface(
                onClick = { onPaymentFilterChange(PaymentFilter.UNPAID) },
                color = if (isUnpaidSelected) Rose600 else if (isLightThemeMode) Color(0xFFFFE4E6) else Rose950,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, Rose500.copy(alpha = 0.25f)),
                modifier = Modifier.testTag("home_filter_unpaid")
            ) {
                Text(
                    text = "المتأخرين $unpaidCount",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isUnpaidSelected) Color.White else Rose600,
                    style = TextStyle(fontFeatureSettings = "tnum"),
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                )
            }

            // المسددين
            val isPaidSelected = paymentFilter == PaymentFilter.PAID
            Surface(
                onClick = { onPaymentFilterChange(PaymentFilter.PAID) },
                color = if (isPaidSelected) Emerald600 else Slate900,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, if (isPaidSelected) Emerald600 else BankingHairline),
                modifier = Modifier.testTag("home_filter_paid")
            ) {
                Text(
                    text = "المسددين $paidCount",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isPaidSelected) Color.White else PrimaryTextColor,
                    style = TextStyle(fontFeatureSettings = "tnum"),
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                )
            }

            // تم الدفع للشهر الجديد
            val isNextMonthSelected = paymentFilter == PaymentFilter.PAID_NEXT_MONTH
            Surface(
                onClick = { onPaymentFilterChange(PaymentFilter.PAID_NEXT_MONTH) },
                color = if (isNextMonthSelected) PrimaryAccent else Slate900,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, if (isNextMonthSelected) PrimaryAccent else BankingHairline),
                modifier = Modifier.testTag("home_filter_paid_next_month")
            ) {
                Text(
                    text = "تم الدفع للشهر الجديد ($preRenewedCount)",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isNextMonthSelected) Color.White else PrimaryTextColor,
                    style = TextStyle(fontFeatureSettings = "tnum"),
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                )
            }

            // متأخر شهرين
            val isTwoMonthsSelected = paymentFilter == PaymentFilter.OVERDUE_TWO_MONTHS
            Surface(
                onClick = { onPaymentFilterChange(PaymentFilter.OVERDUE_TWO_MONTHS) },
                color = if (isTwoMonthsSelected) Rose600 else Slate900,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, if (isTwoMonthsSelected) Rose600 else BankingHairline),
                modifier = Modifier.testTag("home_filter_overdue_two_months")
            ) {
                Text(
                    text = "متأخر شهرين ($twoMonthsOverdueCount)",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isTwoMonthsSelected) Color.White else Rose600,
                    style = TextStyle(fontFeatureSettings = "tnum"),
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                )
            }
        }

        if (isFilterActive) {
            SortSelectorRow(
                sortBy = sortBy,
                sortDirection = sortDirection,
                onSortByChange = onSortByChange,
                onToggleDirection = onToggleSortDirection
            )

            val nowForSort = remember { System.currentTimeMillis() }
            val sortedMatchingSubscribers = remember(matchingSubscribers, sortBy, sortDirection, lines, nowForSort) {
                sortSubscribersList(matchingSubscribers, sortBy, sortDirection, lines, nowForSort)
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (sortedMatchingSubscribers.isEmpty()) {
                    Surface(
                        color = Slate900,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, BankingHairline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "لا يوجد مشترك مطابق للبحث أو الفلتر المحدد",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Slate400,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                } else {
                    sortedMatchingSubscribers.forEach { sub ->
                        val lineObj = lines.find {
                            it.id == sub.lineId ||
                                it.id.trim() == sub.lineId.trim() ||
                                it.name.trim() == sub.lineId.trim()
                        }
                        val targetLineId = lineObj?.id ?: sub.lineId
                        Box(modifier = Modifier.testTag("home_search_result_${sub.id}")) {
                            SubscriberItemCard(
                                sub = sub,
                                line = lineObj,
                                settings = settings,
                                effectiveRenewalDay = lineObj?.renewalDay ?: sub.renewalDay,
                                onTogglePaid = { onTogglePaid(sub) },
                                onCopyPhone = { onCopyPhoneSubscriber(sub) },
                                onEdit = { onEditSubscriber(sub) },
                                onOpenQuickProfile = { onOpenQuickProfile(sub) },
                                onOpenLine = targetLineId.takeIf { it.isNotBlank() }?.let { resolvedLineId ->
                                    { onOpenSubscriberInGroup(sub, resolvedLineId) }
                                },
                                onCardClick = targetLineId.takeIf { it.isNotBlank() }?.let { resolvedLineId ->
                                    { onOpenSubscriberInGroup(sub, resolvedLineId) }
                                },
                                onAddExtraPackage = { onAddExtraPackageSubscriber(sub) },
                                onPostponePayment = { onPostponeSubscriber(sub) },
                                onToggleTwoMonthsOverdue = { onToggleTwoMonthsOverdueSubscriber(sub) },
                                onRolloverOverdue = { mode, extraP, extraQ ->
                                    onRolloverOverdueSubscriber(sub, mode, extraP, extraQ)
                                },
                                onEarlyRenew = {},
                                onArchive = {},
                                onDelete = {}
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * نافذة إضافة أو تعديل باقة إضافية بسعر مخصص يحدده المستخدم لأي مشترك أو خط أساسي
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExtraPackageModal(
    title: String,
    subtitle: String,
    initialExtraQuota: Int,
    initialExtraPrice: Int,
    priceLabel: String,
    isSubscriber: Boolean,
    onDismiss: () -> Unit,
    onSave: (extraQuota: Int, extraPrice: Int, markUnpaid: Boolean) -> Unit
) {
    var pricePerGbInput by remember(initialExtraPrice, initialExtraQuota) {
        mutableStateOf(
            if (initialExtraQuota > 0 && initialExtraPrice > 0) {
                (initialExtraPrice / initialExtraQuota).coerceAtLeast(1).toString()
            } else {
                "12"
            }
        )
    }
    var extraQuotaInput by remember(initialExtraQuota) {
        mutableStateOf(if (initialExtraQuota > 0) initialExtraQuota.toString() else "")
    }
    var extraPriceInput by remember(initialExtraPrice, initialExtraQuota) {
        mutableStateOf(
            if (initialExtraPrice > 0) initialExtraPrice.toString()
            else if (initialExtraQuota > 0) (initialExtraQuota * 12).toString()
            else ""
        )
    }
    var markUnpaid by remember { mutableStateOf(true) }

    val rate = pricePerGbInput.toIntOrNull()?.coerceAtLeast(1) ?: 12
    val quickQuotas = listOf(5, 10, 15, 20, 30, 50, 100)
    val quickRates = listOf(10, 12, 15, 20, 25)

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .border(1.dp, Amber400.copy(alpha = 0.5f), RoundedCornerShape(22.dp)),
            shape = RoundedCornerShape(22.dp),
            color = Slate900
        ) {
            Column(
                modifier = Modifier
                    .padding(18.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(Amber500.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                                .border(1.dp, Amber400.copy(alpha = 0.45f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = null,
                                tint = Amber300
                            )
                        }
                        Column {
                            Text(
                                text = title,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Black,
                                color = PrimaryTextColor
                            )
                            Text(
                                text = subtitle,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400
                            )
                        }
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "إغلاق",
                            tint = Slate400
                        )
                    }
                }

                HorizontalDivider(color = Slate800)

                // Rate Setting Section (سعر الجيجا الواحدة)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Cyan950.copy(alpha = 0.4f), RoundedCornerShape(14.dp))
                        .border(1.dp, Cyan500.copy(alpha = 0.45f), RoundedCornerShape(14.dp))
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text("⚡", fontSize = 15.sp)
                            Text(
                                text = "تحديد سعر الجيجا الواحدة (ج.م/GB):",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Black,
                                color = Cyan300
                            )
                        }
                        Box(
                            modifier = Modifier
                                .background(Cyan500.copy(alpha = 0.25f), RoundedCornerShape(50))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "الافتراضي 12 ج/GB",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Black,
                                color = Cyan300
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = pricePerGbInput,
                            onValueChange = { input ->
                                val clean = input.filter { ch -> ch.isDigit() }
                                pricePerGbInput = clean
                                val newRate = clean.toIntOrNull()
                                val currentGb = extraQuotaInput.toIntOrNull()
                                if (newRate != null && newRate > 0 && currentGb != null && currentGb > 0) {
                                    extraPriceInput = (currentGb * newRate).toString()
                                }
                            },
                            placeholder = { Text("12", fontSize = 12.sp, color = Slate400) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(10.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Cyan400,
                                unfocusedBorderColor = Slate700,
                                focusedContainerColor = Slate950,
                                unfocusedContainerColor = Slate950
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("input_rate_per_gb")
                        )

                        // Quick rate chips
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.weight(2f)
                        ) {
                            quickRates.forEach { presetRate ->
                                val isSelected = pricePerGbInput == presetRate.toString()
                                Surface(
                                    onClick = {
                                        pricePerGbInput = presetRate.toString()
                                        val currentGb = extraQuotaInput.toIntOrNull()
                                        if (currentGb != null && currentGb > 0) {
                                            extraPriceInput = (currentGb * presetRate).toString()
                                        }
                                    },
                                    color = if (isSelected) Cyan500.copy(alpha = 0.3f) else Slate950,
                                    shape = RoundedCornerShape(8.dp),
                                    border = BorderStroke(1.dp, if (isSelected) Cyan400 else Slate800)
                                ) {
                                    Text(
                                        text = "$presetRate ج/GB",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Black,
                                        color = if (isSelected) Cyan300 else Slate300,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 5.dp)
                                    )
                                }
                            }
                        }
                    }

                    val currentGb = extraQuotaInput.toIntOrNull() ?: 0
                    val calculatedTotal = currentGb * rate
                    Text(
                        text = if (currentGb > 0)
                            "✓ المعادلة الحالية: $currentGb GB × $rate ج.م ⟵ الناتج الإجمالي = $calculatedTotal ج.م"
                        else
                            "مثال: عند اختيار 10 GB بسعر $rate ج/GB ⟵ الإجمالي تلقائياً = ${10 * rate} ج.م",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryTextColor
                    )
                }

                // Custom Extra GB Input
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "عدد الجيجات الإضافية (GB):",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black,
                        color = Indigo300
                    )
                    OutlinedTextField(
                        value = extraQuotaInput,
                        onValueChange = { input ->
                            val clean = input.filter { ch -> ch.isDigit() }
                            extraQuotaInput = clean
                            val gb = clean.toIntOrNull()
                            if (gb != null && gb > 0) {
                                extraPriceInput = (gb * rate).toString()
                            } else if (clean.isEmpty()) {
                                extraPriceInput = ""
                            }
                        },
                        placeholder = { Text("اكتب عدد الجيجات (مثلاً: 10 أو 20)...", fontSize = 12.sp, color = Slate400) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Indigo400,
                            unfocusedBorderColor = Slate700,
                            focusedContainerColor = Slate950,
                            unfocusedContainerColor = Slate950
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_extra_pkg_quota")
                    )

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        quickQuotas.forEach { presetGb ->
                            val isSelected = extraQuotaInput == presetGb.toString()
                            val calculatedPrice = presetGb * rate
                            Surface(
                                onClick = {
                                    extraQuotaInput = presetGb.toString()
                                    extraPriceInput = calculatedPrice.toString()
                                },
                                color = if (isSelected) Indigo500.copy(alpha = 0.28f) else Slate950,
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, if (isSelected) Indigo400 else Slate800)
                            ) {
                                Text(
                                    text = "+$presetGb GB ($calculatedPrice ج)",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Black,
                                    color = if (isSelected) Indigo300 else Slate300,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }

                // Custom Price Input
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = priceLabel,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black,
                        color = Amber300
                    )
                    OutlinedTextField(
                        value = extraPriceInput,
                        onValueChange = { input ->
                            val clean = input.filter { ch -> ch.isDigit() }
                            extraPriceInput = clean
                        },
                        placeholder = { Text("السعر الإجمالي للباقة الإضافية (مثلاً: 120 ج.م)...", fontSize = 12.sp, color = Slate400) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Amber400,
                            unfocusedBorderColor = Slate700,
                            focusedContainerColor = Slate950,
                            unfocusedContainerColor = Slate950
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_extra_pkg_price")
                    )

                    // Quick Price Chips based on current rate
                    val dynamicQuickPrices = quickQuotas.map { it * rate }
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        dynamicQuickPrices.forEachIndexed { index, presetPrice ->
                            val mappedGb = quickQuotas[index]
                            val isSelected = extraPriceInput == presetPrice.toString()
                            Surface(
                                onClick = {
                                    extraPriceInput = presetPrice.toString()
                                    extraQuotaInput = mappedGb.toString()
                                },
                                color = if (isSelected) Amber500.copy(alpha = 0.28f) else Slate950,
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, if (isSelected) Amber400 else Slate800)
                            ) {
                                Text(
                                    text = "$presetPrice ج.م ($mappedGb GB)",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Black,
                                    color = if (isSelected) Amber300 else Slate300,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }

                if (isSubscriber) {
                    val previewExtraPrice = extraPriceInput.toIntOrNull()?.coerceAtLeast(0) ?: 0
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(Slate950)
                            .border(1.dp, Amber500.copy(alpha = 0.45f), RoundedCornerShape(10.dp))
                            .clickable { markUnpaid = !markUnpaid }
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Checkbox(
                                checked = markUnpaid,
                                onCheckedChange = { markUnpaid = it },
                                colors = CheckboxDefaults.colors(checkedColor = Amber500)
                            )
                            Text(
                                text = "تحويل المبلغ غير المسدد إلى ثمن الباقة الإضافية فقط (${previewExtraPrice} ج.م)",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                color = Amber300
                            )
                        }
                        Text(
                            text = "✓ سيظهر المبلغ غير المسدد للمشترك بقيمة الباقة الإضافية فقط دون احتساب الباقة الأساسية مرة أخرى.",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Emerald300,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }

                // Actions
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (initialExtraPrice > 0 || initialExtraQuota > 0) {
                        OutlinedButton(
                            onClick = { onSave(0, 0, false) },
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, Rose500.copy(alpha = 0.5f)),
                            modifier = Modifier.testTag("btn_clear_extra_pkg")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = null,
                                tint = Rose400,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "إلغاء الباقة الإضافية",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                color = Rose300
                            )
                        }
                    } else {
                        Spacer(modifier = Modifier.width(4.dp))
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = onDismiss,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, Slate700)
                        ) {
                            Text("إغلاق", color = Slate300)
                        }
                        Button(
                            onClick = {
                                val priceVal = extraPriceInput.toIntOrNull()?.coerceAtLeast(0) ?: 0
                                val quotaVal = extraQuotaInput.toIntOrNull()?.coerceAtLeast(0) ?: 0
                                onSave(quotaVal, priceVal, markUnpaid)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Amber500),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("btn_save_extra_pkg")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = Slate950,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = "حفظ الباقة الإضافية",
                                fontWeight = FontWeight.Black,
                                color = Slate950
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(28.dp))
            }
        }
    }
}

@Composable
fun WeGoldBottomNavigationBar(
    selectedTab: Int,
    unpaidCount: Int,
    linesCount: Int,
    onSelectTab: (Int) -> Unit,
    onOpenCashFlow: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = Slate900,
        modifier = modifier
            .fillMaxWidth()
            .testTag("we_gold_bottom_navigation_bar")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
        ) {
            HorizontalDivider(thickness = 1.dp, color = BankingHairline)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BottomNavItem(
                    title = "الرئيسية",
                    icon = Icons.Outlined.Home,
                    isSelected = selectedTab == 0,
                    badgeText = null,
                    onClick = { onSelectTab(0) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("bottom_nav_home")
                )
                BottomNavItem(
                    title = "الخطوط",
                    icon = Icons.Outlined.Router,
                    isSelected = selectedTab == 1,
                    badgeText = null,
                    onClick = { onSelectTab(1) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("bottom_nav_lines")
                )
                BottomNavItem(
                    title = "المتأخرين",
                    icon = Icons.Outlined.Group,
                    isSelected = selectedTab == 2,
                    badgeText = if (unpaidCount > 0) unpaidCount.toString() else null,
                    isAlertBadge = unpaidCount > 0,
                    onClick = { onSelectTab(2) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("bottom_nav_unpaid")
                )
                BottomNavItem(
                    title = "الميزانية",
                    icon = Icons.Outlined.AccountBalanceWallet,
                    isSelected = selectedTab == 3,
                    badgeText = null,
                    onClick = {
                        onSelectTab(3)
                        onOpenCashFlow()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("bottom_nav_cash_flow")
                )
            }
        }
    }
}

@Composable
private fun BottomNavItem(
    title: String,
    icon: ImageVector,
    isSelected: Boolean,
    badgeText: String?,
    isAlertBadge: Boolean = false,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeContentColor = PrimaryAccent
    val inactiveContentColor = Slate400

    Box(
        modifier = modifier
            .heightIn(min = 52.dp)
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp, horizontal = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Box(contentAlignment = Alignment.TopEnd) {
                Box(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 1.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = if (isSelected) activeContentColor else inactiveContentColor,
                        modifier = Modifier.size(22.dp)
                    )
                }
                if (!badgeText.isNullOrBlank()) {
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(if (isAlertBadge) Rose600 else PrimaryAccent)
                            .padding(horizontal = 5.dp, vertical = 1.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = badgeText,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            style = TextStyle(fontFeatureSettings = "tnum"),
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            }
            Text(
                text = title,
                fontSize = 11.sp,
                fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.SemiBold,
                color = if (isSelected) activeContentColor else inactiveContentColor,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
