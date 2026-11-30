package com.example.ui.components

import android.graphics.BitmapFactory
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import com.example.model.AppSettings
import com.example.model.WhatsAppMessageType
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.ui.graphics.Path
import kotlin.math.cos
import kotlin.math.sin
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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Router
import androidx.compose.material.icons.filled.Send
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.semantics.Role
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Warning
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import com.example.R
import com.example.model.CycleRenewalReport
import com.example.model.PackageGroup
import com.example.util.ExternalIntentHelper
import com.example.util.ReminderScheduler
import com.example.model.PackageGroupColors
import com.example.model.RouterLine
import com.example.model.Subscriber
import com.example.model.SubscriberLabels
import com.example.viewmodel.SortDirection
import com.example.viewmodel.SubscriberSortBy
import com.example.viewmodel.sortSubscribersList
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
import com.example.ui.theme.Rose300
import com.example.ui.theme.Rose400
import com.example.ui.theme.Rose500
import com.example.ui.theme.Rose600
import com.example.ui.theme.Rose950
import androidx.compose.ui.text.TextStyle
import com.example.ui.theme.BankingCardHighlight
import com.example.ui.theme.BankingHairline
import com.example.ui.theme.DarkCardSurface
import com.example.ui.theme.DarkElevatedControl
import com.example.ui.theme.PrimaryTextColor
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate400
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate900
import com.example.ui.theme.Slate950
import com.example.ui.theme.isLightThemeMode
import com.example.ui.theme.toggleLightDarkThemeMode
import com.example.viewmodel.PaymentFilter
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt

private fun fmtNum(value: Int): String =
    NumberFormat.getNumberInstance(Locale.US).format(value)

/**
 * جروبين لمواعيد التجديد (مغلقين افتراضياً لبساطة الواجهة):
 * عند الضغط على "جروب يوم 1" أو "جروب يوم 16" تظهر الأرقام الأساسية الخاصة به تحت الجروب.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RenewalDayGroupsSection(
    lines: List<RouterLine>,
    subscribers: List<Subscriber>,
    packageGroups: List<PackageGroup>,
    selectedLineId: String,
    selectedDayFilter: Int?,
    onSelectLineId: (String) -> Unit,
    onSelectDayFilter: (Int?) -> Unit,
    onAddExtraPackageToLine: (RouterLine) -> Unit = {},
    onRenewGroupCycle: (Int) -> Unit = {},
    nowMillis: Long = System.currentTimeMillis(),
    modifier: Modifier = Modifier
) {
    val day1Lines = remember(lines) { lines.filter { it.renewalDay == 1 } }
    val day16Lines = remember(lines) { lines.filter { it.renewalDay != 1 } }

    val day1LineIds = remember(day1Lines) { day1Lines.map { it.id }.toSet() }
    val day1Subs = remember(subscribers, day1LineIds) {
        subscribers.filter { it.lineId in day1LineIds || (it.renewalDay == 1 && it.lineId.isBlank()) }
    }
    val day1PaidCount = remember(day1Subs) { day1Subs.count { it.paid } }
    val day1Progress = if (day1Subs.isNotEmpty()) day1PaidCount.toFloat() / day1Subs.size.toFloat() else 0f

    val day16LineIds = remember(day16Lines) { day16Lines.map { it.id }.toSet() }
    val day16Subs = remember(subscribers, day16LineIds) {
        subscribers.filter { it.lineId in day16LineIds || (it.renewalDay != 1 && it.lineId.isBlank()) }
    }
    val day16PaidCount = remember(day16Subs) { day16Subs.count { it.paid } }
    val day16Progress = if (day16Subs.isNotEmpty()) day16PaidCount.toFloat() / day16Subs.size.toFloat() else 0f

    // Default active group in the segmented toggle: Day 16 (if it has lines, matching reference screenshot) or Day 1
    val defaultGroupDay = if (day16Lines.isNotEmpty()) 16 else 1
    val effectiveGroupDay = selectedDayFilter ?: defaultGroupDay
    val isDay16Active = effectiveGroupDay != 1
    val activeLines = if (isDay16Active) day16Lines else day1Lines
    val targetGroupDay = if (isDay16Active) 16 else 1

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("renewal_day_groups_section"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Segmented Pill Toggle (مُبدّل الجروبات الكبسولي المزدوج) بدون حدود مفرغة
        Surface(
            color = if (!isLightThemeMode) Color(0xFF141417) else Slate900,
            shape = RoundedCornerShape(50),
            shadowElevation = 4.dp,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // Right segment in RTL: جروب يوم 16 • 13%
                val day16Pct = (day16Progress * 100).roundToInt()
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize()
                        .clip(RoundedCornerShape(50))
                        .background(
                            if (isDay16Active) {
                                Brush.horizontalGradient(listOf(GoldMetallicLight, GoldMetallicDark))
                            } else {
                                Brush.horizontalGradient(listOf(Color.Transparent, Color.Transparent))
                            }
                        )
                        .clickable {
                            onSelectDayFilter(16)
                            onSelectLineId("all")
                        }
                        .testTag("renewal_group_day_16"),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "جروب يوم 16 • $day16Pct%",
                        fontSize = 14.sp,
                        fontWeight = if (isDay16Active) FontWeight.ExtraBold else FontWeight.Bold,
                        color = if (isDay16Active) GoldBadgeDarkText else Slate400,
                        style = TextStyle(fontFeatureSettings = "tnum"),
                        maxLines = 1,
                        softWrap = false
                    )
                }

                // Left segment in RTL: جروب يوم 1 • 75%
                val day1Pct = (day1Progress * 100).roundToInt()
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize()
                        .clip(RoundedCornerShape(50))
                        .background(
                            if (!isDay16Active) {
                                Brush.horizontalGradient(listOf(GoldMetallicLight, GoldMetallicDark))
                            } else {
                                Brush.horizontalGradient(listOf(Color.Transparent, Color.Transparent))
                            }
                        )
                        .clickable {
                            onSelectDayFilter(1)
                            onSelectLineId("all")
                        }
                        .testTag("renewal_group_day_1"),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "جروب يوم 1 • $day1Pct%",
                        fontSize = 14.sp,
                        fontWeight = if (!isDay16Active) FontWeight.ExtraBold else FontWeight.Bold,
                        color = if (!isDay16Active) GoldBadgeDarkText else Slate400,
                        style = TextStyle(fontFeatureSettings = "tnum"),
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }

        // 2. Section Header: "الأرقام الأساسية • جروب يوم 16" on Right, "اسحب أفقياً (6)" + Renewal trigger on Left
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "الأرقام الأساسية • جروب يوم $targetGroupDay",
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold,
                color = PrimaryTextColor,
                style = TextStyle(fontFeatureSettings = "tnum"),
                maxLines = 1,
                softWrap = false
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                if (selectedLineId != "all") {
                    Surface(
                        onClick = { onSelectLineId("all") },
                        color = Rose500.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "إغلاق الخط ✕",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Rose300,
                            maxLines = 1,
                            softWrap = false,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                Surface(
                    onClick = { onRenewGroupCycle(targetGroupDay) },
                    color = if (!isLightThemeMode) Color(0xFF141417) else Slate900,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.testTag("btn_renew_group_cycle_$targetGroupDay")
                ) {
                    Text(
                        text = "اسحب أفقياً (${activeLines.size})",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate300,
                        style = TextStyle(fontFeatureSettings = "tnum"),
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
            }
        }

        // 3. Symmetrical 3-Column Grid of Router Lines (شبكة الخطوط الأساسية 3 أعمدة متماثلة تماماً)
        var showOtherLinesWhenSelected by remember { mutableStateOf(true) }

        if (activeLines.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Slate900, RoundedCornerShape(18.dp))
                    .border(1.dp, BankingHairline, RoundedCornerShape(18.dp))
                    .padding(18.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "لا توجد خطوط مسجلة في جروب يوم $targetGroupDay حالياً. اضغط «إضافة خط» من الأعلى لإضافة أول خط.",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Slate400
                )
            }
        } else {
            val isLineSelected = selectedLineId != "all"
            val displayedLines = if (isLineSelected && !showOtherLinesWhenSelected) {
                activeLines.filter { it.id == selectedLineId }
            } else {
                activeLines
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("renewal_group_lines_horizontal_scroll"),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                val rows = displayedLines.chunked(3)
                rows.forEachIndexed { rowIndex, rowLines ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        rowLines.forEachIndexed { colIndex, line ->
                            val globalIndex = rowIndex * 3 + colIndex
                            val isHighlighted = selectedLineId == line.id || (selectedLineId == "all" && globalIndex == 0)
                            MainLineCard(
                                line = line,
                                subscribers = subscribers,
                                isSelected = selectedLineId == line.id,
                                isFeaturedGlow = isHighlighted,
                                iconVariantIndex = globalIndex,
                                onSelectLineId = {
                                    if (selectedLineId == it) {
                                        onSelectLineId("all")
                                    } else {
                                        onSelectLineId(it)
                                    }
                                },
                                onAddExtraPackageToLine = onAddExtraPackageToLine,
                                nowMillis = nowMillis,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(158.dp)
                            )
                        }
                        // Pad incomplete row with empty weighted spacers so every card stays exact 1/3 width
                        repeat((3 - rowLines.size).coerceAtLeast(0)) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }

                if (isLineSelected && activeLines.size > 1) {
                    Surface(
                        onClick = { showOtherLinesWhenSelected = !showOtherLinesWhenSelected },
                        color = Slate900,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, Gold500.copy(alpha = 0.45f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("btn_toggle_expand_other_lines")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (showOtherLinesWhenSelected) "▲ إبقاء الخط المختار فقط وإخفاء الباقي" else "⊞ إظهار جميع الخطوط في الشبكة (${activeLines.size})",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Gold400
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * بطاقة الخط الأساسي بتصميم Apple Wallet & Revolut Ultra-Crisp داخل شبكة 3 أعمدة متماثلة:
 * - خلفية داكنة (#121724) بإطار ذهبي واضح (يزداد توهجاً للبطاقة النشطة)
 * - زر + صغير في الزاوية لإضافة باقة إضافية مباشرة
 * - أيقونة ذهبية حادة (ميدالية 5G / راوتر بهوائيين / برج إشارة / شريحة ذكية)
 * - اسم الخط باللون الأبيض الناصع (#FFFFFF)
 * - كبسولة الجيجابايت السفلية بتدرج ذهبي معدني (#F6DC93 -> #D9A543) ونص داكن عريض (#0A0E17)
 */
@Composable
private fun MainLineCard(
    line: RouterLine,
    subscribers: List<Subscriber>,
    isSelected: Boolean,
    isFeaturedGlow: Boolean = false,
    iconVariantIndex: Int = 0,
    onSelectLineId: (String) -> Unit,
    onAddExtraPackageToLine: (RouterLine) -> Unit,
    nowMillis: Long = System.currentTimeMillis(),
    modifier: Modifier = Modifier
) {
    // حساب مجموع الجيجات المستهلكة للمشتركين على هذا الخط تلقائياً مقابل أساسي الخط
    val usedGb = remember(subscribers, line.id) {
        subscribers
            .asSequence()
            .filter { it.lineId == line.id && !it.isArchived }
            .sumOf { it.totalQuota }
    }
    val totalGb = remember(line.quota, line.extraQuota) {
        line.totalQuota.takeIf { it > 0 } ?: 140
    }
    val usageRatio = remember(usedGb, totalGb) {
        if (totalGb > 0) usedGb.toFloat() / totalGb.toFloat() else 0f
    }
    val isCriticalQuota = usageRatio > 0.90f
    val pulseTransition = rememberInfiniteTransition(label = "gb_critical_pulse_${line.id}")
    val criticalPulseScale by pulseTransition.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "gb_pulse_scale_${line.id}"
    )
    val criticalPulseAlpha by pulseTransition.animateFloat(
        initialValue = 0.86f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "gb_pulse_alpha_${line.id}"
    )

    Box(
        modifier = modifier.testTag("group_day_line_card_${line.id}"),
        contentAlignment = Alignment.TopCenter
    ) {
        // Card body — Matte #18181B filled card with soft shadow, zero hollow borders
        val cardFill = if (!isLightThemeMode) Color(0xFF18181B) else Slate900
        Surface(
            onClick = { onSelectLineId(if (isSelected) "all" else line.id) },
            color = cardFill,
            shape = RoundedCornerShape(20.dp),
            shadowElevation = if (isFeaturedGlow) 10.dp else 4.dp,
            modifier = Modifier
                .fillMaxWidth()
                .height(146.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        if (isFeaturedGlow) {
                            Brush.radialGradient(
                                colors = listOf(
                                    Gold500.copy(alpha = 0.16f),
                                    cardFill
                                ),
                                radius = 220f
                            )
                        } else {
                            Brush.verticalGradient(listOf(cardFill, cardFill))
                        }
                    )
                    .padding(horizontal = 8.dp, vertical = 8.dp)
            ) {
                // Top-left (End in RTL) small filled '+' button for Extra Package
                Surface(
                    onClick = { onAddExtraPackageToLine(line) },
                    color = if (!isLightThemeMode) Color(0xFF141417) else Slate800,
                    shape = CircleShape,
                    modifier = Modifier
                        .size(22.dp)
                        .align(Alignment.TopEnd)
                        .testTag("btn_line_chip_extra_pkg_${line.id}")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "إضافة باقة إضافية للخط",
                            tint = Gold300,
                            modifier = Modifier.size(13.dp)
                        )
                    }
                }

                // Center Icon + Crisp White Line Name + Live "used / total GB" indicator
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 4.dp, bottom = 14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    RouterLineVectorEmblem(
                        variantIndex = iconVariantIndex,
                        isHighlighted = isFeaturedGlow,
                        modifier = Modifier.size(44.dp)
                    )

                    Spacer(modifier = Modifier.height(7.dp))

                    Text(
                        text = line.name,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PrimaryTextColor,
                        style = TextStyle(fontFeatureSettings = "tnum"),
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(3.dp))

                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "$usedGb",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = if (isCriticalQuota) Rose400 else Gold400,
                                style = TextStyle(fontFeatureSettings = "tnum"),
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = " / $totalGb GB",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Slate400,
                                style = TextStyle(fontFeatureSettings = "tnum"),
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }
                }
            }
        }

        // Bottom Overlapping Quota Capsule ("used / total") — turns pulsing Red when > 90%
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .then(
                    if (isCriticalQuota) {
                        Modifier.graphicsLayer {
                            scaleX = criticalPulseScale
                            scaleY = criticalPulseScale
                            alpha = criticalPulseAlpha
                        }
                    } else {
                        Modifier
                    }
                )
                .clip(RoundedCornerShape(50))
                .background(
                    Brush.horizontalGradient(
                        colors = if (isCriticalQuota) {
                            listOf(Color(0xFFFB7185), Color(0xFFE11D48))
                        } else {
                            listOf(GoldMetallicLight, GoldMetallicDark)
                        }
                    )
                )
                .padding(horizontal = 12.dp, vertical = 3.dp)
                .testTag("badge_line_gb_ratio_${line.id}"),
            contentAlignment = Alignment.Center
        ) {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Text(
                    text = "$usedGb / $totalGb",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (isCriticalQuota) Color.White else GoldBadgeDarkText,
                    style = TextStyle(fontFeatureSettings = "tnum"),
                    maxLines = 1,
                    softWrap = false
                )
            }
        }
    }
}

