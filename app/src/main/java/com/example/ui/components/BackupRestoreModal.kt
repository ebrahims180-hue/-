package com.example.ui.components

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.SaveAlt
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ui.theme.Amber300
import com.example.ui.theme.Amber400
import com.example.ui.theme.Emerald300
import com.example.ui.theme.Emerald400
import com.example.ui.theme.Emerald600
import com.example.ui.theme.Emerald950
import com.example.ui.theme.Indigo300
import com.example.ui.theme.Indigo400
import com.example.ui.theme.Indigo500
import com.example.ui.theme.Indigo600
import com.example.ui.theme.Indigo950
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate400
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate900
import com.example.ui.theme.Slate950
import com.example.util.ExternalIntentHelper
import java.nio.charset.StandardCharsets

@Composable
fun BackupRestoreModal(
    linesCount: Int,
    subscribersCount: Int,
    paidCount: Int,
    onExportJsonString: () -> String,
    onImportJsonString: (String) -> Boolean,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    var jsonTextInput by remember { mutableStateOf("") }

    // SAF Launcher for creating/saving a .json file anywhere on device
    val createJsonDocLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            try {
                val jsonContent = onExportJsonString()
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(jsonContent.toByteArray(StandardCharsets.UTF_8))
                }
                Toast.makeText(
                    context,
                    "✅ تم تصدير وحفظ ملف النسخة الاحتياطية (JSON) بنجاح!",
                    Toast.LENGTH_LONG
                ).show()
            } catch (e: Exception) {
                Toast.makeText(
                    context,
                    "تعذر حفظ الملف: ${e.localizedMessage}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    // SAF Launcher for opening/importing a .json file from device storage
    val openJsonDocLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            try {
                val content = context.contentResolver.openInputStream(uri)?.use { input ->
                    input.bufferedReader(StandardCharsets.UTF_8).readText()
                }
                if (!content.isNullOrBlank()) {
                    onImportJsonString(content)
                } else {
                    Toast.makeText(context, "الملف المختار فارغ!", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    context,
                    "تعذر قراءة الملف: ${e.localizedMessage}",
                    Toast.LENGTH_SHORT
                ).show()
            }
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
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .background(Indigo500.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Storage,
                                contentDescription = "النسخ الاحتياطي",
                                tint = Indigo400
                            )
                        }
                        Column {
                            Text(
                                text = "تصدير واستيراد النسخة الاحتياطية (JSON)",
                                fontWeight = FontWeight.Black,
                                fontSize = 15.sp,
                                color = Color.White
                            )
                            Text(
                                text = "حفظ واستعادة جميع المشتركين والخطوط والإعدادات",
                                fontSize = 11.sp,
                                color = Slate400
                            )
                        }
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("btn_close_backup_modal")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "إغلاق",
                            tint = Slate400
                        )
                    }
                }

                HorizontalDivider(color = Slate800)

                // Current Stats Box
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Slate950, RoundedCornerShape(12.dp))
                        .border(1.dp, Slate800, RoundedCornerShape(12.dp))
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("عدد الخطوط", fontSize = 10.sp, color = Slate400)
                        Text(
                            text = "$linesCount خط",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black,
                            color = Indigo300
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("إجمالي المشتركين", fontSize = 10.sp, color = Slate400)
                        Text(
                            text = "$subscribersCount مشترك",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("المسددون", fontSize = 10.sp, color = Slate400)
                        Text(
                            text = "$paidCount مسدد",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black,
                            color = Emerald400
                        )
                    }
                }

                // 1. Export Section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Emerald950.copy(alpha = 0.45f), RoundedCornerShape(14.dp))
                        .border(1.dp, Emerald400.copy(alpha = 0.4f), RoundedCornerShape(14.dp))
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CloudDownload,
                            contentDescription = null,
                            tint = Emerald400,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "1️⃣ تصدير بيانات التطبيق بالكامل لملف خارجي (JSON):",
                            fontWeight = FontWeight.Black,
                            fontSize = 13.sp,
                            color = Emerald300
                        )
                    }

                    Text(
                        text = "يمكنك حفظ ملف النسخة الاحتياطية في مجلد التنزيلات أو اختيار مكان الحفظ أو مشاركته عبر واتساب وGoogle Drive:",
                        fontSize = 11.sp,
                        color = Slate300
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = {
                                val json = onExportJsonString()
                                ExternalIntentHelper.saveBackupJsonToDownloads(context, json)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Emerald600),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("btn_export_json_downloads")
                        ) {
                            Icon(
                                imageVector = Icons.Default.SaveAlt,
                                contentDescription = null,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "حفظ في Downloads",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black
                            )
                        }

                        Button(
                            onClick = {
                                createJsonDocLauncher.launch("net_subscribers_backup.json")
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Indigo600),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("btn_export_json_saf")
                        ) {
                            Icon(
                                imageVector = Icons.Default.FolderOpen,
                                contentDescription = null,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "حفظ ملف باسم...",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                val json = onExportJsonString()
                                ExternalIntentHelper.shareBackupJsonFile(context, json)
                            },
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, Emerald400.copy(alpha = 0.5f)),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("btn_share_json_file")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = null,
                                tint = Emerald300,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("مشاركة ملف .JSON", fontSize = 11.sp, color = Emerald300)
                        }

                        OutlinedButton(
                            onClick = {
                                val json = onExportJsonString()
                                jsonTextInput = json
                                ExternalIntentHelper.copyToClipboard(
                                    context,
                                    "Backup JSON",
                                    json
                                )
                                Toast.makeText(
                                    context,
                                    "✅ تم نسخ بيانات التطبيق بالكامل (JSON) للحافظة!",
                                    Toast.LENGTH_SHORT
                                ).show()
                            },
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, Slate700),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("btn_copy_json_clipboard")
                        ) {
                            Icon(
                                imageVector = Icons.Default.ContentCopy,
                                contentDescription = null,
                                tint = Slate300,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("نسخ كود JSON", fontSize = 11.sp, color = Slate300)
                        }
                    }
                }

                // 2. Import Section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Indigo950.copy(alpha = 0.45f), RoundedCornerShape(14.dp))
                        .border(1.dp, Indigo400.copy(alpha = 0.4f), RoundedCornerShape(14.dp))
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CloudUpload,
                            contentDescription = null,
                            tint = Indigo400,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "2️⃣ استيراد واستعادة نسخة احتياطية (JSON):",
                            fontWeight = FontWeight.Black,
                            fontSize = 13.sp,
                            color = Indigo300
                        )
                    }

                    Button(
                        onClick = {
                            openJsonDocLauncher.launch(
                                arrayOf("application/json", "text/plain", "*/*")
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Indigo600),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("btn_import_json_saf")
                    ) {
                        Icon(
                            imageVector = Icons.Default.FolderOpen,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "اختيار ملف نسخة احتياطية (.json) من الجهاز واستعادته",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black
                        )
                    }

                    Text(
                        text = "أو الصق كود JSON للنسخة الاحتياطية هنا مباشرة لاستعادتها:",
                        fontSize = 11.sp,
                        color = Amber300,
                        fontWeight = FontWeight.Bold
                    )

                    OutlinedTextField(
                        value = jsonTextInput,
                        onValueChange = { jsonTextInput = it },
                        placeholder = {
                            Text(
                                text = "{\n  \"settings\": { ... },\n  \"lines\": [ ... ],\n  \"subscribers\": [ ... ]\n}",
                                fontSize = 11.sp,
                                fontFamily = FontFamily.Monospace,
                                color = Slate400
                            )
                        },
                        minLines = 4,
                        maxLines = 6,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Amber400,
                            unfocusedBorderColor = Slate700,
                            focusedContainerColor = Slate950,
                            unfocusedContainerColor = Slate950
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_import_json_text")
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Button(
                            onClick = {
                                if (jsonTextInput.isBlank()) {
                                    Toast.makeText(
                                        context,
                                        "يرجى لصق كود JSON أولاً أو اختيار ملف من الجهاز",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                } else {
                                    onImportJsonString(jsonTextInput)
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Amber400,
                                contentColor = Slate950
                            ),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.testTag("btn_restore_from_text")
                        ) {
                            Text(
                                text = "استعادة البيانات من النص",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black
                            )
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
                        Text("إغلاق", color = Slate300)
                    }
                }
            }
        }
    }
}
