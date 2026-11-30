package com.example.ui.components

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Router
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Warning
import com.example.ui.theme.Gold300
import com.example.ui.theme.Gold400
import com.example.ui.theme.Gold500
import com.example.ui.theme.Gold950
import com.example.ui.theme.Cyan300
import com.example.ui.theme.Cyan500
import com.example.ui.theme.Cyan600
import com.example.ui.theme.Cyan950
import com.example.ui.theme.Blue400
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.core.content.ContextCompat
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.ui.theme.AppColorThemePreset
import com.example.ui.theme.BankingHairline
import com.example.ui.theme.PrimaryTextColor
import com.example.ui.theme.applyAppColorThemePreset
import com.example.ui.theme.currentAppThemePreset
import com.example.ui.theme.isLightThemeMode
import com.example.ui.theme.toggleLightDarkThemeMode
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.ActivityLogItem
import com.example.model.AppSettings
import com.example.model.DefaultDatabase
import com.example.model.PackageGroup
import com.example.model.RouterLine
import com.example.model.Subscriber
import com.example.model.SubscriberLabels
import com.example.model.WePackageCatalog
import com.example.model.WhatsAppMessageType
import com.example.ui.theme.Amber300
import com.example.ui.theme.Amber400
import com.example.ui.theme.Amber500
import com.example.ui.theme.Cyan400
import com.example.ui.theme.Gold400
import com.example.ui.theme.Emerald300
import com.example.ui.theme.Emerald400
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
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate400
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate900
import com.example.ui.theme.Slate950
import com.example.util.ExternalIntentHelper
import com.example.util.ReminderScheduler
import com.example.viewmodel.ConfirmDialogState
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private fun formatNum(value: Int): String =
    NumberFormat.getNumberInstance(Locale.US).format(value)

