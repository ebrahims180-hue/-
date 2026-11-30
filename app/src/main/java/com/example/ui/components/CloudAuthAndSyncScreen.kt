package com.example.ui.components

import android.content.Context
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.NoCredentialException
import com.example.R
import com.example.ui.theme.Amber300
import com.example.ui.theme.Amber400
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
import com.example.ui.theme.Teal400
import com.example.util.ExternalIntentHelper
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.Firebase
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

private const val AUTH_TAG = "CloudAuthScreen"
private const val PREF_AUTH_PHONE = "net_manager_auth_phone"
private const val KEY_USER_PHONE = "linked_user_phone"

object AuthPhoneStorage {
    fun saveLinkedPhone(context: Context, phone: String) {
        context.getSharedPreferences(PREF_AUTH_PHONE, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_USER_PHONE, phone.trim())
            .apply()
    }

    fun getLinkedPhone(context: Context): String {
        return context.getSharedPreferences(PREF_AUTH_PHONE, Context.MODE_PRIVATE)
            .getString(KEY_USER_PHONE, "01558812534")
            .orEmpty()
    }
}

suspend fun signInWithGoogleCredentialManager(
    context: Context,
    onError: (String) -> Unit
): Boolean {
    val credentialManager = CredentialManager.create(context)
    val webClientId = context.getString(R.string.default_web_client_id)

    val signInOption = GetSignInWithGoogleOption.Builder(webClientId).build()
    val primaryRequest = GetCredentialRequest.Builder()
        .addCredentialOption(signInOption)
        .build()

    val result = try {
        credentialManager.getCredential(context = context, request = primaryRequest)
    } catch (e: NoCredentialException) {
        val googleIdOption = GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(false)
            .setServerClientId(webClientId)
            .setAutoSelectEnabled(false)
            .build()
        val fallbackRequest = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()
        try {
            credentialManager.getCredential(context = context, request = fallbackRequest)
        } catch (fallbackEx: Exception) {
            Log.e(AUTH_TAG, "Fallback Google Sign-In failed", fallbackEx)
            onError("لم يتم العثور على حساب Google مسجل على هذا الجهاز. تأكد من تسجيل دخول حساب Google في إعدادات الهاتف.")
            return false
        }
    } catch (e: GetCredentialCancellationException) {
        onError("تم إلغاء تسجيل الدخول.")
        return false
    } catch (e: Exception) {
        Log.e(AUTH_TAG, "Google Sign-In failed", e)
        onError(e.localizedMessage ?: "تعذر تسجيل الدخول بحساب Google")
        return false
    }

    val credential = result.credential
    if (credential is CustomCredential &&
        credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
    ) {
        return try {
            val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
            val firebaseCredential = GoogleAuthProvider.getCredential(googleIdTokenCredential.idToken, null)
            Firebase.auth.signInWithCredential(firebaseCredential).await()
            true
        } catch (e: Exception) {
            Log.e(AUTH_TAG, "Firebase signInWithCredential failed", e)
            onError(e.localizedMessage ?: "تعذر ربط الحساب بقاعدة البيانات السحابية")
            false
        }
    } else {
        onError("نوع بيانات الاعتماد غير مدعوم")
        return false
    }
}