@Composable
private fun RouterLineVectorEmblem(
    variantIndex: Int,
    isHighlighted: Boolean,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cx = w / 2f
            val cy = h / 2f
            val goldBrush = Brush.linearGradient(
                colors = listOf(GoldMetallicLight, GoldMetallicDark)
            )
            val strokeW = 2.2.dp.toPx()

            when {
                variantIndex == 0 -> {
                    // 5G Gold Medal Emblem with Ribbon (matching first card in reference screenshot)
                    val ribbonLeft = Path().apply {
                        moveTo(cx - w * 0.22f, 0f)
                        lineTo(cx - w * 0.06f, 0f)
                        lineTo(cx - w * 0.02f, cy - h * 0.14f)
                        lineTo(cx - w * 0.16f, cy - h * 0.14f)
                        close()
                    }
                    val ribbonRight = Path().apply {
                        moveTo(cx + w * 0.22f, 0f)
                        lineTo(cx + w * 0.06f, 0f)
                        lineTo(cx + w * 0.02f, cy - h * 0.14f)
                        lineTo(cx + w * 0.16f, cy - h * 0.14f)
                        close()
                    }
                    drawPath(ribbonLeft, brush = goldBrush, alpha = 0.75f)
                    drawPath(ribbonRight, brush = goldBrush, alpha = 0.75f)

                    val medalCenter = Offset(cx, cy + h * 0.08f)
                    val medalRadius = w * 0.36f
                    drawCircle(
                        brush = goldBrush,
                        radius = medalRadius,
                        center = medalCenter,
                        alpha = if (isHighlighted) 0.28f else 0.18f
                    )
                    drawCircle(
                        brush = goldBrush,
                        radius = medalRadius,
                        center = medalCenter,
                        style = Stroke(width = strokeW)
                    )
                    // Inner chip square with pins
                    val sqSize = medalRadius * 0.95f
                    drawRoundRect(
                        brush = goldBrush,
                        topLeft = Offset(medalCenter.x - sqSize / 2f, medalCenter.y - sqSize / 2f),
                        size = Size(sqSize, sqSize),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(4.dp.toPx(), 4.dp.toPx()),
                        style = Stroke(width = 1.6.dp.toPx())
                    )
                }
                variantIndex % 3 == 1 -> {
                    // Dual-Antenna Wi-Fi Router Icon
                    val bodyTop = h * 0.62f
                    val bodyH = h * 0.24f
                    val bodyW = w * 0.76f
                    val bodyLeft = (w - bodyW) / 2f
                    // Left & right angled antennas
                    drawLine(
                        brush = goldBrush,
                        start = Offset(bodyLeft + bodyW * 0.18f, bodyTop),
                        end = Offset(bodyLeft + bodyW * 0.06f, h * 0.18f),
                        strokeWidth = strokeW,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        brush = goldBrush,
                        start = Offset(bodyLeft + bodyW * 0.82f, bodyTop),
                        end = Offset(bodyLeft + bodyW * 0.94f, h * 0.18f),
                        strokeWidth = strokeW,
                        cap = StrokeCap.Round
                    )
                    // Wi-Fi waves between antennas
                    drawArc(
                        brush = goldBrush,
                        startAngle = -140f,
                        sweepAngle = 100f,
                        useCenter = false,
                        topLeft = Offset(cx - w * 0.24f, h * 0.22f),
                        size = Size(w * 0.48f, h * 0.44f),
                        style = Stroke(width = 1.8.dp.toPx(), cap = StrokeCap.Round)
                    )
                    drawArc(
                        brush = goldBrush,
                        startAngle = -135f,
                        sweepAngle = 90f,
                        useCenter = false,
                        topLeft = Offset(cx - w * 0.14f, h * 0.34f),
                        size = Size(w * 0.28f, h * 0.28f),
                        style = Stroke(width = 1.8.dp.toPx(), cap = StrokeCap.Round)
                    )
                    // Router base box
                    drawRoundRect(
                        brush = goldBrush,
                        topLeft = Offset(bodyLeft, bodyTop),
                        size = Size(bodyW, bodyH),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(6.dp.toPx(), 6.dp.toPx())
                    )
                    // Status LEDs inside router base
                    val ledY = bodyTop + bodyH / 2f
                    drawCircle(color = GoldBadgeDarkText, radius = 2.dp.toPx(), center = Offset(bodyLeft + bodyW * 0.25f, ledY))
                    drawCircle(color = GoldBadgeDarkText, radius = 2.dp.toPx(), center = Offset(bodyLeft + bodyW * 0.42f, ledY))
                    drawCircle(color = GoldBadgeDarkText, radius = 1.5.dp.toPx(), center = Offset(bodyLeft + bodyW * 0.72f, ledY))
                }
                variantIndex % 3 == 2 -> {
                    // Radio Signal Broadcast Tower (((•)))
                    val nodeY = h * 0.42f
                    drawCircle(
                        brush = goldBrush,
                        radius = 3.5.dp.toPx(),
                        center = Offset(cx, nodeY)
                    )
                    drawLine(
                        brush = goldBrush,
                        start = Offset(cx, nodeY + 3.dp.toPx()),
                        end = Offset(cx, h * 0.86f),
                        strokeWidth = strokeW,
                        cap = StrokeCap.Round
                    )
                    // Inner left/right signal arcs
                    drawArc(
                        brush = goldBrush,
                        startAngle = 135f,
                        sweepAngle = 90f,
                        useCenter = false,
                        topLeft = Offset(cx - w * 0.24f, nodeY - h * 0.22f),
                        size = Size(w * 0.48f, h * 0.44f),
                        style = Stroke(width = strokeW, cap = StrokeCap.Round)
                    )
                    drawArc(
                        brush = goldBrush,
                        startAngle = -45f,
                        sweepAngle = 90f,
                        useCenter = false,
                        topLeft = Offset(cx - w * 0.24f, nodeY - h * 0.22f),
                        size = Size(w * 0.48f, h * 0.44f),
                        style = Stroke(width = strokeW, cap = StrokeCap.Round)
                    )
                    // Outer left/right signal arcs
                    drawArc(
                        brush = goldBrush,
                        startAngle = 135f,
                        sweepAngle = 90f,
                        useCenter = false,
                        topLeft = Offset(cx - w * 0.38f, nodeY - h * 0.34f),
                        size = Size(w * 0.76f, h * 0.68f),
                        style = Stroke(width = strokeW, cap = StrokeCap.Round)
                    )
                    drawArc(
                        brush = goldBrush,
                        startAngle = -45f,
                        sweepAngle = 90f,
                        useCenter = false,
                        topLeft = Offset(cx - w * 0.38f, nodeY - h * 0.34f),
                        size = Size(w * 0.76f, h * 0.68f),
                        style = Stroke(width = strokeW, cap = StrokeCap.Round)
                    )
                }
                else -> {
                    // Gold SIM / Microchip Icon (matching Line 4 in reference screenshot)
                    val chipW = w * 0.56f
                    val chipH = h * 0.64f
                    val left = (w - chipW) / 2f
                    val top = (h - chipH) / 2f
                    drawRoundRect(
                        brush = goldBrush,
                        topLeft = Offset(left, top),
                        size = Size(chipW, chipH),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(6.dp.toPx(), 6.dp.toPx())
                    )
                    // Inner circuit cutout
                    drawRoundRect(
                        color = GoldBadgeDarkText,
                        topLeft = Offset(left + chipW * 0.22f, top + chipH * 0.22f),
                        size = Size(chipW * 0.56f, chipH * 0.56f),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(3.dp.toPx(), 3.dp.toPx()),
                        style = Stroke(width = 1.8.dp.toPx())
                    )
                    // Side pins
                    for (i in 0..2) {
                        val py = top + chipH * (0.25f + i * 0.25f)
                        drawLine(
                            brush = goldBrush,
                            start = Offset(left - 5.dp.toPx(), py),
                            end = Offset(left, py),
                            strokeWidth = 2.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            brush = goldBrush,
                            start = Offset(left + chipW, py),
                            end = Offset(left + chipW + 5.dp.toPx(), py),
                            strokeWidth = 2.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                    }
                }
            }
        }

        if (variantIndex == 0) {
            Text(
                text = "5G",
                fontSize = 9.sp,
                fontWeight = FontWeight.ExtraBold,
                color = GoldMetallicLight,
                style = TextStyle(fontFeatureSettings = "tnum"),
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

/**
 * قسم الرسوم البيانية (الجيجات والمال) لكل مجموعة باقات مخصصة (ألعاب، بث، عمل، إلخ)
 * بدلاً من الخطوط الفردية فقط.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PackageGroupsChartsSection(
    packageGroups: List<PackageGroup>,
    lines: List<RouterLine>,
    subscribers: List<Subscriber>,
    selectedPackageGroupId: String = "all",
    activePaymentFilter: PaymentFilter = PaymentFilter.ALL,
    onOpenManagePackageGroups: () -> Unit,
    onSelectLineId: (String) -> Unit,
    onApplyQuickFilter: (groupId: String, filter: PaymentFilter) -> Unit = { _, _ -> },
    onTogglePaid: (subscriberId: String) -> Unit = {},
    onCopyPhone: (Subscriber) -> Unit = {},
    onEditSubscriber: (Subscriber) -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Slate900, RoundedCornerShape(18.dp))
            .border(1.dp, Slate800, RoundedCornerShape(18.dp))
            .padding(12.dp)
            .testTag("package_groups_charts_section"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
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
                        .size(34.dp)
                        .background(Indigo500.copy(alpha = 0.2f), RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Category,
                        contentDescription = "مجموعات الباقات",
                        tint = Indigo400,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Column {
                    Text(
                        text = "إحصائيات ورسوم مجموعات الباقات (الجيجات والمال)",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White
                    )
                    Text(
                        text = "توزيع المال والجيجات + فلترة سريعة للمتأخرين والمسددين داخل كل مجموعة",
                        fontSize = 10.sp,
                        color = Slate400
                    )
                }
            }

            Surface(
                onClick = onOpenManagePackageGroups,
                color = Indigo600,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.testTag("btn_manage_package_groups")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "إدارة المجموعات",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White
                    )
                }
            }
        }

        packageGroups.forEach { group ->
            val groupLines = lines.filter { it.packageGroupId == group.id }
            val groupLineIds = groupLines.map { it.id }.toSet()
            val groupSubscribers = subscribers.filter { it.lineId in groupLineIds }

            PackageGroupDualChartsCard(
                group = group,
                groupLines = groupLines,
                groupSubscribers = groupSubscribers,
                isGroupSelectedInMainFilter = selectedPackageGroupId == group.id,
                activeMainPaymentFilter = activePaymentFilter,
                onSelectLineId = onSelectLineId,
                onApplyQuickFilter = { filter -> onApplyQuickFilter(group.id, filter) },
                onTogglePaid = onTogglePaid,
                onCopyPhone = onCopyPhone,
                onEditSubscriber = onEditSubscriber
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PackageGroupDualChartsCard(
    group: PackageGroup,
    groupLines: List<RouterLine>,
    groupSubscribers: List<Subscriber>,
    isGroupSelectedInMainFilter: Boolean = false,
    activeMainPaymentFilter: PaymentFilter = PaymentFilter.ALL,
    onSelectLineId: (String) -> Unit,
    onApplyQuickFilter: (PaymentFilter) -> Unit = {},
    onTogglePaid: (String) -> Unit = {},
    onCopyPhone: (Subscriber) -> Unit = {},
    onEditSubscriber: (Subscriber) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val groupColor = Color(group.colorHex)
    val totalQuota = groupLines.sumOf { it.totalQuota }.coerceAtLeast(1)
    val usedQuota = groupSubscribers.sumOf { it.totalQuota }
    val remainingQuota = groupLines.sumOf { it.totalQuota } - usedQuota

    val totalCost = groupLines.sumOf { it.totalCost }.coerceAtLeast(0)
    val totalExpected = groupSubscribers.sumOf { it.totalPrice }
    val paidSubscribers = remember(groupSubscribers) { groupSubscribers.filter { it.paid } }
    val unpaidSubscribers = remember(groupSubscribers) { groupSubscribers.filter { !it.paid } }
    val paidCollected = groupSubscribers.sumOf { it.collectedAmount }
    val unpaidAmount = groupSubscribers.sumOf { it.unpaidAmount }

    // Local quick filter state inside this Package Group card (null = collapsed, UNPAID = late only, PAID = paid only, ALL = all)
    var localQuickFilter by remember { mutableStateOf<PaymentFilter?>(null) }

    val costRatioTarget = if (totalCost > 0) {
        (paidCollected.toFloat() / totalCost.toFloat()).coerceIn(0f, 1f)
    } else if (totalExpected > 0) {
        (paidCollected.toFloat() / totalExpected.toFloat()).coerceIn(0f, 1f)
    } else {
        0f
    }
    val costCoveragePercent = if (totalCost > 0) {
        ((paidCollected.toFloat() / totalCost.toFloat()) * 100f).roundToInt()
    } else if (totalExpected > 0) {
        ((paidCollected.toFloat() / totalExpected.toFloat()) * 100f).roundToInt()
    } else {
        0
    }

    val quotaRatioTarget = if (groupLines.isNotEmpty()) {
        (usedQuota.toFloat() / totalQuota.toFloat()).coerceIn(0f, 1f)
    } else 0f
    val quotaPercent = if (groupLines.isNotEmpty()) {
        ((usedQuota.toFloat() / totalQuota.toFloat()) * 100f).roundToInt()
    } else 0

    val animCostRatio by animateFloatAsState(
        targetValue = costRatioTarget,
        animationSpec = tween(durationMillis = 550, easing = FastOutSlowInEasing),
        label = "pkgCost_${group.id}"
    )
    val animQuotaRatio by animateFloatAsState(
        targetValue = quotaRatioTarget,
        animationSpec = tween(durationMillis = 550, easing = FastOutSlowInEasing),
        label = "pkgQuota_${group.id}"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Slate950, RoundedCornerShape(16.dp))
            .border(
                width = if (isGroupSelectedInMainFilter) 1.8.dp else 1.dp,
                color = if (isGroupSelectedInMainFilter) groupColor else groupColor.copy(alpha = 0.45f),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(12.dp)
            .testTag("package_group_card_${group.id}"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Group Header & Assigned Lines
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(groupColor, CircleShape)
                )
                Text(
                    text = group.name,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White
                )
                Box(
                    modifier = Modifier
                        .background(groupColor.copy(alpha = 0.2f), RoundedCornerShape(6.dp))
                        .padding(horizontal = 7.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "${groupLines.size} خطوط • ${groupSubscribers.size} مشترك",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = groupColor
                    )
                }
            }
        }

        // Quick Filter Buttons for Subscribers inside this Package Group based on Payment Status
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Slate900, RoundedCornerShape(12.dp))
                .border(1.dp, Slate800, RoundedCornerShape(12.dp))
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "⚡ فلترة سريعة لمشتركي المجموعة حسب حالة السداد:",
                fontSize = 10.sp,
                fontWeight = FontWeight.Black,
                color = Slate300
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // 1. Late / Unpaid Only button
                val isUnpaidActive = localQuickFilter == PaymentFilter.UNPAID ||
                    (isGroupSelectedInMainFilter && activeMainPaymentFilter == PaymentFilter.UNPAID)
                Surface(
                    onClick = {
                        localQuickFilter = if (localQuickFilter == PaymentFilter.UNPAID) null else PaymentFilter.UNPAID
                        onApplyQuickFilter(PaymentFilter.UNPAID)
                    },
                    color = if (isUnpaidActive) Rose500.copy(alpha = 0.25f) else Slate950,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(
                        width = if (isUnpaidActive) 1.5.dp else 1.dp,
                        color = if (isUnpaidActive) Rose400 else Slate800
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("pkg_quick_filter_unpaid_${group.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = null,
                            tint = Rose400,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "المتأخرين (${unpaidSubscribers.size})",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = if (isUnpaidActive) Color.White else Rose300,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                // 2. Paid Only button
                val isPaidActive = localQuickFilter == PaymentFilter.PAID ||
                    (isGroupSelectedInMainFilter && activeMainPaymentFilter == PaymentFilter.PAID)
                Surface(
                    onClick = {
                        localQuickFilter = if (localQuickFilter == PaymentFilter.PAID) null else PaymentFilter.PAID
                        onApplyQuickFilter(PaymentFilter.PAID)
                    },
                    color = if (isPaidActive) Emerald500.copy(alpha = 0.25f) else Slate950,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(
                        width = if (isPaidActive) 1.5.dp else 1.dp,
                        color = if (isPaidActive) Emerald400 else Slate800
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("pkg_quick_filter_paid_${group.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = Emerald400,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "المسددين (${paidSubscribers.size})",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = if (isPaidActive) Color.White else Emerald300,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                // 3. All in Group button
                val isAllActive = localQuickFilter == PaymentFilter.ALL ||
                    (isGroupSelectedInMainFilter && activeMainPaymentFilter == PaymentFilter.ALL)
                Surface(
                    onClick = {
                        localQuickFilter = if (localQuickFilter == PaymentFilter.ALL) null else PaymentFilter.ALL
                        onApplyQuickFilter(PaymentFilter.ALL)
                    },
                    color = if (isAllActive) groupColor.copy(alpha = 0.25f) else Slate950,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(
                        width = if (isAllActive) 1.5.dp else 1.dp,
                        color = if (isAllActive) groupColor else Slate800
                    ),
                    modifier = Modifier
                        .weight(0.85f)
                        .testTag("pkg_quick_filter_all_${group.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "الكل (${groupSubscribers.size})",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = if (isAllActive) Color.White else Slate300,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            // Inline Filtered Subscribers List inside this Package Group Card
            AnimatedVisibility(visible = localQuickFilter != null) {
                val displayedSubs = when (localQuickFilter) {
                    PaymentFilter.UNPAID -> unpaidSubscribers
                    PaymentFilter.OVERDUE_TWO_MONTHS -> unpaidSubscribers.filter { it.isTwoMonthsOrMoreOverdue() }
                    PaymentFilter.PAID -> paidSubscribers
                    PaymentFilter.PAID_NEXT_MONTH -> groupSubscribers.filter { it.isPreRenewed }
                    PaymentFilter.ALL -> groupSubscribers
                    PaymentFilter.VIP -> groupSubscribers.filter {
                        it.labelColor.contains("vip", ignoreCase = true) ||
                            it.labelColor.contains("مميز", ignoreCase = true) ||
                            it.notes.contains("مميز", ignoreCase = true) ||
                            it.notes.contains("vip", ignoreCase = true)
                    }
                    PaymentFilter.EXPIRING_SOON -> groupSubscribers.filter { !it.paid }
                    null -> emptyList()
                }
                val filterLabel = when (localQuickFilter) {
                    PaymentFilter.UNPAID -> "المشتركين المتأخرين في ${group.name} (${displayedSubs.size})"
                    PaymentFilter.OVERDUE_TWO_MONTHS -> "متأخرين شهرين في ${group.name} (${displayedSubs.size})"
                    PaymentFilter.PAID -> "المشتركين المسددين في ${group.name} (${displayedSubs.size})"
                    PaymentFilter.PAID_NEXT_MONTH -> "المسددين للشهر الجديد في ${group.name} (${displayedSubs.size})"
                    PaymentFilter.ALL -> "جميع مشتركي ${group.name} (${displayedSubs.size})"
                    PaymentFilter.VIP -> "الاشتراكات المميزة في ${group.name} (${displayedSubs.size})"
                    PaymentFilter.EXPIRING_SOON -> "اشتراكات تنتهي قريباً في ${group.name} (${displayedSubs.size})"
                    null -> ""
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp)
                        .background(Slate950, RoundedCornerShape(10.dp))
                        .border(1.dp, Slate800, RoundedCornerShape(10.dp))
                        .padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = filterLabel,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            color = when (localQuickFilter) {
                                PaymentFilter.UNPAID -> Rose300
                                PaymentFilter.PAID -> Emerald300
                                else -> groupColor
                            }
                        )
                        Text(
                            text = "إخفاء القائمة ▲",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Slate400,
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .clickable { localQuickFilter = null }
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }

                    if (displayedSubs.isEmpty()) {
                        Text(
                            text = "لا يوجد مشتركين مطابقين لهذا الفلتر داخل هذه المجموعة.",
                            fontSize = 10.sp,
                            color = Slate400,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    } else {
                        displayedSubs.forEach { sub ->
                            val lineObj = groupLines.find { it.id == sub.lineId }
                            val visualStatus = resolveSubscriberVisualStatus(sub, lineObj?.renewalDay ?: sub.renewalDay)
                            val labelOption = SubscriberLabels.findById(sub.labelColor)
                            val normalizedLbl = sub.labelColor.substringBefore("|").lowercase()
                            val labelColor = Color(labelOption.hexColor)
                            val rowBg = when (normalizedLbl) {
                                "vip" -> Color(0xFF2B210B)
                                "urgent" -> Color(0xFF2F121D)
                                else -> DarkCardSurface
                            }
                            val rowBorderColor = when (normalizedLbl) {
                                "vip" -> Gold400.copy(alpha = 0.70f)
                                "urgent" -> Rose400.copy(alpha = 0.72f)
                                else -> if (sub.paid) Emerald500.copy(alpha = 0.35f) else Rose500.copy(alpha = 0.45f)
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(rowBg, RoundedCornerShape(10.dp))
                                    .border(
                                        1.dp,
                                        rowBorderColor,
                                        RoundedCornerShape(10.dp)
                                    )
                                    .padding(horizontal = 10.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        SubscriberStatusDot(
                                            status = visualStatus,
                                            size = 8.dp,
                                            modifier = Modifier.testTag("pkg_sub_status_dot_${sub.id}")
                                        )
                                        Text(
                                            text = sub.name,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Black,
                                            color = PrimaryTextColor
                                        )
                                    }
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        val pkgSubNum = sub.effectiveSubscriptionNumber
                                        Icon(
                                            imageVector = Icons.Default.ContentCopy,
                                            contentDescription = "رقم الاشتراك",
                                            tint = Indigo300,
                                            modifier = Modifier.size(11.dp)
                                        )
                                        Text(
                                            text = pkgSubNum.ifBlank { "لا يوجد رقم اشتراك" },
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Black,
                                            color = if (pkgSubNum.isNotBlank()) Indigo300 else Slate400
                                        )
                                        if (sub.labelColor != "none") {
                                            Box(
                                                modifier = Modifier
                                                    .background(labelColor.copy(alpha = 0.2f), RoundedCornerShape(5.dp))
                                                    .padding(horizontal = 5.dp, vertical = 1.dp)
                                            ) {
                                                Text(
                                                    text = labelOption.title,
                                                    fontSize = 8.sp,
                                                    fontWeight = FontWeight.Black,
                                                    color = labelColor
                                                )
                                            }
                                        }
                                    }
                                    Text(
                                        text = "خط: ${lineObj?.name ?: "-"} • يوم ${sub.renewalDay} • ${sub.quota} GB • ${sub.price} ج.م",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Slate400
                                    )
                                }

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    // Toggle Paid Status Button
                                    Surface(
                                        onClick = { onTogglePaid(sub.id) },
                                        color = if (sub.paid) Emerald600 else Rose500,
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier.testTag("pkg_sub_toggle_paid_${sub.id}")
                                    ) {
                                        Text(
                                            text = if (sub.paid) "مسدد ✓" else "تأكيد سداد",
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Black,
                                            color = Color.White,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                        )
                                    }

                                    // Copy Phone Number Button
                                    Surface(
                                        onClick = { onCopyPhone(sub) },
                                        color = Cyan950,
                                        shape = RoundedCornerShape(8.dp),
                                        border = BorderStroke(1.dp, Cyan500.copy(alpha = 0.5f)),
                                        modifier = Modifier.testTag("pkg_sub_copy_phone_${sub.id}")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.ContentCopy,
                                            contentDescription = "نسخ الرقم",
                                            tint = Cyan400,
                                            modifier = Modifier
                                                .padding(6.dp)
                                                .size(13.dp)
                                        )
                                    }

                                    // Edit Subscriber Button
                                    Surface(
                                        onClick = { onEditSubscriber(sub) },
                                        color = Slate950,
                                        shape = RoundedCornerShape(8.dp),
                                        border = BorderStroke(1.dp, Slate700)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Edit,
                                            contentDescription = "تعديل",
                                            tint = Amber300,
                                            modifier = Modifier
                                                .padding(6.dp)
                                                .size(13.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Chips of Router Lines inside this Package Group
        if (groupLines.isNotEmpty()) {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                groupLines.forEach { line ->
                    Surface(
                        onClick = { onSelectLineId(line.id) },
                        color = Slate900,
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, Slate800)
                    ) {
                        Text(
                            text = "📟 ${line.name} (${line.quota} GB)",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Slate300,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        } else {
            Text(
                text = "لا توجد خطوط مصنفة تحت هذه المجموعة حالياً (اضغط إدارة المجموعات لتصنيف الخطوط).",
                fontSize = 10.sp,
                color = Slate400
            )
        }

        // Two Dual Charts for the Package Group (Money & GB)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Chart 1: المال (تكلفة خطوط المجموعة مقابل المحصّل)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .background(Slate900, RoundedCornerShape(12.dp))
                    .border(1.dp, Slate800, RoundedCornerShape(12.dp))
                    .padding(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "المال: التكلفة مقابل المحصّل",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black,
                    color = Amber300,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Box(
                    modifier = Modifier.size(84.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val stroke = 12.dp.toPx()
                        val diameter = size.minDimension - stroke
                        val topLeft = Offset((size.width - diameter) / 2f, (size.height - diameter) / 2f)
                        val arcSize = Size(diameter, diameter)

                        drawArc(
                            color = Amber500.copy(alpha = 0.25f),
                            startAngle = 0f,
                            sweepAngle = 360f,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = Stroke(width = stroke)
                        )

                        val sweep = animCostRatio * 360f
                        if (sweep > 0.5f) {
                            drawArc(
                                color = if (paidCollected >= totalCost && totalCost > 0) Emerald400 else Amber400,
                                startAngle = -90f,
                                sweepAngle = sweep,
                                useCenter = false,
                                topLeft = topLeft,
                                size = arcSize,
                                style = Stroke(width = stroke, cap = StrokeCap.Round)
                            )
                        }
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "$costCoveragePercent%",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Black,
                            color = if (paidCollected >= totalCost && totalCost > 0) Emerald400 else Amber300
                        )
                        Text(
                            text = "نسبة التحصيل",
                            fontSize = 8.sp,
                            color = Slate400,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    ChartStatRow(
                        dotColor = Amber400,
                        label = "تكلفة المجموعة:",
                        value = "${fmtNum(totalCost)} ج",
                        valueColor = Amber300
                    )
                    ChartStatRow(
                        dotColor = Emerald400,
                        label = "المحصّل الفعلي:",
                        value = "${fmtNum(paidCollected)} ج",
                        valueColor = Emerald400
                    )
                    ChartStatRow(
                        dotColor = if (unpaidAmount > 0) Rose400 else Slate400,
                        label = "متبقي بالباقة:",
                        value = "${fmtNum(unpaidAmount)} ج",
                        valueColor = if (unpaidAmount > 0) Rose300 else Slate300
                    )
                }
            }

            // Chart 2: الجيجات (الجيجا الموزعة مقابل الإجمالية للمجموعة)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .background(Slate900, RoundedCornerShape(12.dp))
                    .border(1.dp, Slate800, RoundedCornerShape(12.dp))
                    .padding(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "الجيجات: الموزع مقابل الإجمالي",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black,
                    color = groupColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Box(
                    modifier = Modifier.size(84.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val stroke = 12.dp.toPx()
                        val diameter = size.minDimension - stroke
                        val topLeft = Offset((size.width - diameter) / 2f, (size.height - diameter) / 2f)
                        val arcSize = Size(diameter, diameter)

                        drawArc(
                            color = Slate800,
                            startAngle = 0f,
                            sweepAngle = 360f,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = Stroke(width = stroke)
                        )

                        val sweep = animQuotaRatio * 360f
                        if (sweep > 0.5f) {
                            drawArc(
                                color = if (remainingQuota < 0) Rose500 else groupColor,
                                startAngle = -90f,
                                sweepAngle = sweep,
                                useCenter = false,
                                topLeft = topLeft,
                                size = arcSize,
                                style = Stroke(width = stroke, cap = StrokeCap.Round)
                            )
                        }
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "$quotaPercent%",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Black,
                            color = if (remainingQuota < 0) Rose400 else groupColor
                        )
                        Text(
                            text = "نسبة الجيجا",
                            fontSize = 8.sp,
                            color = Slate400,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    ChartStatRow(
                        dotColor = Slate400,
                        label = "إجمالي المجموعة:",
                        value = "${groupLines.sumOf { it.quota }} GB",
                        valueColor = Color.White
                    )
                    ChartStatRow(
                        dotColor = groupColor,
                        label = "الجيجا الموزعة:",
                        value = "$usedQuota GB",
                        valueColor = groupColor
                    )
                    ChartStatRow(
                        dotColor = if (remainingQuota >= 0) Emerald400 else Rose400,
                        label = if (remainingQuota >= 0) "متبقي متاح:" else "تجاوز السعة:",
                        value = "${kotlin.math.abs(remainingQuota)} GB",
                        valueColor = if (remainingQuota >= 0) Emerald400 else Rose400
                    )
                }
            }
        }
    }
}

/**
 * قسم الصفحة الرئيسية: المتأخرين في السداد لجميع الباقات
 * يعرض جميع المشتركين المتأخرين عن السداد في كافة مجموعات الباقات والخطوط مع إمكانية التصفية السريعة حسب المجموعة وتأكيد السداد أو إرسال واتساب مباشرة.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeAllPackagesUnpaidSection(
    subscribers: List<Subscriber>,
    lines: List<RouterLine>,
    packageGroups: List<PackageGroup>,
    settings: AppSettings = AppSettings(),
    userEmailOrPhone: String = "",
    canUndo: Boolean = false,
    onUndo: () -> Unit = {},
    onOpenSettings: () -> Unit = {},
    onTogglePaid: (String) -> Unit,
    onCopyPhone: (Subscriber) -> Unit,
    onEditSubscriber: (Subscriber) -> Unit,
    onOpenQuickProfile: (Subscriber) -> Unit = onEditSubscriber,
    onAddExtraPackage: (Subscriber) -> Unit = {},
    onPostponePayment: (Subscriber) -> Unit = {},
    onToggleTwoMonthsOverdue: (Subscriber) -> Unit = {},
    onRolloverOverdue: (subscriberId: String, rolloverMode: String, customExtraPrice: Int?, customExtraQuota: Int?) -> Unit = { _, _, _, _ -> },
    onCopyUnpaidList: () -> Unit,
    onOpenUnpaidBroadcast: () -> Unit,
    onOpenSubscriberLine: (String) -> Unit = {},
    sortBy: SubscriberSortBy = SubscriberSortBy.DEFAULT,
    sortDirection: SortDirection = SortDirection.ASC,
    onSortByChange: (SubscriberSortBy) -> Unit = {},
    onToggleSortDirection: () -> Unit = {},
    nowMillis: Long = System.currentTimeMillis(),
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedDelayScope by remember { mutableStateOf("all") } // "all", "day_1", "day_16", "two_months", "one_month", "rolled_extra_only", "rolled_basic_and_extra"
    var expandedRolloverSubId by remember { mutableStateOf<String?>(null) }

    val allUnpaid = remember(subscribers, nowMillis) {
        subscribers.filter { !it.paid }.sortedByDescending { it.effectiveOverdueMonths(nowMillis) }
    }
    val day1LineIds = remember(lines) { lines.filter { it.renewalDay == 1 }.map { it.id }.toSet() }
    val day16LineIds = remember(lines) { lines.filter { it.renewalDay != 1 }.map { it.id }.toSet() }

    val day1UnpaidCount = remember(allUnpaid, day1LineIds) {
        allUnpaid.count { it.lineId in day1LineIds || (it.lineId.isBlank() && it.renewalDay == 1) }
    }
    val day16UnpaidCount = remember(allUnpaid, day16LineIds) {
        allUnpaid.count { it.lineId in day16LineIds || (it.lineId.isBlank() && it.renewalDay != 1) }
    }
    val twoMonthsUnpaidCount = remember(allUnpaid, nowMillis) {
        allUnpaid.count { it.isTwoMonthsOrMoreOverdue(nowMillis) }
    }
    val oneMonthUnpaidCount = remember(allUnpaid, twoMonthsUnpaidCount) {
        (allUnpaid.size - twoMonthsUnpaidCount).coerceAtLeast(0)
    }
    val rolledExtraOnlyCount = remember(allUnpaid) {
        allUnpaid.count { it.isRolledOverExtraOnly }
    }
    val rolledBasicAndExtraCount = remember(allUnpaid) {
        allUnpaid.count { it.isRolledOverBasicAndExtra }
    }
    val totalUnpaidAmount = remember(allUnpaid) { allUnpaid.sumOf { it.unpaidAmount } }

    val filteredUnpaid = remember(allUnpaid, selectedDelayScope, day1LineIds, day16LineIds, nowMillis, sortBy, sortDirection, lines) {
        val scoped = when (selectedDelayScope) {
            "day_1" -> allUnpaid.filter { it.lineId in day1LineIds || (it.lineId.isBlank() && it.renewalDay == 1) }
            "day_16" -> allUnpaid.filter { it.lineId in day16LineIds || (it.lineId.isBlank() && it.renewalDay != 1) }
            "two_months" -> allUnpaid.filter { it.isTwoMonthsOrMoreOverdue(nowMillis) }
            "one_month" -> allUnpaid.filter { !it.isTwoMonthsOrMoreOverdue(nowMillis) }
            "rolled_extra_only" -> allUnpaid.filter { it.isRolledOverExtraOnly }
            "rolled_basic_and_extra" -> allUnpaid.filter { it.isRolledOverBasicAndExtra }
            else -> allUnpaid
        }
        sortSubscribersList(scoped, sortBy, sortDirection, lines, nowMillis)
    }

    val liveArabicDate = remember(nowMillis) {
        SimpleDateFormat("EEEE d MMMM yyyy", Locale("ar")).format(Date(nowMillis))
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("home_all_packages_unpaid_section"),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Top Header Bar matching Screenshot 1 (Logo + المتأخرين (X) + Email on Right, 3 Circular Gold Buttons + Date on Left)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Right Side (in RTL): Logo + Title + Email
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    shape = CircleShape,
                    color = Slate900,
                    border = BorderStroke(1.5.dp, Gold400),
                    modifier = Modifier.size(46.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_we_gold_logo),
                        contentDescription = "We Gold",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "المتأخرين (${allUnpaid.size})",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PrimaryTextColor,
                        style = TextStyle(fontFeatureSettings = "tnum"),
                        maxLines = 1,
                        softWrap = false
                    )
                    Text(
                        text = userEmailOrPhone.ifBlank { "ebrahims180@gmail.com" },
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = Slate400,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Left Side (in RTL): 3 Squircle Gold Icon Buttons (#141417) + Arabic Date below
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                val topSquircleBg = if (!isLightThemeMode) Color(0xFF141417) else Slate900
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Theme Toggle Button
                    Surface(
                        onClick = { toggleLightDarkThemeMode(context) },
                        shape = RoundedCornerShape(12.dp),
                        color = topSquircleBg,
                        shadowElevation = 4.dp,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (isLightThemeMode) Icons.Default.DarkMode else Icons.Default.LightMode,
                                contentDescription = "تبديل الثيم",
                                tint = Gold400,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    // Undo Button
                    Surface(
                        onClick = onUndo,
                        shape = RoundedCornerShape(12.dp),
                        color = topSquircleBg,
                        shadowElevation = 4.dp,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Undo,
                                contentDescription = "تراجع",
                                tint = if (canUndo) Gold300 else Gold400.copy(alpha = 0.45f),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    // Settings Button
                    Surface(
                        onClick = onOpenSettings,
                        shape = RoundedCornerShape(12.dp),
                        color = topSquircleBg,
                        shadowElevation = 4.dp,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "الإعدادات",
                                tint = Gold400,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
                Text(
                    text = liveArabicDate,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Slate400,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }

        // 2. Hero Summary Card (إجمالي المتأخرات) — Solid matte #18181B with soft elevation, no hollow borders
        Surface(
            color = if (!isLightThemeMode) Color(0xFF18181B) else Slate900,
            shape = RoundedCornerShape(20.dp),
            shadowElevation = 6.dp,
            modifier = Modifier.fillMaxWidth()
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
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "إجمالي المتأخرات",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryTextColor
                        )
                        if (allUnpaid.isNotEmpty()) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    onClick = onCopyUnpaidList,
                                    color = if (!isLightThemeMode) Color(0xFF141417) else Slate950,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.testTag("home_unpaid_copy_btn")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.ContentCopy,
                                            contentDescription = "نسخ كشف المتأخرين",
                                            tint = Gold300,
                                            modifier = Modifier.size(12.dp)
                                        )
                                        Text(
                                            text = "نسخ الكشف",
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Gold300
                                        )
                                    }
                                }

                                Surface(
                                    onClick = onOpenUnpaidBroadcast,
                                    color = Rose500.copy(alpha = 0.16f),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.testTag("home_unpaid_broadcast_btn")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Send,
                                            contentDescription = "مطالبة المتأخرين",
                                            tint = Rose300,
                                            modifier = Modifier.size(12.dp)
                                        )
                                        Text(
                                            text = "مطالبة الكل",
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Rose300
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Text(
                        text = "${fmtNum(totalUnpaidAmount)} ج.م",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Gold400,
                        style = TextStyle(fontFeatureSettings = "tnum"),
                        maxLines = 1,
                        softWrap = false
                    )
                }

                // Decorative Smooth Red-to-Gold Wave Sparkline matching Screenshot 1
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(22.dp)
                ) {
                    val w = size.width
                    val h = size.height
                    val baseY = h * 0.78f
                    val wavePath = Path().apply {
                        moveTo(0f, baseY)
                        lineTo(w * 0.52f, baseY)
                        cubicTo(
                            w * 0.58f, baseY,
                            w * 0.60f, h * 0.22f,
                            w * 0.65f, h * 0.28f
                        )
                        cubicTo(
                            w * 0.70f, h * 0.35f,
                            w * 0.73f, h * 0.68f,
                            w * 0.78f, h * 0.45f
                        )
                        cubicTo(
                            w * 0.82f, h * 0.12f,
                            w * 0.86f, h * 0.12f,
                            w * 0.91f, baseY
                        )
                        lineTo(w, baseY)
                    }
                    drawPath(
                        path = wavePath,
                        brush = Brush.horizontalGradient(
                            listOf(
                                Rose500.copy(alpha = 0.85f),
                                Rose400,
                                Gold400,
                                Gold300
                            )
                        ),
                        style = Stroke(width = 2.8.dp.toPx(), cap = StrokeCap.Round)
                    )
                }
            }
        }

        // 3. Quick Group Filter Pills ("الكل", "جروب يوم 1", "جروب يوم 16", "متأخر شهرين", "مرحّل إضافية فقط", "مرحّل إضافية + أساسية")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            data class UnpaidFilterPill(
                val key: String,
                val label: String,
                val activeBg: Color,
                val activeBorder: Color,
                val activeText: Color,
                val inactiveBg: Color,
                val inactiveBorder: Color,
                val inactiveText: Color
            )

            val filterPills = listOf(
                UnpaidFilterPill(
                    key = "all",
                    label = "الكل (${allUnpaid.size})",
                    activeBg = Gold500.copy(alpha = 0.28f),
                    activeBorder = Gold400,
                    activeText = Gold300,
                    inactiveBg = Slate900,
                    inactiveBorder = Gold500.copy(alpha = 0.3f),
                    inactiveText = Slate300
                ),
                UnpaidFilterPill(
                    key = "day_1",
                    label = "جروب يوم 1 ($day1UnpaidCount)",
                    activeBg = Gold500.copy(alpha = 0.25f),
                    activeBorder = Gold400,
                    activeText = Gold300,
                    inactiveBg = Slate900,
                    inactiveBorder = Gold500.copy(alpha = 0.25f),
                    inactiveText = Gold300.copy(alpha = 0.85f)
                ),
                UnpaidFilterPill(
                    key = "day_16",
                    label = "جروب يوم 16 ($day16UnpaidCount)",
                    activeBg = Rose500.copy(alpha = 0.24f),
                    activeBorder = Rose400,
                    activeText = Rose300,
                    inactiveBg = Rose950.copy(alpha = 0.45f),
                    inactiveBorder = Rose500.copy(alpha = 0.35f),
                    inactiveText = Rose300
                ),
                UnpaidFilterPill(
                    key = "two_months",
                    label = "متأخر شهرين ($twoMonthsUnpaidCount)",
                    activeBg = Rose600.copy(alpha = 0.3f),
                    activeBorder = Rose400,
                    activeText = Color.White,
                    inactiveBg = Slate900,
                    inactiveBorder = Rose500.copy(alpha = 0.3f),
                    inactiveText = Rose300
                ),
                UnpaidFilterPill(
                    key = "rolled_extra_only",
                    label = "مرحّل: إضافية فقط ($rolledExtraOnlyCount)",
                    activeBg = Amber500.copy(alpha = 0.26f),
                    activeBorder = Amber400,
                    activeText = Amber300,
                    inactiveBg = Slate900,
                    inactiveBorder = Amber500.copy(alpha = 0.32f),
                    inactiveText = Amber300
                ),
                UnpaidFilterPill(
                    key = "rolled_basic_and_extra",
                    label = "مرحّل: إضافية + أساسية ($rolledBasicAndExtraCount)",
                    activeBg = Cyan500.copy(alpha = 0.24f),
                    activeBorder = Cyan400,
                    activeText = Cyan300,
                    inactiveBg = Slate900,
                    inactiveBorder = Cyan500.copy(alpha = 0.32f),
                    inactiveText = Cyan300
                ),
                UnpaidFilterPill(
                    key = "one_month",
                    label = "هذا الشهر ($oneMonthUnpaidCount)",
                    activeBg = Amber500.copy(alpha = 0.25f),
                    activeBorder = Amber400,
                    activeText = Amber300,
                    inactiveBg = Slate900,
                    inactiveBorder = Slate800,
                    inactiveText = Slate300
                )
            )

            filterPills.forEach { pill ->
                val isSelected = selectedDelayScope == pill.key
                Surface(
                    onClick = { selectedDelayScope = pill.key },
                    color = if (isSelected) pill.activeBg else if (!isLightThemeMode) Color(0xFF1C202B) else pill.inactiveBg,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.testTag("unpaid_tab_scope_${pill.key}")
                ) {
                    Text(
                        text = pill.label,
                        fontSize = 12.sp,
                        fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Bold,
                        color = if (isSelected) pill.activeText else pill.inactiveText,
                        style = TextStyle(fontFeatureSettings = "tnum"),
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                    )
                }
            }
        }

        SortSelectorRow(
            sortBy = sortBy,
            sortDirection = sortDirection,
            onSortByChange = onSortByChange,
            onToggleDirection = onToggleSortDirection
        )

        // 4. Overdue Subscribers Cards List
        if (filteredUnpaid.isEmpty()) {
            Surface(
                color = DarkCardSurface,
                shape = RoundedCornerShape(16.dp),
                shadowElevation = 4.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🎉 لا يوجد أي مشترك متأخر في السداد ضمن هذا الفلتر حالياً!",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Emerald300
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                filteredUnpaid.forEach { sub ->
                    val line = lines.find { it.id == sub.lineId }
                    val effRenewalDay = line?.renewalDay ?: sub.renewalDay
                    val delayText = sub.formatOverdueDurationAr(nowMillis, effRenewalDay)
                    val overdueMonths = sub.effectiveOverdueMonths(nowMillis)
                    val isSubTwoMonths = sub.isTwoMonthsOrMoreOverdue(nowMillis)
                    val isRolloverPanelOpen = expandedRolloverSubId == sub.id
                    val visualStatus = resolveSubscriberVisualStatus(sub, effRenewalDay, nowMillis)
                    val normalizedLabel = sub.labelColor.substringBefore("|").lowercase()
                    val isVip = normalizedLabel == "vip"
                    val isUrgent = normalizedLabel == "urgent"
                    val unpaidCardBg = when {
                        isVip -> Color(0xFF2B210B)
                        isUrgent -> Color(0xFF2F121D)
                        else -> DarkCardSurface
                    }
                    val unpaidCardBorder = when {
                        isVip -> BorderStroke(1.3.dp, Gold400.copy(alpha = 0.70f))
                        isUrgent -> BorderStroke(1.3.dp, Rose400.copy(alpha = 0.72f))
                        else -> null
                    }

                    Surface(
                        color = unpaidCardBg,
                        shape = RoundedCornerShape(18.dp),
                        border = unpaidCardBorder,
                        shadowElevation = 4.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("home_unpaid_sub_row_${sub.id}")
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Top Section: Right (Dot + Name + Phone + Group/Line Badge) & Left (Status Badge + Gold Amount)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                // Right Column (in RTL)
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .padding(end = 8.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        SubscriberStatusDot(
                                            status = visualStatus,
                                            modifier = Modifier.testTag("home_unpaid_status_dot_${sub.id}")
                                        )
                                        Text(
                                            text = sub.name,
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = PrimaryTextColor,
                                            maxLines = 1,
                                            softWrap = false,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier
                                                .weight(1f, fill = false)
                                                .clip(RoundedCornerShape(6.dp))
                                                .clickable { onOpenQuickProfile(sub) }
                                        )
                                        if (isVip || isUrgent) {
                                            Surface(
                                                color = if (isVip) Gold400.copy(alpha = 0.22f) else Rose500.copy(alpha = 0.25f),
                                                shape = RoundedCornerShape(6.dp),
                                                modifier = Modifier.testTag("home_unpaid_label_badge_${sub.id}")
                                            ) {
                                                Text(
                                                    text = if (isVip) "★ VIP" else "⚡ مستعجل",
                                                    fontSize = 9.sp,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    color = if (isVip) Gold300 else Rose300,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                        if (sub.isPostponed) {
                                            Surface(
                                                color = Amber500.copy(alpha = 0.2f),
                                                shape = RoundedCornerShape(50)
                                            ) {
                                                Text(
                                                    text = "⏳ مؤجل",
                                                    fontSize = 9.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Amber300,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                        if (isSubTwoMonths) {
                                            Surface(
                                                onClick = { onToggleTwoMonthsOverdue(sub) },
                                                color = Rose600.copy(alpha = 0.28f),
                                                shape = RoundedCornerShape(50),
                                                modifier = Modifier.testTag("home_unpaid_two_months_top_badge_${sub.id}")
                                            ) {
                                                Text(
                                                    text = "🚨 متأخر شهرين",
                                                    fontSize = 9.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Rose300,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                    }

                                    // Subscription Number (prefers subscriptionNumber, falls back to phone for legacy records)
                                    val unpaidSubNum = sub.effectiveSubscriptionNumber
                                    Row(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .clickable {
                                                if (unpaidSubNum.isNotBlank()) {
                                                    ExternalIntentHelper.copyToClipboard(
                                                        context,
                                                        "رقم اشتراك ${sub.name}",
                                                        unpaidSubNum
                                                    )
                                                    Toast.makeText(
                                                        context,
                                                        "تم نسخ رقم الاشتراك: $unpaidSubNum 📋",
                                                        Toast.LENGTH_SHORT
                                                    ).show()
                                                } else {
                                                    onOpenQuickProfile(sub)
                                                }
                                            }
                                            .padding(vertical = 1.dp)
                                            .testTag("home_unpaid_sub_phone_${sub.id}"),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                                    ) {
                                        Text(
                                            text = unpaidSubNum.ifBlank { "لا يوجد رقم اشتراك" },
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = if (unpaidSubNum.isNotBlank()) Slate300 else Slate400,
                                            style = TextStyle(fontFeatureSettings = "tnum"),
                                            maxLines = 1,
                                            softWrap = false
                                        )
                                        Icon(
                                            imageVector = Icons.Default.ContentCopy,
                                            contentDescription = if (unpaidSubNum.isNotBlank()) "نسخ رقم الاشتراك" else "إضافة رقم الاشتراك",
                                            tint = Slate400,
                                            modifier = Modifier.size(12.dp)
                                        )
                                    }

                                    // Solid Gold GB Pill + Group/Line Badge + Overdue Duration Badge
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Surface(
                                            onClick = { line?.id?.let { onOpenSubscriberLine(it) } },
                                            enabled = line != null,
                                            color = DarkElevatedControl,
                                            shape = RoundedCornerShape(50),
                                            modifier = Modifier.testTag("home_unpaid_line_pill_${sub.id}")
                                        ) {
                                            Text(
                                                text = "جروب $effRenewalDay • ${line?.name ?: "خط"} ↗",
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Gold300,
                                                style = TextStyle(fontFeatureSettings = "tnum"),
                                                maxLines = 1,
                                                softWrap = false,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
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
                                                .padding(horizontal = 9.dp, vertical = 3.dp),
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

                                        Surface(
                                            color = (if (overdueMonths >= 2) Rose500 else Amber500).copy(alpha = 0.16f),
                                            shape = RoundedCornerShape(50),
                                            modifier = Modifier.testTag("home_unpaid_overdue_badge_${sub.id}")
                                        ) {
                                            Text(
                                                text = "⏳ $delayText" +
                                                    if (overdueMonths >= 2) " (~${fmtNum(sub.accumulatedOverdueEstimate(nowMillis))} ج)" else "",
                                                fontSize = 9.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (overdueMonths >= 2) Rose300 else Amber300,
                                                maxLines = 1,
                                                softWrap = false,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }

                                        if (sub.isRolledOverExtraOnly) {
                                            Surface(
                                                color = Amber500.copy(alpha = 0.22f),
                                                shape = RoundedCornerShape(50),
                                                modifier = Modifier.testTag("home_unpaid_rollover_badge_extra_${sub.id}")
                                            ) {
                                                Text(
                                                    text = "↪ مرحّل: باقة إضافية فقط (${fmtNum(sub.unpaidAmount)} ج.م)",
                                                    fontSize = 9.sp,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    color = Amber300,
                                                    style = TextStyle(fontFeatureSettings = "tnum"),
                                                    maxLines = 1,
                                                    softWrap = false,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                                )
                                            }
                                        } else if (sub.isRolledOverBasicAndExtra) {
                                            Surface(
                                                color = Cyan500.copy(alpha = 0.22f),
                                                shape = RoundedCornerShape(50),
                                                modifier = Modifier.testTag("home_unpaid_rollover_badge_both_${sub.id}")
                                            ) {
                                                Text(
                                                    text = "↪ مرحّل: إضافية (${fmtNum(sub.extraPrice)} ج) + أساسية (${fmtNum(sub.price)} ج)",
                                                    fontSize = 9.sp,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    color = Cyan300,
                                                    style = TextStyle(fontFeatureSettings = "tnum"),
                                                    maxLines = 1,
                                                    softWrap = false,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                                )
                                            }
                                        }
                                    }
                                }

                                // Left Column (in RTL): Status Pill ("متأخر") + Required Gold Amount ("150 ج.م")
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Surface(
                                        color = Rose500.copy(alpha = 0.26f),
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = "متأخر",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Rose300,
                                            maxLines = 1,
                                            softWrap = false,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }

                                    Text(
                                        text = "${fmtNum(sub.unpaidAmount)} ج.م",
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Gold300,
                                        style = TextStyle(fontFeatureSettings = "tnum"),
                                        maxLines = 1,
                                        softWrap = false
                                    )
                                }
                            }

                            if (sub.notes.isNotBlank()) {
                                Text(
                                    text = "📝 ${sub.notes}",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (sub.isPostponed) Amber300 else Slate400,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            // Primary Bottom Actions Row:
                            // [تذكير واتساب (Emerald)] + [تأكيد السداد ✓ (Gold Outline)] + [📞 Direct Call]
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                // 1. Smart WhatsApp Reminder Button
                                Surface(
                                    onClick = {
                                        ExternalIntentHelper.sendSmartWhatsAppReminder(
                                            context = context,
                                            sub = sub,
                                            line = line,
                                            settings = settings
                                        )
                                    },
                                    color = Color(0xFF0D9488),
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier
                                        .weight(1.15f)
                                        .height(40.dp)
                                        .testTag("home_unpaid_whatsapp_${sub.id}")
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(horizontal = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Send,
                                            contentDescription = "تذكير واتساب",
                                            tint = Color.White,
                                            modifier = Modifier.size(14.dp)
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

                                // 2. Fast Confirm Payment Button (تأكيد السداد ✓)
                                Surface(
                                    onClick = { onTogglePaid(sub.id) },
                                    color = DarkElevatedControl,
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(40.dp)
                                        .testTag("home_unpaid_mark_paid_${sub.id}")
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(horizontal = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        Text(
                                            text = "تأكيد السداد ✓",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Gold300,
                                            maxLines = 1,
                                            softWrap = false
                                        )
                                    }
                                }

                                // 3. Direct Phone Call Icon Button (tel:)
                                Surface(
                                    onClick = { ExternalIntentHelper.openDialer(context, sub.phone) },
                                    color = DarkElevatedControl,
                                    shape = CircleShape,
                                    modifier = Modifier
                                        .size(40.dp)
                                        .testTag("home_unpaid_call_${sub.id}")
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Default.Phone,
                                            contentDescription = "اتصال هاتفي",
                                            tint = Gold300,
                                            modifier = Modifier.size(17.dp)
                                        )
                                    }
                                }
                            }

                            // Compact Secondary Tools Strip (high-contrast elevated pills)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                // New Button: ترحيل المتأخر (باقة إضافية فقط أو باقة إضافية وأساسية)
                                Surface(
                                    onClick = {
                                        expandedRolloverSubId = if (isRolloverPanelOpen) null else sub.id
                                    },
                                    color = when {
                                        isRolloverPanelOpen -> Gold500.copy(alpha = 0.28f)
                                        sub.isRolledOverExtraOnly -> Amber500.copy(alpha = 0.24f)
                                        sub.isRolledOverBasicAndExtra -> Cyan500.copy(alpha = 0.24f)
                                        else -> DarkElevatedControl
                                    },
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.testTag("home_unpaid_rollover_btn_${sub.id}")
                                ) {
                                    Text(
                                        text = when {
                                            sub.isRolledOverExtraOnly -> "↪ مرحّل: إضافية فقط"
                                            sub.isRolledOverBasicAndExtra -> "↪ مرحّل: إضافية + أساسية"
                                            else -> "ترحيل المتأخر ↪"
                                        },
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = when {
                                            sub.isRolledOverExtraOnly -> Amber300
                                            sub.isRolledOverBasicAndExtra -> Cyan300
                                            else -> Gold300
                                        },
                                        maxLines = 1,
                                        softWrap = false,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                                    )
                                }

                                Surface(
                                    onClick = { onPostponePayment(sub) },
                                    color = if (sub.isPostponed) Amber500.copy(alpha = 0.24f) else DarkElevatedControl,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.testTag("home_unpaid_postpone_${sub.id}")
                                ) {
                                    Text(
                                        text = if (sub.isPostponed) "إلغاء التأجيل ⏳" else "تأجيل الدفع ⏳",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Amber300,
                                        maxLines = 1,
                                        softWrap = false,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                    )
                                }

                                Surface(
                                    onClick = { onToggleTwoMonthsOverdue(sub) },
                                    color = if (isSubTwoMonths) Rose600.copy(alpha = 0.3f) else DarkElevatedControl,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.testTag("home_unpaid_two_months_${sub.id}")
                                ) {
                                    Text(
                                        text = if (isSubTwoMonths) "✓ متأخر شهرين 🚨" else "🚨 متأخر شهرين",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSubTwoMonths) Color.White else Rose300,
                                        maxLines = 1,
                                        softWrap = false,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                    )
                                }

                                Surface(
                                    onClick = { onAddExtraPackage(sub) },
                                    color = DarkElevatedControl,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.testTag("home_unpaid_extra_pkg_${sub.id}")
                                ) {
                                    Text(
                                        text = "+ باقة إضافية",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Gold300,
                                        maxLines = 1,
                                        softWrap = false,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                    )
                                }

                                Surface(
                                    onClick = { onCopyPhone(sub) },
                                    color = DarkElevatedControl,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.testTag("home_unpaid_copy_phone_${sub.id}")
                                ) {
                                    Text(
                                        text = "نسخ الرقم",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Cyan300,
                                        maxLines = 1,
                                        softWrap = false,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                    )
                                }

                                Surface(
                                    onClick = { onOpenQuickProfile(sub) },
                                    color = Gold400.copy(alpha = 0.20f),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.testTag("home_unpaid_profile_${sub.id}")
                                ) {
                                    Text(
                                        text = "ملف المشترك",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Gold300,
                                        maxLines = 1,
                                        softWrap = false,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                                    )
                                }

                                Surface(
                                    onClick = { onEditSubscriber(sub) },
                                    color = DarkElevatedControl,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = "تعديل البيانات",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PrimaryTextColor,
                                        maxLines = 1,
                                        softWrap = false,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                    )
                                }
                            }

                            // Inline Expandable Rollover Mode Selector (ترحيل المتأخر: باقة إضافية فقط أو باقة إضافية وأساسية)
                            AnimatedVisibility(visible = isRolloverPanelOpen) {
                                var customExtraPriceText by remember(sub.id, sub.extraPrice) {
                                    mutableStateOf(
                                        if (sub.extraPrice > 0) sub.extraPrice.toString() else "120"
                                    )
                                }
                                val parsedExtraPrice = customExtraPriceText.toIntOrNull()?.coerceAtLeast(1) ?: 120

                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(Slate950, RoundedCornerShape(14.dp))
                                        .border(1.dp, Gold500.copy(alpha = 0.45f), RoundedCornerShape(14.dp))
                                        .padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "اختر نوع ترحيل المتأخر للمشترك (${sub.name}):",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = Gold300
                                        )
                                        if (sub.effectiveRolloverType != "none") {
                                            Surface(
                                                onClick = {
                                                    onRolloverOverdue(sub.id, "none", null, null)
                                                    expandedRolloverSubId = null
                                                },
                                                color = Rose500.copy(alpha = 0.2f),
                                                shape = RoundedCornerShape(8.dp),
                                                border = BorderStroke(1.dp, Rose400.copy(alpha = 0.5f)),
                                                modifier = Modifier.testTag("btn_rollover_clear_${sub.id}")
                                            ) {
                                                Text(
                                                    text = "إلغاء الترحيل ✕",
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Rose300,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                                )
                                            }
                                        }
                                    }

                                    // Editable Extra Package Price Row
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = "قيمة الباقة الإضافية (ج.م):",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Slate300
                                        )
                                        OutlinedTextField(
                                            value = customExtraPriceText,
                                            onValueChange = { input ->
                                                customExtraPriceText = input.filter { it.isDigit() }
                                            },
                                            singleLine = true,
                                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                            shape = RoundedCornerShape(10.dp),
                                            colors = OutlinedTextFieldDefaults.colors(
                                                focusedBorderColor = Gold400,
                                                unfocusedBorderColor = Slate700,
                                                focusedContainerColor = Slate900,
                                                unfocusedContainerColor = Slate900
                                            ),
                                            modifier = Modifier
                                                .width(110.dp)
                                                .testTag("input_rollover_extra_price_${sub.id}")
                                        )
                                        Text(
                                            text = "الأساسية: ${sub.price} ج.م",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Slate400,
                                            style = TextStyle(fontFeatureSettings = "tnum")
                                        )
                                    }

                                    // Two 1-Tap Choice Buttons:
                                    // 1. باقة إضافية فقط
                                    // 2. باقة إضافية وأساسية
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Surface(
                                            onClick = {
                                                onRolloverOverdue(sub.id, "extra_only", parsedExtraPrice, null)
                                                expandedRolloverSubId = null
                                            },
                                            color = if (sub.isRolledOverExtraOnly) Amber500.copy(alpha = 0.28f) else Slate900,
                                            shape = RoundedCornerShape(12.dp),
                                            border = BorderStroke(
                                                width = if (sub.isRolledOverExtraOnly) 1.5.dp else 1.dp,
                                                color = Amber400
                                            ),
                                            modifier = Modifier
                                                .weight(1f)
                                                .testTag("btn_rollover_extra_only_${sub.id}")
                                        ) {
                                            Column(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(horizontal = 10.dp, vertical = 9.dp),
                                                horizontalAlignment = Alignment.CenterHorizontally,
                                                verticalArrangement = Arrangement.spacedBy(2.dp)
                                            ) {
                                                Text(
                                                    text = "باقة إضافية فقط ↪",
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    color = Amber300,
                                                    maxLines = 1,
                                                    softWrap = false
                                                )
                                                Text(
                                                    text = "المطلوب: ${fmtNum(parsedExtraPrice)} ج.م فقط",
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = PrimaryTextColor,
                                                    style = TextStyle(fontFeatureSettings = "tnum"),
                                                    maxLines = 1,
                                                    softWrap = false
                                                )
                                            }
                                        }

                                        Surface(
                                            onClick = {
                                                onRolloverOverdue(sub.id, "basic_and_extra", parsedExtraPrice, null)
                                                expandedRolloverSubId = null
                                            },
                                            color = if (sub.isRolledOverBasicAndExtra) Cyan500.copy(alpha = 0.28f) else Slate900,
                                            shape = RoundedCornerShape(12.dp),
                                            border = BorderStroke(
                                                width = if (sub.isRolledOverBasicAndExtra) 1.5.dp else 1.dp,
                                                color = Cyan400
                                            ),
                                            modifier = Modifier
                                                .weight(1f)
                                                .testTag("btn_rollover_basic_and_extra_${sub.id}")
                                        ) {
                                            Column(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(horizontal = 10.dp, vertical = 9.dp),
                                                horizontalAlignment = Alignment.CenterHorizontally,
                                                verticalArrangement = Arrangement.spacedBy(2.dp)
                                            ) {
                                                Text(
                                                    text = "باقة إضافية وأساسية ↪",
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    color = Cyan300,
                                                    maxLines = 1,
                                                    softWrap = false
                                                )
                                                Text(
                                                    text = "المطلوب: ${fmtNum(sub.price + parsedExtraPrice)} ج.م",
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = PrimaryTextColor,
                                                    style = TextStyle(fontFeatureSettings = "tnum"),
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
            }
        }
    }
}

/**
 * نافذة إدارة مجموعات الباقات المخصصة (إضافة / تعديل مجموعة باقات مثل ألعاب، بث، عمل + تصنيف الخطوط تحتها + عرض الرسوم البيانية)
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PackageGroupsModal(
    packageGroups: List<PackageGroup>,
    lines: List<RouterLine>,
    subscribers: List<Subscriber>,
    onDismiss: () -> Unit,
    onSavePackageGroup: (existingId: String?, name: String, colorHex: Long) -> Unit,
    onDeletePackageGroup: (groupId: String) -> Unit,
    onAssignLineToGroup: (lineId: String, packageGroupId: String) -> Unit,
    onTogglePaid: (String) -> Unit = {},
    onCopyPhone: (Subscriber) -> Unit = {},
    onEditSubscriber: (Subscriber) -> Unit = {}
) {
    var editingGroup by remember { mutableStateOf<PackageGroup?>(null) }
    var groupNameInput by remember { mutableStateOf("") }
    var selectedColorHex by remember { mutableLongStateOf(PackageGroupColors.options.first().second) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .border(1.dp, Slate700, RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            color = Slate900
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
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
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Indigo500.copy(alpha = 0.2f), RoundedCornerShape(10.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Category,
                                contentDescription = null,
                                tint = Indigo400
                            )
                        }
                        Column {
                            Text(
                                text = "مجموعات الباقات وتصنيف الخطوط",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White
                            )
                            Text(
                                text = "أضف مجموعات مخصصة (ألعاب، بث، عمل) وصنّف الخطوط لعرض رسم الجيجات والمال لكل مجموعة",
                                fontSize = 10.sp,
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

                // 1. Add / Edit Custom Package Group Form
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(14.dp))
                        .border(1.dp, Slate800, RoundedCornerShape(14.dp))
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (editingGroup != null) {
                            "تعديل مجموعة الباقات: ${editingGroup?.name}"
                        } else {
                            "➕ إضافة مجموعة باقات جديدة (مثلاً: ألعاب، بث، عمل):"
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black,
                        color = Indigo300
                    )

                    OutlinedTextField(
                        value = groupNameInput,
                        onValueChange = { groupNameInput = it },
                        placeholder = {
                            Text("اسم المجموعة (مثال: ألعاب 🎮 / بث 📺 / عمل 💼)", fontSize = 11.sp, color = Slate400)
                        },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_package_group_name")
                    )

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        PackageGroupColors.options.forEach { (label, hex) ->
                            val isSelected = selectedColorHex == hex
                            val c = Color(hex)
                            Surface(
                                onClick = { selectedColorHex = hex },
                                color = if (isSelected) c.copy(alpha = 0.25f) else Slate900,
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(if (isSelected) 1.5.dp else 1.dp, if (isSelected) c else Slate800)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(10.dp)
                                            .background(c, CircleShape)
                                    )
                                    Text(
                                        text = label,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color.White else Slate300
                                    )
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        if (editingGroup != null) {
                            OutlinedButton(
                                onClick = {
                                    editingGroup = null
                                    groupNameInput = ""
                                },
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text("إلغاء التعديل", fontSize = 11.sp, color = Slate300)
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                        }
                        Button(
                            onClick = {
                                if (groupNameInput.isNotBlank()) {
                                    onSavePackageGroup(editingGroup?.id, groupNameInput, selectedColorHex)
                                    editingGroup = null
                                    groupNameInput = ""
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Indigo600),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.testTag("btn_save_package_group")
                        ) {
                            Text(
                                text = if (editingGroup != null) "حفظ التعديل" else "إضافة المجموعة",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black
                            )
                        }
                    }
                }

                // 2. Existing Groups List (Edit / Delete)
                Text(
                    text = "المجموعات الحالية (${packageGroups.size}):",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White
                )
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    packageGroups.forEach { pg ->
                        val c = Color(pg.colorHex)
                        val count = lines.count { it.packageGroupId == pg.id }
                        Surface(
                            color = Slate950,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, c.copy(alpha = 0.5f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .background(c, CircleShape)
                                )
                                Text(
                                    text = "${pg.name} ($count خط)",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color.White
                                )
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = "تعديل",
                                    tint = Amber300,
                                    modifier = Modifier
                                        .size(15.dp)
                                        .clickable {
                                            editingGroup = pg
                                            groupNameInput = pg.name
                                            selectedColorHex = pg.colorHex
                                        }
                                )
                                if (packageGroups.size > 1) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "حذف",
                                        tint = Rose400,
                                        modifier = Modifier
                                            .size(15.dp)
                                            .clickable { onDeletePackageGroup(pg.id) }
                                    )
                                }
                            }
                        }
                    }
                }

                HorizontalDivider(color = Slate800)

                // 3. Classify Router Lines under Package Groups
                Text(
                    text = "تصنيف الخطوط تحت مجموعات الباقات:",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Black,
                    color = Emerald300
                )
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    lines.forEach { line ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Slate950, RoundedCornerShape(12.dp))
                                .border(1.dp, Slate800, RoundedCornerShape(12.dp))
                                .padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${line.name} (${line.quota} GB • ${line.cost} ج)",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color.White
                                )
                                Text(
                                    text = "يوم ${line.renewalDay}",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate400
                                )
                            }
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                packageGroups.forEach { pg ->
                                    val selected = line.packageGroupId == pg.id
                                    val c = Color(pg.colorHex)
                                    Surface(
                                        onClick = { onAssignLineToGroup(line.id, pg.id) },
                                        color = if (selected) c.copy(alpha = 0.28f) else Slate900,
                                        shape = RoundedCornerShape(8.dp),
                                        border = BorderStroke(
                                            if (selected) 1.5.dp else 1.dp,
                                            if (selected) c else Slate800
                                        ),
                                        modifier = Modifier.testTag("assign_line_${line.id}_to_${pg.id}")
                                    ) {
                                        Text(
                                            text = pg.name,
                                            fontSize = 10.sp,
                                            fontWeight = if (selected) FontWeight.Black else FontWeight.Bold,
                                            color = if (selected) Color.White else Slate300,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                HorizontalDivider(color = Slate800)

                // 4. Live Dual Charts per Package Group inside the Modal too
                Text(
                    text = "الرسوم البيانية (الجيجات والمال) لكل مجموعة باقات:",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Black,
                    color = Amber300
                )
                packageGroups.forEach { group ->
                    val groupLines = lines.filter { it.packageGroupId == group.id }
                    val groupLineIds = groupLines.map { it.id }.toSet()
                    val groupSubscribers = subscribers.filter { it.lineId in groupLineIds }
                    PackageGroupDualChartsCard(
                        group = group,
                        groupLines = groupLines,
                        groupSubscribers = groupSubscribers,
                        onSelectLineId = {},
                        onTogglePaid = onTogglePaid,
                        onCopyPhone = onCopyPhone,
                        onEditSubscriber = { sub ->
                            onDismiss()
                            onEditSubscriber(sub)
                        }
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Button(
                        onClick = onDismiss,
                        colors = ButtonDefaults.buttonColors(containerColor = Indigo600),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("تم", fontWeight = FontWeight.Black)
                    }
                }
            }
        }
    }
}

/**
 * رسمان بيانيان تفاعليان لكل خط على حده (داخل كارت كل خط):
 * 1) رسم بياني دائري تفاعلي لنسبة المشتركين (تم الدفع / لم يدفعوا) والمبلغ المحصّل مقارنة بتكلفة الباقة ونسبة وقيمة الربح
 * 2) رسم بياني لنسبة الجيجا الموزعة مقابل الجيجا الإجمالية للخط
 */
@Composable
fun LineDualChartsSection(
    line: RouterLine,
    subscribers: List<Subscriber>,
    paymentFilter: PaymentFilter = PaymentFilter.ALL,
    onPaymentFilterChange: (PaymentFilter) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val lineQuotaTotal = line.totalQuota.coerceAtLeast(1)
    val lineQuotaUsed = subscribers.sumOf { it.totalQuota }
    val quotaRemaining = line.totalQuota - lineQuotaUsed

    val totalSubsCount = subscribers.size
    val paidSubsCount = remember(subscribers) { subscribers.count { it.paid } }
    val unpaidSubsCount = totalSubsCount - paidSubsCount
    val paidSubsPercent = if (totalSubsCount > 0) {
        ((paidSubsCount.toFloat() / totalSubsCount.toFloat()) * 100f).roundToInt()
    } else 0

    val lineCost = line.totalCost.coerceAtLeast(0)
    val lineTotalExpected = subscribers.sumOf { it.totalPrice }
    val linePaidCollected = subscribers.sumOf { it.collectedAmount }
    val lineUnpaid = subscribers.sumOf { it.unpaidAmount }

    // Profit calculations for this line
    val actualProfit = linePaidCollected - lineCost
    val expectedProfit = lineTotalExpected - lineCost
    val actualProfitPercent = if (lineCost > 0) {
        ((actualProfit.toFloat() / lineCost.toFloat()) * 100f).roundToInt()
    } else 0
    val expectedProfitPercent = if (lineCost > 0) {
        ((expectedProfit.toFloat() / lineCost.toFloat()) * 100f).roundToInt()
    } else 0

    // Interactive Pie Ratio (Paid vs Unpaid)
    val paidRatioTarget = if (lineTotalExpected > 0) {
        (linePaidCollected.toFloat() / lineTotalExpected.toFloat()).coerceIn(0f, 1f)
    } else if (totalSubsCount > 0) {
        (paidSubsCount.toFloat() / totalSubsCount.toFloat()).coerceIn(0f, 1f)
    } else {
        0f
    }
    val collectionPercent = (paidRatioTarget * 100f).roundToInt()

    val costCoveragePercent = if (lineCost > 0) {
        ((linePaidCollected.toFloat() / lineCost.toFloat()) * 100f).roundToInt()
    } else {
        collectionPercent
    }

    // 2. Ratio between Distributed GB and Total Line GB
    val quotaRatioTarget = (lineQuotaUsed.toFloat() / lineQuotaTotal.toFloat()).coerceIn(0f, 1f)
    val quotaPercent = ((lineQuotaUsed.toFloat() / lineQuotaTotal.toFloat()) * 100f).roundToInt()

    val animPaidRatio by animateFloatAsState(
        targetValue = paidRatioTarget,
        animationSpec = tween(durationMillis = 550, easing = FastOutSlowInEasing),
        label = "linePaidRatio_${line.id}"
    )
    val animQuotaRatio by animateFloatAsState(
        targetValue = quotaRatioTarget,
        animationSpec = tween(durationMillis = 550, easing = FastOutSlowInEasing),
        label = "lineQuotaRatio_${line.id}"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("line_dual_charts_${line.id}"),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Chart 1: Interactive Donut/Pie Chart (تم الدفع vs لم يدفعوا + الربح والتكلفة)
            Column(
                modifier = Modifier
                    .weight(1.1f)
                    .background(Slate950, RoundedCornerShape(14.dp))
                    .border(
                        1.dp,
                        when (paymentFilter) {
                            PaymentFilter.PAID -> Emerald400
                            PaymentFilter.UNPAID -> Rose400
                            else -> Slate800
                        },
                        RoundedCornerShape(14.dp)
                    )
                    .padding(10.dp)
                    .testTag("chart_cost_vs_collected_${line.id}"),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "تفاعلي: اضغط الدائرة للتصفية 👆",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black,
                    color = Cyan300,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Box(
                    modifier = Modifier
                        .size(104.dp)
                        .pointerInput(paidSubsCount, unpaidSubsCount, paymentFilter, animPaidRatio) {
                            detectTapGestures { tapOffset ->
                                val centerX = size.width / 2f
                                val centerY = size.height / 2f
                                val dx = tapOffset.x - centerX
                                val dy = tapOffset.y - centerY
                                val dist = kotlin.math.sqrt(dx * dx + dy * dy)
                                val minRadius = size.width * 0.22f
                                if (dist < minRadius) {
                                    onPaymentFilterChange(PaymentFilter.ALL)
                                } else {
                                    val rawAngle = Math.toDegrees(kotlin.math.atan2(dy.toDouble(), dx.toDouble())).toFloat()
                                    val angleFromTop = ((rawAngle + 90f) + 360f) % 360f
                                    val paidSweep = animPaidRatio * 360f
                                    val tappedFilter = when {
                                        paidSubsCount == 0 -> PaymentFilter.UNPAID
                                        unpaidSubsCount == 0 -> PaymentFilter.PAID
                                        angleFromTop <= paidSweep -> PaymentFilter.PAID
                                        else -> PaymentFilter.UNPAID
                                    }
                                    onPaymentFilterChange(
                                        if (paymentFilter == tappedFilter) PaymentFilter.ALL else tappedFilter
                                    )
                                }
                            }
                        }
                        .testTag("interactive_line_pie_canvas_${line.id}"),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val baseStroke = 14.dp.toPx()
                        val selectedStroke = 19.dp.toPx()
                        val maxStroke = selectedStroke
                        val diameter = size.minDimension - maxStroke
                        val topLeft = Offset((size.width - diameter) / 2f, (size.height - diameter) / 2f)
                        val arcSize = Size(diameter, diameter)

                        val paidSweep = (animPaidRatio * 360f).coerceIn(0f, 360f)
                        val unpaidSweep = (360f - paidSweep).coerceIn(0f, 360f)

                        // Unpaid Slice (Rose)
                        if (unpaidSweep > 0.5f) {
                            val isUnpaidSelected = paymentFilter == PaymentFilter.UNPAID
                            val isPaidSelected = paymentFilter == PaymentFilter.PAID
                            drawArc(
                                color = if (isPaidSelected) Rose500.copy(alpha = 0.25f) else Rose500.copy(alpha = 0.85f),
                                startAngle = -90f + paidSweep,
                                sweepAngle = unpaidSweep,
                                useCenter = false,
                                topLeft = topLeft,
                                size = arcSize,
                                style = Stroke(
                                    width = if (isUnpaidSelected) selectedStroke else baseStroke,
                                    cap = StrokeCap.Butt
                                )
                            )
                        }

                        // Paid Slice (Emerald)
                        if (paidSweep > 0.5f) {
                            val isPaidSelected = paymentFilter == PaymentFilter.PAID
                            val isUnpaidSelected = paymentFilter == PaymentFilter.UNPAID
                            drawArc(
                                color = if (isUnpaidSelected) Emerald400.copy(alpha = 0.25f) else Emerald400,
                                startAngle = -90f,
                                sweepAngle = paidSweep,
                                useCenter = false,
                                topLeft = topLeft,
                                size = arcSize,
                                style = Stroke(
                                    width = if (isPaidSelected) selectedStroke else baseStroke,
                                    cap = StrokeCap.Butt
                                )
                            )
                        }
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = when (paymentFilter) {
                                PaymentFilter.PAID -> "$paidSubsPercent%"
                                PaymentFilter.UNPAID -> "${100 - paidSubsPercent}%"
                                else -> "$collectionPercent%"
                            },
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Black,
                            color = when (paymentFilter) {
                                PaymentFilter.PAID -> Emerald400
                                PaymentFilter.UNPAID -> Rose300
                                else -> Emerald400
                            }
                        )
                        Text(
                            text = when (paymentFilter) {
                                PaymentFilter.PAID -> "تم الدفع ($paidSubsCount)"
                                PaymentFilter.UNPAID -> "متأخر ($unpaidSubsCount)"
                                else -> "نسبة التحصيل"
                            },
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color = Slate300
                        )
                    }
                }

                // Interactive Slice Buttons under the Pie
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    val isPaidActive = paymentFilter == PaymentFilter.PAID
                    Surface(
                        onClick = {
                            onPaymentFilterChange(if (isPaidActive) PaymentFilter.ALL else PaymentFilter.PAID)
                        },
                        color = if (isPaidActive) Emerald500.copy(alpha = 0.28f) else Slate900,
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, if (isPaidActive) Emerald400 else Emerald500.copy(alpha = 0.4f)),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("line_pie_btn_paid_${line.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 4.dp, horizontal = 4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "🟢 تم الدفع",
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Black,
                                color = Emerald300,
                                maxLines = 1
                            )
                            Text(
                                text = "$paidSubsCount ($paidSubsPercent%)",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White,
                                maxLines = 1
                            )
                        }
                    }

                    val isUnpaidActive = paymentFilter == PaymentFilter.UNPAID
                    Surface(
                        onClick = {
                            onPaymentFilterChange(if (isUnpaidActive) PaymentFilter.ALL else PaymentFilter.UNPAID)
                        },
                        color = if (isUnpaidActive) Rose500.copy(alpha = 0.28f) else Slate900,
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, if (isUnpaidActive) Rose400 else Rose500.copy(alpha = 0.4f)),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("line_pie_btn_unpaid_${line.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 4.dp, horizontal = 4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "🔴 لم يدفعوا",
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Black,
                                color = Rose300,
                                maxLines = 1
                            )
                            Text(
                                text = "$unpaidSubsCount (${100 - paidSubsPercent}%)",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White,
                                maxLines = 1
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    ChartStatRow(
                        dotColor = Amber400,
                        label = "ثمن باقة الخط:",
                        value = "${fmtNum(lineCost)} ج",
                        valueColor = Amber300
                    )
                    ChartStatRow(
                        dotColor = Emerald400,
                        label = "المحصّل ($paidSubsPercent%):",
                        value = "${fmtNum(linePaidCollected)} ج",
                        valueColor = Emerald400
                    )
                    ChartStatRow(
                        dotColor = if (expectedProfit >= 0) Cyan400 else Rose400,
                        label = "الربح المتوقع ($expectedProfitPercent%):",
                        value = "${if (expectedProfit >= 0) "+" else ""}${fmtNum(expectedProfit)} ج",
                        valueColor = if (expectedProfit >= 0) Cyan300 else Rose300
                    )
                    Text(
                        text = if (actualProfit >= 0) {
                            "✓ ربح فعلي الآن: +${fmtNum(actualProfit)} ج ($actualProfitPercent%)"
                        } else {
                            "متبقي لتغطية الباقة: ${fmtNum(-actualProfit)} ج (التغطية $costCoveragePercent%)"
                        },
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Black,
                        color = if (actualProfit >= 0) Emerald400 else Rose300,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }

            // Chart 2: نسبة الجيجا الموزعة والجيجا الإجمالية للخط
            Column(
                modifier = Modifier
                    .weight(0.95f)
                    .background(Slate950, RoundedCornerShape(14.dp))
                    .border(1.dp, Slate800, RoundedCornerShape(14.dp))
                    .padding(10.dp)
                    .testTag("chart_quota_dist_${line.id}"),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "الجيجا الموزعة مقابل الإجمالية",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black,
                    color = Indigo300,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Box(
                    modifier = Modifier.size(104.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val stroke = 14.dp.toPx()
                        val diameter = size.minDimension - stroke
                        val topLeft = Offset((size.width - diameter) / 2f, (size.height - diameter) / 2f)
                        val arcSize = Size(diameter, diameter)

                        // Base circle representing Total Line Quota
                        drawArc(
                            color = Slate800,
                            startAngle = 0f,
                            sweepAngle = 360f,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = Stroke(width = stroke)
                        )

                        // Distributed Quota Arc
                        val sweep = animQuotaRatio * 360f
                        if (sweep > 0.5f) {
                            drawArc(
                                color = if (quotaRemaining < 0) Rose500 else Indigo400,
                                startAngle = -90f,
                                sweepAngle = sweep,
                                useCenter = false,
                                topLeft = topLeft,
                                size = arcSize,
                                style = Stroke(width = stroke, cap = StrokeCap.Round)
                            )
                        }
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "$quotaPercent%",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Black,
                            color = if (quotaRemaining < 0) Rose400 else Indigo300
                        )
                        Text(
                            text = "نسبة التوزيع",
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color = Slate400
                        )
                    }
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    ChartStatRow(
                        dotColor = Slate400,
                        label = "الجيجا الإجمالية:",
                        value = "${line.totalQuota} GB",
                        valueColor = Color.White
                    )
                    ChartStatRow(
                        dotColor = Indigo400,
                        label = "الجيجا الموزعة:",
                        value = "$lineQuotaUsed GB",
                        valueColor = Indigo300
                    )
                    ChartStatRow(
                        dotColor = if (quotaRemaining >= 0) Emerald400 else Rose400,
                        label = if (quotaRemaining >= 0) "متبقي فارغ:" else "تجاوز السعة:",
                        value = "${kotlin.math.abs(quotaRemaining)} GB",
                        valueColor = if (quotaRemaining >= 0) Emerald400 else Rose400
                    )
                    Text(
                        text = if (quotaRemaining >= 0) {
                            "✓ متاح $quotaRemaining GB غير موزعة"
                        } else {
                            "⚠️ الموزع أكبر بـ ${-quotaRemaining} GB"
                        },
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Black,
                        color = if (quotaRemaining >= 0) Emerald400 else Rose300,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ChartStatRow(
    dotColor: Color,
    label: String,
    value: String,
    valueColor: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .background(dotColor, CircleShape)
            )
            Text(
                text = label,
                fontSize = 9.sp,
                color = Slate400,
                fontWeight = FontWeight.Bold
            )
        }
        Text(
            text = value,
            fontSize = 10.sp,
            color = valueColor,
            fontWeight = FontWeight.Black
        )
    }
}

/**
 * نافذة إرسال رسالة الواتساب المتطورة:
 * تدعم 3 حالات إرسال:
 * 1) إرسال تأكيد بتجديد الباقة (مع إمكانية إرفاق صورة من الهاتف أو توليد بطاقة صورة تأكيد التجديد)
 * 2) إرسال تذكير بالدفع للمتأخرين
 * 3) إرسال تأكيد الدفع
 * مع إمكانية تغيير/تعديل الرقم قبل الإرسال
 */
@Composable
fun WhatsAppSendModal(
    subscriber: Subscriber,
    line: RouterLine? = null,
    settings: AppSettings = AppSettings(),
    initialMessage: String,
    initialMessageType: WhatsAppMessageType? = null,
    onSaveTemplateForItem: (type: WhatsAppMessageType, newTemplate: String, showToast: Boolean) -> Unit = { _, _, _ -> },
    onDismiss: () -> Unit,
    onSendWhatsApp: (targetPhone: String, message: String, saveNewPhoneToSubscriber: Boolean, attachedImageUri: Uri?) -> Unit
) {
    val context = LocalContext.current
    val defaultType = remember(subscriber, initialMessageType) {
        initialMessageType ?: if (subscriber.paid) {
            WhatsAppMessageType.RENEWAL_CONFIRMATION
        } else {
            WhatsAppMessageType.PAYMENT_REMINDER
        }
    }
    var selectedType by remember(subscriber, initialMessageType) { mutableStateOf(defaultType) }
    var phoneInput by remember(subscriber) { mutableStateOf(subscriber.phone) }

    // حفظ نص مستقل لكل بند من البنود الأربعة بحيث أي تعديل يتم في البند يظل محفوظاً في نفس البند
    var renewalConfirmationText by remember(subscriber) {
        mutableStateOf(
            ExternalIntentHelper.formatMessageForSubscriberByType(
                subscriber,
                line,
                settings,
                WhatsAppMessageType.RENEWAL_CONFIRMATION
            )
        )
    }
    var paymentReminderText by remember(subscriber) {
        mutableStateOf(
            ExternalIntentHelper.formatMessageForSubscriberByType(
                subscriber,
                line,
                settings,
                WhatsAppMessageType.PAYMENT_REMINDER
            ).ifBlank { initialMessage }
        )
    }
    var paymentConfirmationText by remember(subscriber) {
        mutableStateOf(
            ExternalIntentHelper.formatMessageForSubscriberByType(
                subscriber,
                line,
                settings,
                WhatsAppMessageType.PAYMENT_CONFIRMATION
            )
        )
    }
    var preRenewal48hText by remember(subscriber) {
        mutableStateOf(
            ExternalIntentHelper.formatMessageForSubscriberByType(
                subscriber,
                line,
                settings,
                WhatsAppMessageType.PRE_RENEWAL_48H_CONFIRMATION
            )
        )
    }

    var editedTypes by remember(subscriber) { mutableStateOf(setOf<WhatsAppMessageType>()) }
    var savedItemBanner by remember { mutableStateOf("") }

    fun getTextForType(type: WhatsAppMessageType): String = when (type) {
        WhatsAppMessageType.RENEWAL_CONFIRMATION -> renewalConfirmationText
        WhatsAppMessageType.PAYMENT_REMINDER -> paymentReminderText
        WhatsAppMessageType.PAYMENT_CONFIRMATION -> paymentConfirmationText
        WhatsAppMessageType.PRE_RENEWAL_48H_CONFIRMATION -> preRenewal48hText
    }

    fun setTextForType(type: WhatsAppMessageType, value: String) {
        when (type) {
            WhatsAppMessageType.RENEWAL_CONFIRMATION -> renewalConfirmationText = value
            WhatsAppMessageType.PAYMENT_REMINDER -> paymentReminderText = value
            WhatsAppMessageType.PAYMENT_CONFIRMATION -> paymentConfirmationText = value
            WhatsAppMessageType.PRE_RENEWAL_48H_CONFIRMATION -> preRenewal48hText = value
        }
    }

    fun persistTypeEdit(type: WhatsAppMessageType, showToast: Boolean) {
        val currentText = getTextForType(type)
        val extractedTpl = ExternalIntentHelper.extractTemplateFromEditedMessage(
            editedMessage = currentText,
            sub = subscriber,
            line = line,
            settings = settings,
            type = type
        )
        onSaveTemplateForItem(type, extractedTpl, showToast)
        savedItemBanner = "✅ تم حفظ التعديل في بند «${type.titleAr}»"
    }

    val messageInput = getTextForType(selectedType)

    var savePhoneToSubscriber by remember { mutableStateOf(false) }
    var attachedImageUri by remember { mutableStateOf<Uri?>(null) }

    // Zero-permission Android Photo Picker for attaching an image
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            attachedImageUri = uri
        }
    }

    val attachedBitmap = remember(attachedImageUri) {
        attachedImageUri?.let { uri ->
            try {
                context.contentResolver.openInputStream(uri)?.use { stream ->
                    BitmapFactory.decodeStream(stream)?.asImageBitmap()
                }
            } catch (_: Exception) {
                null
            }
        }
    }

    Dialog(
        onDismissRequest = {
            if (selectedType in editedTypes) {
                persistTypeEdit(selectedType, showToast = false)
            }
            onDismiss()
        },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .border(1.2.dp, Gold400.copy(alpha = 0.55f), RoundedCornerShape(22.dp)),
            shape = RoundedCornerShape(22.dp),
            color = Slate900
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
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
                                .size(42.dp)
                                .background(
                                    Brush.linearGradient(
                                        listOf(Gold400.copy(alpha = 0.32f), Gold600.copy(alpha = 0.18f))
                                    ),
                                    RoundedCornerShape(12.dp)
                                )
                                .border(1.2.dp, Gold400.copy(alpha = 0.7f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Send,
                                contentDescription = "إرسال واتساب",
                                tint = Gold300,
                                modifier = Modifier.size(19.dp)
                            )
                        }
                        Column {
                            Text(
                                text = "إرسال واتساب إلى: ${subscriber.name}",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Black,
                                color = Gold300,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "We Gold • تأكيد تجديد • تذكير دفع • تأكيد دفع • تأكيد قبل 48 ساعة",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    IconButton(
                        onClick = {
                            if (selectedType in editedTypes) {
                                persistTypeEdit(selectedType, showToast = false)
                            }
                            onDismiss()
                        },
                        modifier = Modifier
                            .size(34.dp)
                            .background(Gold950, CircleShape)
                            .border(1.dp, Gold500.copy(alpha = 0.45f), CircleShape)
                            .testTag("btn_close_whatsapp_modal")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "إغلاق",
                            tint = Gold300,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                HorizontalDivider(color = Gold500.copy(alpha = 0.28f))

                // 1. Four WhatsApp Message Cases Selector with Distinctive Icons & Radio Buttons
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(16.dp))
                        .border(1.2.dp, Gold400.copy(alpha = 0.45f), RoundedCornerShape(16.dp))
                        .padding(11.dp)
                        .selectableGroup(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = Gold400,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = "اختر بند الرسالة (أي تعديل يُحفظ في نفس البند):",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            color = Gold300
                        )
                    }

                    data class WhatsAppCaseOption(
                        val type: WhatsAppMessageType,
                        val title: String,
                        val subtitle: String,
                        val icon: ImageVector,
                        val accentColor: Color
                    )

                    val messageCases = listOf(
                        WhatsAppCaseOption(
                            type = WhatsAppMessageType.RENEWAL_CONFIRMATION,
                            title = "تأكيد تجديد الباقة",
                            subtitle = "إبلاغ المشترك بتجديد باقته بنجاح (يدعم إرفاق صورة 📸)",
                            icon = Icons.Default.Autorenew,
                            accentColor = Gold400
                        ),
                        WhatsAppCaseOption(
                            type = WhatsAppMessageType.PAYMENT_REMINDER,
                            title = "تذكير دفع للمتأخرين",
                            subtitle = "تذكير المشترك بموعد التجديد والمبلغ المطلوب ورقم التحويل",
                            icon = Icons.Default.NotificationsActive,
                            accentColor = Amber400
                        ),
                        WhatsAppCaseOption(
                            type = WhatsAppMessageType.PAYMENT_CONFIRMATION,
                            title = "تأكيد دفع الاشتراك",
                            subtitle = "إيصال رسمي وتأكيد للمشترك باستلام مبلغ الاشتراك بنجاح",
                            icon = Icons.Default.CheckCircle,
                            accentColor = Gold300
                        ),
                        WhatsAppCaseOption(
                            type = WhatsAppMessageType.PRE_RENEWAL_48H_CONFIRMATION,
                            title = "تأكيد الاشتراك قبل 48 ساعة",
                            subtitle = "رسالة للمشترك لتأكيد الاشتراك من قِبله قبل التجديد بـ 48 ساعة",
                            icon = Icons.Default.CalendarMonth,
                            accentColor = Cyan400
                        )
                    )

                    messageCases.forEach { option ->
                        val isSelected = selectedType == option.type
                        val onSelectType = {
                            if (selectedType != option.type && selectedType in editedTypes) {
                                persistTypeEdit(selectedType, showToast = false)
                            }
                            selectedType = option.type
                            savedItemBanner = ""
                        }
                        Surface(
                            color = if (isSelected) Gold500.copy(alpha = 0.22f) else Slate900,
                            shape = RoundedCornerShape(13.dp),
                            border = BorderStroke(
                                width = if (isSelected) 1.6.dp else 1.dp,
                                color = if (isSelected) option.accentColor else Gold500.copy(alpha = 0.25f)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(13.dp))
                                .selectable(
                                    selected = isSelected,
                                    onClick = onSelectType,
                                    role = Role.RadioButton
                                )
                                .testTag("whatsapp_type_${option.type.name.lowercase()}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 9.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = isSelected,
                                    onClick = onSelectType,
                                    colors = RadioButtonDefaults.colors(
                                        selectedColor = option.accentColor,
                                        unselectedColor = Gold400.copy(alpha = 0.55f)
                                    ),
                                    modifier = Modifier.testTag("radio_whatsapp_${option.type.name.lowercase()}")
                                )

                                // Distinctive We Gold Icon Badge for each state
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .background(
                                            if (isSelected) option.accentColor.copy(alpha = 0.24f) else Gold950,
                                            RoundedCornerShape(10.dp)
                                        )
                                        .border(
                                            width = 1.dp,
                                            color = if (isSelected) option.accentColor else Gold500.copy(alpha = 0.35f),
                                            shape = RoundedCornerShape(10.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = option.icon,
                                        contentDescription = option.title,
                                        tint = if (isSelected) option.accentColor else Gold300.copy(alpha = 0.85f),
                                        modifier = Modifier.size(19.dp)
                                    )
                                }

                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = option.title,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Black,
                                            color = if (isSelected) Gold300 else Color.White
                                        )
                                        if (option.type in editedTypes) {
                                            Text(
                                                text = "• معدّل ✓",
                                                fontSize = 9.sp,
                                                fontWeight = FontWeight.Black,
                                                color = Emerald400
                                            )
                                        }
                                    }
                                    Text(
                                        text = option.subtitle,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color.White.copy(alpha = 0.9f) else Slate400
                                    )
                                }
                            }
                        }
                    }
                }

                // 2. Image Attachment Section (Especially for RENEWAL_CONFIRMATION or if an image is already attached)
                AnimatedVisibility(
                    visible = selectedType == WhatsAppMessageType.RENEWAL_CONFIRMATION || attachedImageUri != null
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Slate950, RoundedCornerShape(14.dp))
                            .border(1.2.dp, Gold400.copy(alpha = 0.55f), RoundedCornerShape(14.dp))
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "📸 إرفاق صورة مع تأكيد تجديد الباقة (اختياري):",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                color = Gold300
                            )
                            if (attachedImageUri != null) {
                                Text(
                                    text = "حذف الصورة ✕",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Rose400,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .clickable { attachedImageUri = null }
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                        .testTag("btn_remove_attached_whatsapp_image")
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            // Pick Image from Phone Gallery (We Gold styled button)
                            Surface(
                                onClick = {
                                    photoPickerLauncher.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                },
                                color = Gold500.copy(alpha = 0.25f),
                                shape = RoundedCornerShape(11.dp),
                                border = BorderStroke(1.2.dp, Gold400),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("btn_pick_whatsapp_image")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.PhotoLibrary,
                                        contentDescription = null,
                                        tint = Gold300,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        text = if (attachedImageUri != null) "تغيير الصورة" else "صورة من الهاتف",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Black,
                                        color = Gold300,
                                        maxLines = 1
                                    )
                                }
                            }

                            // Auto-generate We Gold Renewal Confirmation Card Image
                            Surface(
                                onClick = {
                                    attachedImageUri = ExternalIntentHelper.generateRenewalConfirmationCardUri(
                                        context = context,
                                        sub = subscriber,
                                        line = line
                                    )
                                },
                                color = Gold950,
                                shape = RoundedCornerShape(11.dp),
                                border = BorderStroke(1.2.dp, Gold500.copy(alpha = 0.7f)),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("btn_generate_renewal_card_image")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.AutoAwesome,
                                        contentDescription = null,
                                        tint = Gold400,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        text = "بطاقة We Gold جاهزة",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Black,
                                        color = Gold300,
                                        maxLines = 1
                                    )
                                }
                            }
                        }

                        // Preview of the attached image
                        if (attachedBitmap != null) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(145.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Slate900)
                                    .border(1.dp, Gold400.copy(alpha = 0.6f), RoundedCornerShape(12.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Image(
                                    bitmap = attachedBitmap,
                                    contentDescription = "الصورة المرفقة لتأكيد التجديد",
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            Text(
                                text = "✅ تم إرفاق الصورة بنجاح! عند الضغط على إرسال سيتم فتح واتساب مع الصورة ونص الرسالة.",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Gold300
                            )
                        }
                    }
                }

                // 3. Editable Phone Number Box
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(14.dp))
                        .border(1.dp, Gold500.copy(alpha = 0.35f), RoundedCornerShape(14.dp))
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = null,
                            tint = Gold400,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "رقم الهاتف المرسل إليه على الواتساب (قابل للتعديل):",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            color = Gold300
                        )
                    }

                    OutlinedTextField(
                        value = phoneInput,
                        onValueChange = { phoneInput = it },
                        singleLine = true,
                        placeholder = { Text("اكتب رقم الواتساب هنا...", fontSize = 12.sp, color = Slate400) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Gold400,
                            unfocusedBorderColor = Gold500.copy(alpha = 0.4f),
                            focusedContainerColor = Slate900,
                            unfocusedContainerColor = Slate900
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_whatsapp_custom_phone")
                    )

                    if (phoneInput.trim() != subscriber.phone.trim() && phoneInput.isNotBlank()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { savePhoneToSubscriber = !savePhoneToSubscriber }
                                .padding(vertical = 2.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Checkbox(
                                checked = savePhoneToSubscriber,
                                onCheckedChange = { savePhoneToSubscriber = it },
                                colors = CheckboxDefaults.colors(checkedColor = Gold500),
                                modifier = Modifier.testTag("chk_save_new_whatsapp_phone")
                            )
                            Text(
                                text = "حفظ هذا الرقم الجديد (${phoneInput.trim()}) كرقم أساسي للمشترك",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Gold300
                            )
                        }
                    }
                }

                // 4. Editable Message Preview with Save-to-Item Support
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "نص الرسالة (${selectedType.badgeAr}):",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            color = Gold300,
                            modifier = Modifier.weight(1f)
                        )
                        Surface(
                            onClick = {
                                val defaultTpl = AppSettings.defaultTemplateForType(selectedType)
                                val resetSettings = settings.withUpdatedTemplateForType(selectedType, defaultTpl)
                                val defaultFormatted = ExternalIntentHelper.formatMessageForSubscriberByType(
                                    subscriber,
                                    line,
                                    resetSettings,
                                    selectedType
                                )
                                setTextForType(selectedType, defaultFormatted)
                                onSaveTemplateForItem(selectedType, defaultTpl, true)
                                editedTypes = editedTypes - selectedType
                                savedItemBanner = "↺ تمت استعادة النص الافتراضي لبند «${selectedType.titleAr}»"
                            },
                            color = Slate950,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, Slate700),
                            modifier = Modifier.testTag("btn_reset_whatsapp_item_default")
                        ) {
                            Text(
                                text = "↺ افتراضي البند",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate300,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    OutlinedTextField(
                        value = messageInput,
                        onValueChange = { newText ->
                            setTextForType(selectedType, newText)
                            editedTypes = editedTypes + selectedType
                            savedItemBanner = ""
                        },
                        minLines = 4,
                        maxLines = 7,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Gold400,
                            unfocusedBorderColor = Gold500.copy(alpha = 0.4f),
                            focusedContainerColor = Slate950,
                            unfocusedContainerColor = Slate950
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_whatsapp_custom_message")
                    )

                    // زر حفظ التعديل في البند الحالي مباشرة
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            onClick = { persistTypeEdit(selectedType, showToast = true) },
                            color = Emerald500.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.2.dp, Emerald400),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("btn_save_whatsapp_item_edit")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = Emerald400,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "💾 حفظ التعديل في بند «${selectedType.titleAr}»",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Emerald300,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }

                    if (savedItemBanner.isNotBlank()) {
                        Text(
                            text = savedItemBanner,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = Emerald400
                        )
                    } else {
                        Text(
                            text = "💡 أي تعديل تكتبه هنا يتم حفظه تلقائياً في بند «${selectedType.titleAr}» عند الحفظ أو الإرسال.",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = Slate400
                        )
                    }
                }

                // Actions (Harmonized with We Gold Luxury Golden Theme)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = {
                            if (selectedType in editedTypes) {
                                persistTypeEdit(selectedType, showToast = false)
                            }
                            onDismiss()
                        },
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.2.dp, Gold500.copy(alpha = 0.55f)),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = Gold950.copy(alpha = 0.6f),
                            contentColor = Gold300
                        )
                    ) {
                        Text(
                            text = "إلغاء",
                            fontWeight = FontWeight.Bold,
                            color = Gold300
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            if (selectedType in editedTypes) {
                                persistTypeEdit(selectedType, showToast = false)
                            }
                            val finalPhone = phoneInput.trim().ifEmpty { subscriber.phone }
                            onSendWhatsApp(finalPhone, messageInput, savePhoneToSubscriber, attachedImageUri)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Gold400,
                            contentColor = Color(0xFF140C02)
                        ),
                        border = BorderStroke(1.dp, Gold300),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("btn_confirm_send_whatsapp")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Send,
                            contentDescription = null,
                            tint = Color(0xFF140C02),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (attachedImageUri != null) "إرسال مع الصورة عبر واتساب 📸" else "إرسال عبر واتساب الآن ✨",
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF140C02)
                        )
                    }
                }
            }
        }
    }
}