@Composable
fun MessageSettingsModal(
    settings: AppSettings,
    onDismiss: () -> Unit,
    onSave: (
        cashNumber: String,
        instapayAccount: String,
        cashOwnerName: String,
        msgTemplate: String,
        renewalConfirmationTemplate: String,
        paymentConfirmationTemplate: String,
        preRenewal48hTemplate: String,
        closeModal: Boolean,
        customToast: String?
    ) -> Unit
) {
    var cashNumber by remember(settings) { mutableStateOf(settings.cashNumber) }
    var instapayAccount by remember(settings) { mutableStateOf(settings.instapayAccount) }
    var cashOwnerName by remember(settings) { mutableStateOf(settings.cashOwnerName) }

    var selectedType by remember { mutableStateOf(WhatsAppMessageType.PAYMENT_REMINDER) }
    var renewalConfirmationTpl by remember(settings) {
        mutableStateOf(settings.renewalConfirmationTemplate.ifBlank { AppSettings.RENEWAL_CONFIRMATION_TEMPLATE })
    }
    var paymentReminderTpl by remember(settings) {
        mutableStateOf(settings.msgTemplate.ifBlank { AppSettings.DEFAULT_REMINDER_TEMPLATE })
    }
    var paymentConfirmationTpl by remember(settings) {
        mutableStateOf(settings.paymentConfirmationTemplate.ifBlank { AppSettings.PAYMENT_CONFIRMATION_TEMPLATE })
    }
    var preRenewal48hTpl by remember(settings) {
        mutableStateOf(settings.preRenewal48hTemplate.ifBlank { AppSettings.PRE_RENEWAL_48H_TEMPLATE })
    }
    var savedBanner by remember { mutableStateOf("") }

    fun getCurrentTpl(type: WhatsAppMessageType): String = when (type) {
        WhatsAppMessageType.RENEWAL_CONFIRMATION -> renewalConfirmationTpl
        WhatsAppMessageType.PAYMENT_REMINDER -> paymentReminderTpl
        WhatsAppMessageType.PAYMENT_CONFIRMATION -> paymentConfirmationTpl
        WhatsAppMessageType.PRE_RENEWAL_48H_CONFIRMATION -> preRenewal48hTpl
    }

    fun setCurrentTpl(type: WhatsAppMessageType, value: String) {
        when (type) {
            WhatsAppMessageType.RENEWAL_CONFIRMATION -> renewalConfirmationTpl = value
            WhatsAppMessageType.PAYMENT_REMINDER -> paymentReminderTpl = value
            WhatsAppMessageType.PAYMENT_CONFIRMATION -> paymentConfirmationTpl = value
            WhatsAppMessageType.PRE_RENEWAL_48H_CONFIRMATION -> preRenewal48hTpl = value
        }
    }

    val currentTemplate = getCurrentTpl(selectedType)

    val previewSub = remember {
        Subscriber(
            id = "preview",
            lineId = "l1",
            name = "أحمد علي",
            phone = "01558812534",
            quota = 30,
            price = 310,
            paid = false,
            renewalDay = 1
        )
    }
    val previewText = remember(
        cashNumber,
        instapayAccount,
        cashOwnerName,
        selectedType,
        renewalConfirmationTpl,
        paymentReminderTpl,
        paymentConfirmationTpl,
        preRenewal48hTpl
    ) {
        ExternalIntentHelper.formatMessageForSubscriberByType(
            previewSub,
            null,
            AppSettings(
                cashNumber = cashNumber,
                instapayAccount = instapayAccount,
                cashOwnerName = cashOwnerName,
                msgTemplate = paymentReminderTpl,
                renewalConfirmationTemplate = renewalConfirmationTpl,
                paymentConfirmationTemplate = paymentConfirmationTpl,
                preRenewal48hTemplate = preRenewal48hTpl
            ),
            selectedType
        )
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.98f)
                .heightIn(max = 680.dp)
                .border(1.dp, BankingHairline, RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp, bottomStart = 20.dp, bottomEnd = 20.dp)),
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp, bottomStart = 20.dp, bottomEnd = 20.dp),
            color = Slate900
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .width(42.dp)
                            .height(4.dp)
                            .background(Gold400.copy(alpha = 0.45f), RoundedCornerShape(50))
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .background(Amber500.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Tune,
                                contentDescription = "إعدادات الرسائل",
                                tint = Amber400
                            )
                        }
                        Column {
                            Text(
                                text = "إعدادات رسائل التحصيل والكاش",
                                fontWeight = FontWeight.Black,
                                fontSize = 15.sp,
                                color = Color.White
                            )
                            Text(
                                text = "تعديل وحفظ صيغة كل بند على حدة وأرقام التحويل",
                                fontSize = 11.sp,
                                color = Slate400
                            )
                        }
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("btn_close_msg_settings")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "إغلاق",
                            tint = Slate400
                        )
                    }
                }

                HorizontalDivider(color = Slate800)

                // Cash number & owner
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(14.dp))
                        .border(1.dp, Slate800, RoundedCornerShape(14.dp))
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "رقم فودافون كاش / المحفظة:",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Amber300
                    )
                    OutlinedTextField(
                        value = cashNumber,
                        onValueChange = { cashNumber = it },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_cash_number"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Amber400,
                            unfocusedBorderColor = Slate700,
                            focusedContainerColor = Slate900,
                            unfocusedContainerColor = Slate900
                        )
                    )

                    Text(
                        text = "رقم حساب إنستاباي (Instapay):",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF6366F1)
                    )
                    OutlinedTextField(
                        value = instapayAccount,
                        onValueChange = { instapayAccount = it },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_instapay_account"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF6366F1),
                            unfocusedBorderColor = Slate700,
                            focusedContainerColor = Slate900,
                            unfocusedContainerColor = Slate900
                        )
                    )

                    Text(
                        text = "اسم الحساب / إنستاباي (اختياري):",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate300
                    )
                    OutlinedTextField(
                        value = cashOwnerName,
                        onValueChange = { cashOwnerName = it },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_cash_owner"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Amber400,
                            unfocusedBorderColor = Slate700,
                            focusedContainerColor = Slate900,
                            unfocusedContainerColor = Slate900
                        )
                    )
                }

                // Template Presets with Radio Buttons & Distinctive Icons
                Text(
                    text = "اختر البند المراد تعديل وحفظ صيغته:",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Gold300
                )
                data class TemplatePresetOption(
                    val type: WhatsAppMessageType,
                    val label: String,
                    val icon: ImageVector,
                    val accent: Color
                )
                val templateOptions = listOf(
                    TemplatePresetOption(
                        WhatsAppMessageType.RENEWAL_CONFIRMATION,
                        "تأكيد تجديد الباقة",
                        Icons.Default.Autorenew,
                        Gold400
                    ),
                    TemplatePresetOption(
                        WhatsAppMessageType.PAYMENT_REMINDER,
                        "تذكير دفع للمتأخرين",
                        Icons.Default.NotificationsActive,
                        Amber400
                    ),
                    TemplatePresetOption(
                        WhatsAppMessageType.PAYMENT_CONFIRMATION,
                        "تأكيد دفع الاشتراك",
                        Icons.Default.CheckCircle,
                        Gold300
                    ),
                    TemplatePresetOption(
                        WhatsAppMessageType.PRE_RENEWAL_48H_CONFIRMATION,
                        "تأكيد الاشتراك قبل 48 ساعة",
                        Icons.Default.CalendarMonth,
                        Cyan400
                    )
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .selectableGroup(),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    templateOptions.forEachIndexed { idx, opt ->
                        val isSelected = selectedType == opt.type
                        Surface(
                            color = if (isSelected) Gold500.copy(alpha = 0.2f) else Slate950,
                            shape = RoundedCornerShape(11.dp),
                            border = BorderStroke(
                                width = if (isSelected) 1.5.dp else 1.dp,
                                color = if (isSelected) opt.accent else Gold500.copy(alpha = 0.25f)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(11.dp))
                                .selectable(
                                    selected = isSelected,
                                    onClick = {
                                        selectedType = opt.type
                                        savedBanner = ""
                                    },
                                    role = Role.RadioButton
                                )
                                .testTag("radio_tpl_$idx")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                RadioButton(
                                    selected = isSelected,
                                    onClick = {
                                        selectedType = opt.type
                                        savedBanner = ""
                                    },
                                    colors = RadioButtonDefaults.colors(
                                        selectedColor = opt.accent,
                                        unselectedColor = Gold400.copy(alpha = 0.55f)
                                    )
                                )
                                Box(
                                    modifier = Modifier
                                        .size(30.dp)
                                        .background(
                                            if (isSelected) opt.accent.copy(alpha = 0.22f) else Gold950,
                                            RoundedCornerShape(8.dp)
                                        )
                                        .border(1.dp, if (isSelected) opt.accent else Gold500.copy(alpha = 0.35f), RoundedCornerShape(8.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = opt.icon,
                                        contentDescription = opt.label,
                                        tint = if (isSelected) opt.accent else Gold300,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                Text(
                                    text = opt.label,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Black,
                                    color = if (isSelected) Gold300 else Color.White
                                )
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "نص بند «${selectedType.titleAr}»:",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Amber300,
                        modifier = Modifier.weight(1f)
                    )
                    Surface(
                        onClick = {
                            setCurrentTpl(selectedType, AppSettings.defaultTemplateForType(selectedType))
                            savedBanner = "↺ تمت استعادة النص الافتراضي لبند «${selectedType.titleAr}»"
                        },
                        color = Slate950,
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, Slate700)
                    ) {
                        Text(
                            text = "↺ استعادة الافتراضي",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = Slate300,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                OutlinedTextField(
                    value = currentTemplate,
                    onValueChange = {
                        setCurrentTpl(selectedType, it)
                        savedBanner = ""
                    },
                    minLines = 4,
                    maxLines = 6,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("textarea_msg_template"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Amber400,
                        unfocusedBorderColor = Slate700,
                        focusedContainerColor = Slate950,
                        unfocusedContainerColor = Slate950
                    )
                )

                // زر حفظ التعديل في البند الحالي مباشرة
                Surface(
                    onClick = {
                        onSave(
                            cashNumber,
                            instapayAccount,
                            cashOwnerName,
                            paymentReminderTpl,
                            renewalConfirmationTpl,
                            paymentConfirmationTpl,
                            preRenewal48hTpl,
                            false,
                            "✅ تم حفظ التعديل في بند «${selectedType.titleAr}» بنجاح!"
                        )
                        savedBanner = "✅ تم حفظ التعديل في بند «${selectedType.titleAr}» بنجاح!"
                    },
                    color = Emerald600.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.2.dp, Emerald400),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("btn_save_current_item_template")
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
                            color = Emerald300
                        )
                    }
                }

                if (savedBanner.isNotBlank()) {
                    Text(
                        text = savedBanner,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        color = Emerald400
                    )
                }

                Text(
                    text = "الرموز المتاحة: {الاسم} • {الجيجات} • {المبلغ} • {ميعاد_التجديد} • {رقم_الكاش}",
                    fontSize = 10.sp,
                    color = Slate400
                )

                // Live Preview
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(12.dp))
                        .border(1.dp, Slate800, RoundedCornerShape(12.dp))
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "معاينة شكل الرسالة (${selectedType.titleAr}):",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Emerald400
                    )
                    Text(
                        text = previewText,
                        fontSize = 12.sp,
                        color = Emerald300,
                        lineHeight = 18.sp
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Button(
                        onClick = {
                            onSave(
                                cashNumber,
                                instapayAccount,
                                cashOwnerName,
                                paymentReminderTpl,
                                renewalConfirmationTpl,
                                paymentConfirmationTpl,
                                preRenewal48hTpl,
                                true,
                                null
                            )
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Amber500,
                            contentColor = Slate950
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("btn_save_msg_settings")
                    ) {
                        Text(
                            text = "حفظ جميع الإعدادات وإغلاق",
                            fontWeight = FontWeight.Black,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun UnpaidBroadcastModal(
    unpaidSubscribers: List<Subscriber>,
    lines: List<RouterLine>,
    settings: AppSettings,
    onDismiss: () -> Unit,
    onCopyPhone: (Subscriber) -> Unit,
    onTogglePaid: (Subscriber) -> Unit,
    onCopyUnpaidList: () -> Unit
) {
    val totalUnpaid = unpaidSubscribers.sumOf { it.unpaidAmount }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .heightIn(max = 640.dp)
                .border(1.dp, Slate700, RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            color = Slate900
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .background(Rose500.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.ContentCopy,
                                contentDescription = "قائمة المتأخرين",
                                tint = Rose400
                            )
                        }
                        Column {
                            Text(
                                text = "قائمة المشتركين المتأخرين عن الدفع",
                                fontWeight = FontWeight.Black,
                                fontSize = 15.sp,
                                color = Color.White
                            )
                            Text(
                                text = "نسخ رقم هاتف أي مشترك أو تأكيد السداد بنقرة واحدة",
                                fontSize = 11.sp,
                                color = Slate400
                            )
                        }
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("btn_close_unpaid_modal")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "إغلاق",
                            tint = Slate400
                        )
                    }
                }

                HorizontalDivider(color = Slate800)

                if (unpaidSubscribers.isEmpty()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "الجميع مسددون",
                            tint = Emerald400,
                            modifier = Modifier.size(44.dp)
                        )
                        Text(
                            text = "ممتاز! جميع المشتركين مسددين بالكامل",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = Color.White
                        )
                        Text(
                            text = "لا توجد أي مبالغ متأخرة حالياً.",
                            fontSize = 12.sp,
                            color = Slate400
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f, fill = false),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(unpaidSubscribers, key = { it.id }) { sub ->
                            val lineName = lines.find { it.id == sub.lineId }?.name ?: "خط"
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Slate950, RoundedCornerShape(12.dp))
                                    .border(1.dp, Rose500.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                                    .padding(10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .padding(end = 6.dp),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Text(
                                        text = if (sub.isPostponed) "⏳ ${sub.name}" else sub.name,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 13.sp,
                                        color = Color.White,
                                        maxLines = 1,
                                        softWrap = false,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    val displaySubNum = sub.effectiveSubscriptionNumber
                                    Text(
                                        text = if (displaySubNum.isNotBlank()) "رقم الاشتراك: $displaySubNum" else "لا يوجد رقم اشتراك",
                                        fontWeight = FontWeight.Black,
                                        fontSize = 11.sp,
                                        color = if (displaySubNum.isNotBlank()) Indigo300 else Slate400,
                                        maxLines = 1,
                                        softWrap = false,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = if (sub.extraPrice > 0) {
                                            "المطلوب (الإضافية): ${sub.unpaidAmount} ج.م • ${sub.totalQuota} GB • $lineName"
                                        } else {
                                            "المبلغ: ${sub.unpaidAmount} ج.م • ${sub.quota} GB • $lineName • يوم ${sub.renewalDay}"
                                        },
                                        fontSize = 10.sp,
                                        color = Rose300,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        softWrap = false,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    val effLineDay = lines.find { it.id == sub.lineId }?.renewalDay ?: sub.renewalDay
                                    val overdueDurationText = sub.formatOverdueDurationAr(effectiveRenewalDay = effLineDay)
                                    val isMultiMonth = sub.effectiveOverdueMonths() >= 2
                                    Surface(
                                        color = (if (isMultiMonth) Rose500 else Amber500).copy(alpha = 0.16f),
                                        shape = RoundedCornerShape(6.dp),
                                        border = BorderStroke(
                                            1.dp,
                                            (if (isMultiMonth) Rose400 else Amber400).copy(alpha = 0.55f)
                                        ),
                                        modifier = Modifier.testTag("modal_unpaid_overdue_badge_${sub.id}")
                                    ) {
                                        Text(
                                            text = "⏳ $overdueDurationText" +
                                                if (isMultiMonth) " • تراكمي ~${formatNum(sub.accumulatedOverdueEstimate())} ج" else "",
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Black,
                                            color = if (isMultiMonth) Rose300 else Amber300,
                                            maxLines = 1,
                                            softWrap = false,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                    if (sub.notes.isNotBlank()) {
                                        Text(
                                            text = "📝 ${sub.notes}",
                                            fontSize = 9.sp,
                                            color = Gold300,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            softWrap = false,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Button(
                                        onClick = { onCopyPhone(sub) },
                                        colors = ButtonDefaults.buttonColors(containerColor = Cyan600),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.testTag("btn_unpaid_copy_phone_${sub.id}")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.ContentCopy,
                                            contentDescription = "نسخ الرقم",
                                            tint = Color.White,
                                            modifier = Modifier.size(13.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = "نسخ الرقم",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = Color.White,
                                            maxLines = 1,
                                            softWrap = false
                                        )
                                    }
                                    OutlinedButton(
                                        onClick = { onTogglePaid(sub) },
                                        shape = RoundedCornerShape(10.dp),
                                        border = BorderStroke(1.dp, Slate700),
                                        modifier = Modifier.testTag("btn_unpaid_mark_paid_${sub.id}")
                                    ) {
                                        Text(
                                            text = "سدد ✓",
                                            fontSize = 11.sp,
                                            color = Slate300,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            softWrap = false
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                HorizontalDivider(color = Slate800)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "إجمالي المتأخرات: ${formatNum(totalUnpaid)} ج.م (${unpaidSubscribers.size} مشترك)",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Rose400
                    )
                    OutlinedButton(
                        onClick = onCopyUnpaidList,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, Slate700),
                        modifier = Modifier.testTag("btn_modal_copy_unpaid")
                    ) {
                        Icon(
                            imageVector = Icons.Default.ContentCopy,
                            contentDescription = "نسخ كشف الأسماء",
                            tint = Slate300,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("نسخ كشف الأسماء", fontSize = 11.sp, color = Slate300)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SubscriberFormModal(
    editingSubscriber: Subscriber?,
    lines: List<RouterLine>,
    onDismiss: () -> Unit,
    onSave: (String?, String, String, String, String, Int, Int, Int, Boolean, String, Boolean, String, String, Boolean, Int, Int?, List<Long>?) -> Unit
) {
    val context = LocalContext.current
    var name by remember(editingSubscriber) { mutableStateOf(editingSubscriber?.name ?: "") }
    var subscriptionNumber by remember(editingSubscriber) {
        mutableStateOf(
            editingSubscriber?.let { it.subscriptionNumber.ifBlank { it.phone } } ?: ""
        )
    }
    var phone by remember(editingSubscriber) { mutableStateOf(editingSubscriber?.phone ?: "") }
    var selectedLineId by remember(editingSubscriber, lines) {
        mutableStateOf(editingSubscriber?.lineId ?: lines.firstOrNull()?.id ?: "l1")
    }
    var quotaText by remember(editingSubscriber) {
        mutableStateOf((editingSubscriber?.quota ?: 30).toString())
    }
    var priceText by remember(editingSubscriber) {
        val defaultPrice = editingSubscriber?.price
            ?: WePackageCatalog.getAutoPriceForQuota(editingSubscriber?.quota ?: 30)
            ?: 340
        mutableStateOf(defaultPrice.toString())
    }
    var quotaCategory by remember(editingSubscriber) {
        mutableStateOf(editingSubscriber?.quotaCategory?.ifBlank { "${editingSubscriber?.quota ?: 30} جيجا" } ?: "30 جيجا")
    }
    var renewalDay by remember(editingSubscriber) {
        mutableIntStateOf(editingSubscriber?.renewalDay ?: 1)
    }
    var paid by remember(editingSubscriber) {
        mutableStateOf(editingSubscriber?.paid ?: false)
    }
    var overdueMonthsInput by remember(editingSubscriber) {
        mutableIntStateOf((editingSubscriber?.overdueMonthsCount ?: 1).coerceAtLeast(1))
    }
    var isPaidForNextMonth by remember(editingSubscriber) {
        mutableStateOf(editingSubscriber?.isPreRenewed ?: false)
    }
    var nextMonthAdvanceText by remember(editingSubscriber) {
        mutableStateOf(
            if ((editingSubscriber?.preRenewedAmount ?: 0) > 0) {
                editingSubscriber!!.preRenewedAmount.toString()
            } else {
                (editingSubscriber?.totalPrice ?: 340).toString()
            }
        )
    }
    var notes by remember(editingSubscriber) { mutableStateOf(editingSubscriber?.notes ?: "") }
    var reminderEnabled by remember(editingSubscriber) {
        mutableStateOf(editingSubscriber?.reminderEnabled ?: false)
    }
    var labelColor by remember(editingSubscriber) {
        mutableStateOf(editingSubscriber?.labelColor ?: "none")
    }
    var paymentHistoryList by remember(editingSubscriber) {
        mutableStateOf(editingSubscriber?.paymentHistory ?: emptyList())
    }
    var lineDropdownExpanded by remember { mutableStateOf(false) }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            reminderEnabled = true
            Toast.makeText(
                context,
                "تم تفعيل صلاحية الإشعارات وجدولة التذكير بنجاح 🔔",
                Toast.LENGTH_SHORT
            ).show()
        } else {
            reminderEnabled = false
            Toast.makeText(
                context,
                "يرجى السماح بصلاحية الإشعارات لإرسال تنبيه التجديد قبل 48 ساعة",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    val nextReminderMillis = remember(renewalDay) {
        ReminderScheduler.calculateNext48hReminderTimeMillis(renewalDay)
    }
    val nextReminderFormatted = remember(nextReminderMillis) {
        ReminderScheduler.formatReminderDateArabic(nextReminderMillis)
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.98f)
                .heightIn(max = 700.dp)
                .border(1.dp, BankingHairline, RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp, bottomStart = 20.dp, bottomEnd = 20.dp)),
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp, bottomStart = 20.dp, bottomEnd = 20.dp),
            color = Slate900
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .width(42.dp)
                            .height(4.dp)
                            .background(Gold400.copy(alpha = 0.45f), RoundedCornerShape(50))
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (editingSubscriber != null) {
                            "تعديل بيانات: ${editingSubscriber.name}"
                        } else {
                            "إضافة مشترك جديد"
                        },
                        fontWeight = FontWeight.Black,
                        fontSize = 16.sp,
                        color = Color.White
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "إغلاق",
                            tint = Slate400
                        )
                    }
                }

                HorizontalDivider(color = Slate800)

                Text("اسم المشترك:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Slate300)
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    placeholder = { Text("مثال: أحمد علي", fontSize = 12.sp, color = Slate400) },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_sub_name")
                )

                Text("رقم الاشتراك:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Slate300)
                OutlinedTextField(
                    value = subscriptionNumber,
                    onValueChange = { subscriptionNumber = it },
                    placeholder = { Text("مثال: 015xxxxxxxx", fontSize = 12.sp, color = Slate400) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_sub_subscription_number")
                )

                Text("رقم التواصل (اتصال / واتساب):", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Slate300)
                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    placeholder = { Text("01xxxxxxxxx", fontSize = 12.sp, color = Slate400) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_sub_phone")
                )

                Text("الخط / الراوتر:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Slate300)
                val selectedLine = lines.find { it.id == selectedLineId }
                ExposedDropdownMenuBox(
                    expanded = lineDropdownExpanded,
                    onExpandedChange = { lineDropdownExpanded = !lineDropdownExpanded }
                ) {
                    OutlinedTextField(
                        value = selectedLine?.let { "${it.name} (${it.quota} GB)" } ?: "",
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = lineDropdownExpanded)
                        },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                            .testTag("select_sub_line")
                    )
                    ExposedDropdownMenu(
                        expanded = lineDropdownExpanded,
                        onDismissRequest = { lineDropdownExpanded = false }
                    ) {
                        lines.forEach { line ->
                            DropdownMenuItem(
                                text = { Text("${line.name} (${line.quota} GB)") },
                                onClick = {
                                    selectedLineId = line.id
                                    lineDropdownExpanded = false
                                }
                            )
                        }
                    }
                }

                val parsedQuotaVal = quotaText.trim().toIntOrNull()
                val matchedWePackage = remember(parsedQuotaVal) {
                    parsedQuotaVal?.let { WePackageCatalog.findByQuota(it) }
                }
                val isPriceManuallyModified = matchedWePackage != null &&
                    priceText.trim().toIntOrNull() != matchedWePackage.priceEgp

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("سعة الباقة (جيجا):", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Slate300)
                        OutlinedTextField(
                            value = quotaText,
                            onValueChange = { newQuotaRaw ->
                                val cleanQuota = newQuotaRaw.filter { ch -> ch.isDigit() }
                                quotaText = cleanQuota
                                val q = cleanQuota.toIntOrNull()
                                if (q != null) {
                                    if (quotaCategory.isBlank() || quotaCategory.endsWith("جيجا")) {
                                        quotaCategory = "$q جيجا"
                                    }
                                    val autoPrice = WePackageCatalog.getAutoPriceForQuota(q)
                                    if (autoPrice != null) {
                                        priceText = autoPrice.toString()
                                        if (isPaidForNextMonth) {
                                            nextMonthAdvanceText = autoPrice.toString()
                                        }
                                    }
                                }
                            },
                            placeholder = { Text("مثال: 10، 20، 30...", fontSize = 11.sp, color = Slate400) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_sub_quota")
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("المبلغ المطلوب (ج.م):", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Slate300)
                            Text(
                                text = if (isPriceManuallyModified) "✎ معدل يدوياً" else "قابل للتعديل ✎",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Black,
                                color = if (isPriceManuallyModified) Amber300 else Cyan300
                            )
                        }
                        OutlinedTextField(
                            value = priceText,
                            onValueChange = { newPriceRaw ->
                                val cleanPrice = newPriceRaw.filter { ch -> ch.isDigit() }
                                priceText = cleanPrice
                            },
                            placeholder = { Text("يتحدد تلقائياً أو عدّله", fontSize = 11.sp, color = Slate400) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_sub_price")
                        )
                    }
                }

                if (matchedWePackage != null) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                if (isPriceManuallyModified) Amber500.copy(alpha = 0.12f) else Emerald600.copy(alpha = 0.14f),
                                RoundedCornerShape(10.dp)
                            )
                            .border(
                                1.dp,
                                if (isPriceManuallyModified) Amber400.copy(alpha = 0.5f) else Emerald400.copy(alpha = 0.45f),
                                RoundedCornerShape(10.dp)
                            )
                            .padding(horizontal = 10.dp, vertical = 7.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isPriceManuallyModified) {
                                    "✎ باقة ${matchedWePackage.quotaGb} جيجا • السعر الرسمي ${matchedWePackage.priceEgp} ج (تم تعديله إلى ${priceText.ifBlank { "0" }} ج)"
                                } else {
                                    "✓ تم إدخال سعر باقة ${matchedWePackage.quotaGb} جيجا تلقائياً: ${matchedWePackage.priceEgp} ج.م (يمكنك تعديله)"
                                },
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                color = if (isPriceManuallyModified) Amber300 else Emerald300
                            )
                            Text(
                                text = "📞 ${matchedWePackage.networkDescAr} • التفعيل يوم 1 أو يوم 16",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate300
                            )
                        }
                        if (isPriceManuallyModified) {
                            Surface(
                                onClick = {
                                    priceText = matchedWePackage.priceEgp.toString()
                                },
                                color = Amber500.copy(alpha = 0.25f),
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, Amber400),
                                modifier = Modifier.testTag("btn_reset_auto_we_price")
                            ) {
                                Text(
                                    text = "سعر الباقة (${matchedWePackage.priceEgp}ج)",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Amber300,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }

                // كتالوج باقات وي (WE) الرسمية من الصورة (اختيار سريع للجيجا والسعر التلقائي مع قابلية تعديل السعر)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(12.dp))
                        .border(1.dp, Indigo500.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                        .padding(10.dp)
                        .testTag("we_packages_catalog_card"),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "📦 باقات وي (WE) بالجيجات والأسعار التلقائية:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black,
                            color = Cyan300
                        )
                        Text(
                            text = "يوم 1 أو 16",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = Gold300
                        )
                    }

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        WePackageCatalog.packages.forEach { pkg ->
                            val isSelected = parsedQuotaVal == pkg.quotaGb
                            Surface(
                                onClick = {
                                    quotaText = pkg.quotaGb.toString()
                                    priceText = pkg.priceEgp.toString()
                                    quotaCategory = "${pkg.quotaGb} جيجا"
                                    if (isPaidForNextMonth) {
                                        nextMonthAdvanceText = pkg.priceEgp.toString()
                                    }
                                },
                                color = if (isSelected) Indigo600.copy(alpha = 0.35f) else Slate900,
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(
                                    width = if (isSelected) 1.5.dp else 1.dp,
                                    color = if (isSelected) Cyan400 else Slate800
                                ),
                                modifier = Modifier.testTag("we_pkg_chip_${pkg.quotaGb}")
                            ) {
                                Column(
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "${pkg.quotaGb} جيجا نت",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Black,
                                        color = if (isSelected) Color.White else Slate300
                                    )
                                    Text(
                                        text = "${pkg.priceEgp} ج.م",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Black,
                                        color = if (isSelected) Gold300 else Amber300
                                    )
                                    Text(
                                        text = "${pkg.minutesAndSms} د/رسالة",
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Slate400
                                    )
                                }
                            }
                        }
                    }

                    // فئة الباقة المخصصة للفلترة السريعة
                    OutlinedTextField(
                        value = quotaCategory,
                        onValueChange = { quotaCategory = it },
                        placeholder = { Text("تصنيف الباقة (مثال: 30 جيجا، باقة خاصة)", fontSize = 11.sp, color = Slate400) },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_sub_quota_category")
                    )
                }

                val effectiveModalDay = selectedLine?.renewalDay ?: renewalDay
                val liveSubSchedule = remember(effectiveModalDay) {
                    ReminderScheduler.calculateRealTimeRenewalSchedule(effectiveModalDay)
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "ميعاد التجديد في الشهر (متزامن مع التاريخ الفعلي):",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Slate300
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        listOf(1, 10, 16, 20, 25).forEach { dayOption ->
                            Button(
                                onClick = { renewalDay = dayOption },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (renewalDay == dayOption) Indigo600 else Slate800
                                ),
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 6.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("يوم $dayOption", fontSize = 10.sp, maxLines = 1, softWrap = false)
                            }
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Slate950, RoundedCornerShape(12.dp))
                            .border(1.dp, Cyan400.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "🕒 التجديد القادم: ${liveSubSchedule.nextRenewalDateAr}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                color = Cyan300,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${liveSubSchedule.countdownLabelAr} • التذكير قبل 48س: ${liveSubSchedule.next48hReminderDateAr}",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            OutlinedButton(
                                onClick = { if (renewalDay > 1) renewalDay -= 1 },
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, Slate700),
                                contentPadding = PaddingValues(0.dp),
                                modifier = Modifier.size(32.dp)
                            ) {
                                Text("-", fontWeight = FontWeight.Black, color = Color.White)
                            }
                            Text(
                                text = "يوم $renewalDay",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                color = Gold300,
                                modifier = Modifier.padding(horizontal = 4.dp)
                            )
                            OutlinedButton(
                                onClick = { if (renewalDay < 31) renewalDay += 1 },
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, Slate700),
                                contentPadding = PaddingValues(0.dp),
                                modifier = Modifier.size(32.dp)
                            ) {
                                Text("+", fontWeight = FontWeight.Black, color = Color.White)
                            }
                        }
                    }

                    Text("حالة السداد:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Slate300)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Button(
                            onClick = {
                                paid = true
                                isPaidForNextMonth = false
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (paid && !isPaidForNextMonth) Emerald600 else Slate800
                            ),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("مدفوع ✅", fontSize = 11.sp, maxLines = 1, softWrap = false)
                        }
                        Button(
                            onClick = {
                                paid = false
                                isPaidForNextMonth = false
                                overdueMonthsInput = 1
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (!paid && !isPaidForNextMonth && overdueMonthsInput == 1) Rose600 else Slate800
                            ),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("متبقي ❌", fontSize = 11.sp, maxLines = 1, softWrap = false)
                        }
                    }

                    // أيقونة وزر مخصص: متأخر الشهر اللي فات ولم يدفع الشهر ده (متأخر شهرين 🚨)
                    val isTwoMonthsActive = !paid && !isPaidForNextMonth && overdueMonthsInput >= 2
                    Surface(
                        onClick = {
                            if (isTwoMonthsActive) {
                                overdueMonthsInput = 1
                            } else {
                                paid = false
                                isPaidForNextMonth = false
                                overdueMonthsInput = 2
                            }
                        },
                        color = if (isTwoMonthsActive) Rose600.copy(alpha = 0.28f) else Slate950,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(
                            width = if (isTwoMonthsActive) 1.5.dp else 1.dp,
                            color = if (isTwoMonthsActive) Rose400 else Slate800
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("btn_modal_two_months_overdue")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 8.dp),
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
                                        .size(32.dp)
                                        .background(
                                            if (isTwoMonthsActive) Rose500.copy(alpha = 0.3f) else Slate800,
                                            RoundedCornerShape(9.dp)
                                        )
                                        .border(
                                            1.dp,
                                            if (isTwoMonthsActive) Rose400 else Slate700,
                                            RoundedCornerShape(9.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Warning,
                                        contentDescription = "متأخر شهرين",
                                        tint = if (isTwoMonthsActive) Rose300 else Amber300,
                                        modifier = Modifier.size(17.dp)
                                    )
                                }
                                Column {
                                    Text(
                                        text = "🚨 متأخر شهرين (الشهر اللي فات + الشهر ده)",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Black,
                                        color = if (isTwoMonthsActive) Rose300 else Color.White
                                    )
                                    Text(
                                        text = if (isTwoMonthsActive) {
                                            "✓ محدد كمتأخر عن الشهر السابق ولم يسدد الشهر الحالي"
                                        } else {
                                            "اضغط لتحديد المشترك كمتأخر الشهر السابق + لم يدفع الشهر الحالي"
                                        },
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isTwoMonthsActive) Amber300 else Slate400
                                    )
                                }
                            }
                            Surface(
                                color = if (isTwoMonthsActive) Rose600 else Slate800,
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, if (isTwoMonthsActive) Rose400 else Slate700)
                            ) {
                                Text(
                                    text = if (isTwoMonthsActive) "مفعّل ✓" else "تحديد",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Black,
                                    color = if (isTwoMonthsActive) Color.White else Slate300,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }

                    if (!paid && !isPaidForNextMonth) {
                        val unitPrice = priceText.toIntOrNull() ?: (editingSubscriber?.totalPrice ?: 310)
                        val delayLabel = when (overdueMonthsInput) {
                            1 -> "متأخر لمدة شهر"
                            2 -> "متأخر لمدة شهرين"
                            else -> "متأخر لمدة $overdueMonthsInput شهور"
                        }
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Rose500.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                                .border(1.dp, Rose400.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
                                .padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "⏳ $delayLabel",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Rose300
                                )
                                Text(
                                    text = "تراكمي: ~${formatNum(unitPrice * overdueMonthsInput)} ج.م",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Amber300
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                listOf(1 to "شهر", 2 to "شهرين", 3 to "3 شهور").forEach { (mVal, mTxt) ->
                                    Surface(
                                        onClick = { overdueMonthsInput = mVal },
                                        color = if (overdueMonthsInput == mVal) Rose600 else Slate900,
                                        shape = RoundedCornerShape(8.dp),
                                        border = BorderStroke(1.dp, if (overdueMonthsInput == mVal) Rose400 else Slate700),
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("btn_overdue_months_$mVal")
                                    ) {
                                        Text(
                                            text = mTxt,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Black,
                                            color = Color.White,
                                            textAlign = TextAlign.Center,
                                            modifier = Modifier.padding(vertical = 6.dp)
                                        )
                                    }
                                }
                                Surface(
                                    onClick = { overdueMonthsInput = (overdueMonthsInput + 1).coerceAtMost(24) },
                                    color = Slate800,
                                    shape = RoundedCornerShape(8.dp),
                                    border = BorderStroke(1.dp, Amber400.copy(alpha = 0.5f)),
                                    modifier = Modifier.testTag("btn_overdue_months_plus")
                                ) {
                                    Text(
                                        text = "+1 شهر",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Black,
                                        color = Amber300,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // خيار "دفع الشهر الجديد 💰🚀" (يتيح تسجيل دفعة مالية مسبقة مع تحديث حالة المشترك وحسابات الأرباح تلقائياً)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            if (isPaidForNextMonth) Emerald600.copy(alpha = 0.18f) else Slate950,
                            RoundedCornerShape(14.dp)
                        )
                        .border(
                            width = if (isPaidForNextMonth) 1.5.dp else 1.dp,
                            color = if (isPaidForNextMonth) Cyan400 else Slate800,
                            shape = RoundedCornerShape(14.dp)
                        )
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        onClick = {
                            isPaidForNextMonth = !isPaidForNextMonth
                            if (isPaidForNextMonth) {
                                paid = true
                                if (nextMonthAdvanceText.isBlank() || (nextMonthAdvanceText.toIntOrNull() ?: 0) <= 0) {
                                    nextMonthAdvanceText = priceText.ifBlank { "310" }
                                }
                            }
                        },
                        color = Color.Transparent,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("btn_toggle_paid_next_month_modal")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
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
                                        .size(34.dp)
                                        .background(
                                            if (isPaidForNextMonth) Cyan500.copy(alpha = 0.25f) else Slate800,
                                            RoundedCornerShape(9.dp)
                                        )
                                        .border(
                                            1.dp,
                                            if (isPaidForNextMonth) Cyan400 else Slate700,
                                            RoundedCornerShape(9.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("💰", fontSize = 15.sp)
                                }
                                Column {
                                    Text(
                                        text = "دفع الشهر الجديد 🚀",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Black,
                                        color = if (isPaidForNextMonth) Cyan300 else Color.White,
                                        maxLines = 1,
                                        softWrap = false
                                    )
                                    Text(
                                        text = if (isPaidForNextMonth) {
                                            "✓ تم تحديث الحالة تلقائياً وإضافة دفعة الشهر القادم لحسابات الأرباح"
                                        } else {
                                            "تسجيل دفعة مالية مسبقة للشهر القادم وإضافتها لحسابات الأرباح"
                                        },
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isPaidForNextMonth) Emerald300 else Slate400,
                                        maxLines = 1,
                                        softWrap = false,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }

                            Surface(
                                color = if (isPaidForNextMonth) Emerald600 else Slate800,
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, if (isPaidForNextMonth) Emerald400 else Slate700)
                            ) {
                                Text(
                                    text = if (isPaidForNextMonth) "مفعّل ✓" else "تفعيل",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Black,
                                    color = if (isPaidForNextMonth) Color.White else Slate300,
                                    maxLines = 1,
                                    softWrap = false,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }

                    if (isPaidForNextMonth) {
                        HorizontalDivider(color = Cyan500.copy(alpha = 0.3f))
                        Text(
                            text = "قيمة الدفعة المالية المسبقة للشهر الجديد (ج.م):",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            color = Cyan300
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = nextMonthAdvanceText,
                                onValueChange = { input ->
                                    nextMonthAdvanceText = input.filter { it.isDigit() }
                                },
                                placeholder = { Text(priceText.ifBlank { "310" }, fontSize = 12.sp, color = Slate400) },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("input_sub_next_month_advance_amount")
                            )
                            Surface(
                                onClick = {
                                    nextMonthAdvanceText = priceText.ifBlank { "310" }
                                },
                                color = Cyan500.copy(alpha = 0.22f),
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, Cyan400)
                            ) {
                                Text(
                                    text = "نفس الباقة (${priceText.ifBlank { "310" }} ج)",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Cyan300,
                                    maxLines = 1,
                                    softWrap = false,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)
                                )
                            }
                        }
                    }
                }

                // سجل التحصيل (عرض تواريخ السداد السابقة المحفوظة في بيانات المشترك)
                if (editingSubscriber != null || paymentHistoryList.isNotEmpty()) {
                    val numericFmt = remember { SimpleDateFormat("yyyy/MM/dd  •  hh:mm a", Locale.US) }
                    val arabicDayFmt = remember { SimpleDateFormat("EEEE، d MMMM yyyy", Locale("ar")) }
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Slate950, RoundedCornerShape(14.dp))
                            .border(
                                width = 1.dp,
                                color = if (paymentHistoryList.isNotEmpty()) {
                                    Emerald400.copy(alpha = 0.45f)
                                } else {
                                    Slate800
                                },
                                shape = RoundedCornerShape(14.dp)
                            )
                            .padding(12.dp)
                            .testTag("subscriber_payment_history_card"),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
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
                                        .size(34.dp)
                                        .background(
                                            Emerald600.copy(alpha = 0.22f),
                                            RoundedCornerShape(9.dp)
                                        )
                                        .border(
                                            1.dp,
                                            Emerald400.copy(alpha = 0.55f),
                                            RoundedCornerShape(9.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.History,
                                        contentDescription = "سجل التحصيل",
                                        tint = Emerald300,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                                Column {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = "سجل التحصيل",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Black,
                                            color = Color.White
                                        )
                                        Surface(
                                            color = if (paymentHistoryList.isNotEmpty()) {
                                                Emerald600.copy(alpha = 0.28f)
                                            } else {
                                                Slate800
                                            },
                                            shape = RoundedCornerShape(6.dp),
                                            border = BorderStroke(
                                                1.dp,
                                                if (paymentHistoryList.isNotEmpty()) Emerald400.copy(alpha = 0.6f) else Slate700
                                            )
                                        ) {
                                            Text(
                                                text = if (paymentHistoryList.isNotEmpty()) {
                                                    "${paymentHistoryList.size} دفعة"
                                                } else {
                                                    "فارغ"
                                                },
                                                fontSize = 9.sp,
                                                fontWeight = FontWeight.Black,
                                                color = if (paymentHistoryList.isNotEmpty()) Emerald300 else Slate400,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = "تواريخ السداد السابقة المحفوظة للمشترك",
                                        fontSize = 10.sp,
                                        color = Slate400
                                    )
                                }
                            }

                            Surface(
                                onClick = {
                                    val nowTs = System.currentTimeMillis()
                                    paymentHistoryList = (listOf(nowTs) + paymentHistoryList).take(18)
                                },
                                color = Emerald600.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, Emerald400.copy(alpha = 0.6f)),
                                modifier = Modifier.testTag("btn_add_payment_history_entry")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = "تسجيل سداد بتاريخ اليوم",
                                        tint = Emerald300,
                                        modifier = Modifier.size(13.dp)
                                    )
                                    Text(
                                        text = "تسجيل اليوم",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Black,
                                        color = Emerald300
                                    )
                                }
                            }
                        }

                        if (paymentHistoryList.isEmpty()) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Slate900, RoundedCornerShape(10.dp))
                                    .border(1.dp, Slate800, RoundedCornerShape(10.dp))
                                    .padding(horizontal = 10.dp, vertical = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "لا توجد تواريخ سداد مسجلة مسبقاً — تُحفظ التواريخ تلقائياً عند تأكيد السداد",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate400,
                                    textAlign = TextAlign.Center
                                )
                            }
                        } else {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                paymentHistoryList.forEachIndexed { idx, ts ->
                                    val dateObj = Date(ts)
                                    val numericLabel = numericFmt.format(dateObj)
                                    val arabicLabel = arabicDayFmt.format(dateObj)
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(
                                                if (idx == 0) Emerald950.copy(alpha = 0.65f) else Slate900,
                                                RoundedCornerShape(10.dp)
                                            )
                                            .border(
                                                1.dp,
                                                if (idx == 0) Emerald400.copy(alpha = 0.45f) else Slate800,
                                                RoundedCornerShape(10.dp)
                                            )
                                            .padding(start = 10.dp, end = 4.dp, top = 6.dp, bottom = 6.dp),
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
                                                    .size(24.dp)
                                                    .background(
                                                        if (idx == 0) Emerald600.copy(alpha = 0.35f) else Slate800,
                                                        CircleShape
                                                    ),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(
                                                    text = "${idx + 1}",
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Black,
                                                    color = if (idx == 0) Emerald300 else Slate300
                                                )
                                            }
                                            Column {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                                ) {
                                                    Text(
                                                        text = numericLabel,
                                                        fontSize = 11.sp,
                                                        fontWeight = FontWeight.Black,
                                                        color = Color.White
                                                    )
                                                    if (idx == 0) {
                                                        Surface(
                                                            color = Emerald600.copy(alpha = 0.35f),
                                                            shape = RoundedCornerShape(4.dp)
                                                        ) {
                                                            Text(
                                                                text = "الأحدث",
                                                                fontSize = 8.sp,
                                                                fontWeight = FontWeight.Black,
                                                                color = Emerald300,
                                                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                                            )
                                                        }
                                                    }
                                                }
                                                Text(
                                                    text = arabicLabel,
                                                    fontSize = 9.sp,
                                                    color = Slate400
                                                )
                                            }
                                        }

                                        IconButton(
                                            onClick = {
                                                paymentHistoryList = paymentHistoryList.filterIndexed { itemIdx, _ -> itemIdx != idx }
                                            },
                                            modifier = Modifier.size(32.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Close,
                                                contentDescription = "حذف تاريخ السداد",
                                                tint = Slate400,
                                                modifier = Modifier.size(14.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Color Label Picker (تصنيف المشترك باللون حسب الباقة أو الأولوية)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(14.dp))
                        .border(1.dp, Slate800, RoundedCornerShape(14.dp))
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "تصنيف المشترك باللون (Label - نوع الباقة أو الأولوية):",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black,
                        color = Slate300
                    )
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        SubscriberLabels.options.forEach { option ->
                            val isSelected = labelColor == option.id
                            val optColor = Color(option.hexColor)
                            Surface(
                                onClick = { labelColor = option.id },
                                color = if (isSelected) optColor.copy(alpha = 0.25f) else Slate900,
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(
                                    width = if (isSelected) 1.5.dp else 1.dp,
                                    color = if (isSelected) optColor else Slate800
                                ),
                                modifier = Modifier.testTag("select_sub_label_${option.id}")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(10.dp)
                                            .background(optColor, CircleShape)
                                    )
                                    Text(
                                        text = option.title,
                                        fontSize = 11.sp,
                                        fontWeight = if (isSelected) FontWeight.Black else FontWeight.Bold,
                                        color = if (isSelected) Color.White else Slate300
                                    )
                                }
                            }
                        }
                    }
                }

                Text("ملاحظات إضافية (اختياري):", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Slate300)
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    placeholder = { Text("مثلاً: هيطلع الشهر الجاي / راوتر دارك", fontSize = 12.sp, color = Slate400) },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_sub_notes")
                )

                // 48-Hour Local Notification Reminder Section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            if (reminderEnabled) Amber500.copy(alpha = 0.12f) else Slate950,
                            RoundedCornerShape(14.dp)
                        )
                        .border(
                            1.dp,
                            if (reminderEnabled) Amber400.copy(alpha = 0.6f) else Slate800,
                            RoundedCornerShape(14.dp)
                        )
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
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .background(
                                        if (reminderEnabled) Amber500.copy(alpha = 0.25f) else Slate800,
                                        RoundedCornerShape(10.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.NotificationsActive,
                                    contentDescription = "جدولة تذكير",
                                    tint = if (reminderEnabled) Amber400 else Slate400,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Column {
                                Text(
                                    text = "جدولة تذكير قبل التجديد بـ 48 ساعة",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Black,
                                    color = if (reminderEnabled) Amber300 else Color.White
                                )
                                Text(
                                    text = "إشعار دفع محلي لتنبيهك بموعد تحصيل وتجديد المشترك",
                                    fontSize = 10.sp,
                                    color = Slate400
                                )
                            }
                        }

                        Switch(
                            checked = reminderEnabled,
                            onCheckedChange = { checked ->
                                if (checked) {
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                        ContextCompat.checkSelfPermission(
                                            context,
                                            Manifest.permission.POST_NOTIFICATIONS
                                        ) != PackageManager.PERMISSION_GRANTED
                                    ) {
                                        notificationPermissionLauncher.launch(
                                            Manifest.permission.POST_NOTIFICATIONS
                                        )
                                    } else {
                                        reminderEnabled = true
                                    }
                                } else {
                                    reminderEnabled = false
                                }
                            },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.White,
                                checkedTrackColor = Amber500,
                                uncheckedThumbColor = Slate400,
                                uncheckedTrackColor = Slate800
                            ),
                            modifier = Modifier.testTag("switch_sub_reminder_48h")
                        )
                    }

                    if (reminderEnabled) {
                        HorizontalDivider(color = Amber500.copy(alpha = 0.25f))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "موعد الإشعار القادم (قبل يوم $renewalDay بـ 48 ساعة):",
                                    fontSize = 10.sp,
                                    color = Slate300,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "📅 $nextReminderFormatted",
                                    fontSize = 11.sp,
                                    color = Amber300,
                                    fontWeight = FontWeight.Black
                                )
                            }
                            OutlinedButton(
                                onClick = {
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                        ContextCompat.checkSelfPermission(
                                            context,
                                            Manifest.permission.POST_NOTIFICATIONS
                                        ) != PackageManager.PERMISSION_GRANTED
                                    ) {
                                        notificationPermissionLauncher.launch(
                                            Manifest.permission.POST_NOTIFICATIONS
                                        )
                                    } else {
                                        ReminderScheduler.sendImmediateTestNotification(
                                            context = context,
                                            name = name.ifBlank { "مشترك تجريبي" },
                                            quota = quotaText.toIntOrNull() ?: 30,
                                            price = priceText.toIntOrNull() ?: 310,
                                            renewalDay = renewalDay
                                        )
                                        Toast.makeText(
                                            context,
                                            "تم إرسال إشعار تجريبي الآن! تحقق من شريط الإشعارات بالأعلى 🔔",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                },
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, Amber400.copy(alpha = 0.6f)),
                                modifier = Modifier.testTag("btn_test_reminder_now")
                            ) {
                                Text(
                                    text = "🔔 تجربة الإشعار الآن",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Amber300
                                )
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, Slate700)
                    ) {
                        Text("إلغاء", color = Slate300)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            val resolvedPrice = priceText.toIntOrNull() ?: 310
                            val resolvedAdvance = if (isPaidForNextMonth) {
                                (nextMonthAdvanceText.toIntOrNull()?.takeIf { it > 0 }) ?: resolvedPrice
                            } else 0
                            onSave(
                                editingSubscriber?.id,
                                name,
                                subscriptionNumber,
                                phone,
                                selectedLineId,
                                quotaText.toIntOrNull() ?: 30,
                                resolvedPrice,
                                renewalDay,
                                if (isPaidForNextMonth) true else paid,
                                notes,
                                reminderEnabled,
                                labelColor,
                                quotaCategory,
                                isPaidForNextMonth,
                                resolvedAdvance,
                                if (isPaidForNextMonth || paid) 0 else overdueMonthsInput,
                                paymentHistoryList
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Indigo600),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("btn_save_subscriber")
                    ) {
                        Text("حفظ المشترك", fontWeight = FontWeight.Black)
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LineFormModal(
    editingLine: RouterLine?,
    subscribers: List<Subscriber>,
    packageGroups: List<PackageGroup>,
    onDismiss: () -> Unit,
    onSave: (String?, String, Int, Int, Int, String) -> Unit,
    onDeleteLine: (RouterLine) -> Unit
) {
    var name by remember(editingLine) { mutableStateOf(editingLine?.name ?: "") }
    var quotaText by remember(editingLine) {
        mutableStateOf((editingLine?.quota ?: 140).toString())
    }
    var costText by remember(editingLine) {
        mutableStateOf((editingLine?.cost ?: 1500).toString())
    }
    var renewalDay by remember(editingLine) {
        mutableIntStateOf(editingLine?.renewalDay ?: 1)
    }
    var selectedPackageGroupId by remember(editingLine, packageGroups) {
        mutableStateOf(editingLine?.packageGroupId ?: packageGroups.firstOrNull()?.id ?: "pg_home")
    }

    val lineSubs = remember(editingLine, subscribers) {
        if (editingLine != null) subscribers.filter { it.lineId == editingLine.id } else emptyList()
    }
    val subsQuota = lineSubs.sumOf { it.totalQuota }
    val subsRevenue = lineSubs.sumOf { it.totalPrice }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.98f)
                .heightIn(max = 700.dp)
                .border(1.dp, BankingHairline, RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp, bottomStart = 20.dp, bottomEnd = 20.dp)),
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp, bottomStart = 20.dp, bottomEnd = 20.dp),
            color = Slate900
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .width(42.dp)
                            .height(4.dp)
                            .background(Gold400.copy(alpha = 0.45f), RoundedCornerShape(50))
                    )
                }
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
                                .size(34.dp)
                                .background(Indigo500.copy(alpha = 0.2f), RoundedCornerShape(10.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Router,
                                contentDescription = "الراوتر",
                                tint = Indigo400
                            )
                        }
                        Column {
                            Text(
                                text = if (editingLine != null) {
                                    "تعديل سعة وسعر: ${editingLine.name}"
                                } else {
                                    "إضافة خط راوتر أساسي جديد"
                                },
                                fontWeight = FontWeight.Black,
                                fontSize = 15.sp,
                                color = Color.White
                            )
                            Text(
                                text = "تعديل سعة الجيجابايت، وسعر/تكلفة الباقة الأساسية",
                                fontSize = 11.sp,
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

                Text("اسم أو رقم الخط:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Slate300)
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    placeholder = { Text("مثال: خط 01288092253", fontSize = 12.sp, color = Slate400) },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_line_name")
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "سعة الخط الأساسي (GB):",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black,
                            color = Indigo300
                        )
                        OutlinedTextField(
                            value = quotaText,
                            onValueChange = { quotaText = it },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_line_quota")
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "سعر / تكلفة الخط (ج.م):",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black,
                            color = Amber300
                        )
                        OutlinedTextField(
                            value = costText,
                            onValueChange = { costText = it },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_line_cost")
                        )
                    }
                }

                val lineRealSchedule = remember(renewalDay) {
                    ReminderScheduler.calculateRealTimeRenewalSchedule(renewalDay)
                }
                Text("ميعاد تجديد الباقة والخط في الشهر (متزامن مع الوقت الفعلي):", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Slate300)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(1, 16, 10, 20, 25).forEach { dayOption ->
                        Button(
                            onClick = { renewalDay = dayOption },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (renewalDay == dayOption) Indigo600 else Slate800
                            ),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 4.dp, vertical = 6.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("يوم $dayOption", fontSize = 11.sp, maxLines = 1, softWrap = false)
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(12.dp))
                        .border(1.dp, Cyan400.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "تحديد ميعاد التجديد بدقة (يوم $renewalDay):",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            OutlinedButton(
                                onClick = { if (renewalDay > 1) renewalDay -= 1 },
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, Slate700),
                                contentPadding = PaddingValues(0.dp),
                                modifier = Modifier
                                    .size(34.dp)
                                    .testTag("btn_line_day_minus")
                            ) {
                                Text("-", fontWeight = FontWeight.Black, color = Color.White)
                            }
                            Text(
                                text = "يوم $renewalDay",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Black,
                                color = Gold300
                            )
                            OutlinedButton(
                                onClick = { if (renewalDay < 31) renewalDay += 1 },
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, Slate700),
                                contentPadding = PaddingValues(0.dp),
                                modifier = Modifier
                                    .size(34.dp)
                                    .testTag("btn_line_day_plus")
                            ) {
                                Text("+", fontWeight = FontWeight.Black, color = Color.White)
                            }
                        }
                    }
                    Text(
                        text = "🕒 موعد التجديد القادم: ${lineRealSchedule.nextRenewalDateAr} (${lineRealSchedule.countdownLabelAr})",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Cyan300
                    )
                    Text(
                        text = "🔔 تذكير قبل التجديد بـ 48 ساعة: ${lineRealSchedule.next48hReminderDateAr}",
                        fontSize = 10.sp,
                        color = Amber300,
                        fontWeight = FontWeight.Bold
                    )
                }

                if (editingLine != null) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Slate950, RoundedCornerShape(12.dp))
                            .border(1.dp, Slate800, RoundedCornerShape(12.dp))
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "المشتركون على هذا الخط: ${lineSubs.size} مشترك",
                            fontSize = 11.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "إجمالي جيجات المشتركين الحالية: $subsQuota GB",
                            fontSize = 11.sp,
                            color = Indigo300,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "إجمالي تحصيل المشتركين: ${formatNum(subsRevenue)} ج.م",
                            fontSize = 11.sp,
                            color = Amber300,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (editingLine != null) {
                        OutlinedButton(
                            onClick = { onDeleteLine(editingLine) },
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, Rose500.copy(alpha = 0.5f)),
                            modifier = Modifier.testTag("btn_delete_line_modal")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "حذف الخط",
                                tint = Rose400,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("حذف الخط", color = Rose300, fontSize = 12.sp)
                        }
                    } else {
                        Spacer(modifier = Modifier.width(1.dp))
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = onDismiss,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, Slate700)
                        ) {
                            Text("إلغاء", color = Slate300)
                        }
                        Button(
                            onClick = {
                                onSave(
                                    editingLine?.id,
                                    name,
                                    quotaText.toIntOrNull() ?: 100,
                                    costText.toIntOrNull() ?: 1000,
                                    renewalDay,
                                    selectedPackageGroupId
                                )
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Indigo600),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("btn_save_line")
                        ) {
                            Text("حفظ التعديلات", fontWeight = FontWeight.Black)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun ApkAndCodeGuideModal(
    onDismiss: () -> Unit,
    onSwitchToWebView: () -> Unit
) {
    val context = LocalContext.current
    var activeTab by remember { mutableIntStateOf(0) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.96f)
                .heightIn(max = 680.dp)
                .border(1.dp, Slate700, RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            color = Slate900
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .background(Emerald600.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Android,
                                contentDescription = "Android APK & Code",
                                tint = Emerald400
                            )
                        }
                        Column {
                            Text(
                                text = "أكواد المشروع واستخراج وتوقيع الـ APK",
                                fontWeight = FontWeight.Black,
                                fontSize = 15.sp,
                                color = Color.White
                            )
                            Text(
                                text = "MainActivity.java • AndroidManifest.xml • خطوات البناء والتوقيع",
                                fontSize = 11.sp,
                                color = Slate400
                            )
                        }
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("btn_close_apk_guide")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "إغلاق",
                            tint = Slate400
                        )
                    }
                }

                // Tabs
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(12.dp))
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    val tabs = listOf("خطوات استخراج APK", "MainActivity.java", "AndroidManifest.xml")
                    tabs.forEachIndexed { index, title ->
                        val selected = activeTab == index
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .background(
                                    if (selected) Indigo600 else Color.Transparent,
                                    RoundedCornerShape(10.dp)
                                )
                                .clickable { activeTab = index }
                                .padding(vertical = 8.dp)
                                .testTag("tab_apk_guide_$index"),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = title,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                color = if (selected) Color.White else Slate300,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    when (activeTab) {
                        0 -> {
                            // Important Guide: Downloading to the user's REAL physical phone from AI Studio
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Emerald950.copy(alpha = 0.75f), RoundedCornerShape(14.dp))
                                    .border(1.dp, Emerald400, RoundedCornerShape(14.dp))
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "📲 إزاي تحمّل ملف الـ APK على موبايلك الشخصي وتبعته لأي حد؟",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 13.sp,
                                    color = Emerald300
                                )
                                Text(
                                    text = "⚠️ شاشة الموبايل المعروضة هنا داخل الموقع هي (محاكي معاينة افتراضي).\n" +
                                        "علشان تحمّل ملف الـ APK الحقيقي على موبايلك الشخصي وتثبته أو تبعته لأي شخص على الواتساب:\n\n" +
                                        "1️⃣ انظر خارج شاشة الموبايل في أعلى يمين صفحة موقع AI Studio.\n" +
                                        "2️⃣ اضغط على أيقونة الإعدادات (⚙️ Settings) أو زر التحميل/المشاركة في شريط الموقع العلوي.\n" +
                                        "3️⃣ اختر (Download APK / Generate APK).\n" +
                                        "4️⃣ هينزل ملف الـ .apk فوراً في تنزيلات موبايلك الحقيقي، وتقدر تثبته وتبعته لأي موبايل أندرويد!",
                                    fontSize = 12.sp,
                                    color = Color.White,
                                    lineHeight = 19.sp
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Button(
                                        onClick = {
                                            ExternalIntentHelper.downloadApkToDeviceDownloads(context)
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = Emerald600),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("btn_modal_download_apk_direct")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Android,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "استخراج نسخة APK من التطبيق",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Black,
                                            color = Color.White
                                        )
                                    }
                                }
                            }

                            // Step 1: AI Studio Direct APK Export
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Emerald950.copy(alpha = 0.4f), RoundedCornerShape(14.dp))
                                    .border(1.dp, Emerald400.copy(alpha = 0.4f), RoundedCornerShape(14.dp))
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "1️⃣ الطريقة الفورية من داخل منصة Google AI Studio:",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 13.sp,
                                    color = Emerald300
                                )
                                Text(
                                    text = "• اضغط على قائمة الإعدادات (Settings / Export) في أعلى يمين المنصة.\n" +
                                        "• اختر \"Generate APK\" لتوليد وتنزيل ملف الـ APK الجاهز للتثبيت فوراً على هاتفك.\n" +
                                        "• أو اختر \"Export as ZIP\" لتحميل المشروع كاملاً وفتحه في برنامج Android Studio.",
                                    fontSize = 12.sp,
                                    color = Slate300,
                                    lineHeight = 19.sp
                                )
                            }

                            // Step 2: Android Studio Project Structure
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Indigo950.copy(alpha = 0.5f), RoundedCornerShape(14.dp))
                                    .border(1.dp, Indigo400.copy(alpha = 0.4f), RoundedCornerShape(14.dp))
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "2️⃣ خطوات البناء في Android Studio:",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 13.sp,
                                    color = Indigo300
                                )
                                Text(
                                    text = "1. ضع ملف index.html داخل المسار:\n" +
                                        "   app/src/main/assets/index.html (تم وضعه وتجهيزه بالفعل في هذا المشروع).\n" +
                                        "2. تأكد من وجود كود AndroidManifest.xml مع وسم <queries> للسماح بروابط whatsapp:// و tel: و sms: وملفات التقويم (.ics).\n" +
                                        "3. لبناء نسخة تجريبية سريعة (Debug APK): من القائمة العلوية اختر:\n" +
                                        "   Build > Build Bundle(s) / APK(s) > Build APK(s)\n" +
                                        "   ستجد الملف في: app/build/outputs/apk/debug/app-debug.apk",
                                    fontSize = 12.sp,
                                    color = Slate300,
                                    lineHeight = 19.sp
                                )
                            }

                            // Step 3: Signing the Release APK
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Slate950, RoundedCornerShape(14.dp))
                                    .border(1.dp, Amber400.copy(alpha = 0.4f), RoundedCornerShape(14.dp))
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "3️⃣ توقيع التطبيق وإصدار الـ APK النهائي (Signed Release APK):",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 13.sp,
                                    color = Amber300
                                )
                                Text(
                                    text = "1. من قائمة Android Studio العلوية اختر:\n" +
                                        "   Build > Generate Signed Bundle / APK...\n" +
                                        "2. اختر خيار APK ثم اضغط Next.\n" +
                                        "3. اضغط على Create new... لإنشاء مفتاح توقيع جديد (Keystore):\n" +
                                        "   • Key store path: اختر مكان حفظ ملف المفتاح مثلاً my-release-key.jks\n" +
                                        "   • Password: اختر كلمة مرور للمخزن وكررها في Confirm.\n" +
                                        "   • Key Alias: اكتب اسماً للمفتاح مثل key0 أو upload.\n" +
                                        "   • Validity (years): اتركها 25 سنة أو أكثر.\n" +
                                        "   • Certificate: اكتب اسمك في خانة First and Last Name ثم اضغط OK.\n" +
                                        "4. اضغط Next ثم اختر Build Variant: release.\n" +
                                        "5. اضغط Create ليقوم Android Studio بتوليد وتوقيع ملف الـ APK النهائي في:\n" +
                                        "   app/release/app-release.apk",
                                    fontSize = 12.sp,
                                    color = Slate300,
                                    lineHeight = 19.sp
                                )
                            }
                        }

                        1 -> {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "كود MainActivity.java الكامل:",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = Amber300
                                )
                                Button(
                                    onClick = {
                                        ExternalIntentHelper.copyToClipboard(
                                            context,
                                            "MainActivity.java",
                                            DefaultDatabase.JAVA_MAIN_ACTIVITY_CODE
                                        )
                                        Toast.makeText(
                                            context,
                                            "تم نسخ كود MainActivity.java للحافظة!",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Emerald600),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.testTag("btn_copy_java_code")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ContentCopy,
                                        contentDescription = "نسخ",
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("نسخ كود Java", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Slate950, RoundedCornerShape(12.dp))
                                    .border(1.dp, Slate800, RoundedCornerShape(12.dp))
                                    .padding(10.dp)
                                    .horizontalScroll(rememberScrollState())
                            ) {
                                Text(
                                    text = DefaultDatabase.JAVA_MAIN_ACTIVITY_CODE,
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 11.sp,
                                    color = Emerald300,
                                    lineHeight = 16.sp
                                )
                            }
                        }

                        2 -> {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "كود AndroidManifest.xml الكامل:",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = Amber300
                                )
                                Button(
                                    onClick = {
                                        ExternalIntentHelper.copyToClipboard(
                                            context,
                                            "AndroidManifest.xml",
                                            DefaultDatabase.ANDROID_MANIFEST_CODE
                                        )
                                        Toast.makeText(
                                            context,
                                            "تم نسخ كود AndroidManifest.xml للحافظة!",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Emerald600),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.testTag("btn_copy_manifest_code")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ContentCopy,
                                        contentDescription = "نسخ",
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("نسخ Manifest", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Slate950, RoundedCornerShape(12.dp))
                                    .border(1.dp, Slate800, RoundedCornerShape(12.dp))
                                    .padding(10.dp)
                                    .horizontalScroll(rememberScrollState())
                            ) {
                                Text(
                                    text = DefaultDatabase.ANDROID_MANIFEST_CODE,
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 11.sp,
                                    color = Indigo300,
                                    lineHeight = 16.sp
                                )
                            }
                        }
                    }
                }

                HorizontalDivider(color = Slate800)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Button(
                            onClick = {
                                onDismiss()
                                onSwitchToWebView()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Indigo600),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("btn_modal_switch_webview")
                        ) {
                            Text("معاينة WebView", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }

                        Button(
                            onClick = {
                                ExternalIntentHelper.shareApkFileToDrive(context)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Emerald600),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("btn_share_to_drive")
                        ) {
                            Text("رفع ملف .APK لـ Drive", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    OutlinedButton(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, Slate700)
                    ) {
                        Text("إغلاق", color = Slate300, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun ConfirmActionModal(
    state: ConfirmDialogState,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Slate700, RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            color = Slate900
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(Rose500.copy(alpha = 0.2f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "تحذير",
                        tint = Rose400
                    )
                }
                Text(
                    text = state.title,
                    fontWeight = FontWeight.Black,
                    fontSize = 15.sp,
                    color = Color.White
                )
                Text(
                    text = state.message,
                    fontSize = 12.sp,
                    color = Slate300,
                    textAlign = TextAlign.Center
                )
                Row(
                    modifier = Modifier.padding(top = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, Slate700),
                        modifier = Modifier.testTag("btn_confirm_cancel")
                    ) {
                        Text("إلغاء", color = Slate300)
                    }
                    Button(
                        onClick = state.onConfirm,
                        colors = ButtonDefaults.buttonColors(containerColor = Rose600),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("btn_confirm_ok")
                    ) {
                        Text("تأكيد", fontWeight = FontWeight.Black, color = Color.White)
                    }
                }
            }
        }
    }
}

