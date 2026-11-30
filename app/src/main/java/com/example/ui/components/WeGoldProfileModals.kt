package com.example.ui.components

import android.app.DatePickerDialog
import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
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
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.Subscriber
import com.example.ui.theme.Emerald400
import com.example.ui.theme.Emerald500
import com.example.ui.theme.Emerald600
import com.example.ui.theme.Gold300
import com.example.ui.theme.Gold400
import com.example.ui.theme.Gold500
import com.example.ui.theme.GoldBadgeDarkText
import com.example.ui.theme.GoldMetallicDark
import com.example.ui.theme.GoldMetallicLight
import com.example.ui.theme.PrimaryTextColor
import com.example.ui.theme.Rose400
import com.example.ui.theme.Rose500
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate400
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate900
import com.example.ui.theme.isLightThemeMode
import com.example.util.ExternalIntentHelper
import org.json.JSONArray
import org.json.JSONObject
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

data class WeGoldProfileItem(
    val id: Long,
    val name: String,
    val subNum: String = "",
    val date: String = "",
    val whatsapp: String = "",
    val status: String = "active",
    val paid: Boolean = false,
    val overdueMonths: Int = 0,
    val basePrice: Int = 350,
    val extraPrice: Int = 0,
    val includeBasePackage: Boolean = true,
    val includeExtraPackage: Boolean = false
) {
    val totalDueAmount: Int
        get() = (if (includeBasePackage) basePrice else 0) + (if (includeExtraPackage) extraPrice else 0)
}

object WeGoldProfileStore {
    private const val PREFS_NAME = "we_gold_profiles_prefs"
    private const val KEY_SUBS = "weGold_subs"

