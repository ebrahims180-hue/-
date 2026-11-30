package com.example.ui.components

import android.annotation.SuppressLint
import android.view.ViewGroup
import android.webkit.DownloadListener
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.ui.theme.Emerald500
import com.example.ui.theme.Indigo600
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate800
import com.example.ui.theme.Slate900
import com.example.ui.theme.Slate950
import com.example.util.ExternalIntentHelper

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebViewScreen(
    onSwitchToNative: () -> Unit,
    onOpenCodeGuide: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var webViewRef by remember { mutableStateOf<WebView?>(null) }

    BackHandler {
        val wv = webViewRef
        if (wv != null && wv.canGoBack()) {
            wv.goBack()
        } else {
            onSwitchToNative()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Slate950)
    ) {
        // Control banner at top of WebView mode
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Slate900)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onSwitchToNative,
                    colors = ButtonDefaults.buttonColors(containerColor = Indigo600),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.testTag("btn_switch_to_native")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "العودة للوضع الأصلي"
                    )
                    Text(
                        text = "الواجهة الأصلية (Compose)",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }

                Button(
                    onClick = onOpenCodeGuide,
                    colors = ButtonDefaults.buttonColors(containerColor = Slate800),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.testTag("btn_webview_open_code")
                ) {
                    Icon(
                        imageVector = Icons.Default.Code,
                        contentDescription = "عرض الأكواد",
                        tint = Emerald500
                    )
                    Text(
                        text = "كود Java & Manifest",
                        fontSize = 11.sp,
                        color = Slate300,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }

            IconButton(
                onClick = { webViewRef?.reload() },
                modifier = Modifier.testTag("btn_reload_webview")
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "إعادة تحميل index.html",
                    tint = Color.White
                )
            }
        }

        AndroidView(
            modifier = Modifier
                .fillMaxSize()
                .testTag("android_webview_container"),
            factory = { ctx ->
                WebView(ctx).apply {
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                    setBackgroundColor(android.graphics.Color.parseColor("#070B14"))

                    settings.apply {
                        javaScriptEnabled = true
                        domStorageEnabled = true
                        databaseEnabled = true
                        allowFileAccess = true
                        allowContentAccess = true
                        loadWithOverviewMode = true
                        useWideViewPort = true
                        mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
                    }

                    webChromeClient = WebChromeClient()

                    webViewClient = object : WebViewClient() {
                        override fun shouldOverrideUrlLoading(
                            view: WebView?,
                            request: WebResourceRequest?
                        ): Boolean {
                            val url = request?.url?.toString() ?: return false
                            return ExternalIntentHelper.handleWebUrlOverride(context, url)
                        }

                        @Deprecated("Deprecated in Java")
                        override fun shouldOverrideUrlLoading(view: WebView?, url: String?): Boolean {
                            if (url == null) return false
                            return ExternalIntentHelper.handleWebUrlOverride(context, url)
                        }
                    }

                    setDownloadListener(
                        DownloadListener { url, _, _, mimeType, _ ->
                            if ((mimeType != null && mimeType.contains("text/calendar")) ||
                                url.startsWith("data:text/calendar") ||
                                url.endsWith(".ics")
                            ) {
                                ExternalIntentHelper.handleWebUrlOverride(context, url)
                            }
                        }
                    )

                    addJavascriptInterface(
                        object {
                            @android.webkit.JavascriptInterface
                            fun downloadApkToPhone() {
                                android.os.Handler(android.os.Looper.getMainLooper()).post {
                                    ExternalIntentHelper.downloadApkToDeviceDownloads(context)
                                }
                            }

                            @android.webkit.JavascriptInterface
                            fun shareApkToDrive() {
                                android.os.Handler(android.os.Looper.getMainLooper()).post {
                                    ExternalIntentHelper.shareApkFileToDrive(context)
                                }
                            }

                            @android.webkit.JavascriptInterface
                            fun exportJsonBackup(jsonStr: String) {
                                android.os.Handler(android.os.Looper.getMainLooper()).post {
                                    ExternalIntentHelper.saveBackupJsonToDownloads(context, jsonStr)
                                }
                            }

                            @android.webkit.JavascriptInterface
                            fun scheduleSubscriberReminder(
                                id: String,
                                name: String,
                                quota: Int,
                                price: Int,
                                renewalDay: Int,
                                enabled: Boolean
                            ) {
                                android.os.Handler(android.os.Looper.getMainLooper()).post {
                                    if (enabled) {
                                        val sub = com.example.model.Subscriber(
                                            id = id,
                                            lineId = "l1",
                                            name = name,
                                            phone = "",
                                            quota = quota,
                                            price = price,
                                            paid = false,
                                            renewalDay = renewalDay,
                                            reminderEnabled = true
                                        )
                                        com.example.util.ReminderScheduler.scheduleSubscriberReminder(context, sub)
                                    } else {
                                        com.example.util.ReminderScheduler.cancelSubscriberReminder(context, id)
                                    }
                                }
                            }

                            @android.webkit.JavascriptInterface
                            fun testSubscriberReminder(name: String, quota: Int, price: Int, renewalDay: Int) {
                                android.os.Handler(android.os.Looper.getMainLooper()).post {
                                    com.example.util.ReminderScheduler.sendImmediateTestNotification(
                                        context = context,
                                        name = name.ifBlank { "مشترك تجريبي" },
                                        quota = quota,
                                        price = price,
                                        renewalDay = renewalDay
                                    )
                                }
                            }
                        },
                        "AndroidBridge"
                    )

                    loadUrl("file:///android_asset/index.html")
                    webViewRef = this
                }
            }
        )
    }
}