/**
 * الرسم البياني الدائري التفاعلي للمشتركين (تم الدفع / لم يدفعوا)
 * مع توضيح نسبة المشتركين والمال المحصّل منهم مقارنة بثمن الباقة من كل الخطوط مجتمعة ونسبة وقيمة الربح
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MonthlyExpensesAndCollectionsChartSection(
    lines: List<RouterLine>,
    subscribers: List<Subscriber>,
    paymentFilter: PaymentFilter = PaymentFilter.ALL,
    onPaymentFilterChange: (PaymentFilter) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val totalSubs = subscribers.size
    val paidCount = remember(subscribers) { subscribers.count { it.paid } }
    val unpaidCount = totalSubs - paidCount
    val paidSubsPercent = if (totalSubs > 0) {
        ((paidCount.toFloat() / totalSubs.toFloat()) * 100f).roundToInt()
    } else 0
    val unpaidSubsPercent = if (totalSubs > 0) 100 - paidSubsPercent else 0

    val totalExpenses = remember(lines) { lines.sumOf { it.totalCost } }
    val nextMonthAdvanceTotal = remember(subscribers) { subscribers.sumOf { it.nextMonthAdvanceAmount } }
    val totalCollected = remember(subscribers) { subscribers.sumOf { it.collectedAmount } }
    val totalUnpaid = remember(subscribers) { subscribers.sumOf { it.unpaidAmount } }
    val totalExpected = remember(subscribers) { subscribers.sumOf { it.totalExpectedWithNextMonth } }

    // Profit value & percentage (شامل دفعات الشهر القادم المسبقة)
    val actualNetProfit = totalCollected - totalExpenses
    val expectedNetProfit = totalExpected - totalExpenses
    val actualProfitPercent = if (totalExpenses > 0) {
        ((actualNetProfit.toFloat() / totalExpenses.toFloat()) * 100f).roundToInt()
    } else 0
    val expectedProfitPercent = if (totalExpenses > 0) {
        ((expectedNetProfit.toFloat() / totalExpenses.toFloat()) * 100f).roundToInt()
    } else 0
    val profitMarginPercent = if (totalExpected > 0) {
        ((expectedNetProfit.toFloat() / totalExpected.toFloat()) * 100f).roundToInt()
    } else 0

    // Money collection ratio & lines cost coverage ratio
    val collectionRatio = if (totalExpected > 0) {
        (totalCollected.toFloat() / totalExpected.toFloat()).coerceIn(0f, 1f)
    } else if (totalSubs > 0) {
        (paidCount.toFloat() / totalSubs.toFloat()).coerceIn(0f, 1f)
    } else 0f
    val collectionPercent = (collectionRatio * 100f).roundToInt()

    val coveragePercent = if (totalExpenses > 0) {
        ((totalCollected.toFloat() / totalExpenses.toFloat()) * 100f).roundToInt()
    } else 100

    // Quota metrics for Dual Ring, Radar, and Liquid Sphere
    val totalLinesQuota = remember(lines) { lines.sumOf { it.totalQuota }.coerceAtLeast(1) }
    val totalUsedQuota = remember(subscribers) { subscribers.sumOf { it.totalQuota } }
    val quotaUsedRatio = if (lines.isNotEmpty()) {
        (totalUsedQuota.toFloat() / totalLinesQuota.toFloat()).coerceIn(0f, 1f)
    } else 0f
    val quotaUsedPercent = (quotaUsedRatio * 100f).roundToInt()

    val day1Subs = remember(subscribers, lines) {
        val day1Ids = lines.filter { it.renewalDay == 1 }.map { it.id }.toSet()
        subscribers.filter { it.lineId in day1Ids || (it.renewalDay == 1 && it.lineId.isBlank()) }
    }
    val day1PaidRatio = if (day1Subs.isNotEmpty()) {
        day1Subs.count { it.paid }.toFloat() / day1Subs.size.toFloat()
    } else 0f

    val day16Subs = remember(subscribers, lines) {
        val day16Ids = lines.filter { it.renewalDay != 1 }.map { it.id }.toSet()
        subscribers.filter { it.lineId in day16Ids || (it.renewalDay != 1 && it.lineId.isBlank()) }
    }
    val day16PaidRatio = if (day16Subs.isNotEmpty()) {
        day16Subs.count { it.paid }.toFloat() / day16Subs.size.toFloat()
    } else 0f

    val animPaidRatio by animateFloatAsState(
        targetValue = collectionRatio,
        animationSpec = tween(durationMillis = 750, easing = FastOutSlowInEasing),
        label = "interactivePiePaidAnim"
    )
    val animQuotaRatio by animateFloatAsState(
        targetValue = quotaUsedRatio,
        animationSpec = tween(durationMillis = 750, easing = FastOutSlowInEasing),
        label = "interactiveQuotaAnim"
    )

    // Continuous pulse & wave animation for interactive shapes (optimized so wave only animates when viewing Liquid Sphere)
    var selectedShapeTab by remember { mutableStateOf(0) }
    var selectedRadarAxisIndex by remember { mutableStateOf(0) }
    var isLiquidQuotaMode by remember { mutableStateOf(false) }
    var selectedBarLineIndex by remember { mutableStateOf(0) }
    var selectedSpeedometerMode by remember { mutableStateOf(0) } // 0 = سرعة التحصيل, 1 = مؤشر الربح, 2 = كفاءة الجيجات
    var selectedBubbleNode by remember { mutableStateOf(0) } // 0..5 interactive floating bubbles

    val infiniteTransition = rememberInfiniteTransition(label = "interactiveShapesLoop")
    val wavePhase by if (selectedShapeTab == 2) {
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = (2f * Math.PI).toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 2800, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "wavePhaseAnim"
        )
    } else {
        remember { mutableStateOf(0f) }
    }
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.90f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScaleAnim"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    listOf(Slate900, Slate950)
                ),
                RoundedCornerShape(22.dp)
            )
            .border(
                1.5.dp,
                when (paymentFilter) {
                    PaymentFilter.PAID -> Emerald400
                    PaymentFilter.UNPAID -> Rose400
                    else -> Gold400.copy(alpha = 0.55f)
                },
                RoundedCornerShape(22.dp)
            )
            .padding(14.dp)
            .testTag("monthly_expenses_collections_chart_section"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header Row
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
                        .background(
                            Brush.linearGradient(
                                listOf(Gold500.copy(alpha = 0.25f), Indigo500.copy(alpha = 0.25f))
                            ),
                            RoundedCornerShape(13.dp)
                        )
                        .border(1.dp, Gold400.copy(alpha = 0.6f), RoundedCornerShape(13.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "✨",
                        fontSize = 18.sp
                    )
                }
                Column {
                    Text(
                        text = "الرسوم التفاعلية (6 أشكال)",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = if (nextMonthAdvanceTotal > 0) {
                            "شامل دفعات الشهر الجديد المسبقة (+${fmtNum(nextMonthAdvanceTotal)} ج.م) في حسابات الأرباح"
                        } else {
                            "اختر الشكل التفاعلي واضغط بداخله للتصفية أو استعراض التفاصيل الحية"
                        },
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Gold300,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            if (paymentFilter != PaymentFilter.ALL) {
                Surface(
                    onClick = { onPaymentFilterChange(PaymentFilter.ALL) },
                    color = Indigo600,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, Indigo300),
                    modifier = Modifier.testTag("btn_reset_pie_filter")
                ) {
                    Text(
                        text = "عرض الكل ($totalSubs) ✕",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }
        }

        // Interactive Shape Selector Pills (6 Smooth Interactive Shapes)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            val shapeTabs = listOf(
                Triple(0, "🎡 الحلقة المزدوجة", Gold400),
                Triple(1, "🕸️ رادار السداسي", Indigo400),
                Triple(2, "🌊 الكرة السائلة", Cyan400),
                Triple(3, "📊 أعمدة الخطوط", Emerald400),
                Triple(4, "🧭 عداد السرعة النيون", Amber400),
                Triple(5, "🫧 فقاعات الباقات الذكية", Rose400)
            )
            shapeTabs.forEach { (tabIndex, tabTitle, tabAccent) ->
                val isSelected = selectedShapeTab == tabIndex
                Surface(
                    onClick = { selectedShapeTab = tabIndex },
                    color = if (isSelected) tabAccent.copy(alpha = 0.22f) else Slate950,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(
                        width = if (isSelected) 1.5.dp else 1.dp,
                        color = if (isSelected) tabAccent else Slate800
                    ),
                    modifier = Modifier.testTag("interactive_shape_tab_$tabIndex")
                ) {
                    Text(
                        text = tabTitle,
                        fontSize = 10.sp,
                        fontWeight = if (isSelected) FontWeight.Black else FontWeight.Bold,
                        color = if (isSelected) Color.White else Slate300,
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }

        HorizontalDivider(color = Slate800)

        when (selectedShapeTab) {
            0 -> {
                // SHAPE 1: Interactive Dual Concentric Neon Ring + Slice Cards
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier
                            .background(Slate950, RoundedCornerShape(18.dp))
                            .border(1.dp, Gold400.copy(alpha = 0.35f), RoundedCornerShape(18.dp))
                            .padding(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(132.dp)
                                .pointerInput(paidCount, unpaidCount, paymentFilter, animPaidRatio) {
                                    detectTapGestures { tapOffset ->
                                        val centerX = size.width / 2f
                                        val centerY = size.height / 2f
                                        val dx = tapOffset.x - centerX
                                        val dy = tapOffset.y - centerY
                                        val dist = kotlin.math.sqrt(dx * dx + dy * dy)
                                        val minRadius = size.width * 0.22f
                                        if (dist < minRadius) {
                                            onPaymentFilterChange(PaymentFilter.ALL)
                                        } else {
                                            val rawAngle = Math.toDegrees(kotlin.math.atan2(dy.toDouble(), dx.toDouble())).toFloat()
                                            val angleFromTop = ((rawAngle + 90f) + 360f) % 360f
                                            val paidSweep = animPaidRatio * 360f
                                            val tappedFilter = when {
                                                paidCount == 0 -> PaymentFilter.UNPAID
                                                unpaidCount == 0 -> PaymentFilter.PAID
                                                angleFromTop <= paidSweep -> PaymentFilter.PAID
                                                else -> PaymentFilter.UNPAID
                                            }
                                            onPaymentFilterChange(
                                                if (paymentFilter == tappedFilter) PaymentFilter.ALL else tappedFilter
                                            )
                                        }
                                    }
                                }
                                .testTag("interactive_main_pie_canvas"),
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                val baseStroke = 15.dp.toPx()
                                val selectedStroke = 20.dp.toPx()
                                val outerDiameter = size.minDimension - selectedStroke
                                val outerTopLeft = Offset((size.width - outerDiameter) / 2f, (size.height - outerDiameter) / 2f)
                                val outerArcSize = Size(outerDiameter, outerDiameter)

                                val paidSweep = (animPaidRatio * 360f).coerceIn(0f, 360f)
                                val unpaidSweep = (360f - paidSweep).coerceIn(0f, 360f)

                                // Outer Ring Background Track
                                drawArc(
                                    color = Slate800.copy(alpha = 0.5f),
                                    startAngle = 0f,
                                    sweepAngle = 360f,
                                    useCenter = false,
                                    topLeft = outerTopLeft,
                                    size = outerArcSize,
                                    style = Stroke(width = baseStroke)
                                )

                                // Unpaid Slice (Rose)
                                if (unpaidSweep > 0.5f) {
                                    val isUnpaidSelected = paymentFilter == PaymentFilter.UNPAID
                                    val isPaidSelected = paymentFilter == PaymentFilter.PAID
                                    drawArc(
                                        color = if (isPaidSelected) Rose500.copy(alpha = 0.25f) else Rose500,
                                        startAngle = -90f + paidSweep,
                                        sweepAngle = unpaidSweep,
                                        useCenter = false,
                                        topLeft = outerTopLeft,
                                        size = outerArcSize,
                                        style = Stroke(
                                            width = if (isUnpaidSelected) selectedStroke else baseStroke,
                                            cap = StrokeCap.Butt
                                        )
                                    )
                                }

                                // Paid Slice (Emerald)
                                if (paidSweep > 0.5f) {
                                    val isPaidSelected = paymentFilter == PaymentFilter.PAID
                                    val isUnpaidSelected = paymentFilter == PaymentFilter.UNPAID
                                    drawArc(
                                        color = if (isUnpaidSelected) Emerald400.copy(alpha = 0.25f) else Emerald400,
                                        startAngle = -90f,
                                        sweepAngle = paidSweep,
                                        useCenter = false,
                                        topLeft = outerTopLeft,
                                        size = outerArcSize,
                                        style = Stroke(
                                            width = if (isPaidSelected) selectedStroke else baseStroke,
                                            cap = StrokeCap.Round
                                        )
                                    )
                                }

                                // Inner Concentric Quota Ring (Electric Cyan)
                                val innerStroke = 7.dp.toPx()
                                val innerDiameter = outerDiameter - (baseStroke * 2.1f)
                                val innerTopLeft = Offset((size.width - innerDiameter) / 2f, (size.height - innerDiameter) / 2f)
                                val innerArcSize = Size(innerDiameter, innerDiameter)
                                drawArc(
                                    color = Cyan500.copy(alpha = 0.18f),
                                    startAngle = 0f,
                                    sweepAngle = 360f,
                                    useCenter = false,
                                    topLeft = innerTopLeft,
                                    size = innerArcSize,
                                    style = Stroke(width = innerStroke)
                                )
                                drawArc(
                                    brush = Brush.sweepGradient(listOf(Cyan400, Indigo400, Cyan400)),
                                    startAngle = -90f,
                                    sweepAngle = (animQuotaRatio * 360f).coerceIn(4f, 360f),
                                    useCenter = false,
                                    topLeft = innerTopLeft,
                                    size = innerArcSize,
                                    style = Stroke(width = innerStroke, cap = StrokeCap.Round)
                                )

                                // Pulsing Neon Tip Dot on Outer Ring
                                val endAngleRad = Math.toRadians((-90f + paidSweep).toDouble())
                                val outerRadius = outerDiameter / 2f
                                val tipX = (size.width / 2f) + (cos(endAngleRad) * outerRadius).toFloat()
                                val tipY = (size.height / 2f) + (sin(endAngleRad) * outerRadius).toFloat()
                                drawCircle(
                                    color = Color.White.copy(alpha = 0.9f),
                                    radius = 4.dp.toPx() * pulseScale,
                                    center = Offset(tipX, tipY)
                                )
                            }

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = when (paymentFilter) {
                                        PaymentFilter.PAID -> "$paidSubsPercent%"
                                        PaymentFilter.UNPAID -> "$unpaidSubsPercent%"
                                        else -> "$collectionPercent%"
                                    },
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Black,
                                    color = when (paymentFilter) {
                                        PaymentFilter.PAID -> Emerald400
                                        PaymentFilter.UNPAID -> Rose300
                                        else -> Emerald400
                                    },
                                    maxLines = 1,
                                    softWrap = false
                                )
                                Text(
                                    text = "جيجات: $quotaUsedPercent%",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Cyan300,
                                    maxLines = 1,
                                    softWrap = false
                                )
                                Text(
                                    text = "اضغط للتصفية",
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate300,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }
                    }

                    // Interactive Slice Legend Cards (تم الدفع / لم يدفعوا)
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val isPaidSelected = paymentFilter == PaymentFilter.PAID
                        Surface(
                            onClick = {
                                onPaymentFilterChange(if (isPaidSelected) PaymentFilter.ALL else PaymentFilter.PAID)
                            },
                            color = if (isPaidSelected) Emerald500.copy(alpha = 0.25f) else Slate950,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(
                                if (isPaidSelected) 1.8.dp else 1.dp,
                                if (isPaidSelected) Emerald400 else Emerald500.copy(alpha = 0.45f)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("pie_slice_paid")
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "🟢 تم الدفع ($paidSubsPercent%)",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Black,
                                        color = Emerald300,
                                        maxLines = 1,
                                        softWrap = false
                                    )
                                    Text(
                                        text = "$paidCount من $totalSubs مشترك",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        maxLines = 1,
                                        softWrap = false
                                    )
                                }
                                Text(
                                    text = "المحصّل منهم: ${fmtNum(totalCollected)} ج.م ($collectionPercent%)",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Emerald400,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }

                        val isUnpaidSelected = paymentFilter == PaymentFilter.UNPAID
                        Surface(
                            onClick = {
                                onPaymentFilterChange(if (isUnpaidSelected) PaymentFilter.ALL else PaymentFilter.UNPAID)
                            },
                            color = if (isUnpaidSelected) Rose500.copy(alpha = 0.25f) else Slate950,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(
                                if (isUnpaidSelected) 1.8.dp else 1.dp,
                                if (isUnpaidSelected) Rose400 else Rose500.copy(alpha = 0.45f)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("pie_slice_unpaid")
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "🔴 لم يدفعوا ($unpaidSubsPercent%)",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Black,
                                        color = Rose300,
                                        maxLines = 1,
                                        softWrap = false
                                    )
                                    Text(
                                        text = "$unpaidCount من $totalSubs مشترك",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        maxLines = 1,
                                        softWrap = false
                                    )
                                }
                                Text(
                                    text = "المتبقي عليهم: ${fmtNum(totalUnpaid)} ج.م (${100 - collectionPercent}%)",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Rose400,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }
                    }
                }
            }

            1 -> {
                // SHAPE 2: Interactive 6-Axis Hexagonal Radar Polygon Shape
                val radarAxes = remember(
                    collectionRatio,
                    coveragePercent,
                    quotaUsedRatio,
                    day1PaidRatio,
                    day16PaidRatio,
                    profitMarginPercent,
                    totalCollected,
                    totalExpenses,
                    totalUsedQuota,
                    totalLinesQuota
                ) {
                    listOf(
                        Triple("نسبة التحصيل", collectionRatio.coerceIn(0.12f, 1f), "تم تحصيل ${fmtNum(totalCollected)} ج.م ($collectionPercent%)"),
                        Triple("تغطية التكاليف", (coveragePercent / 100f).coerceIn(0.12f, 1f), "تغطية ثمن الباقات بنسبة $coveragePercent%"),
                        Triple("استهلاك الجيجات", quotaUsedRatio.coerceIn(0.12f, 1f), "موزع $totalUsedQuota GB من $totalLinesQuota GB ($quotaUsedPercent%)"),
                        Triple("جروب يوم 1", day1PaidRatio.coerceIn(0.12f, 1f), "سداد جروب يوم 1: ${(day1PaidRatio * 100).roundToInt()}% (${day1Subs.count { it.paid }}/${day1Subs.size})"),
                        Triple("جروب يوم 16", day16PaidRatio.coerceIn(0.12f, 1f), "سداد جروب يوم 16: ${(day16PaidRatio * 100).roundToInt()}% (${day16Subs.count { it.paid }}/${day16Subs.size})"),
                        Triple("هامش الربح", (profitMarginPercent / 100f).coerceIn(0.12f, 1f), "هامش الربح الشهري: $profitMarginPercent% (${fmtNum(expectedNetProfit)} ج.م)")
                    )
                }
                val safeSelectedAxis = selectedRadarAxisIndex.coerceIn(0, radarAxes.lastIndex)
                val selectedAxisInfo = radarAxes[safeSelectedAxis]

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(18.dp))
                        .border(1.dp, Indigo400.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(144.dp)
                            .pointerInput(radarAxes) {
                                detectTapGestures { tapOffset ->
                                    val cx = size.width / 2f
                                    val cy = size.height / 2f
                                    val dx = tapOffset.x - cx
                                    val dy = tapOffset.y - cy
                                    val angleDeg = ((Math.toDegrees(kotlin.math.atan2(dy.toDouble(), dx.toDouble())).toFloat() + 90f) + 360f) % 360f
                                    val tappedIdx = (((angleDeg + 30f) % 360f) / 60f).toInt().coerceIn(0, 5)
                                    selectedRadarAxisIndex = tappedIdx
                                }
                            }
                            .testTag("interactive_hexagon_radar_canvas"),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val cx = size.width / 2f
                            val cy = size.height / 2f
                            val maxRadius = (size.minDimension / 2f) * 0.82f

                            // 3 Concentric Hexagon Grid Rings
                            listOf(0.35f, 0.68f, 1f).forEach { level ->
                                val gridPath = Path()
                                for (i in 0..5) {
                                    val angleRad = Math.toRadians((-90.0 + i * 60.0))
                                    val r = maxRadius * level
                                    val px = cx + (cos(angleRad) * r).toFloat()
                                    val py = cy + (sin(angleRad) * r).toFloat()
                                    if (i == 0) gridPath.moveTo(px, py) else gridPath.lineTo(px, py)
                                }
                                gridPath.close()
                                drawPath(
                                    path = gridPath,
                                    color = Slate700.copy(alpha = 0.55f),
                                    style = Stroke(width = 1.dp.toPx())
                                )
                            }

                            // 6 Axis Spokes
                            for (i in 0..5) {
                                val angleRad = Math.toRadians((-90.0 + i * 60.0))
                                val px = cx + (cos(angleRad) * maxRadius).toFloat()
                                val py = cy + (sin(angleRad) * maxRadius).toFloat()
                                drawLine(
                                    color = if (i == safeSelectedAxis) Gold400 else Slate700.copy(alpha = 0.5f),
                                    start = Offset(cx, cy),
                                    end = Offset(px, py),
                                    strokeWidth = if (i == safeSelectedAxis) 2.dp.toPx() else 1.dp.toPx()
                                )
                            }

                            // Active Data Polygon Shape
                            val dataPath = Path()
                            val vertexPoints = mutableListOf<Offset>()
                            radarAxes.forEachIndexed { idx, (_, valueRatio, _) ->
                                val angleRad = Math.toRadians((-90.0 + idx * 60.0))
                                val r = maxRadius * valueRatio
                                val px = cx + (cos(angleRad) * r).toFloat()
                                val py = cy + (sin(angleRad) * r).toFloat()
                                vertexPoints.add(Offset(px, py))
                                if (idx == 0) dataPath.moveTo(px, py) else dataPath.lineTo(px, py)
                            }
                            dataPath.close()

                            drawPath(
                                path = dataPath,
                                brush = Brush.linearGradient(
                                    listOf(
                                        Gold400.copy(alpha = 0.35f),
                                        Indigo400.copy(alpha = 0.35f),
                                        Emerald400.copy(alpha = 0.30f)
                                    )
                                )
                            )
                            drawPath(
                                path = dataPath,
                                brush = Brush.linearGradient(listOf(Gold300, Indigo300, Emerald300)),
                                style = Stroke(width = 2.4.dp.toPx())
                            )

                            // Interactive Vertex Dots
                            vertexPoints.forEachIndexed { idx, pt ->
                                val isSel = idx == safeSelectedAxis
                                if (isSel) {
                                    drawCircle(
                                        color = Gold400.copy(alpha = 0.35f),
                                        radius = 9.dp.toPx() * pulseScale,
                                        center = pt
                                    )
                                }
                                drawCircle(
                                    color = if (isSel) Gold300 else Cyan300,
                                    radius = if (isSel) 5.dp.toPx() else 3.5.dp.toPx(),
                                    center = pt
                                )
                            }
                        }
                    }

                    // Radar Axis Selector & Live Detail Card
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "🕸️ رادار كفاءة الشبكة (اضغط على أي زاوية):",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = Indigo300,
                            maxLines = 1,
                            softWrap = false
                        )
                        Surface(
                            color = Indigo950.copy(alpha = 0.7f),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, Gold400.copy(alpha = 0.65f))
                        ) {
                            Column(
                                modifier = Modifier.padding(9.dp),
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Text(
                                    text = "🎯 ${selectedAxisInfo.first}: ${(selectedAxisInfo.second * 100).roundToInt()}%",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Gold300,
                                    maxLines = 1,
                                    softWrap = false
                                )
                                Text(
                                    text = selectedAxisInfo.third,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            radarAxes.forEachIndexed { idx, (label, _, _) ->
                                val isSel = idx == safeSelectedAxis
                                Surface(
                                    onClick = { selectedRadarAxisIndex = idx },
                                    color = if (isSel) Gold500.copy(alpha = 0.25f) else Slate900,
                                    shape = RoundedCornerShape(8.dp),
                                    border = BorderStroke(1.dp, if (isSel) Gold400 else Slate800)
                                ) {
                                    Text(
                                        text = label,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Black,
                                        color = if (isSel) Gold300 else Slate300,
                                        maxLines = 1,
                                        softWrap = false,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            2 -> {
                // SHAPE 3: Interactive Animated Liquid Wave Sphere (الكرة السائلة التفاعلية)
                val targetWaveFill = if (isLiquidQuotaMode) animQuotaRatio else animPaidRatio
                val waveTitle = if (isLiquidQuotaMode) "🌐 سيولة الجيجات الموزعة" else "💰 سيولة التحصيل الشهري"
                val wavePrimaryColor = if (isLiquidQuotaMode) Cyan400 else Emerald400
                val waveSecondaryColor = if (isLiquidQuotaMode) Indigo500 else Gold500
                val wavePercentText = if (isLiquidQuotaMode) "$quotaUsedPercent%" else "$collectionPercent%"

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(18.dp))
                        .border(1.dp, wavePrimaryColor.copy(alpha = 0.5f), RoundedCornerShape(18.dp))
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(134.dp)
                            .clip(CircleShape)
                            .background(Slate900)
                            .border(2.dp, Brush.linearGradient(listOf(wavePrimaryColor, waveSecondaryColor)), CircleShape)
                            .clickable { isLiquidQuotaMode = !isLiquidQuotaMode }
                            .testTag("interactive_liquid_wave_sphere"),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val w = size.width
                            val h = size.height
                            val fillLevelY = h * (1f - targetWaveFill.coerceIn(0.08f, 0.92f))
                            val waveAmp = 7.dp.toPx()

                            // Back Wave Path
                            val backWavePath = Path().apply {
                                moveTo(0f, h)
                                lineTo(0f, fillLevelY)
                                var x = 0f
                                while (x <= w) {
                                    val y = fillLevelY + sin((x / w) * 2f * Math.PI + wavePhase + 1.4).toFloat() * waveAmp
                                    lineTo(x, y)
                                    x += 6f
                                }
                                lineTo(w, h)
                                close()
                            }
                            drawPath(
                                path = backWavePath,
                                color = waveSecondaryColor.copy(alpha = 0.45f)
                            )

                            // Front Wave Path
                            val frontWavePath = Path().apply {
                                moveTo(0f, h)
                                lineTo(0f, fillLevelY)
                                var x = 0f
                                while (x <= w) {
                                    val y = fillLevelY + cos((x / w) * 2f * Math.PI + wavePhase).toFloat() * waveAmp
                                    lineTo(x, y)
                                    x += 6f
                                }
                                lineTo(w, h)
                                close()
                            }
                            drawPath(
                                path = frontWavePath,
                                brush = Brush.verticalGradient(
                                    listOf(
                                        wavePrimaryColor.copy(alpha = 0.72f),
                                        waveSecondaryColor.copy(alpha = 0.85f)
                                    )
                                )
                            )
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = wavePercentText,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White,
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = if (isLiquidQuotaMode) "استهلاك الجيجات" else "نسبة التحصيل",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White,
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = "اضغط لتبديل المقياس 🔄",
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Bold,
                                color = Gold300,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = waveTitle,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black,
                            color = wavePrimaryColor,
                            maxLines = 1,
                            softWrap = false
                        )
                        Text(
                            text = if (isLiquidQuotaMode) {
                                "إجمالي الجيجات الموزعة على المشتركين: $totalUsedQuota GB من أصل $totalLinesQuota GB متاحة في الخطوط."
                            } else {
                                "تم تحصيل ${fmtNum(totalCollected)} ج.م من أصل ${fmtNum(totalExpected)} ج.م مستحقة هذا الشهر."
                            },
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Slate300,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Surface(
                                onClick = { isLiquidQuotaMode = false },
                                color = if (!isLiquidQuotaMode) Emerald500.copy(alpha = 0.25f) else Slate900,
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, if (!isLiquidQuotaMode) Emerald400 else Slate800),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = "💰 التحصيل",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Black,
                                    color = if (!isLiquidQuotaMode) Emerald300 else Slate400,
                                    maxLines = 1,
                                    softWrap = false,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                                )
                            }
                            Surface(
                                onClick = { isLiquidQuotaMode = true },
                                color = if (isLiquidQuotaMode) Cyan500.copy(alpha = 0.25f) else Slate900,
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, if (isLiquidQuotaMode) Cyan400 else Slate800),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = "🌐 الجيجات",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Black,
                                    color = if (isLiquidQuotaMode) Cyan300 else Slate400,
                                    maxLines = 1,
                                    softWrap = false,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }

            3 -> {
                // SHAPE 4: Interactive 3D-Style Router Line Capsule Bars (أعمدة الخطوط التفاعلية)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(18.dp))
                        .border(1.dp, Emerald400.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (lines.isEmpty()) {
                        Text(
                            text = "أضف خطوط راوتر لعرض أعمدة الأداء التفاعلية لكل خط.",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Slate400
                        )
                    } else {
                        val safeLineIdx = selectedBarLineIndex.coerceIn(0, lines.lastIndex)
                        val inspectedLine = lines[safeLineIdx]
                        val lineSubs = subscribers.filter { it.lineId == inspectedLine.id }
                        val lineCollected = lineSubs.sumOf { it.collectedAmount }
                        val lineExpected = lineSubs.sumOf { it.totalPrice }
                        val lineProfit = lineExpected - inspectedLine.totalCost
                        val maxLineExpected = lines.maxOfOrNull { l ->
                            subscribers.filter { it.lineId == l.id }.sumOf { it.totalPrice }.coerceAtLeast(l.totalCost)
                        }?.coerceAtLeast(1) ?: 1

                        Text(
                            text = "📊 اضغط على أي عمود خط لعرض تفاصيل أرباحه ومشتركيه:",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = Emerald300,
                            maxLines = 1,
                            softWrap = false
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState())
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.Bottom
                        ) {
                            lines.forEachIndexed { idx, lineItem ->
                                val isSel = idx == safeLineIdx
                                val subsForLine = subscribers.filter { it.lineId == lineItem.id }
                                val rev = subsForLine.sumOf { it.totalPrice }
                                val ratio = (rev.toFloat() / maxLineExpected.toFloat()).coerceIn(0.18f, 1f)

                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                    modifier = Modifier
                                        .width(64.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(if (isSel) Indigo950 else Color.Transparent)
                                        .border(
                                            1.dp,
                                            if (isSel) Gold400 else Color.Transparent,
                                            RoundedCornerShape(12.dp)
                                        )
                                        .clickable { selectedBarLineIndex = idx }
                                        .padding(6.dp)
                                ) {
                                    Text(
                                        text = "${rev}ج",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Black,
                                        color = if (isSel) Gold300 else Slate300,
                                        maxLines = 1,
                                        softWrap = false
                                    )
                                    Box(
                                        modifier = Modifier
                                            .width(22.dp)
                                            .height(72.dp)
                                            .clip(RoundedCornerShape(50))
                                            .background(Slate900),
                                        contentAlignment = Alignment.BottomCenter
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height((72f * ratio).dp)
                                                .clip(RoundedCornerShape(50))
                                                .background(
                                                    Brush.verticalGradient(
                                                        if (isSel) {
                                                            listOf(Gold300, Cyan400, Indigo500)
                                                        } else {
                                                            listOf(Emerald400, Cyan600)
                                                        }
                                                    )
                                                )
                                        )
                                    }
                                    Text(
                                        text = lineItem.name,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Black,
                                        color = if (isSel) Color.White else Slate400,
                                        maxLines = 1,
                                        softWrap = false,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }

                        // Inspected Router Line Live Summary Card
                        Surface(
                            color = Slate900,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, Gold400.copy(alpha = 0.55f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "📟 ${inspectedLine.name} (يوم ${inspectedLine.renewalDay})",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Black,
                                        color = Color.White,
                                        maxLines = 1,
                                        softWrap = false,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = "${lineSubs.size} مشترك • محصل: ${fmtNum(lineCollected)} من ${fmtNum(lineExpected)} ج",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Cyan300,
                                        maxLines = 1,
                                        softWrap = false
                                    )
                                }
                                Surface(
                                    color = if (lineProfit >= 0) Emerald500.copy(alpha = 0.2f) else Rose500.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(8.dp),
                                    border = BorderStroke(
                                        1.dp,
                                        if (lineProfit >= 0) Emerald400 else Rose400
                                    )
                                ) {
                                    Text(
                                        text = "الربح: ${if (lineProfit >= 0) "+" else ""}${fmtNum(lineProfit)} ج",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Black,
                                        color = if (lineProfit >= 0) Emerald300 else Rose300,
                                        maxLines = 1,
                                        softWrap = false,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            4 -> {
                // SHAPE 5: Interactive 240° Neon Speedometer Gauge (عداد السرعة النيون التفاعلي)
                val targetSpeedRatio = when (selectedSpeedometerMode) {
                    0 -> collectionRatio
                    1 -> (profitMarginPercent.coerceIn(0, 100) / 100f)
                    else -> quotaUsedRatio
                }
                val animNeedleRatio by animateFloatAsState(
                    targetValue = targetSpeedRatio,
                    animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing),
                    label = "speedometerNeedleAnim"
                )
                val speedPercent = (targetSpeedRatio * 100f).roundToInt()

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(18.dp))
                        .border(1.dp, Amber400.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(148.dp)
                            .clip(CircleShape)
                            .clickable {
                                selectedSpeedometerMode = (selectedSpeedometerMode + 1) % 3
                            }
                            .testTag("interactive_speedometer_canvas"),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val strokeW = 14.dp.toPx()
                            val diameter = size.minDimension - strokeW * 1.4f
                            val topLeft = Offset((size.width - diameter) / 2f, (size.height - diameter) / 2f)
                            val center = Offset(size.width / 2f, size.height / 2f)
                            val radius = diameter / 2f

                            // 240-degree Track (from 150° to 390°)
                            drawArc(
                                color = Slate800,
                                startAngle = 150f,
                                sweepAngle = 240f,
                                useCenter = false,
                                topLeft = topLeft,
                                size = Size(diameter, diameter),
                                style = Stroke(width = strokeW, cap = StrokeCap.Round)
                            )

                            // Tick marks around the speedometer
                            for (tick in 0..12) {
                                val tickAngleRad = Math.toRadians((150.0 + tick * 20.0))
                                val innerR = radius - strokeW * 0.85f
                                val outerR = radius - strokeW * 0.45f
                                val startPt = Offset(
                                    center.x + (innerR * kotlin.math.cos(tickAngleRad)).toFloat(),
                                    center.y + (innerR * kotlin.math.sin(tickAngleRad)).toFloat()
                                )
                                val endPt = Offset(
                                    center.x + (outerR * kotlin.math.cos(tickAngleRad)).toFloat(),
                                    center.y + (outerR * kotlin.math.sin(tickAngleRad)).toFloat()
                                )
                                drawLine(
                                    color = if (tick / 12f <= animNeedleRatio) Gold300 else Slate700,
                                    start = startPt,
                                    end = endPt,
                                    strokeWidth = 2.dp.toPx(),
                                    cap = StrokeCap.Round
                                )
                            }

                            // Active Neon Arc
                            val activeSweep = 240f * animNeedleRatio
                            if (activeSweep > 1f) {
                                drawArc(
                                    brush = Brush.sweepGradient(
                                        listOf(Rose400, Amber400, Emerald400, Cyan400, Gold300)
                                    ),
                                    startAngle = 150f,
                                    sweepAngle = activeSweep,
                                    useCenter = false,
                                    topLeft = topLeft,
                                    size = Size(diameter, diameter),
                                    style = Stroke(width = strokeW, cap = StrokeCap.Round)
                                )
                            }

                            // Animated Needle Pointer
                            val needleAngleDeg = 150.0 + 240.0 * animNeedleRatio
                            val needleAngleRad = Math.toRadians(needleAngleDeg)
                            val needleLen = radius * 0.72f
                            val needleEnd = Offset(
                                center.x + (needleLen * kotlin.math.cos(needleAngleRad)).toFloat(),
                                center.y + (needleLen * kotlin.math.sin(needleAngleRad)).toFloat()
                            )
                            drawLine(
                                color = Gold300,
                                start = center,
                                end = needleEnd,
                                strokeWidth = 4.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                            drawCircle(
                                color = Gold400,
                                radius = 7.dp.toPx(),
                                center = center
                            )
                            drawCircle(
                                color = Slate950,
                                radius = 3.dp.toPx(),
                                center = center
                            )
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(top = 56.dp)
                        ) {
                            Text(
                                text = "$speedPercent%",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Black,
                                color = Gold300,
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = when (selectedSpeedometerMode) {
                                    0 -> "سرعة التحصيل"
                                    1 -> "مؤشر الربح"
                                    else -> "كفاءة الجيجات"
                                },
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Black,
                                color = Cyan300,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "🧭 عداد الأداء النيون التفاعلي",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "اضغط على العداد أو الأزرار لتبديل مؤشر القياس الحي:",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = Slate400,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis
                        )

                        val speedModes = listOf(
                            Triple(0, "🚀 سرعة التحصيل ($collectionPercent%)", Emerald400),
                            Triple(1, "💎 هامش الربح ($profitMarginPercent%)", Gold400),
                            Triple(2, "⚡ استهلاك الجيجات ($quotaUsedPercent%)", Cyan400)
                        )
                        speedModes.forEach { (mIdx, mLabel, mColor) ->
                            val isSel = selectedSpeedometerMode == mIdx
                            Surface(
                                onClick = { selectedSpeedometerMode = mIdx },
                                color = if (isSel) mColor.copy(alpha = 0.22f) else Slate900,
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, if (isSel) mColor else Slate800),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = mLabel,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Black,
                                    color = if (isSel) Color.White else Slate300,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }

            else -> {
                // SHAPE 6: Interactive Floating Package & Status Bubbles (فقاعات الباقات والحالات الذكية)
                val postponedSubsCount = remember(subscribers) { subscribers.count { it.isPostponed } }
                val extraPkgSubsCount = remember(subscribers) { subscribers.count { it.extraQuota > 0 || it.extraPrice > 0 } }

                data class BubbleNodeInfo(
                    val index: Int,
                    val title: String,
                    val countText: String,
                    val detailText: String,
                    val accent: Color,
                    val filterAction: (() -> Unit)? = null
                )

                val bubbles = listOf(
                    BubbleNodeInfo(
                        0,
                        "المسددين ✅",
                        "$paidCount مشترك",
                        "إجمالي المحصل الفعلي: ${fmtNum(totalCollected)} ج.م ($paidSubsPercent%)",
                        Emerald400,
                        filterAction = {
                            onPaymentFilterChange(if (paymentFilter == PaymentFilter.PAID) PaymentFilter.ALL else PaymentFilter.PAID)
                        }
                    ),
                    BubbleNodeInfo(
                        1,
                        "المتأخرين ⚠️",
                        "$unpaidCount مشترك",
                        "إجمالي المتبقي للتحصيل: ${fmtNum(totalUnpaid)} ج.م ($unpaidSubsPercent%)",
                        Rose400,
                        filterAction = {
                            onPaymentFilterChange(if (paymentFilter == PaymentFilter.UNPAID) PaymentFilter.ALL else PaymentFilter.UNPAID)
                        }
                    ),
                    BubbleNodeInfo(
                        2,
                        "المؤجلين ⏳",
                        "$postponedSubsCount مشترك",
                        "مشتركين مفعل لهم تأجيل الدفع ومستثنون من التصفير التلقائي",
                        Amber400
                    ),
                    BubbleNodeInfo(
                        3,
                        "باقات إضافية ⚡",
                        "$extraPkgSubsCount مشترك",
                        "مشتركين قاموا بشحن باقات إضافية خلال الدورة الحالية",
                        Cyan400
                    ),
                    BubbleNodeInfo(
                        4,
                        "جروب يوم 1 📅",
                        "${day1Subs.size} مشترك",
                        "نسبة سداد جروب يوم 1: ${(day1PaidRatio * 100f).roundToInt()}%",
                        Indigo400
                    ),
                    BubbleNodeInfo(
                        5,
                        "جروب يوم 16 🗓️",
                        "${day16Subs.size} مشترك",
                        "نسبة سداد جروب يوم 16: ${(day16PaidRatio * 100f).roundToInt()}%",
                        Gold400
                    )
                )

                val activeBubble = bubbles[selectedBubbleNode.coerceIn(0, bubbles.lastIndex)]

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(18.dp))
                        .border(1.dp, Rose400.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "🫧 اضغط على أي فقاعة ذكية لاستعراض إحصائياتها أو فلترة المشتركين فوراً:",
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
                            .horizontalScroll(rememberScrollState())
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        bubbles.forEach { bubble ->
                            val isSelected = selectedBubbleNode == bubble.index
                            val bubbleSize = if (isSelected) 84.dp else 72.dp
                            Box(
                                modifier = Modifier
                                    .size(bubbleSize)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.radialGradient(
                                            colors = listOf(
                                                bubble.accent.copy(alpha = if (isSelected) 0.42f else 0.18f),
                                                Slate900
                                            )
                                        )
                                    )
                                    .border(
                                        width = if (isSelected) 2.dp else 1.2.dp,
                                        color = if (isSelected) bubble.accent else bubble.accent.copy(alpha = 0.45f),
                                        shape = CircleShape
                                    )
                                    .clickable {
                                        selectedBubbleNode = bubble.index
                                        bubble.filterAction?.invoke()
                                    }
                                    .testTag("interactive_bubble_${bubble.index}"),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.padding(4.dp)
                                ) {
                                    Text(
                                        text = bubble.title,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Black,
                                        color = if (isSelected) Color.White else Slate300,
                                        maxLines = 1,
                                        softWrap = false,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = bubble.countText,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Black,
                                        color = bubble.accent,
                                        maxLines = 1,
                                        softWrap = false
                                    )
                                }
                            }
                        }
                    }

                    Surface(
                        color = Slate900,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, activeBubble.accent.copy(alpha = 0.6f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${activeBubble.title} • ${activeBubble.countText}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Black,
                                    color = activeBubble.accent,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = activeBubble.detailText,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }

        // Comparison Cards: Collected Money vs All Lines Package Cost vs Profit Value & Percentage
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Slate950, RoundedCornerShape(14.dp))
                .border(1.dp, Slate800, RoundedCornerShape(14.dp))
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "💰 مقارنة التحصيلات بثمن باقات كل الخطوط (${lines.size} خط) ونسبة وقيمة الربح:",
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                color = Gold300
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // 1. All Lines Package Cost
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .background(Slate900, RoundedCornerShape(12.dp))
                        .border(1.dp, Amber500.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                        .padding(10.dp)
                        .testTag("kpi_monthly_expenses"),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = "ثمن باقات كل الخطوط",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate300,
                        maxLines = 1
                    )
                    Text(
                        text = "${fmtNum(totalExpenses)} ج.م",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Black,
                        color = Amber300,
                        maxLines = 1
                    )
                    Text(
                        text = "إجمالي ${lines.size} خط • التغطية $coveragePercent%",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = Amber400,
                        maxLines = 1
                    )
                }

                // 2. Collected vs Expected from Subscribers
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .background(Slate900, RoundedCornerShape(12.dp))
                        .border(1.dp, Emerald500.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                        .padding(10.dp)
                        .testTag("kpi_monthly_collected"),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = "المحصّل من المشتركين",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate300,
                        maxLines = 1
                    )
                    Text(
                        text = "${fmtNum(totalCollected)} ج.م",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Black,
                        color = Emerald400,
                        maxLines = 1
                    )
                    Text(
                        text = "من إجمالي ${fmtNum(totalExpected)} ج ($collectionPercent%)",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = Emerald300,
                        maxLines = 1
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // 3. Actual Profit Value & Percentage Now
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .background(
                            if (actualNetProfit >= 0) Emerald950.copy(alpha = 0.4f) else Rose950.copy(alpha = 0.4f),
                            RoundedCornerShape(12.dp)
                        )
                        .border(
                            1.dp,
                            if (actualNetProfit >= 0) Emerald500.copy(alpha = 0.5f) else Rose500.copy(alpha = 0.5f),
                            RoundedCornerShape(12.dp)
                        )
                        .padding(10.dp)
                        .testTag("kpi_monthly_actual_profit"),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = "قيمة ونسبة الربح الفعلي",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate300,
                        maxLines = 1
                    )
                    Text(
                        text = "${if (actualNetProfit >= 0) "+${fmtNum(actualNetProfit)}" else fmtNum(actualNetProfit)} ج (${if (actualProfitPercent >= 0) "+$actualProfitPercent" else "$actualProfitPercent"}%)",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Black,
                        color = if (actualNetProfit >= 0) Emerald300 else Rose300,
                        maxLines = 1
                    )
                    Text(
                        text = if (actualNetProfit >= 0) "ربح محقق بعد تغطية كل الخطوط ✓" else "متبقي ${fmtNum(-actualNetProfit)} ج لتغطية الباقات",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (actualNetProfit >= 0) Emerald400 else Rose400,
                        maxLines = 1
                    )
                }

                // 4. Total Expected Profit Value & Percentage
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .background(Indigo950.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
                        .border(1.dp, Cyan400.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                        .padding(10.dp)
                        .testTag("kpi_monthly_expected_profit"),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = "إجمالي الربح الصافي ونسبته",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate300,
                        maxLines = 1
                    )
                    Text(
                        text = "${if (expectedNetProfit >= 0) "+${fmtNum(expectedNetProfit)}" else fmtNum(expectedNetProfit)} ج (+$expectedProfitPercent%)",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Black,
                        color = Cyan300,
                        maxLines = 1
                    )
                    Text(
                        text = "نسبة الربح $expectedProfitPercent% من التكلفة (هامش $profitMarginPercent%)",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = Gold300,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun MonthlyVerticalBarItem(
    label: String,
    amount: Int,
    maxAmount: Int,
    barColor: Color
) {
    val fraction = if (maxAmount > 0) {
        (amount.toFloat() / maxAmount.toFloat()).coerceIn(0.08f, 1f)
    } else 0.08f
    val animFraction by animateFloatAsState(
        targetValue = fraction,
        animationSpec = tween(durationMillis = 750, easing = FastOutSlowInEasing),
        label = "barFraction_$label"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom,
        modifier = Modifier.width(52.dp)
    ) {
        Text(
            text = fmtNum(amount),
            fontSize = 8.sp,
            fontWeight = FontWeight.Black,
            color = barColor,
            maxLines = 1
        )
        Spacer(modifier = Modifier.height(3.dp))
        Box(
            modifier = Modifier
                .width(24.dp)
                .height((64f * animFraction).dp)
                .clip(RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp))
                .background(barColor)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            fontSize = 8.sp,
            fontWeight = FontWeight.Bold,
            color = Slate300,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun GroupProfitComparisonRow(
    groupTitle: String,
    expenses: Int,
    collected: Int,
    expected: Int,
    netProfit: Int,
    accentColor: Color
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = groupTitle,
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                color = accentColor
            )
            Text(
                text = if (netProfit >= 0) {
                    "صافي الربح الفعلي: +${fmtNum(netProfit)} ج.م"
                } else {
                    "متبقي للتغطية: ${fmtNum(-netProfit)} ج.م"
                },
                fontSize = 10.sp,
                fontWeight = FontWeight.Black,
                color = if (netProfit >= 0) Emerald400 else Rose300
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "المصروفات: ${fmtNum(expenses)} ج",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Amber300
            )
            Text(
                text = "المحصّل: ${fmtNum(collected)} ج",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Emerald300
            )
            Text(
                text = "الإجمالي المتوقع: ${fmtNum(expected)} ج",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Indigo300
            )
        }
    }
}

/**
 * قسم جديد في أعلى الصفحة الرئيسية يعرض إحصائيات عامة وشاملة عن التطبيق:
 * - إجمالي الدخل المحصل
 * - إجمالي المبالغ المتأخرة
 * - عدد المشتركين الكلي
 * - المشتركين الذين لم يسددوا بعد
 * مع رسوم بيانية بسيطة (مقياس دائري + شريط تقدم مقسم بنسب السداد والمتأخرات).
 */