@Composable
fun AuthScreen(
    onPhoneEntered: (String) -> Unit,
    onContinueLocally: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var phoneInput by remember { mutableStateOf(AuthPhoneStorage.getLinkedPhone(context)) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Scaffold(
            modifier = modifier.fillMaxSize(),
            containerColor = Slate950,
            contentWindowInsets = WindowInsets.safeDrawing
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp, vertical = 20.dp),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    color = Slate900,
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, Indigo500.copy(alpha = 0.4f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 480.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState())
                            .padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // App Logo Badge
                        Box(
                            modifier = Modifier
                                .size(76.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(Color(0xFF1A103C))
                                .border(2.dp, Amber400, RoundedCornerShape(20.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_we_gold_logo),
                                contentDescription = "We Gold Logo",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "We Gold",
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Black,
                                color = Amber300
                            )
                            Surface(
                                color = Emerald500.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(50),
                                border = BorderStroke(1.dp, Emerald500.copy(alpha = 0.4f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CloudDone,
                                        contentDescription = "حفظ سحابي",
                                        tint = Emerald400,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Text(
                                        text = "حفظ واستعادة تلقائية للبيانات على السحابة",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Emerald300
                                    )
                                }
                            }
                        }

                        // Explanation Card
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Indigo950.copy(alpha = 0.45f), RoundedCornerShape(16.dp))
                                .border(1.dp, Indigo500.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
                                .padding(14.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "🔐 احمِ بيانات المشتركين والخطوط من الضياع",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Indigo300
                                )
                                Text(
                                    text = "سجل الدخول بحساب البريد الإلكتروني (Google) واربط رقم موبايلك؛ ليتم حفظ الـ 11 خط وجميع المشتركين وحالات السداد تلقائياً في السحابة واستعادتها فوراً حتى لو تم مسح التطبيق أو تغيير الهاتف.",
                                    fontSize = 11.sp,
                                    color = Slate300,
                                    lineHeight = 17.sp
                                )
                            }
                        }

                        // Mobile Phone Input Field to link with Account
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "رقم الموبايل المرتبط بحسابك (للتعريف والاستعادة):",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Slate300
                            )
                            OutlinedTextField(
                                value = phoneInput,
                                onValueChange = { phoneInput = it },
                                placeholder = {
                                    Text("مثال: 01558812534", color = Slate400, fontSize = 12.sp)
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Phone,
                                        contentDescription = "رقم الموبايل",
                                        tint = Emerald400
                                    )
                                },
                                singleLine = true,
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Indigo500,
                                    unfocusedBorderColor = Slate700,
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White,
                                    focusedContainerColor = Slate950,
                                    unfocusedContainerColor = Slate950
                                ),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("auth_phone_input")
                            )
                        }

                        // Error Banner
                        errorMessage?.let { err ->
                            Surface(
                                color = Rose950.copy(alpha = 0.6f),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, Rose500.copy(alpha = 0.5f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = err,
                                    color = Rose300,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }

                        // Primary Google Email Sign-In Button
                        Button(
                            onClick = {
                                val cleanPhone = phoneInput.trim().ifEmpty { "01558812534" }
                                AuthPhoneStorage.saveLinkedPhone(context, cleanPhone)
                                onPhoneEntered(cleanPhone)
                                errorMessage = null
                                isLoading = true
                                coroutineScope.launch {
                                    signInWithGoogleCredentialManager(
                                        context = context,
                                        onError = { msg -> errorMessage = msg }
                                    )
                                    isLoading = false
                                }
                            },
                            enabled = !isLoading,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Indigo600,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("google_sign_in_button")
                        ) {
                            if (isLoading) {
                                CircularProgressIndicator(
                                    color = Color.White,
                                    strokeWidth = 2.5.dp,
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(modifier = Modifier.size(10.dp))
                                Text(
                                    text = "جاري تسجيل الدخول والمزامنة...",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 13.sp
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Default.Email,
                                    contentDescription = "تسجيل الدخول بالبريد الإلكتروني",
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.size(8.dp))
                                Text(
                                    text = "تسجيل الدخول بالبريد الإلكتروني (Google) ورقم الموبايل",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 12.sp
                                )
                            }
                        }

                        OutlinedButton(
                            onClick = {
                                val cleanPhone = phoneInput.trim().ifEmpty { "01558812534" }
                                AuthPhoneStorage.saveLinkedPhone(context, cleanPhone)
                                onPhoneEntered(cleanPhone)
                                onContinueLocally()
                            },
                            border = BorderStroke(1.dp, Slate700),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                                .testTag("btn_continue_locally")
                        ) {
                            Text(
                                text = "العودة للواجهة الرئيسية",
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = Slate300
                            )
                        }

                        // Security Note
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "حماية البيانات",
                                tint = Slate400,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "بياناتك مشفرة ومحفوظة بحسابك الشخصي فقط على Firebase Cloud",
                                fontSize = 10.sp,
                                color = Slate400
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CloudAccountModal(
    isSignedIn: Boolean = false,
    userEmail: String,
    userDisplayName: String,
    userPhone: String,
    isSyncing: Boolean,
    lastSyncStatus: String,
    linesCount: Int,
    subscribersCount: Int,
    onUpdatePhone: (String) -> Unit,
    onBackupNow: () -> Unit,
    onRestoreNow: () -> Unit,
    onImportBackupJson: (String) -> Boolean = { false },
    onOpenJsonBackupModal: () -> Unit = {},
    onSignOut: () -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var phoneState by remember(userPhone) { mutableStateOf(userPhone) }
    var isGoogleSigningIn by remember { mutableStateOf(false) }
    var authErrorMessage by remember { mutableStateOf<String?>(null) }
    var localRestoreStatusMessage by remember { mutableStateOf<String?>(null) }

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            val content = ExternalIntentHelper.readBackupJsonFromUri(context, uri)
            if (!content.isNullOrBlank()) {
                val ok = onImportBackupJson(content)
                localRestoreStatusMessage = if (ok) {
                    "✅ تم استعادة جميع بياناتك من الملف بنجاح!"
                } else {
                    "❌ الملف المختار لا يحتوي على بيانات نسخة احتياطية صالحة"
                }
            } else {
                localRestoreStatusMessage = "❌ تعذر قراءة الملف المختار"
            }
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            Surface(
                color = Slate900,
                shape = RoundedCornerShape(22.dp),
                border = BorderStroke(1.dp, Indigo500.copy(alpha = 0.45f)),
                modifier = Modifier
                    .fillMaxWidth(0.94f)
                    .heightIn(max = 680.dp)
                    .widthIn(max = 500.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(18.dp),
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
                                    .background(Indigo600.copy(alpha = 0.25f), CircleShape)
                                    .border(1.dp, Indigo400.copy(alpha = 0.5f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CloudSync,
                                    contentDescription = "الحساب السحابي",
                                    tint = Indigo300,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Column {
                                Text(
                                    text = "تسجيل الدخول واستعادة الداتا 🔑☁️",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 15.sp,
                                    color = Color.White
                                )
                                Text(
                                    text = "سجل الدخول بحسابك أو استرجع بياناتك القديمة من السحابة أو الموبايل",
                                    fontSize = 11.sp,
                                    color = Slate400
                                )
                            }
                        }
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.testTag("btn_close_cloud_modal")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "إغلاق",
                                tint = Slate400
                            )
                        }
                    }

                    HorizontalDivider(color = Slate800)

                    // 1. Account Status & Google Sign-In Section
                    Surface(
                        color = Slate950,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(
                            1.dp,
                            if (isSignedIn) Emerald500.copy(alpha = 0.45f) else Amber400.copy(alpha = 0.45f)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AccountCircle,
                                    contentDescription = "حالة الحساب",
                                    tint = if (isSignedIn) Emerald400 else Amber400,
                                    modifier = Modifier.size(24.dp)
                                )
                                Column {
                                    Text(
                                        text = if (isSignedIn) {
                                            userDisplayName.ifBlank { "متصل بالحساب السحابي ✅" }
                                        } else {
                                            "غير مسجل الدخول حالياً ⚠️"
                                        },
                                        fontWeight = FontWeight.Black,
                                        fontSize = 13.sp,
                                        color = if (isSignedIn) Emerald300 else Amber300
                                    )
                                    Text(
                                        text = if (isSignedIn) {
                                            userEmail.ifBlank { "متصل بحساب Google" }
                                        } else {
                                            "اضغط على زر تسجيل الدخول بالأسفل لاسترجاع بياناتك من السحابة"
                                        },
                                        fontSize = 11.sp,
                                        color = Slate300
                                    )
                                }
                            }

                            // Phone Number Field
                            OutlinedTextField(
                                value = phoneState,
                                onValueChange = { phoneState = it },
                                singleLine = true,
                                label = {
                                    Text("رقم الموبايل المرتبط بحسابك", fontSize = 11.sp, color = Slate400)
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Default.Phone,
                                        contentDescription = "رقم الموبايل",
                                        tint = Emerald400,
                                        modifier = Modifier.size(18.dp)
                                    )
                                },
                                trailingIcon = {
                                    Surface(
                                        onClick = { onUpdatePhone(phoneState) },
                                        color = Indigo600,
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier
                                            .padding(end = 6.dp)
                                            .testTag("btn_save_account_phone")
                                    ) {
                                        Text(
                                            text = "حفظ الرقم",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Black,
                                            color = Color.White,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                        )
                                    }
                                },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Indigo500,
                                    unfocusedBorderColor = Slate700,
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White,
                                    focusedContainerColor = Slate900,
                                    unfocusedContainerColor = Slate900
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("cloud_modal_phone_input")
                            )

                            authErrorMessage?.let { err ->
                                Surface(
                                    color = Rose950.copy(alpha = 0.6f),
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(1.dp, Rose500.copy(alpha = 0.5f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = err,
                                        color = Rose300,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }

                            if (!isSignedIn) {
                                Button(
                                    onClick = {
                                        val cleanPhone = phoneState.trim().ifEmpty { "01558812534" }
                                        AuthPhoneStorage.saveLinkedPhone(context, cleanPhone)
                                        onUpdatePhone(cleanPhone)
                                        authErrorMessage = null
                                        isGoogleSigningIn = true
                                        coroutineScope.launch {
                                            signInWithGoogleCredentialManager(
                                                context = context,
                                                onError = { msg -> authErrorMessage = msg }
                                            )
                                            isGoogleSigningIn = false
                                        }
                                    },
                                    enabled = !isGoogleSigningIn,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Indigo600,
                                        contentColor = Color.White
                                    ),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp)
                                        .testTag("google_sign_in_button")
                                ) {
                                    if (isGoogleSigningIn) {
                                        CircularProgressIndicator(
                                            color = Color.White,
                                            strokeWidth = 2.dp,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.size(8.dp))
                                        Text(
                                            text = "جاري تسجيل الدخول واستعادة البيانات...",
                                            fontWeight = FontWeight.Black,
                                            fontSize = 12.sp
                                        )
                                    } else {
                                        Icon(
                                            imageVector = Icons.Default.Email,
                                            contentDescription = "تسجيل الدخول",
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.size(8.dp))
                                        Text(
                                            text = "تسجيل الدخول بحساب Google واستعادة الداتا السحابية",
                                            fontWeight = FontWeight.Black,
                                            fontSize = 12.sp
                                        )
                                    }
                                }
                            } else {
                                // Already signed in: show Cloud Restore & Cloud Backup buttons
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Button(
                                        onClick = onRestoreNow,
                                        enabled = !isSyncing,
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Indigo600,
                                            contentColor = Color.White
                                        ),
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp)
                                            .testTag("btn_cloud_restore_now")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.CloudDownload,
                                            contentDescription = "استعادة من السحابة",
                                            modifier = Modifier.size(17.dp)
                                        )
                                        Spacer(modifier = Modifier.size(5.dp))
                                        Text(
                                            text = "استعادة الداتا من السحابة",
                                            fontWeight = FontWeight.Black,
                                            fontSize = 11.sp
                                        )
                                    }

                                    Button(
                                        onClick = onBackupNow,
                                        enabled = !isSyncing,
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Emerald600,
                                            contentColor = Color.White
                                        ),
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp)
                                            .testTag("btn_cloud_backup_now")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.CloudUpload,
                                            contentDescription = "حفظ بالسحابة",
                                            modifier = Modifier.size(17.dp)
                                        )
                                        Spacer(modifier = Modifier.size(5.dp))
                                        Text(
                                            text = "حفظ بالسحابة الآن",
                                            fontWeight = FontWeight.Black,
                                            fontSize = 11.sp
                                        )
                                    }
                                }
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = "حالة المزامنة",
                                    tint = if (isSignedIn) Emerald400 else Slate400,
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = lastSyncStatus,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSignedIn) Emerald300 else Slate300
                                )
                            }
                        }
                    }

                    // 2. Restore Old Data from Phone Storage (Downloads / File / JSON)
                    Surface(
                        color = Slate950,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, Indigo500.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "📂 استعادة الداتا القديمة المحفوظة على الموبايل:",
                                fontWeight = FontWeight.Black,
                                fontSize = 13.sp,
                                color = Indigo300
                            )
                            Text(
                                text = "إذا قمت بحفظ نسخة احتياطية سابقاً على الموبايل، يمكنك استعادتها فوراً بضغطة واحدة:",
                                fontSize = 11.sp,
                                color = Slate400
                            )

                            localRestoreStatusMessage?.let { msg ->
                                Text(
                                    text = msg,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (msg.startsWith("✅")) Emerald300 else Rose300
                                )
                            }

                            Button(
                                onClick = {
                                    val json = ExternalIntentHelper.readBackupJsonFromDownloads(context)
                                    if (!json.isNullOrBlank()) {
                                        val ok = onImportBackupJson(json)
                                        localRestoreStatusMessage = if (ok) {
                                            "✅ تم استعادة بياناتك القديمة من مجلد التنزيلات (Downloads) بنجاح!"
                                        } else {
                                            "❌ ملف النسخة الاحتياطية في التنزيلات غير صالح"
                                        }
                                    } else {
                                        localRestoreStatusMessage = "لم يتم العثور على ملف net_subscribers_backup.json في التنزيلات، يمكنك اختيار الملف يدوياً بالزر التالي."
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Emerald600,
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(11.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(44.dp)
                                    .testTag("btn_restore_from_downloads")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CloudDownload,
                                    contentDescription = null,
                                    modifier = Modifier.size(17.dp)
                                )
                                Spacer(modifier = Modifier.size(6.dp))
                                Text(
                                    text = "استعادة تلقائية من مجلد التنزيلات (Downloads)",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 11.sp
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedButton(
                                    onClick = { filePickerLauncher.launch("*/*") },
                                    border = BorderStroke(1.dp, Indigo500.copy(alpha = 0.6f)),
                                    shape = RoundedCornerShape(11.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(42.dp)
                                        .testTag("btn_pick_backup_file")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.FolderOpen,
                                        contentDescription = null,
                                        tint = Indigo300,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Spacer(modifier = Modifier.size(4.dp))
                                    Text(
                                        text = "اختيار ملف من الهاتف",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.sp,
                                        color = Indigo300
                                    )
                                }

                                OutlinedButton(
                                    onClick = {
                                        onDismiss()
                                        onOpenJsonBackupModal()
                                    },
                                    border = BorderStroke(1.dp, Slate700),
                                    shape = RoundedCornerShape(11.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(42.dp)
                                        .testTag("btn_open_json_paste")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Storage,
                                        contentDescription = null,
                                        tint = Slate300,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Spacer(modifier = Modifier.size(4.dp))
                                    Text(
                                        text = "لصق / تصدير JSON",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.sp,
                                        color = Slate300
                                    )
                                }
                            }
                        }
                    }

                    if (isSyncing) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CircularProgressIndicator(
                                color = Amber400,
                                strokeWidth = 2.dp,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.size(8.dp))
                            Text(
                                text = "جاري مزامنة البيانات مع السحابة...",
                                fontSize = 12.sp,
                                color = Amber300,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    if (isSignedIn) {
                        HorizontalDivider(color = Slate800)

                        OutlinedButton(
                            onClick = onSignOut,
                            border = BorderStroke(1.dp, Rose500.copy(alpha = 0.5f)),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = Rose400
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(44.dp)
                                .testTag("btn_cloud_sign_out")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Logout,
                                contentDescription = "تسجيل الخروج",
                                modifier = Modifier.size(17.dp)
                            )
                            Spacer(modifier = Modifier.size(8.dp))
                            Text(
                                text = "تسجيل الخروج من الحساب",
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(28.dp))
                }
            }
        }
    }
}