    fun load(context: Context): List<WeGoldProfileItem> {
        return try {
            val raw = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .getString(KEY_SUBS, null) ?: return emptyList()
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    add(
                        WeGoldProfileItem(
                            id = obj.optLong("id", System.currentTimeMillis() + i),
                            name = obj.optString("name", ""),
                            subNum = obj.optString("subNum", ""),
                            date = obj.optString("date", ""),
                            whatsapp = obj.optString("whatsapp", ""),
                            status = obj.optString("status", "active"),
                            paid = obj.optBoolean("paid", false),
                            overdueMonths = obj.optInt("overdueMonths", 0),
                            basePrice = obj.optInt("basePrice", 350),
                            extraPrice = obj.optInt("extraPrice", 0),
                            includeBasePackage = obj.optBoolean("includeBasePackage", true),
                            includeExtraPackage = obj.optBoolean("includeExtraPackage", false)
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun save(context: Context, list: List<WeGoldProfileItem>) {
        try {
            val arr = JSONArray()
            list.forEach { item ->
                val obj = JSONObject().apply {
                    put("id", item.id)
                    put("name", item.name)
                    put("subNum", item.subNum)
                    put("date", item.date)
                    put("whatsapp", item.whatsapp)
                    put("status", item.status)
                    put("paid", item.paid)
                    put("overdueMonths", item.overdueMonths)
                    put("basePrice", item.basePrice)
                    put("extraPrice", item.extraPrice)
                    put("includeBasePackage", item.includeBasePackage)
                    put("includeExtraPackage", item.includeExtraPackage)
                }
                arr.put(obj)
            }
            context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .putString(KEY_SUBS, arr.toString())
                .apply()
        } catch (_: Exception) {
        }
    }

    fun todayIsoDate(nowMillis: Long = System.currentTimeMillis()): String {
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date(nowMillis))
    }

    fun parseIsoDate(dateStr: String): Calendar? {
        val parts = dateStr.trim().split("-")
        if (parts.size != 3) return null
        val y = parts[0].toIntOrNull() ?: return null
        val m = parts[1].toIntOrNull() ?: return null
        val d = parts[2].toIntOrNull() ?: return null
        return Calendar.getInstance().apply {
            set(y, (m - 1).coerceIn(0, 11), d.coerceIn(1, 31), 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }
    }

    fun isDueOrOverdue(item: WeGoldProfileItem, nowMillis: Long = System.currentTimeMillis()): Boolean {
        if (item.paid) return false
        if (item.status.isNotBlank() && item.status != "active") return false
        if (item.overdueMonths > 0) return true
        val dueCal = parseIsoDate(item.date) ?: return true
        val endOfToday = Calendar.getInstance().apply {
            timeInMillis = nowMillis
            set(Calendar.HOUR_OF_DAY, 23)
            set(Calendar.MINUTE, 59)
            set(Calendar.SECOND, 59)
            set(Calendar.MILLISECOND, 999)
        }
        return dueCal.timeInMillis <= endOfToday.timeInMillis
    }

    fun addOneMonthIsoDate(dateStr: String): String {
        val base = parseIsoDate(dateStr) ?: return dateStr
        val targetDay = base.get(Calendar.DAY_OF_MONTH)
        val next = (base.clone() as Calendar).apply {
            set(Calendar.DAY_OF_MONTH, 1)
            add(Calendar.MONTH, 1)
        }
        val maxDay = next.getActualMaximum(Calendar.DAY_OF_MONTH)
        next.set(Calendar.DAY_OF_MONTH, targetDay.coerceAtMost(maxDay))
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(next.time)
    }

    fun formatWhatsAppReminderMessage(
        name: String,
        subNum: String,
        overdueMonths: Int,
        amount: Int = 0
    ): String {
        val numPart = if (subNum.isNotBlank()) " ($subNum)" else ""
        val delayPart = when {
            overdueMonths >= 2 -> " (متأخر $overdueMonths شهور)"
            overdueMonths == 1 -> " (متأخر الشهر الماضي)"
            else -> ""
        }
        val amountPart = if (amount > 0) " بمبلغ $amount ج.م" else ""
        return "مرحباً $name، نذكرك بموعد تجديد اشتراك الإنترنت الخاص بك$numPart$amountPart$delayPart. برجاء السداد لتجنب انقطاع الخدمة."
    }
}

private fun fmtNum(value: Int): String = NumberFormat.getNumberInstance(Locale.US).format(value)

private fun squircleBg(): Color = if (!isLightThemeMode) Color(0xFF141417) else Slate900
private fun matteCardBg(): Color = if (!isLightThemeMode) Color(0xFF18181B) else Slate900
private fun modalSurfaceBg(): Color = if (!isLightThemeMode) Color(0xFF121216) else Slate900

@Composable
fun WeGoldQuickActionStrip(
    dueCount: Int,
    onOpenNewProfile: () -> Unit,
    onOpenRenewalReport: () -> Unit,
    onOpenCalculator: () -> Unit,
    onOpenWebView: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            onClick = onOpenNewProfile,
            color = squircleBg(),
            shape = RoundedCornerShape(14.dp),
            shadowElevation = 4.dp,
            modifier = Modifier
                .weight(1f)
                .height(46.dp)
                .testTag("btn_wegold_open_profile_modal")
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.PersonAdd,
                    contentDescription = "إضافة مشترك جديد",
                    tint = Gold400,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "ملف مشترك جديد",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = PrimaryTextColor,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Surface(
            onClick = onOpenRenewalReport,
            color = squircleBg(),
            shape = RoundedCornerShape(14.dp),
            shadowElevation = 4.dp,
            modifier = Modifier
                .weight(1f)
                .height(46.dp)
                .testTag("btn_wegold_open_renewal_report")
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.WarningAmber,
                    contentDescription = "تقرير المتأخرات",
                    tint = Rose400,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Text(
                    text = if (dueCount > 0) "تقرير المتأخرات ($dueCount)" else "تقرير المتأخرات",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = PrimaryTextColor,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Surface(
            onClick = onOpenCalculator,
            color = squircleBg(),
            shape = RoundedCornerShape(14.dp),
            shadowElevation = 4.dp,
            modifier = Modifier
                .size(46.dp)
                .testTag("btn_wegold_strip_calculator")
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Filled.Calculate,
                    contentDescription = "حاسبة الاشتراكات",
                    tint = Gold400,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        Surface(
            onClick = onOpenWebView,
            color = squircleBg(),
            shape = RoundedCornerShape(14.dp),
            shadowElevation = 4.dp,
            modifier = Modifier
                .size(46.dp)
                .testTag("btn_wegold_open_webview")
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.Language,
                    contentDescription = "واجهة الويب",
                    tint = Emerald400,
                    modifier = Modifier.size(19.dp)
                )
            }
        }
    }
}

/**
 * نافذة "ملف المشترك" الفاخرة — موحدة لكل المشتركين بنفس تصميم الصورة المرجعية
 */
@Composable
fun WeGoldSubscriberProfileModal(
    editingSubscriber: Subscriber? = null,
    onDismiss: () -> Unit,
    onSaveNewProfile: (
        name: String,
        subNum: String,
        date: String,
        whatsapp: String,
        overdueMonths: Int,
        basePrice: Int,
        extraPrice: Int,
        includeBase: Boolean,
        includeExtra: Boolean
    ) -> Unit = { _, _, _, _, _, _, _, _, _ -> },
    onSaveExistingSubscriber: (
        subscriber: Subscriber,
        updatedName: String,
        updatedSubNum: String,
        updatedRenewalDay: Int,
        updatedWhatsapp: String,
        paid: Boolean,
        overdueMonths: Int,
        basePrice: Int,
        extraPrice: Int,
        includeBase: Boolean,
        includeExtra: Boolean,
        updatedLabelColor: String
    ) -> Unit = { _, _, _, _, _, _, _, _, _, _, _, _ -> },
    onOpenFullSubscriberEditor: ((Subscriber) -> Unit)? = null
) {
    val context = LocalContext.current
    val isEditMode = editingSubscriber != null

    var subName by remember(editingSubscriber) { mutableStateOf(editingSubscriber?.name ?: "") }
    var subNumber by remember(editingSubscriber) {
        mutableStateOf(
            editingSubscriber?.let { it.subscriptionNumber.ifBlank { it.phone } } ?: ""
        )
    }
    var subRenewalDay by remember(editingSubscriber) {
        mutableIntStateOf((editingSubscriber?.renewalDay ?: 1).coerceIn(1, 31))
    }
    var subDate by remember(editingSubscriber) {
        mutableStateOf(
            if (editingSubscriber != null) "يوم ${editingSubscriber.renewalDay.coerceIn(1, 31)} من كل شهر"
            else WeGoldProfileStore.todayIsoDate()
        )
    }
    var subWhatsapp by remember(editingSubscriber) { mutableStateOf(editingSubscriber?.phone ?: "") }

    // Status pills: 0 = منتظم (paid), 1 = متأخر شهر (overdue=1), 2 = متأخر شهرين (overdue=2)
    var selectedDelayMode by remember(editingSubscriber) {
        mutableIntStateOf(
            when {
                editingSubscriber == null -> 0
                editingSubscriber.paid -> 0
                editingSubscriber.effectiveOverdueMonths() >= 2 -> 2
                else -> 1
            }
        )
    }

    var includeBase by remember(editingSubscriber) {
        mutableStateOf((editingSubscriber?.price ?: 350) > 0 || editingSubscriber == null)
    }
    var includeExtra by remember(editingSubscriber) {
        mutableStateOf((editingSubscriber?.extraPrice ?: 0) > 0)
    }
    var basePriceInput by remember(editingSubscriber) {
        mutableStateOf((editingSubscriber?.price?.takeIf { it > 0 } ?: 350).toString())
    }
    var extraPriceInput by remember(editingSubscriber) {
        val initialExtra = editingSubscriber?.extraPrice ?: 120
        mutableStateOf((if (initialExtra > 0) initialExtra else 120).toString())
    }
    var showRenewalDayQuickPicker by remember { mutableStateOf(false) }
    var showStatusAndPackages by remember { mutableStateOf(false) }
    var selectedLabelColor by remember(editingSubscriber) {
        mutableStateOf(editingSubscriber?.labelColor ?: "none")
    }
    var validationError by remember { mutableStateOf<String?>(null) }

    val baseVal = basePriceInput.toIntOrNull()?.coerceAtLeast(0) ?: 0
    val extraVal = extraPriceInput.toIntOrNull()?.coerceAtLeast(0) ?: 0
    val activeBase = if (includeBase) baseVal else 0
    val activeExtra = if (includeExtra) extraVal else 0
    val totalDue = activeBase + activeExtra

    val openDatePicker = {
        if (isEditMode) {
            showRenewalDayQuickPicker = !showRenewalDayQuickPicker
        } else {
            val cal = WeGoldProfileStore.parseIsoDate(subDate) ?: Calendar.getInstance()
            DatePickerDialog(
                context,
                { _, year, month, dayOfMonth ->
                    subDate = String.format(Locale.US, "%04d-%02d-%02d", year, month + 1, dayOfMonth)
                    subRenewalDay = dayOfMonth.coerceIn(1, 31)
                    validationError = null
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.92f)
                    .testTag("modal_wegold_subscriber_profile"),
                shape = RoundedCornerShape(24.dp),
                color = if (!isLightThemeMode) Color(0xFF1A1A20) else Slate900,
                border = BorderStroke(1.dp, Gold400.copy(alpha = 0.62f)),
                shadowElevation = 20.dp
            ) {
                Column(
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 18.dp, vertical = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(11.dp)
                ) {
                    // Header: Title + gold pencil icon on Right, X on Left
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
                            Text(
                                text = "ملف المشترك",
                                fontSize = 19.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Gold400,
                                maxLines = 1
                            )
                            Icon(
                                imageVector = Icons.Outlined.Edit,
                                contentDescription = null,
                                tint = Gold400,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier
                                .size(34.dp)
                                .testTag("btn_close_wegold_profile_modal")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "إغلاق",
                                tint = Slate400,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    // 4 Luxury Dark Bordered Fields (Matching Reference Screenshot 1:1 for EVERY subscriber)
                    LuxuryIconInputCard(
                        label = "اسم المشترك",
                        value = subName,
                        onValueChange = {
                            subName = it
                            validationError = null
                        },
                        placeholder = "مثال: كريم أشرف",
                        icon = Icons.Outlined.Person,
                        testTag = "input_wegold_sub_name"
                    )
                    LuxuryIconInputCard(
                        label = "رقم الاشتراك",
                        value = subNumber,
                        onValueChange = { subNumber = it },
                        placeholder = "01552423491",
                        icon = Icons.Outlined.CreditCard,
                        keyboardType = KeyboardType.Phone,
                        testTag = "input_wegold_sub_number"
                    )
                    LuxuryIconInputCard(
                        label = "ميعاد التجديد",
                        value = subDate,
                        onValueChange = { newVal ->
                            subDate = newVal
                            Regex("\\d+").find(newVal)?.value?.toIntOrNull()?.let { parsed ->
                                if (parsed in 1..31) subRenewalDay = parsed
                            }
                            validationError = null
                        },
                        placeholder = if (isEditMode) "يوم 16 من كل شهر" else "YYYY-MM-DD",
                        icon = Icons.Outlined.CalendarMonth,
                        testTag = "input_wegold_sub_date",
                        onIconClick = openDatePicker
                    )

                    AnimatedVisibility(visible = showRenewalDayQuickPicker) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(1, 16).forEach { dayOpt ->
                                val selected = subRenewalDay == dayOpt
                                Surface(
                                    onClick = {
                                        subRenewalDay = dayOpt
                                        subDate = "يوم $dayOpt من كل شهر"
                                        showRenewalDayQuickPicker = false
                                    },
                                    color = if (selected) Gold400.copy(alpha = 0.22f) else squircleBg(),
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(
                                        1.dp,
                                        if (selected) Gold400.copy(alpha = 0.7f) else Color.White.copy(alpha = 0.1f)
                                    ),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = "يوم $dayOpt من كل شهر",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (selected) Gold300 else Slate300,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp)
                                    )
                                }
                            }
                        }
                    }

                    LuxuryIconInputCard(
                        label = "رقم الواتساب / الاتصال",
                        value = subWhatsapp,
                        onValueChange = {
                            subWhatsapp = it
                            validationError = null
                        },
                        placeholder = "01012345678",
                        icon = Icons.Outlined.Phone,
                        keyboardType = KeyboardType.Phone,
                        testTag = "input_wegold_sub_whatsapp"
                    )

                    if (isEditMode) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "لون خلفية الكرت والتصنيف",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                val labelPills = listOf(
                                    Triple("none", "عادي", Slate300),
                                    Triple("vip", "★ VIP", Gold400),
                                    Triple("urgent", "⚡ مستعجل", Rose400)
                                )
                                labelPills.forEach { (id, title, accent) ->
                                    val selected = selectedLabelColor == id
                                    val pillBg = when {
                                        selected && id == "vip" -> Color(0xFF2B220F)
                                        selected && id == "urgent" -> Color(0xFF2D141C)
                                        selected -> Gold400.copy(alpha = 0.16f)
                                        else -> matteCardBg()
                                    }
                                    Surface(
                                        onClick = { selectedLabelColor = id },
                                        color = pillBg,
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(
                                            width = if (selected) 1.4.dp else 1.dp,
                                            color = if (selected) accent.copy(alpha = 0.85f) else Color.White.copy(alpha = 0.08f)
                                        ),
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(36.dp)
                                            .testTag("pill_wegold_label_$id")
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = title,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = if (selected) accent else Slate300,
                                                maxLines = 1,
                                                softWrap = false
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Collapsible Status & Package Options (keeps modal sleek like screenshot while preserving all features)
                    val delayLabel = when (selectedDelayMode) {
                        0 -> "منتظم"
                        1 -> "متأخر شهر"
                        else -> "متأخر شهرين"
                    }
                    Surface(
                        onClick = { showStatusAndPackages = !showStatusAndPackages },
                        color = squircleBg(),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.08f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("btn_toggle_wegold_advanced")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 9.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "حالة السداد والباقة: $delayLabel • ${fmtNum(totalDue)} ج.م",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate300,
                                style = TextStyle(fontFeatureSettings = "tnum")
                            )
                            Icon(
                                imageVector = if (showStatusAndPackages) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                contentDescription = null,
                                tint = Gold400,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    AnimatedVisibility(visible = showStatusAndPackages) {
                        Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                            Text(
                                text = "حالة السداد والتأخير",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Gold400
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                val statuses = listOf(
                                    Triple(0, "منتظم", Emerald500),
                                    Triple(1, "متأخر شهر", Gold400),
                                    Triple(2, "متأخر شهرين", Rose500)
                                )
                                statuses.forEach { (mode, title, accent) ->
                                    val selected = selectedDelayMode == mode
                                    Surface(
                                        onClick = { selectedDelayMode = mode },
                                        color = if (selected) accent.copy(alpha = 0.22f) else matteCardBg(),
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(36.dp)
                                            .testTag("pill_wegold_status_$mode")
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = title,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = if (selected) accent else Slate300,
                                                maxLines = 1,
                                                softWrap = false
                                            )
                                        }
                                    }
                                }
                            }

                            PackageTogglePriceCard(
                                title = "الباقة الأساسية",
                                priceText = basePriceInput,
                                onPriceChange = { basePriceInput = it.filter { ch -> ch.isDigit() } },
                                checked = includeBase,
                                onToggle = { includeBase = !includeBase },
                                testTag = "toggle_wegold_base_pkg"
                            )

                            PackageTogglePriceCard(
                                title = "باقة إضافية",
                                priceText = extraPriceInput,
                                onPriceChange = { extraPriceInput = it.filter { ch -> ch.isDigit() } },
                                checked = includeExtra,
                                onToggle = { includeExtra = !includeExtra },
                                testTag = "toggle_wegold_extra_pkg"
                            )

                            if (isEditMode && onOpenFullSubscriberEditor != null && editingSubscriber != null) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    Text(
                                        text = "تعديل كامل البيانات والخط ↗",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Gold300,
                                        modifier = Modifier.clickable {
                                            onDismiss()
                                            onOpenFullSubscriberEditor(editingSubscriber)
                                        }
                                    )
                                }
                            }
                        }
                    }

                    validationError?.let { err ->
                        Text(
                            text = err,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Rose400,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    // Stacked Action Buttons matching Reference Screenshot:
                    // 1. Gold "✓ حفظ البيانات"
                    // 2. Emerald "مراسلة واتساب"
                    // 3. Dark "إلغاء"
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 2.dp),
                        verticalArrangement = Arrangement.spacedBy(9.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(GoldMetallicLight, GoldMetallicDark)
                                    )
                                )
                                .clickable {
                                    if (isEditMode && editingSubscriber != null) {
                                        if (subName.isBlank()) {
                                            validationError = "برجاء إدخال اسم المشترك."
                                            return@clickable
                                        }
                                        val parsedDay = Regex("\\d+").find(subDate)?.value?.toIntOrNull()?.coerceIn(1, 31)
                                            ?: subRenewalDay.coerceIn(1, 31)
                                        onSaveExistingSubscriber(
                                            editingSubscriber,
                                            subName.trim(),
                                            subNumber.trim(),
                                            parsedDay,
                                            subWhatsapp.trim(),
                                            selectedDelayMode == 0,
                                            selectedDelayMode,
                                            baseVal,
                                            extraVal,
                                            includeBase,
                                            includeExtra,
                                            selectedLabelColor
                                        )
                                    } else {
                                        if (subName.isBlank() || subDate.isBlank()) {
                                            validationError = "برجاء إدخال اسم المشترك وتاريخ التجديد."
                                            return@clickable
                                        }
                                        onSaveNewProfile(
                                            subName.trim(),
                                            subNumber.trim(),
                                            subDate.trim(),
                                            subWhatsapp.trim(),
                                            selectedDelayMode,
                                            baseVal,
                                            extraVal,
                                            includeBase,
                                            includeExtra
                                        )
                                    }
                                }
                                .testTag("btn_wegold_save_profile"),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(7.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    tint = GoldBadgeDarkText,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "حفظ البيانات",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = GoldBadgeDarkText
                                )
                            }
                        }

                        Button(
                            onClick = {
                                val targetPhone = subWhatsapp.ifBlank { subNumber }
                                val targetName = subName.ifBlank { editingSubscriber?.name ?: "عميلنا العزيز" }
                                val msg = WeGoldProfileStore.formatWhatsAppReminderMessage(
                                    name = targetName,
                                    subNum = subNumber,
                                    overdueMonths = selectedDelayMode,
                                    amount = totalDue
                                )
                                ExternalIntentHelper.openWhatsApp(context, targetPhone, msg, targetName)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF009668)),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("btn_wegold_whatsapp_profile")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ChatBubbleOutline,
                                contentDescription = "مراسلة واتساب",
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "مراسلة واتساب",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White,
                                maxLines = 1
                            )
                        }

                        Surface(
                            onClick = onDismiss,
                            color = Color(0xFF23232A),
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                                .testTag("btn_cancel_wegold_profile")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "إلغاء",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate300
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LuxuryIconInputCard(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    icon: ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text,
    testTag: String,
    onIconClick: (() -> Unit)? = null
) {
    Surface(
        color = Color(0xFF141418),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .then(
                        if (onIconClick != null) Modifier.clickable { onIconClick() }
                        else Modifier
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = Gold400,
                    modifier = Modifier.size(20.dp)
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = label,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = Slate400
                )
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    singleLine = true,
                    cursorBrush = SolidColor(Gold400),
                    textStyle = TextStyle(
                        color = PrimaryTextColor,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        fontFeatureSettings = "tnum"
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
                    decorationBox = { innerTextField ->
                        Box(modifier = Modifier.fillMaxWidth()) {
                            if (value.isEmpty()) {
                                Text(
                                    text = placeholder,
                                    color = Slate400.copy(alpha = 0.5f),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            innerTextField()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag(testTag)
                )
            }
        }
    }
}

@Composable
private fun PackageTogglePriceCard(
    title: String,
    priceText: String,
    onPriceChange: (String) -> Unit,
    checked: Boolean,
    onToggle: () -> Unit,
    testTag: String
) {
    Surface(
        onClick = onToggle,
        color = matteCardBg(),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(if (checked) Gold400 else Slate700),
                    contentAlignment = Alignment.Center
                ) {
                    if (checked) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "مفعّل",
                            tint = GoldBadgeDarkText,
                            modifier = Modifier.size(15.dp)
                        )
                    }
                }
                Text(
                    text = "$title (${priceText.ifBlank { "0" }} ج.م)",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (checked) PrimaryTextColor else Slate400,
                    style = TextStyle(fontFeatureSettings = "tnum")
                )
            }

            OutlinedTextField(
                value = priceText,
                onValueChange = onPriceChange,
                singleLine = true,
                textStyle = TextStyle(
                    color = Gold300,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center,
                    fontFeatureSettings = "tnum"
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = squircleBg(),
                    unfocusedContainerColor = squircleBg(),
                    focusedBorderColor = Gold400,
                    unfocusedBorderColor = Color.Transparent,
                    cursorColor = Gold400
                ),
                modifier = Modifier.width(82.dp)
            )
        }
    }
}