@Composable
fun GeneralAppOverviewStatsSection(
    subscribers: List<Subscriber>,
    lines: List<RouterLine>,
    settings: AppSettings = AppSettings(),
    onOpenMonthlyReportModal: () -> Unit = {},
    onOpenEditPreviousMonthModal: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val totalSubscribers = subscribers.size
    val unpaidSubscribers = remember(subscribers) { subscribers.filter { it.unpaidAmount > 0 } }
    val unpaidCount = unpaidSubscribers.size
    val paidCount = totalSubscribers - unpaidCount

    val totalCollected = remember(subscribers) { subscribers.sumOf { it.collectedAmount } }
    val totalUnpaid = remember(subscribers) { subscribers.sumOf { it.unpaidAmount } }
    val totalExpected = totalCollected + totalUnpaid

    val collectionPercent = if (totalExpected > 0) {
        ((totalCollected.toFloat() / totalExpected.toFloat()) * 100f).roundToInt()
    } else 100

    val animProgress by animateFloatAsState(
        targetValue = if (totalExpected > 0) (totalCollected.toFloat() / totalExpected.toFloat()).coerceIn(0f, 1f) else 1f,
        animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
        label = "overviewProgressAnim"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF141A29),
                        Color(0xFF0C101A)
                    )
                ),
                shape = RoundedCornerShape(20.dp)
            )
            .border(
                1.5.dp,
                Brush.horizontalGradient(
                    listOf(
                        Gold500.copy(alpha = 0.55f),
                        Cyan500.copy(alpha = 0.45f),
                        Indigo500.copy(alpha = 0.4f)
                    )
                ),
                shape = RoundedCornerShape(20.dp)
            )
            .padding(14.dp)
            .testTag("general_app_overview_stats_section"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Section Title & Action Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f, fill = false)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(Gold500.copy(alpha = 0.18f), RoundedCornerShape(10.dp))
                        .border(1.dp, Gold400.copy(alpha = 0.45f), RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("📊", fontSize = 18.sp, maxLines = 1, softWrap = false)
                }
                Column {
                    Text(
                        text = "لوحة الإحصائيات الشاملة",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        maxLines = 1,
                        softWrap = false
                    )
                    Text(
                        text = "متابعة لحظية لإجمالي الدخل والمتأخرات والمشتركين",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate400,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // PDF / Image Monthly Report Button
                Surface(
                    onClick = onOpenMonthlyReportModal,
                    color = Emerald600.copy(alpha = 0.25f),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, Emerald400),
                    modifier = Modifier.testTag("btn_monthly_report")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text("📄", fontSize = 12.sp)
                        Text(
                            text = "تقرير PDF / صورة",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = Emerald300,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }

                Surface(
                    color = Gold500.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, Gold400.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = "${lines.size} خطوط",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        color = Gold300,
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
        }

        // Monthly Performance Comparison Card (Current Month vs Previous Month)
        val prevCollected = settings.previousMonthCollected
        val prevUnpaid = settings.previousMonthUnpaid
        val collectedDiff = totalCollected - prevCollected
        val unpaidDiff = totalUnpaid - prevUnpaid

        Surface(
            color = Slate950.copy(alpha = 0.85f),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, Indigo500.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth().testTag("monthly_benchmark_card")
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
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
                        Text("📈", fontSize = 14.sp)
                        Text(
                            text = "مقارنة أداء الشهر الحالي والشهر السابق (${settings.previousMonth})",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            color = Indigo300,
                            maxLines = 1,
                            softWrap = false
                        )
                    }

                    Surface(
                        onClick = onOpenEditPreviousMonthModal,
                        color = Indigo600.copy(alpha = 0.25f),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, Indigo400.copy(alpha = 0.5f)),
                        modifier = Modifier.testTag("btn_edit_previous_month")
                    ) {
                        Text(
                            text = "تعديل مرجع الشهر السابق ✏️",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = Indigo300,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Collected Growth Card
                    Surface(
                        color = Slate900,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, if (collectedDiff >= 0) Emerald500.copy(alpha = 0.35f) else Rose500.copy(alpha = 0.35f)),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(8.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = "تحصيل الشهر الحالي vs السابق",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400,
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = "${fmtNum(totalCollected)} ج vs ${fmtNum(prevCollected)} ج",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White,
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = if (collectedDiff >= 0) "📈 زيادة: +${fmtNum(collectedDiff)} ج.م" else "📉 انخفاض: ${fmtNum(collectedDiff)} ج.م",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = if (collectedDiff >= 0) Emerald300 else Rose300,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }

                    // Unpaid Growth Card
                    Surface(
                        color = Slate900,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, if (unpaidDiff <= 0) Emerald500.copy(alpha = 0.35f) else Rose500.copy(alpha = 0.35f)),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(8.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = "الديون المتأخرة vs السابق",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400,
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = "${fmtNum(totalUnpaid)} ج vs ${fmtNum(prevUnpaid)} ج",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White,
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = if (unpaidDiff <= 0) "✅ انخفاض الديون: ${fmtNum(unpaidDiff)} ج.م" else "⚠️ زيادة الديون: +${fmtNum(unpaidDiff)} ج.م",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = if (unpaidDiff <= 0) Emerald300 else Rose300,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }
                }
            }
        }

        // Visual Ring Gauge & Proportional Progress Card
        Surface(
            color = Slate950.copy(alpha = 0.75f),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, Slate800)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Circular Gauge
                Box(
                    modifier = Modifier.size(76.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val strokeWidth = 8.dp.toPx()
                        val arcSize = size.minDimension - strokeWidth
                        val topLeft = Offset(
                            (size.width - arcSize) / 2f,
                            (size.height - arcSize) / 2f
                        )

                        // Background Track
                        drawArc(
                            color = Color(0xFF1E293B),
                            startAngle = 0f,
                            sweepAngle = 360f,
                            useCenter = false,
                            topLeft = topLeft,
                            size = Size(arcSize, arcSize),
                            style = Stroke(width = strokeWidth)
                        )

                        // Animated Foreground Arc
                        val sweep = animProgress * 360f
                        if (sweep > 0f) {
                            drawArc(
                                color = Gold400,
                                startAngle = -90f,
                                sweepAngle = sweep,
                                useCenter = false,
                                topLeft = topLeft,
                                size = Size(arcSize, arcSize),
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                            )
                        }
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "${collectionPercent}%",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Black,
                            color = Gold300,
                            maxLines = 1,
                            softWrap = false
                        )
                        Text(
                            text = "تحصيل",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = Slate400,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }

                // Horizontal Dual Split Bar and Details
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "نسبة التحصيل الإجمالية",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            maxLines = 1,
                            softWrap = false
                        )
                        Text(
                            text = "${fmtNum(totalCollected)} من ${fmtNum(totalExpected)} ج",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Gold300,
                            maxLines = 1,
                            softWrap = false
                        )
                    }

                    // Progress Bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(50))
                            .background(Rose500.copy(alpha = 0.35f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(fraction = animProgress)
                                .height(10.dp)
                                .clip(RoundedCornerShape(50))
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(Gold500, Cyan400)
                                    )
                                )
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Box(modifier = Modifier.size(6.dp).background(Gold400, CircleShape))
                            Text(
                                text = "المحصل: ${collectionPercent}%",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Gold300,
                                maxLines = 1,
                                softWrap = false
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Box(modifier = Modifier.size(6.dp).background(Rose400, CircleShape))
                            Text(
                                text = "المتأخر: ${100 - collectionPercent}%",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Rose300,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }
                }
            }
        }

        // 4 Statistical Highlight Cards (2 Rows of 2)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // 1. Total Collected Income
            OverviewStatCard(
                modifier = Modifier.weight(1f),
                title = "إجمالي الدخل المحصل",
                value = "${fmtNum(totalCollected)} ج.م",
                subtitle = "سدده $paidCount مشتركين",
                accentColor = Gold400,
                bgColor = Gold500.copy(alpha = 0.12f),
                borderColor = Gold500.copy(alpha = 0.4f),
                icon = "💰"
            )

            // 2. Total Unpaid Amount
            OverviewStatCard(
                modifier = Modifier.weight(1f),
                title = "إجمالي المبالغ المتأخرة",
                value = "${fmtNum(totalUnpaid)} ج.م",
                subtitle = if (unpaidCount > 0) "على $unpaidCount مشترك" else "لا توجد متأخرات ✓",
                accentColor = if (totalUnpaid > 0) Rose400 else Cyan400,
                bgColor = if (totalUnpaid > 0) Rose500.copy(alpha = 0.12f) else Cyan500.copy(alpha = 0.12f),
                borderColor = if (totalUnpaid > 0) Rose500.copy(alpha = 0.4f) else Cyan500.copy(alpha = 0.4f),
                icon = if (totalUnpaid > 0) "⏳" else "✓"
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // 3. Total Subscribers Count
            OverviewStatCard(
                modifier = Modifier.weight(1f),
                title = "عدد المشتركين الكلي",
                value = "$totalSubscribers مشترك",
                subtitle = "في ${lines.size} خطوط نشطة",
                accentColor = Cyan400,
                bgColor = Cyan500.copy(alpha = 0.12f),
                borderColor = Cyan500.copy(alpha = 0.4f),
                icon = "👥"
            )

            // 4. Unpaid Subscribers Count
            OverviewStatCard(
                modifier = Modifier.weight(1f),
                title = "المشتركين غير المسددين",
                value = "$unpaidCount مشترك",
                subtitle = if (unpaidCount > 0) "بحاجة لمتابعة وتحصيل" else "الجميع مسددين بالكامل",
                accentColor = if (unpaidCount > 0) Amber400 else Cyan300,
                bgColor = if (unpaidCount > 0) Amber500.copy(alpha = 0.12f) else Slate800,
                borderColor = if (unpaidCount > 0) Amber500.copy(alpha = 0.45f) else Slate700,
                icon = if (unpaidCount > 0) "⚠️" else "🎉"
            )
        }
    }
}

