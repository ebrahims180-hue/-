package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.AppSettings
import com.example.model.RouterLine
import com.example.model.Subscriber
import com.example.ui.theme.Amber300
import com.example.ui.theme.Amber400
import com.example.ui.theme.Amber500
import com.example.ui.theme.Cyan300
import com.example.ui.theme.Cyan400
import com.example.ui.theme.Cyan500
import com.example.ui.theme.Cyan950
import com.example.ui.theme.Emerald300
import com.example.ui.theme.Emerald400
import com.example.ui.theme.Emerald500
import com.example.ui.theme.Gold300
import com.example.ui.theme.Gold400
import com.example.ui.theme.Gold500
import com.example.ui.theme.Gold950
import com.example.ui.theme.Indigo300
import com.example.ui.theme.Indigo400
import com.example.ui.theme.Indigo500
import com.example.ui.theme.Indigo950
import com.example.ui.theme.Rose300
import com.example.ui.theme.Rose400
import com.example.ui.theme.Rose500
import com.example.ui.theme.Rose950
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate400
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate900
import com.example.ui.theme.Slate950
import com.example.util.ReminderScheduler
import com.example.util.RenewalReminderReceiver
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

private fun fmtMoney(value: Int): String =
    NumberFormat.getNumberInstance(Locale.US).format(value)

private val ARABIC_MONTH_NAMES = listOf(
    "يناير", "فبراير", "مارس", "أبريل", "مايو", "يونيو",
    "يوليو", "أغسطس", "سبتمبر", "أكتوبر", "نوفمبر", "ديسمبر"
)

private val ARABIC_WEEKDAYS_SHORT = listOf(
    "سبت", "أحد", "اثنين", "ثلاثاء", "أربعاء", "خميس", "جمعة"
)

/**
 * شريط مصغّر وأنيق في الصفحة الرئيسية (بدلاً من إظهار جدول التقويم في الرئيسية):
 * يعرض زر فتح نافذة التقويم المصغّر + زر فتح قائمة المشتركين المؤرشفين + زر تجربة تنبيه الـ 48 ساعة.
 */