/**
 * نافذة "تقرير التجديد والمتأخرات" العائمة (الصورة 3)
 */
@Composable
fun WeGoldRenewalReportModal(
    weGoldProfiles: List<WeGoldProfileItem>,
    appUnpaidSubscribers: List<Subscriber>,
    onDismiss: () -> Unit,
    onMarkWeGoldPaid: (Long) -> Unit,
    onMarkAppSubscriberPaid: (Subscriber) -> Unit,
    onConfirmMonthlyRenewal: () -> Unit
) {
    val context = LocalContext.current
    val totalCount = weGoldProfiles.size + appUnpaidSubscribers.size
    val totalAmount = weGoldProfiles.sumOf { it.totalDueAmount } + appUnpaidSubscribers.sumOf { it.unpaidAmount }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .testTag("modal_wegold_renewal_report"),
            shape = RoundedCornerShape(24.dp),
            color = modalSurfaceBg(),
            shadowElevation = 18.dp
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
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
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Description,
                            contentDescription = null,
                            tint = Gold400,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "تقرير التجديد والمتأخرات",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = PrimaryTextColor
                        )
                    }

                    Surface(
                        onClick = onDismiss,
                        color = matteCardBg(),
                        shape = CircleShape,
                        modifier = Modifier
                            .size(34.dp)
                            .testTag("btn_close_wegold_renewal_modal")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "إغلاق",
                                tint = Slate400,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                // Gold Summary Badge (Image 3)
                Surface(
                    color = Gold400.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "إجمالي المتأخرين: $totalCount مشترك • ${fmtNum(totalAmount)} ج.م",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Gold300,
                        textAlign = TextAlign.Center,
                        style = TextStyle(fontFeatureSettings = "tnum"),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp, horizontal = 12.dp)
                    )
                }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 310.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(vertical = 2.dp)
                ) {
                    items(weGoldProfiles, key = { "wg_${it.id}" }) { user ->
                        val badgeText = when {
                            user.overdueMonths >= 2 -> "متأخر ${user.overdueMonths} شهور"
                            user.overdueMonths == 1 -> "متأخر الشهر الماضي"
                            else -> "مستحق التجديد"
                        }
                        WeGoldOverdueReportCard(
                            name = user.name,
                            amountText = "${fmtNum(user.totalDueAmount)} ج.م",
                            badgeText = badgeText,
                            hasPhone = user.whatsapp.isNotBlank(),
                            onWhatsAppClick = {
                                val msg = WeGoldProfileStore.formatWhatsAppReminderMessage(
                                    name = user.name,
                                    subNum = user.subNum,
                                    overdueMonths = user.overdueMonths,
                                    amount = user.totalDueAmount
                                )
                                ExternalIntentHelper.openWhatsApp(context, user.whatsapp, msg, user.name)
                            },
                            onCallClick = {
                                ExternalIntentHelper.openDialer(context, user.whatsapp)
                            },
                            onMarkPaidClick = { onMarkWeGoldPaid(user.id) }
                        )
                    }

                    items(appUnpaidSubscribers, key = { "app_${it.id}" }) { sub ->
                        val months = sub.effectiveOverdueMonths()
                        val badgeText = when {
                            months >= 2 -> "متأخر $months شهور"
                            months == 1 -> "متأخر الشهر الماضي"
                            else -> "مستحق السداد"
                        }
                        WeGoldOverdueReportCard(
                            name = sub.name,
                            amountText = "${fmtNum(sub.unpaidAmount)} ج.م",
                            badgeText = badgeText,
                            hasPhone = sub.phone.isNotBlank(),
                            onWhatsAppClick = {
                                val msg = WeGoldProfileStore.formatWhatsAppReminderMessage(
                                    name = sub.name,
                                    subNum = sub.subscriptionNumber.ifBlank { sub.phone },
                                    overdueMonths = months,
                                    amount = sub.unpaidAmount
                                )
                                ExternalIntentHelper.openWhatsApp(context, sub.phone, msg, sub.name)
                            },
                            onCallClick = {
                                ExternalIntentHelper.openDialer(context, sub.phone)
                            },
                            onMarkPaidClick = { onMarkAppSubscriberPaid(sub) }
                        )
                    }
                }

                // Bottom Confirm All Gold Gradient Button
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(GoldMetallicLight, GoldMetallicDark)
                            )
                        )
                        .clickable { onConfirmMonthlyRenewal() }
                        .padding(vertical = 14.dp)
                        .testTag("btn_wegold_confirm_monthly_renewal"),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "✓ تأكيد تجديد الشهر للجميع",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = GoldBadgeDarkText,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .testTag("btn_wegold_postpone_renewal")
                ) {
                    Text(
                        text = "تأجيل",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate400
                    )
                }
            }
        }
    }
}