@Composable
private fun OverviewStatCard(
    title: String,
    value: String,
    subtitle: String,
    accentColor: Color,
    bgColor: Color,
    borderColor: Color,
    icon: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = bgColor,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, borderColor)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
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
                    color = Slate300,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false)
                )
                Text(
                    text = icon,
                    fontSize = 12.sp,
                    maxLines = 1,
                    softWrap = false
                )
            }
            Text(
                text = value,
                fontSize = 14.sp,
                fontWeight = FontWeight.Black,
                color = accentColor,
                maxLines = 1,
                softWrap = false
            )
            Text(
                text = subtitle,
                fontSize = 9.sp,
                color = Slate400,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * كروت ملخصة في الجزء العلوي تعرض ديناميكياً:
 * 1) إجمالي الأرباح الشهرية (مجموع مبالغ المشتركين - مجموع تكاليف الخطوط)
 * 2) إجمالي عدد المشتركين النشطين (مع تفصيل المسددين والمتأخرين)
 * 3) زر فتح لوحة مراقبة التدفق المالي الشهري (المتوقع مقابل المحصل فعلياً لجميع الخطوط)
 */
@Composable
fun TopDynamicSummaryCardsSection(
    lines: List<RouterLine>,
    subscribers: List<Subscriber>,
    onOpenCashFlowModal: () -> Unit,
    onOpenAddSubscriber: (() -> Unit)? = null,
    onOpenAddLine: (() -> Unit)? = null,
    onOpenUnpaidBroadcast: (() -> Unit)? = null,
    showQuickActionDock: Boolean = true,
    modifier: Modifier = Modifier
) {
    val nextMonthAdvanceTotal = remember(subscribers) { subscribers.sumOf { it.nextMonthAdvanceAmount } }
    val nextMonthAdvanceCount = remember(subscribers) { subscribers.count { it.isPreRenewed } }
    val totalSubscribersAmount = remember(subscribers) { subscribers.sumOf { it.totalExpectedWithNextMonth } }
    val totalCollectedAmount = remember(subscribers) { subscribers.sumOf { it.collectedAmount } }
    val totalUnpaidAmount = remember(subscribers) { subscribers.sumOf { it.unpaidAmount } }
    val totalLinesCost = remember(lines) { lines.sumOf { it.totalCost } }

    // إجمالي الأرباح الشهرية (شامل دفعات الشهر القادم المسبقة) = مجموع مبالغ المشتركين + دفعات الشهر الجديد - تكاليف الخطوط
    val expectedMonthlyProfit = totalSubscribersAmount - totalLinesCost
    val actualMonthlyProfit = totalCollectedAmount - totalLinesCost
    val profitMarginPercent = if (totalSubscribersAmount > 0) {
        ((expectedMonthlyProfit.toFloat() / totalSubscribersAmount.toFloat()) * 100f).roundToInt()
    } else 0

    val activeSubscribersCount = subscribers.size
    val paidSubsCount = remember(subscribers) { subscribers.count { it.paid } }
    val unpaidSubsCount = activeSubscribersCount - paidSubsCount
    val totalDistributedGb = remember(subscribers) { subscribers.sumOf { it.totalQuota } }

    val collectionRatio = if (totalSubscribersAmount > 0) {
        (totalCollectedAmount.toFloat() / totalSubscribersAmount.toFloat()).coerceIn(0f, 1f)
    } else 0f
    val animCollectionRatio by animateFloatAsState(
        targetValue = collectionRatio,
        animationSpec = tween(durationMillis = 700, easing = FastOutSlowInEasing),
        label = "heroCollectionAnim"
    )
    val collectionPercent = (collectionRatio * 100f).roundToInt()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("top_dynamic_summary_cards"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // 1. Flagship We Gold Executive Metal Bank Card
        Surface(
            onClick = onOpenCashFlowModal,
            color = Color.Transparent,
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(
                1.dp,
                Brush.linearGradient(
                    listOf(
                        BankingCardHighlight,
                        Gold400.copy(alpha = 0.45f),
                        BankingHairline
                    )
                )
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("summary_card_monthly_profit")
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Slate900,
                                Indigo950.copy(alpha = 0.92f),
                                Gold950
                            )
                        )
                    )
            ) {
                // Decorative Luxury Geometric Rings in the Background
                Canvas(modifier = Modifier.matchParentSize()) {
                    drawCircle(
                        color = Gold400.copy(alpha = 0.10f),
                        radius = size.minDimension * 0.65f,
                        center = Offset(size.width * 0.12f, size.height * 0.18f)
                    )
                    drawCircle(
                        color = Indigo400.copy(alpha = 0.12f),
                        radius = size.minDimension * 0.5f,
                        center = Offset(size.width * 0.88f, size.height * 0.85f)
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Top Header inside Hero Card
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .background(Gold500.copy(alpha = 0.22f), RoundedCornerShape(10.dp))
                                    .border(1.dp, Gold400.copy(alpha = 0.6f), RoundedCornerShape(10.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("👑", fontSize = 15.sp)
                            }
                            Column {
                                Text(
                                    text = "WE GOLD • المحفظة والأرباح الشهرية",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Gold300,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "إجمالي التحصيل المتوقع: ${fmtNum(totalSubscribersAmount)} ج.م • تكلفة الخطوط: ${fmtNum(totalLinesCost)} ج.م",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate300,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Surface(
                            color = if (expectedMonthlyProfit >= 0) Emerald500.copy(alpha = 0.2f) else Rose500.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(
                                1.dp,
                                if (expectedMonthlyProfit >= 0) Emerald400.copy(alpha = 0.6f) else Rose400.copy(alpha = 0.6f)
                            )
                        ) {
                            Text(
                                text = "${if (profitMarginPercent >= 0) "+" else ""}$profitMarginPercent% ربح",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = if (expectedMonthlyProfit >= 0) Emerald300 else Rose300,
                                maxLines = 1,
                                softWrap = false,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                            )
                        }
                    }

                    // Main Hero Balance Row + Interactive Tap-to-Cycle Mini Ring Gauge
                    var heroGaugeMode by remember { mutableStateOf(0) } // 0 = التحصيل, 1 = الربح, 2 = السداد
                    val heroGaugeRatio = when (heroGaugeMode) {
                        0 -> animCollectionRatio
                        1 -> (profitMarginPercent.coerceIn(0, 100) / 100f)
                        else -> if (activeSubscribersCount > 0) paidSubsCount.toFloat() / activeSubscribersCount.toFloat() else 0f
                    }
                    val heroGaugePercent = (heroGaugeRatio * 100f).roundToInt()

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(2.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = "صافي الربح الشهري المتوقع",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400,
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = "${if (expectedMonthlyProfit >= 0) "+" else ""}${fmtNum(expectedMonthlyProfit)} ج.م",
                                fontSize = 25.sp,
                                fontWeight = FontWeight.Black,
                                color = if (expectedMonthlyProfit >= 0) Gold300 else Rose400,
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = if (actualMonthlyProfit >= 0) "الفائض الفعلي حالياً: +${fmtNum(actualMonthlyProfit)} ج.م ✓" else "متبقي لتغطية الخطوط: ${fmtNum(-actualMonthlyProfit)} ج.م ⏳",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = if (actualMonthlyProfit >= 0) Emerald400 else Amber300,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (nextMonthAdvanceTotal > 0) {
                                Text(
                                    text = "💰 شامل دفع الشهر الجديد المسبق: +${fmtNum(nextMonthAdvanceTotal)} ج.م ($nextMonthAdvanceCount مشترك)",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Cyan300,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        // Interactive Circular Ring Gauge inside Hero Card (Tap to switch mode)
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(Slate950.copy(alpha = 0.55f))
                                .clickable { heroGaugeMode = (heroGaugeMode + 1) % 3 }
                                .testTag("hero_interactive_ring_gauge"),
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                val sw = 5.5.dp.toPx()
                                val arcDim = size.minDimension - sw * 1.6f
                                val tl = Offset((size.width - arcDim) / 2f, (size.height - arcDim) / 2f)
                                drawArc(
                                    color = Slate800,
                                    startAngle = 0f,
                                    sweepAngle = 360f,
                                    useCenter = false,
                                    topLeft = tl,
                                    size = Size(arcDim, arcDim),
                                    style = Stroke(width = sw)
                                )
                                drawArc(
                                    brush = Brush.sweepGradient(
                                        listOf(Gold400, Cyan400, Emerald400, Gold400)
                                    ),
                                    startAngle = -90f,
                                    sweepAngle = 360f * heroGaugeRatio,
                                    useCenter = false,
                                    topLeft = tl,
                                    size = Size(arcDim, arcDim),
                                    style = Stroke(width = sw, cap = StrokeCap.Round)
                                )
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "$heroGaugePercent%",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Gold300,
                                    maxLines = 1,
                                    softWrap = false
                                )
                                Text(
                                    text = when (heroGaugeMode) {
                                        0 -> "تحصيل 🔄"
                                        1 -> "ربح 🔄"
                                        else -> "سداد 🔄"
                                    },
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Cyan300,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }
                    }

                    // Animated Collection Progress Bar inside Hero Card
                    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "نسبة التحصيل الفعلي لهذا الشهر ($collectionPercent%)",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White,
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = "${fmtNum(totalCollectedAmount)} / ${fmtNum(totalSubscribersAmount)} ج.م",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = Emerald300,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50))
                                .background(Slate950)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(animCollectionRatio)
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(50))
                                    .background(
                                        Brush.horizontalGradient(
                                            listOf(Gold400, Emerald400, Cyan400)
                                        )
                                    )
                            )
                        }
                    }

                    // 3 Glassmorphic KPI Sub-Cards inside the Hero Card
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Sub-card 1: المحصل
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .background(Slate950.copy(alpha = 0.75f), RoundedCornerShape(14.dp))
                                .border(1.dp, Emerald500.copy(alpha = 0.4f), RoundedCornerShape(14.dp))
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = "🟢 تم تحصيله",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate300,
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = "${fmtNum(totalCollectedAmount)} ج",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Black,
                                color = Emerald400,
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = "$paidSubsCount مشترك مسدد",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400,
                                maxLines = 1,
                                softWrap = false
                            )
                        }

                        // Sub-card 2: المتبقي
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .background(Slate950.copy(alpha = 0.75f), RoundedCornerShape(14.dp))
                                .border(1.dp, Rose500.copy(alpha = 0.4f), RoundedCornerShape(14.dp))
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = "🔴 المتأخرات",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate300,
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = "${fmtNum(totalUnpaidAmount)} ج",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Black,
                                color = Rose300,
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = "$unpaidSubsCount لم يسددوا",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400,
                                maxLines = 1,
                                softWrap = false
                            )
                        }

                        // Sub-card 3: المشتركين النشطين والخطوط
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .background(Slate950.copy(alpha = 0.75f), RoundedCornerShape(14.dp))
                                .border(1.dp, Cyan500.copy(alpha = 0.4f), RoundedCornerShape(14.dp))
                                .padding(horizontal = 10.dp, vertical = 8.dp)
                                .testTag("summary_card_active_subscribers"),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = "👥 المشتركين",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate300,
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = "$activeSubscribersCount مشترك",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Black,
                                color = Cyan300,
                                maxLines = 1,
                                softWrap = false
                            )
                            Text(
                                text = "${lines.size} خط • $totalDistributedGb GB",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        // 2. Super-App Quick Action Dock (شريط العمليات السريعة كالتطبيقات البنكية الكبرى)
        if (onOpenAddSubscriber != null && onOpenAddLine != null && onOpenUnpaidBroadcast != null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Quick Action 1: إضافة مشترك
                Surface(
                    onClick = onOpenAddSubscriber,
                    color = Slate900,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, Gold400.copy(alpha = 0.55f)),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(
                                    Brush.linearGradient(listOf(Gold500.copy(alpha = 0.3f), Gold950)),
                                    RoundedCornerShape(12.dp)
                                )
                                .border(1.dp, Gold400.copy(alpha = 0.6f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "إضافة مشترك",
                                tint = Gold300,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Text(
                            text = "إضافة مشترك",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }

                // Quick Action 2: إضافة خط
                Surface(
                    onClick = onOpenAddLine,
                    color = Slate900,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, Cyan500.copy(alpha = 0.45f)),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Cyan500.copy(alpha = 0.18f), RoundedCornerShape(12.dp))
                                .border(1.dp, Cyan400.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Router,
                                contentDescription = "إضافة خط",
                                tint = Cyan300,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Text(
                            text = "إضافة خط",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }

                // Quick Action 3: تذكير المتأخرين
                Surface(
                    onClick = onOpenUnpaidBroadcast,
                    color = Slate900,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, Rose500.copy(alpha = 0.45f)),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Rose500.copy(alpha = 0.18f), RoundedCornerShape(12.dp))
                                .border(1.dp, Rose400.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Send,
                                contentDescription = "مراسلة المتأخرين",
                                tint = Rose300,
                                modifier = Modifier.size(17.dp)
                            )
                        }
                        Text(
                            text = "المتأخرين ($unpaidSubsCount)",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = Rose300,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }

                // Quick Action 4: التدفق المالي
                Surface(
                    onClick = onOpenCashFlowModal,
                    color = Slate900,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, Indigo400.copy(alpha = 0.45f)),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("btn_open_cash_flow_modal")
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Indigo500.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                                .border(1.dp, Indigo400.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = "التدفق المالي",
                                tint = Indigo300,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Text(
                            text = "التدفق المالي",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            color = Indigo300,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            }
        } else if (showQuickActionDock) {
            // Fallback button when callbacks aren't passed
            Surface(
                onClick = onOpenCashFlowModal,
                color = Indigo950.copy(alpha = 0.85f),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, Indigo400.copy(alpha = 0.55f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("btn_open_cash_flow_modal")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 9.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "📊 لوحة مراقبة التدفق المالي الشهري لجميع الخطوط ($collectionPercent%)",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "عرض اللوحة ◀",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        color = Gold300
                    )
                }
            }
        }
    }
}