/**
 * نافذة سجل النشاطات والعمليات التي تمت داخل التطبيق
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ActivityLogModal(
    activityLogs: List<ActivityLogItem>,
    isEnglish: Boolean = false,
    onClearLogs: () -> Unit,
    onDismiss: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    val filteredLogs = remember(activityLogs, searchQuery) {
        if (searchQuery.isBlank()) activityLogs
        else activityLogs.filter {
            it.title.contains(searchQuery, ignoreCase = true) ||
            it.details.contains(searchQuery, ignoreCase = true)
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .heightIn(max = 680.dp)
                .border(1.dp, Indigo500.copy(alpha = 0.5f), RoundedCornerShape(22.dp)),
            shape = RoundedCornerShape(22.dp),
            color = Slate900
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
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(Indigo500.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                                .border(1.dp, Indigo400.copy(alpha = 0.45f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("📋", fontSize = 18.sp)
                        }
                        Column {
                            Text(
                                text = if (isEnglish) "Activity & Operation Log" else "سجل النشاطات والعمليات",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White
                            )
                            Text(
                                text = if (isEnglish) "Recent operations with timestamps" else "آخر التغييرات والعمليات المسجلة بالتاريخ والوقت",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400
                            )
                        }
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Slate400
                        )
                    }
                }

                HorizontalDivider(color = Slate800)

                // Search & Clear Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text(if (isEnglish) "Filter activity log..." else "تصفية سجل النشاطات...", fontSize = 11.sp, color = Slate400) },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Indigo400,
                            unfocusedBorderColor = Slate700,
                            focusedContainerColor = Slate950,
                            unfocusedContainerColor = Slate950
                        ),
                        modifier = Modifier.weight(1f)
                    )

                    if (activityLogs.isNotEmpty()) {
                        OutlinedButton(
                            onClick = onClearLogs,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, Rose500.copy(alpha = 0.5f))
                        ) {
                            Text(
                                text = if (isEnglish) "Clear" else "مسح السجل",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Rose300
                            )
                        }
                    }
                }

                // Logs List
                if (filteredLogs.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .background(Slate950, RoundedCornerShape(14.dp))
                            .border(1.dp, Slate800, RoundedCornerShape(14.dp))
                            .padding(20.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text("📑", fontSize = 28.sp)
                            Text(
                                text = if (isEnglish) "No activity recorded yet." else "لا توجد نشاطات مسجلة حالياً.",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 480.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(filteredLogs, key = { it.id }) { item ->
                            val dateFormatted = remember(item.timestampMs) {
                                val sdf = java.text.SimpleDateFormat("dd/MM/yyyy • hh:mm a", java.util.Locale.getDefault())
                                sdf.format(java.util.Date(item.timestampMs))
                            }

                            val iconAndColor = when (item.actionType) {
                                "payment" -> "💰" to Emerald400
                                "subscriber" -> "👤" to Cyan400
                                "extra_package" -> "⚡" to Amber400
                                "line" -> "📡" to Indigo400
                                "security" -> "🔒" to Gold400
                                else -> "📝" to Slate300
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Slate950, RoundedCornerShape(12.dp))
                                    .border(1.dp, Slate800, RoundedCornerShape(12.dp))
                                    .padding(12.dp),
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
                                            .size(34.dp)
                                            .background(iconAndColor.second.copy(alpha = 0.2f), RoundedCornerShape(10.dp)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(iconAndColor.first, fontSize = 16.sp)
                                    }
                                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(
                                            text = item.title,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Black,
                                            color = Color.White
                                        )
                                        Text(
                                            text = item.details,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = iconAndColor.second
                                        )
                                    }
                                }

                                Text(
                                    text = dateFormatted,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate400,
                                    modifier = Modifier.padding(start = 6.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * نافذة إعدادات التطبيق الشاملة (تبويب الإعدادات الرئيسي)
 * تحتوي على: وضع القراءة فقط، النسخ الاحتياطي التلقائي للسحابة، القفل بالبصمة، اللغة، صيغة الرسائل والكاش، وسجل النشاطات.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SettingsModal(
    settings: AppSettings,
    isSignedIn: Boolean,
    userEmailOrPhone: String,
    onDismiss: () -> Unit,
    onToggleReadOnlyMode: () -> Unit,
    onToggleAutoCloudBackup: () -> Unit,
    onToggleBiometric: () -> Unit,
    onToggleLanguage: () -> Unit,
    onOpenMsgSettings: () -> Unit,
    onSaveWhatsAppTemplate: (String) -> Unit = {},
    onOpenActivityLog: () -> Unit,
    onOpenCloudAccount: () -> Unit,
    onOpenBackupRestore: () -> Unit,
    onDownloadLatestApk: () -> Unit = {},
    onClearAllData: () -> Unit
) {
    val isEnglish = settings.language == "en"
    val context = LocalContext.current
    val activePreset = currentAppThemePreset
    var whatsappTplInput by remember(settings.msgTemplate) {
        mutableStateOf(settings.msgTemplate.ifBlank { AppSettings.DEFAULT_REMINDER_TEMPLATE })
    }
    val currentDateFormatted = remember {
        SimpleDateFormat("EEEE d MMMM yyyy - hh:mm a", Locale("ar")).format(Date())
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.98f)
                .heightIn(max = 720.dp)
                .border(1.dp, BankingHairline, RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp, bottomStart = 22.dp, bottomEnd = 22.dp)),
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp, bottomStart = 22.dp, bottomEnd = 22.dp),
            color = Slate900
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Drag Handle Pill for Mobile Bottom Sheet
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .width(42.dp)
                            .height(4.dp)
                            .background(Gold400.copy(alpha = 0.45f), RoundedCornerShape(50))
                    )
                }

                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .background(Gold500.copy(alpha = 0.18f), RoundedCornerShape(12.dp))
                                .border(1.dp, Gold400.copy(alpha = 0.45f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Tune,
                                contentDescription = "الإعدادات",
                                tint = Gold400
                            )
                        }
                        Column {
                            Text(
                                text = if (isEnglish) "We Gold Settings" else "إعدادات تطبيق We Gold",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 16.sp,
                                color = PrimaryTextColor
                            )
                            Text(
                                text = "📅 $currentDateFormatted",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Gold300
                            )
                        }
                    }
                    IconButton(onClick = onDismiss, modifier = Modifier.testTag("btn_close_settings_modal")) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "إغلاق", tint = Slate400)
                    }
                }

                HorizontalDivider(color = Slate800)

                // 0. 🎨 قسم نظام الثيم المزدوج (ليلي ذهبي + نهاري نظيف) وألوان الواجهة
                SettingsSectionHeader(
                    title = if (isEnglish) "1. Dual Theme System & Colors" else "1. نظام الثيم المزدوج وألوان الواجهة",
                    subtitle = if (isEnglish) "Switch between Midnight Gold & Clean Light mode" else "التبديل بين الليلي الذهبي الفاخر والنهاري النظيف وألوان الثيم"
                )

                Surface(
                    color = Slate950,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, BankingHairline),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("settings_theme_picker_card")
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Light / Dark Mode Instant Switch Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (isLightThemeMode) "☀️ الوضع النهاري النظيف (Clean Light)" else "🌙 الوضع الليلي الذهبي الفاخر (Midnight & Gold)",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Gold300
                                )
                                Text(
                                    text = "اضغط للتبديل الفوري بين الوضع الليلي والنهاري وحفظ الاختيار تلقائياً",
                                    fontSize = 10.sp,
                                    color = Slate400
                                )
                            }
                            Surface(
                                onClick = { toggleLightDarkThemeMode(context) },
                                color = Gold500.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(50),
                                border = BorderStroke(1.dp, Gold400),
                                modifier = Modifier.testTag("btn_settings_toggle_light_dark")
                            ) {
                                Text(
                                    text = if (isLightThemeMode) "تفعيل الليلي 🌙" else "تفعيل النهاري ☀️",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Gold300,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }

                        HorizontalDivider(color = Slate800)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isEnglish) "Active Theme:" else "الثيم اللوني الحالي:",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate400
                            )
                            Text(
                                text = "${activePreset.badgeEmoji} ${if (isEnglish) activePreset.titleEn else activePreset.titleAr}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = activePreset.previewPrimary
                            )
                        }

                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AppColorThemePreset.entries.forEach { preset ->
                                val isSelected = activePreset == preset
                                val labelText = if (isEnglish) preset.titleEn else preset.titleAr
                                Surface(
                                    onClick = {
                                        applyAppColorThemePreset(preset, context)
                                        Toast.makeText(
                                            context,
                                            if (isEnglish) "Theme switched to ${preset.titleEn}" else "تم تغيير لون الواجهة إلى: ${preset.titleAr}",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    },
                                    color = if (isSelected) preset.previewPrimary.copy(alpha = 0.18f) else Slate900,
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(
                                        width = if (isSelected) 1.5.dp else 1.dp,
                                        color = if (isSelected) preset.previewPrimary else Slate700
                                    ),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("settings_theme_preset_${preset.id}")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(24.dp)
                                                .clip(CircleShape)
                                                .background(
                                                    Brush.linearGradient(
                                                        listOf(preset.previewPrimary, preset.previewSecondary)
                                                    )
                                                )
                                                .border(
                                                    width = if (isSelected) 1.5.dp else 0.5.dp,
                                                    color = if (isSelected) Color.White else Color.White.copy(alpha = 0.25f),
                                                    shape = CircleShape
                                                ),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            if (isSelected) {
                                                Icon(
                                                    imageVector = Icons.Default.Check,
                                                    contentDescription = labelText,
                                                    tint = Slate950,
                                                    modifier = Modifier.size(14.dp)
                                                )
                                            }
                                        }
                                        Text(
                                            text = labelText,
                                            fontSize = 11.sp,
                                            fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Bold,
                                            color = if (isSelected) PrimaryTextColor else Slate300,
                                            maxLines = 1,
                                            softWrap = false
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // 2. 💬 قسم قالب رسالة تذكير الواتساب الذكي وإعدادات فودافون كاش
                SettingsSectionHeader(
                    title = if (isEnglish) "2. Smart WhatsApp Template & Cash" else "2. قالب رسالة الواتساب وفودافون كاش",
                    subtitle = if (isEnglish) "Customize the WhatsApp reminder template & cash numbers" else "تعديل قالب رسالة تذكير الواتساب وحفظه + أرقام الكاش"
                )

                Surface(
                    color = Slate950,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, BankingHairline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "قالب رسالة تذكير الواتساب السريع:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Gold300
                        )
                        OutlinedTextField(
                            value = whatsappTplInput,
                            onValueChange = { whatsappTplInput = it },
                            minLines = 3,
                            maxLines = 5,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_settings_whatsapp_template"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Gold400,
                                unfocusedBorderColor = Slate700,
                                focusedContainerColor = Slate900,
                                unfocusedContainerColor = Slate900
                            )
                        )
                        Text(
                            text = "الرموز التلقائية: {الاسم} • {المبلغ} • {الرقم}",
                            fontSize = 10.sp,
                            color = Slate400
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                onClick = {
                                    whatsappTplInput = AppSettings.DEFAULT_REMINDER_TEMPLATE
                                },
                                color = Slate900,
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, Slate700)
                            ) {
                                Text(
                                    text = "↺ استعادة القالب الافتراضي",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Slate300,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                                )
                            }

                            Button(
                                onClick = {
                                    onSaveWhatsAppTemplate(whatsappTplInput)
                                    Toast.makeText(
                                        context,
                                        "تم حفظ قالب رسالة الواتساب بنجاح ✓",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Emerald600,
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.testTag("btn_save_whatsapp_template_settings")
                            ) {
                                Text(
                                    text = "حفظ القالب ✓",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                SettingsRowButton(
                    text = if (isEnglish) "Vodafone Cash Numbers & All Templates" else "أرقام فودافون كاش وجميع صيغ الرسائل",
                    subtitle = if (isEnglish) "Edit payment cash numbers & copied summary format" else "تعديل رقم فودافون كاش ونص الكشف المنسوخ للمشتركين",
                    icon = Icons.Default.Tune,
                    accentColor = Amber300,
                    onClick = {
                        onDismiss()
                        onOpenMsgSettings()
                    }
                )

                // 3. 🛡️ قسم الأمان ووضع العرض واللغة (Security, Language & View Control)
                SettingsSectionHeader(
                    title = if (isEnglish) "3. Security & View Control 🛡️" else "3. الأمان، وضع العرض واللغة 🛡️",
                    subtitle = if (isEnglish) "Fingerprint protection, view-only safety, and app language" else "حماية البصمة، تفعيل القراءة فقط لمنع الأخطاء، ولغة التطبيق"
                )

                Surface(
                    color = Slate950,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, Slate800),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Read-Only Toggle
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
                                        .size(34.dp)
                                        .background(if (settings.isReadOnlyMode) Gold500.copy(alpha = 0.25f) else Slate800, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(if (settings.isReadOnlyMode) "👁️" else "✏️", fontSize = 16.sp)
                                }
                                Column {
                                    Text(
                                        text = if (isEnglish) "View-Only Mode (Read Only)" else "وضع العرض (القراءة فقط)",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Black,
                                        color = if (settings.isReadOnlyMode) Gold300 else Color.White
                                    )
                                    Text(
                                        text = if (isEnglish) "Hide edit & delete buttons to prevent accidents" else "إخفاء أزرار الحذف والتعديل لتقليل الأخطاء غير المقصودة",
                                        fontSize = 10.sp,
                                        color = Slate400
                                    )
                                }
                            }

                            Switch(
                                checked = settings.isReadOnlyMode,
                                onCheckedChange = { onToggleReadOnlyMode() },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = Gold500,
                                    uncheckedThumbColor = Slate400,
                                    uncheckedTrackColor = Slate800
                                ),
                                modifier = Modifier.testTag("switch_read_only_mode")
                            )
                        }

                        HorizontalDivider(color = Slate800.copy(alpha = 0.6f))

                        // Biometric Lock Toggle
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
                                        .size(34.dp)
                                        .background(if (settings.isBiometricEnabled) Amber500.copy(alpha = 0.25f) else Slate800, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(if (settings.isBiometricEnabled) "🔒" else "🔓", fontSize = 16.sp)
                                }
                                Column {
                                    Text(
                                        text = if (isEnglish) "Fingerprint Lock (Biometric)" else "قفل البرنامج بالبصمة (Biometric Lock)",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Black,
                                        color = if (settings.isBiometricEnabled) Amber300 else Color.White
                                    )
                                    Text(
                                        text = if (isEnglish) "Require fingerprint upon opening the app" else "مطالبة بالبصمة أو رمز الجهاز عند فتح البرنامج",
                                        fontSize = 10.sp,
                                        color = Slate400
                                    )
                                }
                            }

                            Switch(
                                checked = settings.isBiometricEnabled,
                                onCheckedChange = { onToggleBiometric() },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = Amber500,
                                    uncheckedThumbColor = Slate400,
                                    uncheckedTrackColor = Slate800
                                ),
                                modifier = Modifier.testTag("switch_biometric_lock_settings")
                            )
                        }
                    }
                }

                // Language Button
                SettingsRowButton(
                    text = if (isEnglish) "Current Language: English (Switch to Arabic)" else "اللغة الحالية: العربية (Switch to English) 🌐",
                    subtitle = if (isEnglish) "Toggle app interface language & layout orientation" else "تغيير لغة اتجاه واجهة التطبيق ديناميكياً (RTL / LTR)",
                    icon = Icons.Default.Language,
                    accentColor = Indigo300,
                    onClick = onToggleLanguage
                )

                // 4. ☁️ قسم النسخ الاحتياطي والمزامنة السحابية (Cloud Sync & Backup)
                SettingsSectionHeader(
                    title = if (isEnglish) "4. Cloud Backup & Sync ☁️" else "4. النسخ الاحتياطي والمزامنة السحابية ☁️",
                    subtitle = if (isEnglish) "Firebase auto sync and JSON file backup/restore" else "مزامنة تلقائية في السحابة واستيراد/تصدير الملفات"
                )

                Surface(
                    color = Slate950,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, Slate800),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Auto Firebase Cloud Backup Toggle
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
                                        .size(34.dp)
                                        .background(Cyan500.copy(alpha = 0.2f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("☁️", fontSize = 16.sp)
                                }
                                Column {
                                    Text(
                                        text = if (isEnglish) "Firebase Auto Cloud Backup" else "النسخ الاحتياطي التلقائي لـ Firebase",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Black,
                                        color = Cyan300
                                    )
                                    Text(
                                        text = if (isEnglish) "Sync changes automatically to cloud database" else "حفظ ومزامنة أي تغيير فوراً لمنع ضياع بيانات المشتركين",
                                        fontSize = 10.sp,
                                        color = Slate400
                                    )
                                }
                            }

                            Switch(
                                checked = settings.isAutoCloudBackupEnabled,
                                onCheckedChange = { onToggleAutoCloudBackup() },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = Cyan500,
                                    uncheckedThumbColor = Slate400,
                                    uncheckedTrackColor = Slate800
                                ),
                                modifier = Modifier.testTag("switch_auto_cloud_backup")
                            )
                        }

                        HorizontalDivider(color = Slate800.copy(alpha = 0.6f))

                        // Cloud Account Button
                        SettingsRowButton(
                            text = if (isSignedIn) "الحساب السحابي ($userEmailOrPhone) 🔑" else "تسجيل الدخول واستعادة البيانات 🔑",
                            subtitle = if (isEnglish) "Manage Google account link & cloud restore" else "إدارة حساب السحابة، المزامنة اليدوية وإرجاع البيانات",
                            icon = Icons.Default.CloudDone,
                            accentColor = Emerald400,
                            onClick = {
                                onDismiss()
                                onOpenCloudAccount()
                            }
                        )

                        // JSON Backup Button
                        SettingsRowButton(
                            text = if (isEnglish) "JSON File Backup & Restore" else "نسخ احتياطي واستعادة ملف JSON 📂",
                            subtitle = if (isEnglish) "Export or import full database file locally" else "تصدير أو استيراد ملف الداتا الكامل محلياً على جهازك",
                            icon = Icons.Default.Storage,
                            accentColor = Blue400,
                            onClick = {
                                onDismiss()
                                onOpenBackupRestore()
                            }
                        )
                    }
                }

                // 5. 📋 قسم سجل النشاطات وإدارة البيانات (Activities & Data Management)
                SettingsSectionHeader(
                    title = if (isEnglish) "5. Activities & Data Management 📋" else "5. سجل النشاطات وإدارة البيانات 📋",
                    subtitle = if (isEnglish) "Review operation logs or reset database" else "عرض قائمة التغييرات مع طابع زمني أو تصفير البيانات"
                )

                SettingsRowButton(
                    text = if (isEnglish) "Activity Log 📋" else "سجل النشاطات والعمليات 📋",
                    subtitle = if (isEnglish) "View all recent operations with precise timestamps" else "عرض آخر التعديلات وعمليات السداد مع التوقيت بالدقيقة",
                    icon = Icons.Default.Category,
                    accentColor = Cyan400,
                    onClick = {
                        onDismiss()
                        onOpenActivityLog()
                    }
                )

                OutlinedButton(
                    onClick = {
                        onDismiss()
                        onClearAllData()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Rose400),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Rose500.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = if (isEnglish) "Clear Database & Start Fresh 🗑️" else "بدء البرنامج فارغاً (تصفير الكل) 🗑️",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black
                    )
                }

                // 6. 📲 قسم التحديث ومعلومات التطبيق (App Updates & Info)
                SettingsSectionHeader(
                    title = if (isEnglish) "6. App Updates & Info 📲" else "6. التحديث ومعلومات التطبيق 📲",
                    subtitle = if (isEnglish) "Download direct APK update & app details" else "تحميل التحديث الجديد وحقوق تطوير وتصميم البرنامج"
                )

                SettingsRowButton(
                    text = if (isEnglish) "Download Latest APK Update 📲" else "تحميل وتحديث التطبيق (APK بأحدث إصدار) 📲",
                    subtitle = if (isEnglish) "Download direct app installer APK to your phone" else "تنزيل ملف الـ APK المباشر على هاتفك لتثبيت الإصدار الأخير",
                    icon = Icons.Default.Android,
                    accentColor = Emerald400,
                    onClick = {
                        onDownloadLatestApk()
                    }
                )

                HorizontalDivider(color = Slate800)

                // Designer Copyright Footer
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "تصميم ابراهيم صبحي • جميع الحقوق محفوظة ©",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = Gold300
                    )
                    Text(
                        text = "We Gold — Designed & Developed by Ebrahim Sobhy",
                        fontSize = 9.sp,
                        color = Slate400
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsSectionHeader(
    title: String,
    subtitle: String
) {
    Column(
        modifier = Modifier.padding(top = 4.dp),
        verticalArrangement = Arrangement.spacedBy(1.dp)
    ) {
        Text(
            text = title,
            fontSize = 12.sp,
            fontWeight = FontWeight.Black,
            color = Cyan300,
            maxLines = 1,
            softWrap = false
        )
        Text(
            text = subtitle,
            fontSize = 10.sp,
            color = Slate400,
            maxLines = 1,
            softWrap = false
        )
    }
}

@Composable
private fun SettingsRowButton(
    text: String,
    subtitle: String,
    icon: ImageVector,
    accentColor: Color,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        color = Slate950,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Slate800),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = text,
                tint = accentColor,
                modifier = Modifier.size(18.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = text,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 1,
                    softWrap = false
                )
                Text(
                    text = subtitle,
                    fontSize = 10.sp,
                    color = Slate400,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }
    }
}