@Composable
fun TwoDayUpcomingRenewalAlertStrip(
    subscribers: List<Subscriber>,
    archivedCount: Int = 0,
    lines: List<RouterLine>,
    onOpenCalendarModal: () -> Unit = {},
    onOpenArchivedModal: () -> Unit = {},
    onOpenEarlyRenewalRolloverModal: () -> Unit = {},
    onSyncAllReminders: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val activeSubs = remember(subscribers) { subscribers.filter { !it.isArchived } }
    val preRenewedSubs = remember(activeSubs) { activeSubs.filter { it.isPreRenewed } }
    val preRenewedMoney = remember(preRenewedSubs) { preRenewedSubs.sumOf { it.effectivePreRenewedAmount } }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .testTag("two_day_renewal_alert_strip"),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // 1. Dedicated Early Renewal & Paid for New Month Icon Strip (تم الدفع للشهر الجديد وترحيل الفلوس 🚀💰)
        Surface(
            onClick = onOpenEarlyRenewalRolloverModal,
            color = Color.Transparent,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(
                width = 1.3.dp,
                color = if (preRenewedSubs.isNotEmpty()) Emerald400 else Gold400.copy(alpha = 0.65f)
            ),
            modifier = Modifier
                .weight(1f)
                .testTag("btn_open_early_renewal_rollover_modal")
        ) {
            Row(
                modifier = Modifier
                    .background(
                        Brush.horizontalGradient(
                            if (preRenewedSubs.isNotEmpty()) {
                                listOf(Color(0xFF062C22), Indigo950.copy(alpha = 0.92f), Gold950.copy(alpha = 0.85f))
                            } else {
                                listOf(Slate900, Color(0xFF14182E), Gold950.copy(alpha = 0.6f))
                            }
                        )
                    )
                    .padding(horizontal = 10.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(
                            if (preRenewedSubs.isNotEmpty()) Emerald500.copy(alpha = 0.25f) else Gold500.copy(alpha = 0.22f),
                            RoundedCornerShape(10.dp)
                        )
                        .border(
                            1.dp,
                            if (preRenewedSubs.isNotEmpty()) Emerald400 else Gold400,
                            RoundedCornerShape(10.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🚀", fontSize = 15.sp)
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "دفع الشهر الجديد وترحيل الفلوس 💰🚀",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = if (preRenewedSubs.isNotEmpty()) Emerald300 else Gold300,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = if (preRenewedSubs.isNotEmpty()) {
                            "دفع الشهر الجديد: ${preRenewedSubs.size} مشترك • +${fmtMoney(preRenewedMoney)} ج.م مضافة للأرباح ✓"
                        } else {
                            "تسجيل دفعات الشهر الجديد المسبقة وإضافتها للأرباح"
                        },
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (preRenewedSubs.isNotEmpty()) Color.White else Slate300,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Surface(
                    color = if (preRenewedSubs.isNotEmpty()) Emerald500.copy(alpha = 0.25f) else Gold500.copy(alpha = 0.22f),
                    shape = RoundedCornerShape(9.dp),
                    border = BorderStroke(
                        1.dp,
                        if (preRenewedSubs.isNotEmpty()) Emerald400 else Gold400
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Autorenew,
                            contentDescription = "ترحيل",
                            tint = if (preRenewedSubs.isNotEmpty()) Emerald300 else Gold300,
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = if (preRenewedSubs.isNotEmpty()) "${fmtMoney(preRenewedMoney)} ج" else "ترحيل",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = if (preRenewedSubs.isNotEmpty()) Emerald300 else Gold300,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            }
        }

        // 2. Archived Subscribers List Button (قائمة المشتركين المؤرشفين)
        Surface(
            onClick = onOpenArchivedModal,
            color = Color.Transparent,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(
                width = 1.2.dp,
                color = if (archivedCount > 0) Amber400.copy(alpha = 0.75f) else Slate700
            ),
            modifier = Modifier.testTag("btn_open_archived_subscribers_modal")
        ) {
            Row(
                modifier = Modifier
                    .background(
                        Brush.horizontalGradient(
                            listOf(Slate900, Slate950)
                        )
                    )
                    .padding(horizontal = 10.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .background(Amber500.copy(alpha = 0.18f), RoundedCornerShape(9.dp))
                        .border(1.dp, Amber400.copy(alpha = 0.6f), RoundedCornerShape(9.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("📦", fontSize = 14.sp)
                }
                Column {
                    Text(
                        text = "المؤرشفين",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = Gold300,
                        maxLines = 1,
                        softWrap = false
                    )
                    Text(
                        text = "$archivedCount مشترك",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (archivedCount > 0) Amber300 else Slate400,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }
    }
}

/**
 * قسم التقويم التفاعلي المصغّر (يُعرض داخل نافذة التقويم المنبثقة فقط ولا يأخذ مساحة في الصفحة الرئيسية).
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InAppRenewalCalendarSection(
    subscribers: List<Subscriber>,
    lines: List<RouterLine>,
    onTogglePaid: (Subscriber) -> Unit,
    onCopyPhoneSubscriber: (Subscriber) -> Unit,
    onSyncAllReminders: () -> Unit,
    onOpenFullModal: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val activeSubscribers = remember(subscribers) { subscribers.filter { !it.isArchived } }
    val nowCal = remember { Calendar.getInstance() }
    val currentYear = nowCal.get(Calendar.YEAR)
    val currentMonth = nowCal.get(Calendar.MONTH)
    val todayDayOfMonth = nowCal.get(Calendar.DAY_OF_MONTH)

    var displayedYear by remember { mutableIntStateOf(currentYear) }
    var displayedMonth by remember { mutableIntStateOf(currentMonth) }

    val linesById = remember(lines) { lines.associateBy { it.id } }

    data class CalendarSubscriberEntry(
        val subscriber: Subscriber,
        val lineName: String,
        val renewalDay: Int,
        val twoDayAlertDay: Int,
        val nextAlertTimeMillis: Long,
        val daysUntilRenewal: Int
    )

    val calendarEntries = remember(activeSubscribers, linesById, displayedYear, displayedMonth) {
        activeSubscribers.map { sub ->
            val line = linesById[sub.lineId]
            val effDay = (line?.renewalDay ?: sub.renewalDay).coerceIn(1, 28)
            val alertDay = ReminderScheduler.getTwoDayAdvanceAlertDayInMonth(
                renewalDay = effDay,
                year = displayedYear,
                monthZeroBased = displayedMonth
            )
            CalendarSubscriberEntry(
                subscriber = sub,
                lineName = line?.name ?: "خط عام",
                renewalDay = effDay,
                twoDayAlertDay = alertDay,
                nextAlertTimeMillis = ReminderScheduler.calculateNext48hReminderTimeMillis(effDay),
                daysUntilRenewal = ReminderScheduler.calculateDaysUntilRenewal(effDay)
            )
        }
    }

    val defaultSelectedDay = remember(todayDayOfMonth) {
        when {
            todayDayOfMonth in listOf(1, 14, 16, 29, 30) -> todayDayOfMonth
            todayDayOfMonth < 16 -> 16
            else -> 1
        }
    }
    var selectedCalendarDay by remember { mutableIntStateOf(defaultSelectedDay) }

    val monthCal = remember(displayedYear, displayedMonth) {
        Calendar.getInstance().apply {
            set(Calendar.YEAR, displayedYear)
            set(Calendar.MONTH, displayedMonth)
            set(Calendar.DAY_OF_MONTH, 1)
        }
    }
    val maxDaysInMonth = remember(monthCal) { monthCal.getActualMaximum(Calendar.DAY_OF_MONTH) }
    val firstDayOffsetFromSaturday = remember(monthCal) {
        val dow = monthCal.get(Calendar.DAY_OF_WEEK)
        when (dow) {
            Calendar.SATURDAY -> 0
            Calendar.SUNDAY -> 1
            Calendar.MONDAY -> 2
            Calendar.TUESDAY -> 3
            Calendar.WEDNESDAY -> 4
            Calendar.THURSDAY -> 5
            else -> 6
        }
    }

    val renewalsByDay = remember(calendarEntries) {
        calendarEntries.groupBy { it.renewalDay }
    }
    val twoDayAlertsByDay = remember(calendarEntries) {
        calendarEntries.groupBy { it.twoDayAlertDay }
    }

    val selectedDayRenewals = renewalsByDay[selectedCalendarDay].orEmpty()
    val selectedDayAlerts = twoDayAlertsByDay[selectedCalendarDay].orEmpty()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(listOf(Slate900, Slate950)),
                RoundedCornerShape(18.dp)
            )
            .border(
                1.dp,
                Brush.horizontalGradient(
                    listOf(Cyan400.copy(alpha = 0.6f), Gold400.copy(alpha = 0.6f))
                ),
                RoundedCornerShape(18.dp)
            )
            .padding(10.dp)
            .testTag("in_app_renewal_calendar_section"),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // 1. Compact Header + Activate All Button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "مسجل تلقائياً: ${activeSubscribers.size} مشترك نشط",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "ينبهك تلقائياً قبل التجديد بيومين (48 ساعة) 🔔",
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    color = Gold300,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Surface(
                onClick = onSyncAllReminders,
                color = Emerald500.copy(alpha = 0.2f),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, Emerald400),
                modifier = Modifier.testTag("btn_sync_calendar_reminders")
            ) {
                Text(
                    text = "تحديث التنبيهات 🔔",
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Black,
                    color = Emerald300,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                )
            }
        }

        // 2. Quick Jump Pills
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val day1AlertDay = ReminderScheduler.getTwoDayAdvanceAlertDayInMonth(1, displayedYear, displayedMonth)
            val quickPills = listOf(
                Triple(1, "📅 يوم 1 (${renewalsByDay[1]?.size ?: 0})", Cyan400),
                Triple(14, "🔔 يوم 14 (تنبيه 16)", Amber400),
                Triple(16, "🗓️ يوم 16 (${renewalsByDay[16]?.size ?: 0})", Gold400),
                Triple(day1AlertDay, "🔔 يوم $day1AlertDay (تنبيه 1)", Rose400)
            )
            quickPills.forEach { (targetDay, label, accent) ->
                val isSel = selectedCalendarDay == targetDay
                Surface(
                    onClick = { selectedCalendarDay = targetDay },
                    color = if (isSel) accent.copy(alpha = 0.24f) else Slate950,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(if (isSel) 1.4.dp else 1.dp, if (isSel) accent else Slate800),
                    modifier = Modifier.testTag("calendar_quick_pill_day_$targetDay")
                ) {
                    Text(
                        text = label,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Black,
                        color = if (isSel) Color.White else Slate300,
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }

        // 3. Compact Month Navigation Bar
        Surface(
            color = Slate950,
            shape = RoundedCornerShape(10.dp),
            border = BorderStroke(1.dp, Slate800),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    onClick = {
                        if (displayedMonth == 0) {
                            displayedMonth = 11
                            displayedYear -= 1
                        } else {
                            displayedMonth -= 1
                        }
                    },
                    color = Slate900,
                    shape = RoundedCornerShape(6.dp),
                    border = BorderStroke(1.dp, Slate700),
                    modifier = Modifier.testTag("btn_calendar_prev_month")
                ) {
                    Text(
                        text = "◀ السابق",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate300,
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                    )
                }

                Text(
                    text = "${ARABIC_MONTH_NAMES[displayedMonth.coerceIn(0, 11)]} $displayedYear",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Black,
                    color = Gold300,
                    maxLines = 1,
                    softWrap = false
                )

                Surface(
                    onClick = {
                        if (displayedMonth == 11) {
                            displayedMonth = 0
                            displayedYear += 1
                        } else {
                            displayedMonth += 1
                        }
                    },
                    color = Slate900,
                    shape = RoundedCornerShape(6.dp),
                    border = BorderStroke(1.dp, Slate700),
                    modifier = Modifier.testTag("btn_calendar_next_month")
                ) {
                    Text(
                        text = "القادم ▶",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate300,
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                    )
                }
            }
        }

        // 4. Compact Interactive Calendar Grid (36.dp row height)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Slate950, RoundedCornerShape(12.dp))
                .border(1.dp, Slate800, RoundedCornerShape(12.dp))
                .padding(6.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                ARABIC_WEEKDAYS_SHORT.forEach { dayTitle ->
                    Text(
                        text = dayTitle,
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Black,
                        color = Slate400,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            val totalCells = firstDayOffsetFromSaturday + maxDaysInMonth
            val rowsCount = (totalCells + 6) / 7

            for (rowIdx in 0 until rowsCount) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    for (colIdx in 0 until 7) {
                        val cellIndex = rowIdx * 7 + colIdx
                        val dayNum = cellIndex - firstDayOffsetFromSaturday + 1
                        if (dayNum in 1..maxDaysInMonth) {
                            val renewalCount = renewalsByDay[dayNum]?.size ?: 0
                            val alertCount = twoDayAlertsByDay[dayNum]?.size ?: 0
                            val isSelected = selectedCalendarDay == dayNum
                            val isToday = displayedYear == currentYear &&
                                displayedMonth == currentMonth &&
                                dayNum == todayDayOfMonth

                            val cellBg = when {
                                isSelected -> Indigo500.copy(alpha = 0.38f)
                                renewalCount > 0 -> Cyan950.copy(alpha = 0.85f)
                                alertCount > 0 -> Gold950.copy(alpha = 0.75f)
                                else -> Slate900.copy(alpha = 0.65f)
                            }
                            val cellBorder = when {
                                isSelected -> Gold300
                                isToday -> Emerald400
                                renewalCount > 0 -> Cyan400
                                alertCount > 0 -> Amber400.copy(alpha = 0.85f)
                                else -> Slate800
                            }

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(35.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(cellBg)
                                    .border(
                                        width = if (isSelected || isToday) 1.4.dp else 0.8.dp,
                                        color = cellBorder,
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                    .clickable { selectedCalendarDay = dayNum }
                                    .testTag("calendar_day_cell_$dayNum"),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Text(
                                        text = dayNum.toString(),
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Black,
                                        color = when {
                                            isSelected -> Color.White
                                            renewalCount > 0 -> Cyan300
                                            alertCount > 0 -> Amber300
                                            else -> Slate300
                                        },
                                        maxLines = 1,
                                        softWrap = false
                                    )

                                    if (renewalCount > 0) {
                                        Text(
                                            text = "📦$renewalCount",
                                            fontSize = 7.sp,
                                            fontWeight = FontWeight.Black,
                                            color = Cyan300,
                                            maxLines = 1,
                                            softWrap = false
                                        )
                                    } else if (alertCount > 0) {
                                        Text(
                                            text = "🔔$alertCount",
                                            fontSize = 7.sp,
                                            fontWeight = FontWeight.Black,
                                            color = Amber300,
                                            maxLines = 1,
                                            softWrap = false
                                        )
                                    }
                                }
                            }
                        } else {
                            Spacer(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(35.dp)
                            )
                        }
                    }
                }
            }
        }

        // 5. Selected Day Details
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Slate950, RoundedCornerShape(12.dp))
                .border(1.dp, Gold400.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                .padding(10.dp)
                .testTag("calendar_selected_day_details"),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "📌 مواعيد يوم $selectedCalendarDay ${ARABIC_MONTH_NAMES[displayedMonth.coerceIn(0, 11)]}:",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    color = Gold300,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )

                Text(
                    text = "تجديد: ${selectedDayRenewals.size} • تنبيه: ${selectedDayAlerts.size}",
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Black,
                    color = Cyan300,
                    maxLines = 1,
                    softWrap = false
                )
            }

            if (selectedDayRenewals.isEmpty() && selectedDayAlerts.isEmpty()) {
                Text(
                    text = "لا توجد باقات مسجلة في يوم $selectedCalendarDay — اضغط على يوم 1 أو 14 أو 16 أو 29.",
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    color = Slate400
                )
            } else {
                if (selectedDayAlerts.isNotEmpty()) {
                    Surface(
                        color = Amber500.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, Amber400.copy(alpha = 0.6f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "🔔 تنبيه قبل التجديد بيومين (${selectedDayAlerts.size} مشترك)",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = Amber300,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )

                            Surface(
                                onClick = {
                                    val firstEntry = selectedDayAlerts.first()
                                    RenewalReminderReceiver.showGroup48hAdvanceNotification(
                                        context = context,
                                        groupDay = firstEntry.renewalDay,
                                        totalSubsCount = selectedDayAlerts.size,
                                        unpaidCount = selectedDayAlerts.count { !it.subscriber.paid },
                                        totalExpectedAmount = selectedDayAlerts.sumOf { it.subscriber.totalPrice }
                                    )
                                },
                                color = Amber400,
                                shape = RoundedCornerShape(7.dp),
                                modifier = Modifier.testTag("btn_trigger_day_48h_notification")
                            ) {
                                Text(
                                    text = "إشعار الآن 🔔",
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Slate950,
                                    maxLines = 1,
                                    softWrap = false,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }

                val combinedEntries = (selectedDayRenewals + selectedDayAlerts)
                    .distinctBy { it.subscriber.id }

                Column(
                    verticalArrangement = Arrangement.spacedBy(5.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    combinedEntries.forEach { entry ->
                        val sub = entry.subscriber
                        val isRenewalTodayCell = entry.renewalDay == selectedCalendarDay
                        Surface(
                            color = Slate900,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(
                                1.dp,
                                when {
                                    sub.isPostponed -> Amber400.copy(alpha = 0.55f)
                                    sub.paid -> Emerald500.copy(alpha = 0.45f)
                                    else -> Rose500.copy(alpha = 0.5f)
                                }
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 8.dp, vertical = 6.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                                    ) {
                                        SubscriberStatusDot(
                                            status = resolveSubscriberVisualStatus(sub, entry.renewalDay),
                                            size = 8.dp
                                        )
                                        Text(
                                            text = if (sub.isPostponed) "⏳ ${sub.name}" else sub.name,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Black,
                                            color = Color.White,
                                            maxLines = 1,
                                            softWrap = false,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                    Text(
                                        text = if (isRenewalTodayCell) {
                                            "📦 تجديد يوم ${entry.renewalDay} • ${entry.lineName} • ${fmtMoney(sub.totalPrice)} ج"
                                        } else {
                                            "🔔 تنبيه قبل يومين (تجديد ${entry.renewalDay}) • ${fmtMoney(sub.totalPrice)} ج"
                                        },
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Slate300,
                                        maxLines = 1,
                                        softWrap = false,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(3.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    IconButton(
                                        onClick = {
                                            ReminderScheduler.sendImmediateTestNotification(
                                                context = context,
                                                name = sub.name,
                                                quota = sub.totalQuota,
                                                price = sub.totalPrice,
                                                renewalDay = entry.renewalDay
                                            )
                                        },
                                        modifier = Modifier.size(26.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.NotificationsActive,
                                            contentDescription = "تنبيه المشترك",
                                            tint = Amber300,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }

                                    IconButton(
                                        onClick = { onCopyPhoneSubscriber(sub) },
                                        modifier = Modifier.size(26.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.ContentCopy,
                                            contentDescription = "نسخ الرقم",
                                            tint = Cyan400,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }

                                    Surface(
                                        onClick = { onTogglePaid(sub) },
                                        color = if (sub.paid) Emerald500.copy(alpha = 0.22f) else Rose500.copy(alpha = 0.22f),
                                        shape = RoundedCornerShape(6.dp),
                                        border = BorderStroke(1.dp, if (sub.paid) Emerald400 else Rose400)
                                    ) {
                                        Text(
                                            text = if (sub.paid) "مسدد ✓" else "لم يدفع",
                                            fontSize = 8.sp,
                                            fontWeight = FontWeight.Black,
                                            color = if (sub.paid) Emerald300 else Rose300,
                                            maxLines = 1,
                                            softWrap = false,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * نافذة منبثقة مصغّرة لتقويم التجديدات الذكي والتنبيهات قبل موعد التجديد بيومين.
 */
@Composable
fun RenewalCalendarFullModal(
    subscribers: List<Subscriber>,
    lines: List<RouterLine>,
    onTogglePaid: (Subscriber) -> Unit,
    onCopyPhoneSubscriber: (Subscriber) -> Unit,
    onSyncAllReminders: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .heightIn(max = 580.dp)
                .testTag("renewal_calendar_full_modal"),
            shape = RoundedCornerShape(22.dp),
            color = Slate950,
            border = BorderStroke(1.5.dp, Gold400.copy(alpha = 0.7f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "📅 تقويم التجديدات والتنبيه قبل يومين",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Black,
                        color = Gold300,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(28.dp)
                            .testTag("btn_close_renewal_calendar_modal")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "إغلاق",
                            tint = Slate300,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                HorizontalDivider(color = Slate800)

                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    InAppRenewalCalendarSection(
                        subscribers = subscribers,
                        lines = lines,
                        onTogglePaid = onTogglePaid,
                        onCopyPhoneSubscriber = onCopyPhoneSubscriber,
                        onSyncAllReminders = onSyncAllReminders,
                        onOpenFullModal = null
                    )
                }

                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Gold500,
                        contentColor = Slate950
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp)
                ) {
                    Text(
                        text = "إغلاق التقويم",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black,
                        color = Slate950
                    )
                }
            }
        }
    }
}

/**
 * نافذة "قائمة المشتركين المؤرشفين" (الذين قاموا بإلغاء الاشتراك) مع إمكانية استعادتهم بضغطة زر أو حذفهم نهائياً.
 */
@Composable
fun ArchivedSubscribersModal(
    archivedSubscribers: List<Subscriber>,
    lines: List<RouterLine>,
    onRestoreSubscriber: (Subscriber) -> Unit,
    onPermanentDeleteSubscriber: (Subscriber) -> Unit,
    onDismiss: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    val linesById = remember(lines) { lines.associateBy { it.id } }

    val filteredArchived = remember(archivedSubscribers, searchQuery, linesById) {
        val q = searchQuery.trim().lowercase()
        if (q.isEmpty()) {
            archivedSubscribers
        } else {
            archivedSubscribers.filter { sub ->
                val lineName = linesById[sub.lineId]?.name?.lowercase().orEmpty()
                sub.name.lowercase().contains(q) ||
                    sub.phone.lowercase().contains(q) ||
                    sub.subscriptionNumber.lowercase().contains(q) ||
                    lineName.contains(q)
            }
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .heightIn(max = 600.dp)
                .testTag("archived_subscribers_modal"),
            shape = RoundedCornerShape(22.dp),
            color = Slate950,
            border = BorderStroke(1.5.dp, Amber400.copy(alpha = 0.7f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Amber500.copy(alpha = 0.2f), RoundedCornerShape(10.dp))
                                .border(1.dp, Amber400, RoundedCornerShape(10.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("📦", fontSize = 16.sp)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "قائمة المشتركين المؤرشفين (${archivedSubscribers.size})",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Black,
                                color = Gold300,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "المشتركون الذين ألغوا الاشتراك — يمكنك استعادتهم في أي وقت بضغطة زر",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(30.dp)
                            .testTag("btn_close_archived_subscribers_modal")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "إغلاق",
                            tint = Slate300
                        )
                    }
                }

                HorizontalDivider(color = Slate800)

                if (archivedSubscribers.isNotEmpty()) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        singleLine = true,
                        placeholder = {
                            Text(
                                text = "ابحث في المشتركين المؤرشفين بالاسم أو الرقم...",
                                fontSize = 11.sp,
                                color = Slate400,
                                maxLines = 1,
                                softWrap = false
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null,
                                tint = Gold400,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Gold400,
                            unfocusedBorderColor = Slate700,
                            focusedContainerColor = Slate900,
                            unfocusedContainerColor = Slate900
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_search_archived_subscribers")
                    )
                }

                // Archived List
                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (filteredArchived.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Slate900.copy(alpha = 0.65f), RoundedCornerShape(14.dp))
                                .border(1.dp, Slate800, RoundedCornerShape(14.dp))
                                .padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text("📦", fontSize = 28.sp)
                                Text(
                                    text = if (archivedSubscribers.isEmpty()) {
                                        "لا يوجد مشتركون في الأرشيف حالياً"
                                    } else {
                                        "لا توجد نتائج مطابقة للبحث"
                                    },
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Slate300,
                                    maxLines = 1,
                                    softWrap = false
                                )
                                Text(
                                    text = "عند إلغاء اشتراك أي مشترك، اضغط على زر «أرشفة 📦» بجانب اسمه للاحتفاظ ببياناته هنا بدلاً من حذفه نهائياً.",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate400,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    } else {
                        filteredArchived.forEach { sub ->
                            val lineName = linesById[sub.lineId]?.name ?: "خط عام"
                            val archiveDateText = remember(sub.archivedAtMillis) {
                                if (sub.archivedAtMillis > 0L) {
                                    SimpleDateFormat("yyyy/MM/dd", Locale.US).format(Date(sub.archivedAtMillis))
                                } else {
                                    "مؤرشف"
                                }
                            }

                            Surface(
                                color = Slate900,
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, Amber400.copy(alpha = 0.45f)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("archived_sub_card_${sub.id}")
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(
                                            modifier = Modifier.weight(1f),
                                            verticalArrangement = Arrangement.spacedBy(2.dp)
                                        ) {
                                            Text(
                                                text = "📦 ${sub.name}",
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Black,
                                                color = Color.White,
                                                maxLines = 1,
                                                softWrap = false,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = "📞 ${sub.phone} • 📟 $lineName (يوم ${sub.renewalDay})",
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Cyan300,
                                                maxLines = 1,
                                                softWrap = false,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = "الباقة السابقة: ${sub.totalQuota} GB • ${fmtMoney(sub.totalPrice)} ج.م • تاريخ الأرشفة: $archiveDateText",
                                                fontSize = 9.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Slate400,
                                                maxLines = 1,
                                                softWrap = false,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        // زر استعادة المشترك إلى القائمة النشطة
                                        Surface(
                                            onClick = { onRestoreSubscriber(sub) },
                                            color = Emerald500.copy(alpha = 0.22f),
                                            shape = RoundedCornerShape(10.dp),
                                            border = BorderStroke(1.2.dp, Emerald400),
                                            modifier = Modifier
                                                .weight(1f)
                                                .testTag("btn_restore_archived_sub_${sub.id}")
                                        ) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(vertical = 7.dp, horizontal = 10.dp),
                                                horizontalArrangement = Arrangement.Center,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Restore,
                                                    contentDescription = null,
                                                    tint = Emerald300,
                                                    modifier = Modifier.size(15.dp)
                                                )
                                                Spacer(modifier = Modifier.width(5.dp))
                                                Text(
                                                    text = "استعادة المشترك ♻️",
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.Black,
                                                    color = Emerald300,
                                                    maxLines = 1,
                                                    softWrap = false
                                                )
                                            }
                                        }

                                        // زر الحذف النهائي من الأرشيف
                                        Surface(
                                            onClick = { onPermanentDeleteSubscriber(sub) },
                                            color = Rose500.copy(alpha = 0.18f),
                                            shape = RoundedCornerShape(10.dp),
                                            border = BorderStroke(1.dp, Rose400.copy(alpha = 0.65f)),
                                            modifier = Modifier.testTag("btn_permanent_delete_sub_${sub.id}")
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(vertical = 7.dp, horizontal = 10.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Delete,
                                                    contentDescription = "حذف نهائي",
                                                    tint = Rose300,
                                                    modifier = Modifier.size(14.dp)
                                                )
                                                Text(
                                                    text = "حذف نهائي",
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Black,
                                                    color = Rose300,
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
                }

                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Gold500,
                        contentColor = Slate950
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp)
                ) {
                    Text(
                        text = "إغلاق قائمة المؤرشفين",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black,
                        color = Slate950
                    )
                }
            }
        }
    }
}

/**
 * نافذة «التجديد المبكر قبل الشهر وترحيل الفلوس والباقات للشهر الجديد 🚀🔄»:
 * - تتيح تحديد المشتركين الذين جددوا ودفعوا قبل بدء الشهر الجديد لحفظ أموالهم في حصالة الشهر الجديد.
 * - تتيح ترحيل الفلوس والباقات والمشتركين للشهر الجديد بضغطة زر (للجميع أو لجروب يوم 1 أو جروب يوم 16)
 *   مع الاحتفاظ بالمجددين مبكراً كمسددين تلقائياً في الشهر الجديد!
 */
@Composable
fun EarlyRenewalAndRolloverModal(
    subscribers: List<Subscriber>,
    lines: List<RouterLine>,
    settings: AppSettings,
    onToggleEarlyRenewal: (Subscriber) -> Unit,
    onCopyPhoneSubscriber: (Subscriber) -> Unit,
    onExecuteRollover: (targetGroupDay: Int?, clearExtraPackages: Boolean) -> Unit,
    onDismiss: () -> Unit,
    nowMillis: Long = System.currentTimeMillis()
) {
    var searchQuery by remember { mutableStateOf("") }
    var filterMode by remember { mutableIntStateOf(0) } // 0 = الكل, 1 = المجددون مبكراً فقط, 2 = يوم 1, 3 = يوم 16
    var clearExtraPackagesOnRollover by remember { mutableStateOf(true) }

    val activeSubs = remember(subscribers) { subscribers.filter { !it.isArchived } }
    val linesById = remember(lines) { lines.associateBy { it.id } }

    val preRenewedSubs = remember(activeSubs) { activeSubs.filter { it.isPreRenewed } }
    val preRenewedTotalMoney = remember(preRenewedSubs) { preRenewedSubs.sumOf { it.effectivePreRenewedAmount } }
    val day1PreRenewed = remember(preRenewedSubs, linesById) {
        preRenewedSubs.filter { (linesById[it.lineId]?.renewalDay ?: it.renewalDay) == 1 }
    }
    val day16PreRenewed = remember(preRenewedSubs, linesById) {
        preRenewedSubs.filter { (linesById[it.lineId]?.renewalDay ?: it.renewalDay) == 16 }
    }

    val filteredSubscribers = remember(activeSubs, searchQuery, filterMode, linesById) {
        val q = searchQuery.trim().lowercase()
        activeSubs.filter { sub ->
            val effDay = linesById[sub.lineId]?.renewalDay ?: sub.renewalDay
            val matchesFilter = when (filterMode) {
                1 -> sub.isPreRenewed
                2 -> effDay == 1
                3 -> effDay == 16
                else -> true
            }
            val matchesSearch = q.isEmpty() ||
                sub.name.lowercase().contains(q) ||
                sub.phone.lowercase().contains(q) ||
                sub.subscriptionNumber.lowercase().contains(q) ||
                (linesById[sub.lineId]?.name?.lowercase()?.contains(q) == true)
            matchesFilter && matchesSearch
        }.sortedWith(
            compareByDescending<Subscriber> { it.isPreRenewed }
                .thenBy { linesById[it.lineId]?.renewalDay ?: it.renewalDay }
                .thenBy { it.name }
        )
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .heightIn(max = 650.dp)
                .testTag("early_renewal_rollover_modal"),
            shape = RoundedCornerShape(22.dp),
            color = Slate950,
            border = BorderStroke(1.5.dp, Emerald400.copy(alpha = 0.75f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .background(Emerald500.copy(alpha = 0.22f), RoundedCornerShape(10.dp))
                                .border(1.dp, Emerald400, RoundedCornerShape(10.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("🚀", fontSize = 18.sp)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "تم الدفع للشهر الجديد وترحيل الفلوس 🚀💰",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Black,
                                color = Gold300,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "🕒 متزامن: ${ReminderScheduler.formatLiveClockSummaryAr(nowMillis)}",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Cyan300,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(30.dp)
                            .testTag("btn_close_early_renewal_modal")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "إغلاق",
                            tint = Slate300,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                HorizontalDivider(color = Slate800)

                // 1. Live Financial Summary Cards (حصالة التجديد المبكر والفلوس المرحّلة)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Card A: Pre-renewed count
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .background(Slate900, RoundedCornerShape(12.dp))
                            .border(1.dp, Emerald400.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                            .padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "تم الدفع للشهر الجديد",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = Slate300,
                            maxLines = 1,
                            softWrap = false
                        )
                        Text(
                            text = "${preRenewedSubs.size} مشترك",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black,
                            color = Emerald300,
                            maxLines = 1,
                            softWrap = false
                        )
                        Text(
                            text = "يوم1 (${day1PreRenewed.size}) • يوم16 (${day16PreRenewed.size})",
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color = Slate400,
                            maxLines = 1,
                            softWrap = false
                        )
                    }

                    // Card B: Pre-renewed Money to Roll Over
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .background(Color(0xFF062C22), RoundedCornerShape(12.dp))
                            .border(1.2.dp, Emerald400, RoundedCornerShape(12.dp))
                            .padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "فلوس مرحّلة للشهر الجديد",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = Emerald300,
                            maxLines = 1,
                            softWrap = false
                        )
                        Text(
                            text = "${fmtMoney(preRenewedTotalMoney)} ج.م",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Black,
                            color = Gold300,
                            maxLines = 1,
                            softWrap = false
                        )
                        Text(
                            text = "محفوظة للشهر القادم ✓",
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }

                // 2. Rollover Action Box (ترحيل الفلوس والباقات للشهر الجديد الآن)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate900, RoundedCornerShape(14.dp))
                        .border(1.dp, Gold400.copy(alpha = 0.55f), RoundedCornerShape(14.dp))
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "🔄 ترحيل الفلوس والباقات وبدء الشهر الجديد (من دفع للشهر الجديد يظل مسدداً ✓):",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        color = Gold300,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { clearExtraPackagesOnRollover = !clearExtraPackagesOnRollover },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = clearExtraPackagesOnRollover,
                            onCheckedChange = { clearExtraPackagesOnRollover = it },
                            colors = CheckboxDefaults.colors(checkedColor = Emerald500),
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "تصفير الباقات الإضافية القديمة عند بدء الشهر الجديد",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = Slate300,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        // Rollover All
                        Surface(
                            onClick = { onExecuteRollover(null, clearExtraPackagesOnRollover) },
                            color = Emerald500.copy(alpha = 0.25f),
                            shape = RoundedCornerShape(9.dp),
                            border = BorderStroke(1.2.dp, Emerald400),
                            modifier = Modifier
                                .weight(1.2f)
                                .testTag("btn_rollover_all_new_month")
                        ) {
                            Text(
                                text = "🚀 ترحيل الشهر بالكامل",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = Emerald300,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                softWrap = false,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 8.dp)
                            )
                        }

                        // Rollover Day 1
                        Surface(
                            onClick = { onExecuteRollover(1, clearExtraPackagesOnRollover) },
                            color = Cyan500.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(9.dp),
                            border = BorderStroke(1.dp, Cyan400),
                            modifier = Modifier
                                .weight(0.9f)
                                .testTag("btn_rollover_day1_new_month")
                        ) {
                            Text(
                                text = "ترحيل جروب 1",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = Cyan300,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                softWrap = false,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 8.dp)
                            )
                        }

                        // Rollover Day 16
                        Surface(
                            onClick = { onExecuteRollover(16, clearExtraPackagesOnRollover) },
                            color = Gold500.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(9.dp),
                            border = BorderStroke(1.dp, Gold400),
                            modifier = Modifier
                                .weight(0.9f)
                                .testTag("btn_rollover_day16_new_month")
                        ) {
                            Text(
                                text = "ترحيل جروب 16",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = Gold300,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                softWrap = false,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                // 3. Filter Chips & Search Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    val chips = listOf(
                        0 to "الكل (${activeSubs.size})",
                        1 to "🚀 تم الدفع للشهر الجديد (${preRenewedSubs.size})",
                        2 to "جروب يوم 1",
                        3 to "جروب يوم 16"
                    )
                    chips.forEach { (idx, label) ->
                        val selected = filterMode == idx
                        Surface(
                            onClick = { filterMode = idx },
                            color = if (selected) Gold500.copy(alpha = 0.25f) else Slate900,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, if (selected) Gold400 else Slate700)
                        ) {
                            Text(
                                text = label,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Black,
                                color = if (selected) Gold300 else Slate300,
                                maxLines = 1,
                                softWrap = false,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            text = "ابحث باسم المشترك لتفعيل تم الدفع للشهر الجديد...",
                            fontSize = 10.sp,
                            color = Slate400,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "بحث",
                            tint = Gold300,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Emerald400,
                        unfocusedBorderColor = Slate700,
                        focusedContainerColor = Slate900,
                        unfocusedContainerColor = Slate900,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_search_early_renewal")
                )

                // 4. Subscribers List to Toggle Early Renewal
                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (filteredSubscribers.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 20.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "لا يوجد مشتركون مطابقون للفلتر الحالي",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400
                            )
                        }
                    } else {
                        filteredSubscribers.forEach { sub ->
                            val lineName = linesById[sub.lineId]?.name ?: "خط أساسي"
                            val effDay = linesById[sub.lineId]?.renewalDay ?: sub.renewalDay
                            val isPre = sub.isPreRenewed

                            Surface(
                                color = if (isPre) Color(0xFF062C22).copy(alpha = 0.85f) else Slate900,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(
                                    1.dp,
                                    if (isPre) Emerald400 else Slate800
                                ),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 10.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                                        ) {
                                            SubscriberStatusDot(
                                                status = resolveSubscriberVisualStatus(sub, effDay, nowMillis),
                                                size = 8.dp
                                            )
                                            Text(
                                                text = if (isPre) "🚀 ${sub.name}" else sub.name,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Black,
                                                color = if (isPre) Emerald300 else Color.White,
                                                maxLines = 1,
                                                softWrap = false,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                        Text(
                                            text = "${sub.effectiveQuotaCategory} • ${fmtMoney(sub.totalPrice)} ج.م • $lineName (يوم $effDay)",
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Slate300,
                                            maxLines = 1,
                                            softWrap = false,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        if (!sub.paid && !isPre) {
                                            val overdueMonths = sub.effectiveOverdueMonths(nowMillis)
                                            val delayLabel = sub.formatOverdueDurationAr(nowMillis, effDay)
                                            Text(
                                                text = "⏳ $delayLabel" +
                                                    if (overdueMonths >= 2) " (تراكمي ~${fmtMoney(sub.accumulatedOverdueEstimate(nowMillis))} ج)" else "",
                                                fontSize = 9.sp,
                                                fontWeight = FontWeight.Black,
                                                color = if (overdueMonths >= 2) Rose300 else Amber300,
                                                maxLines = 1,
                                                softWrap = false,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }

                                    // Copy Phone Number Button
                                    IconButton(
                                        onClick = { onCopyPhoneSubscriber(sub) },
                                        modifier = Modifier.size(28.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.ContentCopy,
                                            contentDescription = "نسخ الرقم",
                                            tint = Cyan400,
                                            modifier = Modifier.size(15.dp)
                                        )
                                    }

                                    // Toggle Early Renewal Button
                                    Surface(
                                        onClick = { onToggleEarlyRenewal(sub) },
                                        color = if (isPre) Emerald500.copy(alpha = 0.28f) else Gold500.copy(alpha = 0.2f),
                                        shape = RoundedCornerShape(8.dp),
                                        border = BorderStroke(
                                            1.dp,
                                            if (isPre) Emerald300 else Gold400
                                        ),
                                        modifier = Modifier.testTag("btn_modal_early_renew_${sub.id}")
                                    ) {
                                        Text(
                                            text = if (isPre) "✓ تم الدفع للشهر الجديد 🚀" else "💰 تم الدفع للشهر الجديد",
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Black,
                                            color = if (isPre) Emerald300 else Gold300,
                                            maxLines = 1,
                                            softWrap = false,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Gold500,
                        contentColor = Slate950
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp)
                ) {
                    Text(
                        text = "إغلاق نافذة التجديد المبكر والترحيل",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black,
                        color = Slate950
                    )
                }
            }
        }
    }
}