/**
 * رسم بياني مخصص في شاشة تفاصيل الخط يوضح صافي الربح المتوقع شهرياً
 * بعد خصم تكلفة الباقة الأساسية من إجمالي تحصيلات المشتركين
 */
@Composable
fun LineNetProfitChartCard(
    line: RouterLine,
    subscribers: List<Subscriber>,
    modifier: Modifier = Modifier
) {
    val totalExpectedCollections = remember(subscribers) { subscribers.sumOf { it.totalPrice } }
    val actualCollected = remember(subscribers) { subscribers.sumOf { it.collectedAmount } }
    val unpaidRemaining = remember(subscribers) { subscribers.sumOf { it.unpaidAmount } }

    val basePackageCost = line.cost.coerceAtLeast(0)
    val extraPackageCost = line.extraCost.coerceAtLeast(0)
    val totalLineCost = line.totalCost.coerceAtLeast(0)

    // صافي الربح المتوقع بعد خصم تكلفة الباقة الأساسية (وإجمالي تكلفة الخط) من إجمالي تحصيلات المشتركين
    val netProfitAfterBaseCost = totalExpectedCollections - basePackageCost
    val netProfitAfterTotalCost = totalExpectedCollections - totalLineCost
    val actualProfitNow = actualCollected - totalLineCost

    val maxScaleValue = maxOf(totalExpectedCollections, totalLineCost, 1)

    val expectedBarRatio by animateFloatAsState(
        targetValue = (totalExpectedCollections.toFloat() / maxScaleValue.toFloat()).coerceIn(0f, 1f),
        animationSpec = tween(600, easing = FastOutSlowInEasing),
        label = "expectedCollectionsBar_${line.id}"
    )
    val collectedBarRatio by animateFloatAsState(
        targetValue = (actualCollected.toFloat() / maxScaleValue.toFloat()).coerceIn(0f, 1f),
        animationSpec = tween(600, easing = FastOutSlowInEasing),
        label = "actualCollectedBar_${line.id}"
    )
    val costBarRatio by animateFloatAsState(
        targetValue = (totalLineCost.toFloat() / maxScaleValue.toFloat()).coerceIn(0f, 1f),
        animationSpec = tween(600, easing = FastOutSlowInEasing),
        label = "lineCostBar_${line.id}"
    )
    val profitBarRatio by animateFloatAsState(
        targetValue = (kotlin.math.abs(netProfitAfterTotalCost).toFloat() / maxScaleValue.toFloat()).coerceIn(0f, 1f),
        animationSpec = tween(600, easing = FastOutSlowInEasing),
        label = "netProfitBar_${line.id}"
    )

    val roiPercent = if (totalLineCost > 0) {
        ((netProfitAfterTotalCost.toFloat() / totalLineCost.toFloat()) * 100f).roundToInt()
    } else 0

    val profitMarginPercent = if (totalExpectedCollections > 0) {
        ((netProfitAfterTotalCost.toFloat() / totalExpectedCollections.toFloat()) * 100f).roundToInt()
    } else 0

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Slate950,
                        Indigo950.copy(alpha = 0.45f),
                        Slate950
                    )
                ),
                RoundedCornerShape(16.dp)
            )
            .border(
                1.dp,
                if (netProfitAfterTotalCost >= 0) Gold500.copy(alpha = 0.45f) else Rose500.copy(alpha = 0.45f),
                RoundedCornerShape(16.dp)
            )
            .padding(12.dp)
            .testTag("line_net_profit_chart_${line.id}"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "📈 رسم صافي الربح الشهري للخط (${line.name})",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Black,
                    color = Gold300
                )
                Text(
                    text = "بعد خصم تكلفة الباقة الأساسية من إجمالي تحصيلات المشتركين",
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    color = Slate400
                )
            }

            Box(
                modifier = Modifier
                    .background(
                        if (netProfitAfterTotalCost >= 0) Emerald500.copy(alpha = 0.2f) else Rose500.copy(alpha = 0.2f),
                        RoundedCornerShape(10.dp)
                    )
                    .border(
                        1.dp,
                        if (netProfitAfterTotalCost >= 0) Emerald400.copy(alpha = 0.6f) else Rose400.copy(alpha = 0.6f),
                        RoundedCornerShape(10.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 5.dp)
            ) {
                Text(
                    text = "صافي الربح: ${if (netProfitAfterTotalCost >= 0) "+" else ""}${fmtNum(netProfitAfterTotalCost)} ج",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    color = if (netProfitAfterTotalCost >= 0) Emerald300 else Rose300
                )
            }
        }

        // Visual Equation Banner: إجمالي تحصيلات المشتركين - تكلفة الباقة = صافي الربح المتوقع
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Slate900, RoundedCornerShape(12.dp))
                .border(1.dp, Slate800, RoundedCornerShape(12.dp))
                .padding(horizontal = 10.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                Text(
                    text = "تحصيلات المشتركين",
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Bold,
                    color = Slate400
                )
                Text(
                    text = "${fmtNum(totalExpectedCollections)} ج",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Black,
                    color = Cyan300
                )
            }

            Text(
                text = "−",
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
                color = Rose400
            )

            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                Text(
                    text = if (extraPackageCost > 0) "الباقة الأساسية + إضافية" else "تكلفة الباقة الأساسية",
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Bold,
                    color = Slate400
                )
                Text(
                    text = "${fmtNum(totalLineCost)} ج",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Black,
                    color = Amber300
                )
            }

            Text(
                text = "=",
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
                color = Gold400
            )

            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                Text(
                    text = "صافي الربح المتوقع",
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Bold,
                    color = Slate400
                )
                Text(
                    text = "${if (netProfitAfterTotalCost >= 0) "+" else ""}${fmtNum(netProfitAfterTotalCost)} ج",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Black,
                    color = if (netProfitAfterTotalCost >= 0) Emerald400 else Rose400
                )
            }
        }

        // Visual Bars Comparison Chart
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Bar 1: إجمالي تحصيلات المشتركين المتوقعة (شاملة المحصل الفعلي بداخلها)
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "1. إجمالي تحصيلات المشتركين (المحصّل: ${fmtNum(actualCollected)} ج)",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = Cyan300
                    )
                    Text(
                        text = "${fmtNum(totalExpectedCollections)} ج.م",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Slate800)
                ) {
                    // Expected bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(expectedBarRatio)
                            .height(12.dp)
                            .clip(RoundedCornerShape(50))
                            .background(Cyan500.copy(alpha = 0.35f))
                    )
                    // Actual collected overlay bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(collectedBarRatio)
                            .height(12.dp)
                            .clip(RoundedCornerShape(50))
                            .background(
                                Brush.horizontalGradient(listOf(Emerald500, Cyan400))
                            )
                    )
                }
            }

            // Bar 2: تكلفة الباقة الأساسية للخط
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (extraPackageCost > 0) {
                            "2. تكلفة الباقة (أساسية ${fmtNum(basePackageCost)} ج + إضافية ${fmtNum(extraPackageCost)} ج)"
                        } else {
                            "2. تكلفة الباقة الأساسية للخط"
                        },
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = Amber300
                    )
                    Text(
                        text = "- ${fmtNum(totalLineCost)} ج.م",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        color = Amber300
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Slate800)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(costBarRatio)
                            .height(12.dp)
                            .clip(RoundedCornerShape(50))
                            .background(
                                Brush.horizontalGradient(listOf(Amber500, Gold400))
                            )
                    )
                }
            }

            // Bar 3: صافي الربح الشهري المتوقع
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "3. صافي الربح الشهري المتوقع (هامش الربح $profitMarginPercent% • العائد $roiPercent%)",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (netProfitAfterTotalCost >= 0) Emerald300 else Rose300
                    )
                    Text(
                        text = "${if (netProfitAfterTotalCost >= 0) "+" else ""}${fmtNum(netProfitAfterTotalCost)} ج.م",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        color = if (netProfitAfterTotalCost >= 0) Emerald400 else Rose400
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Slate800)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(profitBarRatio)
                            .height(12.dp)
                            .clip(RoundedCornerShape(50))
                            .background(
                                if (netProfitAfterTotalCost >= 0) {
                                    Brush.horizontalGradient(listOf(Emerald500, Gold400))
                                } else {
                                    Brush.horizontalGradient(listOf(Rose500, Amber500))
                                }
                            )
                    )
                }
            }
        }

        // Bottom Summary Chips (الربح بعد الباقة الأساسية فقط + الربح الفعلي الحالي + المتبقي عند المشتركين)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Surface(
                color = Slate900,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, Slate800),
                modifier = Modifier.weight(1f)
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "الربح بعد الباقة الأساسية",
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate400,
                        maxLines = 1
                    )
                    Text(
                        text = "${if (netProfitAfterBaseCost >= 0) "+" else ""}${fmtNum(netProfitAfterBaseCost)} ج",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = if (netProfitAfterBaseCost >= 0) Emerald300 else Rose300
                    )
                }
            }

            Surface(
                color = Slate900,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, Slate800),
                modifier = Modifier.weight(1f)
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "الربح الفعلي الآن",
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate400,
                        maxLines = 1
                    )
                    Text(
                        text = "${if (actualProfitNow >= 0) "+" else ""}${fmtNum(actualProfitNow)} ج",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = if (actualProfitNow >= 0) Cyan300 else Amber300
                    )
                }
            }

            Surface(
                color = Slate900,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, Slate800),
                modifier = Modifier.weight(1f)
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "متأخرات المشتركين",
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate400,
                        maxLines = 1
                    )
                    Text(
                        text = "${fmtNum(unpaidRemaining)} ج",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = if (unpaidRemaining > 0) Rose300 else Emerald400
                    )
                }
            }
        }
    }
}