@Composable
private fun WeGoldOverdueReportCard(
    name: String,
    amountText: String,
    badgeText: String,
    hasPhone: Boolean,
    onWhatsAppClick: () -> Unit,
    onCallClick: () -> Unit,
    onMarkPaidClick: () -> Unit
) {
    Surface(
        color = matteCardBg(),
        shape = RoundedCornerShape(16.dp),
        shadowElevation = 4.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Right in RTL: Name + Amount
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = name,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = PrimaryTextColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = amountText,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Gold300,
                    style = TextStyle(fontFeatureSettings = "tnum")
                )
            }

            // Middle: Red Overdue Pill + Emerald WhatsApp Pill
            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(horizontal = 6.dp)
            ) {
                Surface(
                    color = Rose500.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = badgeText,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Rose400,
                        maxLines = 1,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                    )
                }

                Surface(
                    onClick = onWhatsAppClick,
                    color = Emerald600,
                    shape = RoundedCornerShape(50)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Send,
                            contentDescription = "تذكير واتساب",
                            tint = Color.White,
                            modifier = Modifier.size(12.dp)
                        )
                        Text(
                            text = "تذكير واتساب",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            maxLines = 1
                        )
                    }
                }
            }

            // Left in RTL: Circular Call Button + Quick Check Paid
            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    onClick = { if (hasPhone) onCallClick() else onMarkPaidClick() },
                    color = squircleBg(),
                    shape = CircleShape,
                    modifier = Modifier.size(36.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (hasPhone) Icons.Default.Phone else Icons.Default.Check,
                            contentDescription = if (hasPhone) "اتصال" else "تم السداد",
                            tint = Gold400,
                            modifier = Modifier.size(17.dp)
                        )
                    }
                }
                Text(
                    text = "سدد ✓",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Gold300,
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .clickable { onMarkPaidClick() }
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                )
            }
        }
    }
}