/**
 * لوحة مراقبة الميزانية والتدفق المالي (تعمل بشكل مدمج في تبويب الميزانية أو داخل نافذة)
 */
@Composable
fun CashFlowDashboardBody(
    lines: List<RouterLine>,
    subscribers: List<Subscriber>,
    onSelectLine: (String) -> Unit,
    onDismiss: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var selectedRenewalFilter by remember { mutableStateOf<Int?>(null) } // null = الكل, 1 = يوم 1, 16 = يوم 16

    val filteredLines = remember(lines, selectedRenewalFilter) {
        when (selectedRenewalFilter) {
            1 -> lines.filter { it.renewalDay == 1 }
            16 -> lines.filter { it.renewalDay != 1 }
            else -> lines
        }
    }
    val filteredLineIds = remember(filteredLines) { filteredLines.map { it.id }.toSet() }
    val filteredSubscribers = remember(subscribers, filteredLineIds, selectedRenewalFilter) {
        if (selectedRenewalFilter == null) {
            subscribers
        } else {
            subscribers.filter { it.lineId in filteredLineIds }
        }
    }

    val nextMonthAdvanceTotal = remember(filteredSubscribers) { filteredSubscribers.sumOf { it.nextMonthAdvanceAmount } }
    val totalExpected = remember(filteredSubscribers) { filteredSubscribers.sumOf { it.totalExpectedWithNextMonth } }
    val totalCollected = remember(filteredSubscribers) { filteredSubscribers.sumOf { it.collectedAmount } }
    val totalRemaining = remember(filteredSubscribers) { filteredSubscribers.sumOf { it.unpaidAmount } }
    val totalLinesCost = remember(filteredLines) { filteredLines.sumOf { it.totalCost } }

    val expectedNetProfit = totalExpected - totalLinesCost
    val actualNetProfit = totalCollected - totalLinesCost

    val collectionRatio = if (totalExpected > 0) {
        (totalCollected.toFloat() / totalExpected.toFloat()).coerceIn(0f, 1f)
    } else 0f
    val collectionPercent = (collectionRatio * 100f).roundToInt()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("cash_flow_dashboard_body"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (onDismiss != null) {
            // Modal Header when displayed in Dialog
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
                            .background(Gold500.copy(alpha = 0.16f), RoundedCornerShape(12.dp))
                            .border(1.dp, Gold400.copy(alpha = 0.45f), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "💼", fontSize = 18.sp)
                    }
                    Column {
                        Text(
                            text = "الميزانية والمحفظة والأرباح",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                        Text(
                            text = "الأرباح الشهرية والتدفق المالي لجميع الخطوط",
                            fontSize = 10.sp,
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
            HorizontalDivider(color = BankingHairline)
        }

        // Filter Tabs: كل الخطوط | جروب يوم 1 | جروب يوم 16
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Slate900, RoundedCornerShape(14.dp))
                .border(1.dp, BankingHairline, RoundedCornerShape(14.dp))
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            val tabs = listOf(
                null to "كل الخطوط (${lines.size})",
                1 to "يوم 1 (${lines.count { it.renewalDay == 1 }})",
                16 to "يوم 16 (${lines.count { it.renewalDay != 1 }})"
            )
            tabs.forEach { (dayVal, label) ->
                val selected = selectedRenewalFilter == dayVal
                Surface(
                    onClick = { selectedRenewalFilter = dayVal },
                    color = if (selected) Gold600 else Color.Transparent,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = label,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (selected) Color.White else Slate400,
                        modifier = Modifier.padding(vertical = 8.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }

        // بطاقة المحفظة والأرباح الشهرية داخل الميزانية
        TopDynamicSummaryCardsSection(
            lines = filteredLines,
            subscribers = filteredSubscribers,
            onOpenCashFlowModal = {},
            showQuickActionDock = false
        )

        // Overall Cash Flow Summary Box
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Slate900, RoundedCornerShape(20.dp))
                .border(1.dp, BankingHairline, RoundedCornerShape(20.dp))
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "ملخص التدفق المالي الإجمالي",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Surface(
                    color = if (collectionPercent >= 80) Emerald500.copy(alpha = 0.16f) else Gold500.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "التحصيل $collectionPercent%",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (collectionPercent >= 80) Emerald300 else Gold300,
                        style = TextStyle(fontFeatureSettings = "tnum"),
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                    )
                }
            }

            // Progress Bar comparing Actual Collected vs Total Expected
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Slate950)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(collectionRatio)
                        .height(8.dp)
                        .clip(RoundedCornerShape(50))
                        .background(
                            Brush.horizontalGradient(listOf(Emerald500, Cyan400))
                        )
                )
            }

            // 2x2 Summary Grid
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OverviewStatCard(
                    modifier = Modifier.weight(1f),
                    title = "إجمالي التحصيل المتوقع",
                    value = "${fmtNum(totalExpected)} ج.م",
                    subtitle = "من ${filteredSubscribers.size} مشترك",
                    accentColor = Cyan300,
                    bgColor = Slate950,
                    borderColor = BankingHairline,
                    icon = "🎯"
                )
                OverviewStatCard(
                    modifier = Modifier.weight(1f),
                    title = "المحصّل فعلياً",
                    value = "${fmtNum(totalCollected)} ج.م",
                    subtitle = if (nextMonthAdvanceTotal > 0) "شامل +${fmtNum(nextMonthAdvanceTotal)}ج للشهر الجديد" else "سدده ${filteredSubscribers.count { it.paid }} مشترك",
                    accentColor = Emerald400,
                    bgColor = Slate950,
                    borderColor = BankingHairline,
                    icon = "✅"
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OverviewStatCard(
                    modifier = Modifier.weight(1f),
                    title = "المتبقي غير المحصّل",
                    value = "${fmtNum(totalRemaining)} ج.م",
                    subtitle = "عند ${filteredSubscribers.count { !it.paid }} مشترك متأخر",
                    accentColor = if (totalRemaining > 0) Rose400 else Emerald300,
                    bgColor = Slate950,
                    borderColor = BankingHairline,
                    icon = "⏳"
                )
                OverviewStatCard(
                    modifier = Modifier.weight(1f),
                    title = "صافي الربح الشهري",
                    value = "${if (expectedNetProfit >= 0) "+" else ""}${fmtNum(expectedNetProfit)} ج.م",
                    subtitle = "الفعلي: ${if (actualNetProfit >= 0) "+" else ""}${fmtNum(actualNetProfit)} ج (تكلفة ${fmtNum(totalLinesCost)} ج)",
                    accentColor = if (expectedNetProfit >= 0) Gold400 else Rose400,
                    bgColor = Slate950,
                    borderColor = BankingHairline,
                    icon = "💎"
                )
            }
        }

        // Per-Line Cash Flow Breakdown List
        Text(
            text = "تفاصيل الأرباح لكل خط أساسي (${filteredLines.size})",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(top = 2.dp)
        )

        if (filteredLines.isEmpty()) {
            Text(
                text = "لا توجد خطوط مضافة في هذا التصنيف حالياً.",
                fontSize = 11.sp,
                color = Slate400,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        } else {
            filteredLines.forEach { line ->
                val lineSubs = filteredSubscribers.filter { it.lineId == line.id }
                val lineExpected = lineSubs.sumOf { it.totalExpectedWithNextMonth }
                val lineCollected = lineSubs.sumOf { it.collectedAmount }
                val lineUnpaid = lineSubs.sumOf { it.unpaidAmount }
                val lineCost = line.totalCost
                val lineExpectedProfit = lineExpected - lineCost
                val lineActualProfit = lineCollected - lineCost
                val linePaidCount = lineSubs.count { it.paid }
                val lineRatio = if (lineExpected > 0) {
                    (lineCollected.toFloat() / lineExpected.toFloat()).coerceIn(0f, 1f)
                } else 0f
                val linePercent = (lineRatio * 100f).roundToInt()

                Surface(
                    onClick = {
                        onSelectLine(line.id)
                        onDismiss?.invoke()
                    },
                    color = Slate900,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(
                        1.dp,
                        if (lineUnpaid == 0 && lineSubs.isNotEmpty()) Emerald500.copy(alpha = 0.3f) else BankingHairline
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("cash_flow_line_item_${line.id}")
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Router,
                                    contentDescription = null,
                                    tint = Gold300,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = line.name,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    maxLines = 1,
                                    softWrap = false
                                )
                                Box(
                                    modifier = Modifier
                                        .background(
                                            if (line.renewalDay == 1) Cyan500.copy(alpha = 0.16f) else Amber500.copy(alpha = 0.16f),
                                            RoundedCornerShape(6.dp)
                                        )
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = "يوم ${line.renewalDay}",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (line.renewalDay == 1) Cyan300 else Amber300
                                    )
                                }
                            }

                            Text(
                                text = "$linePaidCount/${lineSubs.size} ($linePercent%)",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (linePercent == 100 && lineSubs.isNotEmpty()) Emerald400 else Cyan300,
                                style = TextStyle(fontFeatureSettings = "tnum")
                            )
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(50))
                                .background(Slate950)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(lineRatio)
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(50))
                                    .background(
                                        Brush.horizontalGradient(listOf(Emerald400, Cyan400))
                                    )
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text("المتوقع", fontSize = 9.sp, color = Slate400)
                                Text("${fmtNum(lineExpected)} ج", fontSize = 11.sp, color = Cyan300, fontWeight = FontWeight.Bold, style = TextStyle(fontFeatureSettings = "tnum"))
                            }
                            Column {
                                Text("المحصّل", fontSize = 9.sp, color = Slate400)
                                Text("${fmtNum(lineCollected)} ج", fontSize = 11.sp, color = Emerald400, fontWeight = FontWeight.Bold, style = TextStyle(fontFeatureSettings = "tnum"))
                            }
                            Column {
                                Text("المتبقي", fontSize = 9.sp, color = Slate400)
                                Text(
                                    "${fmtNum(lineUnpaid)} ج",
                                    fontSize = 11.sp,
                                    color = if (lineUnpaid > 0) Rose300 else Slate300,
                                    fontWeight = FontWeight.Bold,
                                    style = TextStyle(fontFeatureSettings = "tnum")
                                )
                            }
                            Column {
                                Text("التكلفة", fontSize = 9.sp, color = Slate400)
                                Text("${fmtNum(lineCost)} ج", fontSize = 11.sp, color = Amber300, fontWeight = FontWeight.Bold, style = TextStyle(fontFeatureSettings = "tnum"))
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("الربح", fontSize = 9.sp, color = Slate400)
                                Text(
                                    "${if (lineExpectedProfit >= 0) "+" else ""}${fmtNum(lineExpectedProfit)} ج",
                                    fontSize = 11.sp,
                                    color = if (lineExpectedProfit >= 0) Gold300 else Rose400,
                                    fontWeight = FontWeight.Bold,
                                    style = TextStyle(fontFeatureSettings = "tnum")
                                )
                            }
                        }

                        Text(
                            text = if (lineActualProfit >= 0) {
                                "الفائض الفعلي: +${fmtNum(lineActualProfit)} ج.م • اضغط لفتح الخط"
                            } else {
                                "متبقي لتغطية الخط: ${fmtNum(-lineActualProfit)} ج.م • اضغط لفتح الخط"
                            },
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (lineActualProfit >= 0) Emerald300 else Amber300
                        )
                    }
                }
            }
        }

        if (onDismiss != null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(containerColor = Indigo600),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("إغلاق اللوحة", fontWeight = FontWeight.Black)
                }
            }
        }
    }
}