/**
 * نافذة "حاسبة الاشتراكات" العائمة (الصورة 4)
 */
@Composable
fun WeGoldSubscriptionCalculatorModal(
    subscribers: List<Subscriber>,
    weGoldProfiles: List<WeGoldProfileItem>,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current

    data class CalcEntry(val key: String, val name: String, val amount: Int)

    val allEntries = remember(subscribers, weGoldProfiles) {
        val list = mutableListOf<CalcEntry>()
        subscribers.filter { !it.isArchived }.forEach { s ->
            val amt = if (!s.paid) s.unpaidAmount else s.totalPrice
            list.add(CalcEntry("s_${s.id}", s.name, amt))
        }
        weGoldProfiles.forEach { p ->
            list.add(CalcEntry("p_${p.id}", p.name, p.totalDueAmount))
        }
        list
    }

    var searchQuery by remember { mutableStateOf("") }
    var selectedKeys by remember {
        mutableStateOf(
            subscribers.filter { !it.isArchived && !it.paid }.map { "s_${it.id}" }.toSet() +
                weGoldProfiles.filter { !it.paid }.map { "p_${it.id}" }.toSet()
        )
    }
    var isManualMode by remember { mutableStateOf(false) }

    // Manual keypad state
    var manualDisplay by remember { mutableStateOf("0") }
    var pendingOp by remember { mutableStateOf<Char?>(null) }
    var storedOperand by remember { mutableStateOf(0.0) }
    var resetOnNextDigit by remember { mutableStateOf(false) }

    val filteredEntries = remember(allEntries, searchQuery) {
        val q = searchQuery.trim().lowercase()
        if (q.isEmpty()) allEntries else allEntries.filter { it.name.lowercase().contains(q) }
    }
    val selectedEntries = remember(allEntries, selectedKeys) {
        allEntries.filter { it.key in selectedKeys }
    }
    val selectedTotal = remember(selectedEntries) { selectedEntries.sumOf { it.amount } }

    fun applyOp(a: Double, b: Double, op: Char): Double = when (op) {
        '+' -> a + b
        '-' -> a - b
        '×' -> a * b
        '÷' -> if (b != 0.0) a / b else 0.0
        else -> b
    }

    fun formatManualVal(v: Double): String {
        val rounded = v.toLong()
        return if (v == rounded.toDouble()) fmtNum(rounded.toInt())
        else String.format(Locale.US, "%.2f", v)
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.93f)
                .testTag("modal_wegold_subscription_calculator"),
            shape = RoundedCornerShape(24.dp),
            color = modalSurfaceBg(),
            shadowElevation = 18.dp
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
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
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Calculate,
                            contentDescription = null,
                            tint = Gold400,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = "حاسبة الاشتراكات",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Gold400
                        )
                    }

                    Surface(
                        onClick = onDismiss,
                        color = matteCardBg(),
                        shape = CircleShape,
                        modifier = Modifier
                            .size(34.dp)
                            .testTag("btn_close_wegold_calculator")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "إغلاق",
                                tint = Slate400,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                // Top Large Gold Total Box
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(GoldMetallicLight, GoldMetallicDark)
                            )
                        )
                        .padding(horizontal = 16.dp, vertical = 14.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            text = if (isManualMode) "الناتج اليدوي" else "الإجمالي المحدد (${selectedEntries.size} مشترك)",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = GoldBadgeDarkText.copy(alpha = 0.85f)
                        )
                        Text(
                            text = if (isManualMode) "$manualDisplay ج.م" else "${fmtNum(selectedTotal)} ج.م",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black,
                            color = GoldBadgeDarkText,
                            style = TextStyle(fontFeatureSettings = "tnum")
                        )
                    }
                }

                if (!isManualMode) {
                    // Instant Search Bar
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        singleLine = true,
                        placeholder = {
                            Text(
                                text = "بحث عن مشترك...",
                                color = Slate400,
                                fontSize = 13.sp
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "بحث",
                                tint = Slate400,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        textStyle = TextStyle(color = PrimaryTextColor, fontSize = 13.sp),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = matteCardBg(),
                            unfocusedContainerColor = matteCardBg(),
                            focusedBorderColor = Gold400,
                            unfocusedBorderColor = Color.Transparent,
                            cursorColor = Gold400
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_calc_search")
                    )

                    // Checkboxes List
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 220.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        items(filteredEntries, key = { it.key }) { entry ->
                            val isChecked = entry.key in selectedKeys
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(matteCardBg())
                                    .clickable {
                                        selectedKeys = if (isChecked) {
                                            selectedKeys - entry.key
                                        } else {
                                            selectedKeys + entry.key
                                        }
                                    }
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${entry.name} (${fmtNum(entry.amount)} ج.م)",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryTextColor,
                                    style = TextStyle(fontFeatureSettings = "tnum"),
                                    modifier = Modifier.weight(1f)
                                )

                                Box(
                                    modifier = Modifier
                                        .size(22.dp)
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(if (isChecked) Gold400 else squircleBg()),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isChecked) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "محدد",
                                            tint = GoldBadgeDarkText,
                                            modifier = Modifier.size(15.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else {
                    // Quick Manual Keypad Calculator (fits without scrolling!)
                    val rows = listOf(
                        listOf("7", "8", "9", "÷"),
                        listOf("4", "5", "6", "×"),
                        listOf("1", "2", "3", "-"),
                        listOf("C", "0", "=", "+")
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        rows.forEach { rowKeys ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                rowKeys.forEach { key ->
                                    val isOp = key in listOf("÷", "×", "-", "+", "=")
                                    val isClear = key == "C"
                                    Surface(
                                        onClick = {
                                            when {
                                                key == "C" -> {
                                                    manualDisplay = "0"
                                                    pendingOp = null
                                                    storedOperand = 0.0
                                                    resetOnNextDigit = false
                                                }
                                                key in listOf("+", "-", "×", "÷") -> {
                                                    val cur = manualDisplay.replace(",", "").toDoubleOrNull() ?: 0.0
                                                    if (pendingOp != null && !resetOnNextDigit) {
                                                        val res = applyOp(storedOperand, cur, pendingOp!!)
                                                        storedOperand = res
                                                        manualDisplay = formatManualVal(res)
                                                    } else {
                                                        storedOperand = cur
                                                    }
                                                    pendingOp = key[0]
                                                    resetOnNextDigit = true
                                                }
                                                key == "=" -> {
                                                    val cur = manualDisplay.replace(",", "").toDoubleOrNull() ?: 0.0
                                                    if (pendingOp != null) {
                                                        val res = applyOp(storedOperand, cur, pendingOp!!)
                                                        manualDisplay = formatManualVal(res)
                                                        pendingOp = null
                                                        storedOperand = res
                                                        resetOnNextDigit = true
                                                    }
                                                }
                                                else -> {
                                                    manualDisplay = if (manualDisplay == "0" || resetOnNextDigit) {
                                                        resetOnNextDigit = false
                                                        key
                                                    } else {
                                                        (manualDisplay + key).take(12)
                                                    }
                                                }
                                            }
                                        },
                                        color = when {
                                            key == "=" -> Gold400
                                            isOp -> Gold400.copy(alpha = 0.18f)
                                            isClear -> Rose500.copy(alpha = 0.22f)
                                            else -> matteCardBg()
                                        },
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = key,
                                                fontSize = 18.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = when {
                                                    key == "=" -> GoldBadgeDarkText
                                                    isOp -> Gold300
                                                    isClear -> Rose400
                                                    else -> PrimaryTextColor
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Switch between Subscriber Checklist & Quick Manual Calculator
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Surface(
                        onClick = { isManualMode = !isManualMode },
                        color = matteCardBg(),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("btn_toggle_manual_calculator")
                    ) {
                        Text(
                            text = if (isManualMode) "العودة لقائمة المشتركين" else "حاسبة يدوية سريعة",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Gold300,
                            modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
                        )
                    }
                }

                // Bottom Copy Total & Reset Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(GoldMetallicLight, GoldMetallicDark)
                                )
                            )
                            .clickable {
                                val textToCopy = if (isManualMode) {
                                    "إجمالي الحساب: $manualDisplay ج.م"
                                } else {
                                    val names = selectedEntries.joinToString("، ") { "${it.name} (${it.amount})" }
                                    "الإجمالي المحدد (${selectedEntries.size} مشترك): ${fmtNum(selectedTotal)} ج.م\n$names"
                                }
                                ExternalIntentHelper.copyToClipboard(context, "حاسبة الاشتراكات", textToCopy)
                                android.widget.Toast.makeText(context, "تم نسخ الإجمالي بنجاح 📋", android.widget.Toast.LENGTH_SHORT).show()
                            }
                            .testTag("btn_calc_copy_total"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "نسخ الإجمالي",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = GoldBadgeDarkText
                        )
                    }

                    Button(
                        onClick = {
                            if (isManualMode) {
                                manualDisplay = "0"
                                pendingOp = null
                                storedOperand = 0.0
                                resetOnNextDigit = false
                            } else {
                                selectedKeys = emptySet()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = matteCardBg()),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .testTag("btn_calc_reset")
                    ) {
                        Text(
                            text = "تصفير الحساب",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Slate300
                        )
                    }
                }
            }
        }
    }
}