/**
 * لوحة / مودال مراقبة التدفق المالي الشهري (يستخدم نفس التصميم المدمج)
 */
@Composable
fun MonthlyCashFlowModal(
    lines: List<RouterLine>,
    subscribers: List<Subscriber>,
    onSelectLine: (String) -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .padding(vertical = 16.dp)
                .testTag("monthly_cash_flow_modal"),
            color = Slate950,
            shape = RoundedCornerShape(22.dp),
            border = BorderStroke(1.dp, BankingHairline)
        ) {
            CashFlowDashboardBody(
                lines = lines,
                subscribers = subscribers,
                onSelectLine = onSelectLine,
                onDismiss = onDismiss,
                modifier = Modifier
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            )
        }
    }
}

/**
 * مودال تقرير تجديد باقات جروب يوم 1 أو جروب يوم 16 وتقرير المشتركين الذين لم يسددوا الشهر السابق
 */
@Composable
fun CycleRenewalReportModal(
    report: CycleRenewalReport,
    onDismiss: () -> Unit,
    onCopyReport: (String) -> Unit
) {
    val scrollState = rememberScrollState()
    val accentColor = if (report.groupDay == 16) Amber400 else Cyan400

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .padding(vertical = 20.dp)
                .testTag("cycle_renewal_report_modal"),
            shape = RoundedCornerShape(24.dp),
            color = Slate900,
            border = BorderStroke(1.5.dp, Gold400.copy(alpha = 0.7f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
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
                                .size(42.dp)
                                .background(Gold500.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                                .border(1.dp, Gold400, RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Autorenew,
                                contentDescription = null,
                                tint = Gold300,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Column {
                            Text(
                                text = "تقرير نهاية يوم ${report.groupDay} وتجديد الباقات 📊",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Black,
                                color = Gold300,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = if (report.isAutoTriggered) {
                                    "تقرير تلقائي للمتأخرين من الباقات السابقة + بدء دورة يوم ${report.groupDay}"
                                } else {
                                    "تم تجديد الباقات (مع استثناء المؤجلين ⏳) وإعداد تقرير المتأخرين"
                                },
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate300,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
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

                // Summary Cards (Renewed, Excluded Postponed, Previous Unpaid)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        color = Slate950,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.45f)),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "تم تحويلهم لـ «لم يدفع»",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${report.renewedSubscribersCount} مشترك",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Black,
                                color = accentColor,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Surface(
                        color = Slate950,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, Gold400.copy(alpha = 0.5f)),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "مستثنى (تأجيل ⏳)",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${report.excludedPostponedCount} مؤجل",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Black,
                                color = Gold300,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Surface(
                        color = Slate950,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(
                            1.dp,
                            if (report.previousUnpaidSubscribers.isEmpty()) Emerald500.copy(alpha = 0.45f)
                            else Rose500.copy(alpha = 0.55f)
                        ),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(
                            modifier = Modifier.padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "متأخرو الباقات السابقة",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${report.previousUnpaidSubscribers.size} (${fmtNum(report.totalUnpaidAmount)} ج)",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Black,
                                color = if (report.previousUnpaidSubscribers.isEmpty()) Emerald400 else Rose400,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }

                // Full Report Text Box
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(14.dp))
                        .border(1.dp, Slate800, RoundedCornerShape(14.dp))
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "📋 التقرير النصي التلقائي للمتأخرين (جروب يوم ${report.groupDay}):",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = Gold300,
                        maxLines = 1,
                        softWrap = false
                    )
                    Text(
                        text = report.reportText,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        lineHeight = 19.sp
                    )
                }

                // Action Buttons: Copy + Close
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onCopyReport(report.reportText) },
                            border = BorderStroke(1.dp, Gold400.copy(alpha = 0.6f)),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ContentCopy,
                                contentDescription = null,
                                tint = Gold300,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "نسخ التقرير",
                                color = Gold300,
                                fontWeight = FontWeight.Black,
                                fontSize = 12.sp,
                                maxLines = 1,
                                softWrap = false
                            )
                        }

                        Button(
                            onClick = onDismiss,
                            colors = ButtonDefaults.buttonColors(containerColor = Slate800),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = "إغلاق ✓",
                                color = Color.White,
                                fontWeight = FontWeight.Black,
                                fontSize = 12.sp,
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



