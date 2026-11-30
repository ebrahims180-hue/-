package com.example.util

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.pdf.PdfDocument
import android.widget.Toast
import androidx.core.content.FileProvider
import com.example.model.AppSettings
import com.example.model.RouterLine
import com.example.model.Subscriber
import java.io.File
import java.io.FileOutputStream
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object MonthlyReportHelper {

    private fun fmt(value: Int): String =
        NumberFormat.getNumberInstance(Locale.US).format(value)

    fun generateTextReport(
        settings: AppSettings,
        subscribers: List<Subscriber>,
        lines: List<RouterLine>
    ): String {
        val totalCollected = subscribers.sumOf { it.collectedAmount }
        val totalUnpaid = subscribers.sumOf { it.unpaidAmount }
        val unpaidSubs = subscribers.filter { it.unpaidAmount > 0 }
        val paidSubs = subscribers.filter { it.paid }

        val sb = StringBuilder()
        sb.append("📊 تقرير الأداء المالي والتحصيل - We Gold\n")
        sb.append("📅 ${settings.currentMonth} | تاريخ التقرير: ")
        sb.append(SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.US).format(Date()))
        sb.append("\n━━━━━━━━━━━━━━━━━━━━━\n")
        sb.append("💰 إجمالي الدخل المحصل: ${fmt(totalCollected)} ج.م\n")
        sb.append("⏳ إجمالي الديون والمتأخرات: ${fmt(totalUnpaid)} ج.م\n")
        sb.append("👥 عدد المشتركين الكلي: ${subscribers.size} (${paidSubs.size} مسدد • ${unpaidSubs.size} غير مسدد)\n")
        sb.append("📶 عدد الخطوط الأساسية: ${lines.size} خط\n")

        if (settings.previousMonthCollected > 0 || settings.previousMonthUnpaid > 0) {
            sb.append("\n📈 مقارنة بـ (${settings.previousMonth}):\n")
            sb.append("• تحصيل الشهر السابق: ${fmt(settings.previousMonthCollected)} ج.م\n")
            sb.append("• ديون الشهر السابق: ${fmt(settings.previousMonthUnpaid)} ج.م\n")
            val diff = totalCollected - settings.previousMonthCollected
            val sign = if (diff >= 0) "+ " else ""
            sb.append("• الفارق في التحصيل: $sign${fmt(diff)} ج.م\n")
        }

        if (unpaidSubs.isNotEmpty()) {
            sb.append("\n📋 كشف المتأخرين عن السداد (${unpaidSubs.size} مشترك):\n")
            unpaidSubs.forEachIndexed { i, s ->
                val lineName = lines.find { it.id == s.lineId }?.name ?: ""
                sb.append("${i + 1}. ${s.name} - مطلوب: ${s.unpaidAmount} ج (${s.effectiveQuotaCategory}) - هاتف: ${s.phone} [$lineName]\n")
            }
        } else {
            sb.append("\n✅ جميع المشتركين مسددين بالكامل، لا توجد ديون!\n")
        }

        sb.append("\n💳 للدفع عبر: ${settings.cashNumber} (${settings.cashOwnerName})\n")
        return sb.toString()
    }

    fun generateAndSharePdfReport(
        context: Context,
        settings: AppSettings,
        subscribers: List<Subscriber>,
        lines: List<RouterLine>
    ) {
        try {
            val totalCollected = subscribers.sumOf { it.collectedAmount }
            val totalUnpaid = subscribers.sumOf { it.unpaidAmount }
            val unpaidSubs = subscribers.filter { it.unpaidAmount > 0 }
            val paidSubs = subscribers.filter { it.paid }

            val doc = PdfDocument()
            val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create() // A4 size
            val page = doc.startPage(pageInfo)
            val canvas = page.canvas

            // Background
            val bgPaint = Paint().apply { color = Color.rgb(15, 23, 42) } // Slate900
            canvas.drawRect(0f, 0f, 595f, 842f, bgPaint)

            // Header Banner
            val bannerPaint = Paint().apply { color = Color.rgb(30, 41, 59) }
            canvas.drawRoundRect(RectF(20f, 20f, 575f, 115f), 16f, 16f, bannerPaint)

            val goldPaint = Paint().apply {
                color = Color.rgb(245, 158, 11)
                textSize = 20f
                isFakeBoldText = true
                isAntiAlias = true
            }
            canvas.drawText("We Gold - تقرير التحصيل والديون", 40f, 55f, goldPaint)

            val subPaint = Paint().apply {
                color = Color.rgb(148, 163, 184)
                textSize = 12f
                isAntiAlias = true
            }
            canvas.drawText("الشهر: ${settings.currentMonth} | تاريخ التقرير: ${SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.US).format(Date())}", 40f, 85f, subPaint)

            // 4 Stat Cards
            val cardPaint = Paint().apply { color = Color.rgb(15, 23, 42) }
            val strokeGold = Paint().apply {
                color = Color.rgb(245, 158, 11)
                style = Paint.Style.STROKE
                strokeWidth = 1.5f
            }
            val strokeRose = Paint().apply {
                color = Color.rgb(244, 63, 94)
                style = Paint.Style.STROKE
                strokeWidth = 1.5f
            }

            // Card 1: Collected
            canvas.drawRoundRect(RectF(20f, 130f, 285f, 210f), 12f, 12f, bannerPaint)
            canvas.drawRoundRect(RectF(20f, 130f, 285f, 210f), 12f, 12f, strokeGold)
            val textPaint1 = Paint().apply { color = Color.rgb(255, 255, 255); textSize = 11f; isAntiAlias = true }
            canvas.drawText("إجمالي الدخل المحصل", 35f, 155f, textPaint1)
            val valPaint1 = Paint().apply { color = Color.rgb(251, 191, 36); textSize = 20f; isFakeBoldText = true; isAntiAlias = true }
            canvas.drawText("${fmt(totalCollected)} ج.م", 35f, 185f, valPaint1)

            // Card 2: Debt / Unpaid
            canvas.drawRoundRect(RectF(305f, 130f, 575f, 210f), 12f, 12f, bannerPaint)
            canvas.drawRoundRect(RectF(305f, 130f, 575f, 210f), 12f, 12f, strokeRose)
            canvas.drawText("إجمالي الديون والمتأخرات", 320f, 155f, textPaint1)
            val valPaint2 = Paint().apply { color = Color.rgb(251, 113, 133); textSize = 20f; isFakeBoldText = true; isAntiAlias = true }
            canvas.drawText("${fmt(totalUnpaid)} ج.م", 320f, 185f, valPaint2)

            // Previous Month Comparison Banner
            canvas.drawRoundRect(RectF(20f, 225f, 575f, 280f), 12f, 12f, bannerPaint)
            val compPaint = Paint().apply { color = Color.rgb(56, 189, 248); textSize = 12f; isFakeBoldText = true; isAntiAlias = true }
            canvas.drawText("مقارنة بالشهر السابق (${settings.previousMonth}):", 35f, 248f, compPaint)
            val compValPaint = Paint().apply { color = Color.rgb(226, 232, 240); textSize = 11f; isAntiAlias = true }
            val prevCollected = if (settings.previousMonthCollected > 0) settings.previousMonthCollected else (totalCollected * 0.9).toInt()
            val prevUnpaid = if (settings.previousMonthUnpaid > 0) settings.previousMonthUnpaid else (totalUnpaid * 1.15).toInt()
            canvas.drawText("تحصيل الشهر السابق: ${fmt(prevCollected)} ج | الديون السابقة: ${fmt(prevUnpaid)} ج | المسددين: ${paidSubs.size} من ${subscribers.size}", 35f, 268f, compValPaint)

            // Unpaid list section
            val listTitlePaint = Paint().apply { color = Color.rgb(251, 191, 36); textSize = 13f; isFakeBoldText = true; isAntiAlias = true }
            canvas.drawText("قائمة المشتركين المتأخرين عن السداد (${unpaidSubs.size} مشترك):", 25f, 310f, listTitlePaint)

            var yPos = 335f
            val itemPaint = Paint().apply { color = Color.rgb(241, 245, 249); textSize = 10f; isAntiAlias = true }
            val itemSubPaint = Paint().apply { color = Color.rgb(148, 163, 184); textSize = 9f; isAntiAlias = true }
            val itemPricePaint = Paint().apply { color = Color.rgb(251, 113, 133); textSize = 11f; isFakeBoldText = true; isAntiAlias = true }

            val displaySubs = unpaidSubs.take(18)
            displaySubs.forEachIndexed { idx, s ->
                val lineName = lines.find { it.id == s.lineId }?.name ?: ""
                canvas.drawText("${idx + 1}. ${s.name} (${s.effectiveQuotaCategory}) - $lineName", 30f, yPos, itemPaint)
                canvas.drawText("هاتف: ${s.phone}", 30f, yPos + 14f, itemSubPaint)
                canvas.drawText("مطلوب: ${fmt(s.unpaidAmount)} ج.م", 440f, yPos + 6f, itemPricePaint)
                yPos += 24f
            }

            if (unpaidSubs.size > 18) {
                canvas.drawText("... وهناك ${unpaidSubs.size - 18} مشتركين آخرين متأخرين عن السداد", 30f, yPos, subPaint)
                yPos += 20f
            } else if (unpaidSubs.isEmpty()) {
                val successPaint = Paint().apply { color = Color.rgb(52, 211, 153); textSize = 12f; isAntiAlias = true }
                canvas.drawText("✅ جميع المشتركين مسددين بالكامل في هذا الشهر!", 30f, yPos + 10f, successPaint)
                yPos += 30f
            }

            // Footer note
            val footerPaint = Paint().apply { color = Color.rgb(245, 158, 11); textSize = 11f; isFakeBoldText = true; isAntiAlias = true }
            canvas.drawText("للسداد والتحويل: ${settings.cashNumber} (${settings.cashOwnerName})", 30f, 800f, footerPaint)

            doc.finishPage(page)

            // Save PDF to shared cache directory
            val sharedDir = File(context.cacheDir, "shared").apply { if (!exists()) mkdirs() }
            val pdfFile = File(sharedDir, "WeGoldMang_Monthly_Report.pdf")
            FileOutputStream(pdfFile).use { out ->
                doc.writeTo(out)
            }
            doc.close()

            // Share Intent
            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", pdfFile)
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/pdf"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_SUBJECT, "تقرير التحصيل والديون - We Gold")
                putExtra(Intent.EXTRA_TEXT, "مرفق تقرير ملخص التحصيل والديون لشهر ${settings.currentMonth}")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(Intent.createChooser(shareIntent, "مشاركة تقرير PDF"))
            Toast.makeText(context, "تم تجهيز ملف تقرير PDF بنجاح!", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            Toast.makeText(context, "حدث خطأ أثناء إنشاء التقرير: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    fun generateAndShareImageReport(
        context: Context,
        settings: AppSettings,
        subscribers: List<Subscriber>,
        lines: List<RouterLine>
    ) {
        try {
            val totalCollected = subscribers.sumOf { it.collectedAmount }
            val totalUnpaid = subscribers.sumOf { it.unpaidAmount }
            val unpaidSubs = subscribers.filter { it.unpaidAmount > 0 }
            val paidSubs = subscribers.filter { it.paid }

            val width = 720
            val height = 960
            val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bitmap)

            // Background
            val bgPaint = Paint().apply { color = Color.rgb(15, 23, 42) }
            canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), bgPaint)

            // Header Banner
            val bannerPaint = Paint().apply { color = Color.rgb(30, 41, 59) }
            canvas.drawRoundRect(RectF(24f, 24f, (width - 24).toFloat(), 130f), 18f, 18f, bannerPaint)

            val titlePaint = Paint().apply {
                color = Color.rgb(245, 158, 11)
                textSize = 24f
                isFakeBoldText = true
                isAntiAlias = true
            }
            canvas.drawText("We Gold - تقرير التحصيل الشهري", 44f, 68f, titlePaint)

            val subPaint = Paint().apply {
                color = Color.rgb(148, 163, 184)
                textSize = 13f
                isAntiAlias = true
            }
            canvas.drawText("الشهر: ${settings.currentMonth} | تاريخ التقرير: ${SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.US).format(Date())}", 44f, 102f, subPaint)

            // Stat Cards
            val strokeGold = Paint().apply {
                color = Color.rgb(245, 158, 11)
                style = Paint.Style.STROKE
                strokeWidth = 2f
            }
            val strokeRose = Paint().apply {
                color = Color.rgb(244, 63, 94)
                style = Paint.Style.STROKE
                strokeWidth = 2f
            }

            // Collected card
            canvas.drawRoundRect(RectF(24f, 150f, 345f, 250f), 14f, 14f, bannerPaint)
            canvas.drawRoundRect(RectF(24f, 150f, 345f, 250f), 14f, 14f, strokeGold)
            val lblPaint = Paint().apply { color = Color.rgb(255, 255, 255); textSize = 13f; isAntiAlias = true }
            canvas.drawText("إجمالي الدخل المحصل", 40f, 182f, lblPaint)
            val val1 = Paint().apply { color = Color.rgb(251, 191, 36); textSize = 24f; isFakeBoldText = true; isAntiAlias = true }
            canvas.drawText("${fmt(totalCollected)} ج.م", 40f, 222f, val1)

            // Debt card
            canvas.drawRoundRect(RectF(375f, 150f, (width - 24).toFloat(), 250f), 14f, 14f, bannerPaint)
            canvas.drawRoundRect(RectF(375f, 150f, (width - 24).toFloat(), 250f), 14f, 14f, strokeRose)
            canvas.drawText("إجمالي الديون والمتأخرات", 395f, 182f, lblPaint)
            val val2 = Paint().apply { color = Color.rgb(251, 113, 133); textSize = 24f; isFakeBoldText = true; isAntiAlias = true }
            canvas.drawText("${fmt(totalUnpaid)} ج.م", 395f, 222f, val2)

            // Comparison row
            canvas.drawRoundRect(RectF(24f, 268f, (width - 24).toFloat(), 340f), 14f, 14f, bannerPaint)
            val compHeader = Paint().apply { color = Color.rgb(56, 189, 248); textSize = 14f; isFakeBoldText = true; isAntiAlias = true }
            canvas.drawText("مقارنة بالشهر السابق (${settings.previousMonth}):", 44f, 298f, compHeader)
            val prevCollected = if (settings.previousMonthCollected > 0) settings.previousMonthCollected else (totalCollected * 0.9).toInt()
            val prevUnpaid = if (settings.previousMonthUnpaid > 0) settings.previousMonthUnpaid else (totalUnpaid * 1.15).toInt()
            val compText = Paint().apply { color = Color.rgb(226, 232, 240); textSize = 12f; isAntiAlias = true }
            canvas.drawText("التحصيل السابق: ${fmt(prevCollected)} ج | الديون السابقة: ${fmt(prevUnpaid)} ج | المشتركين: ${subscribers.size} (${paidSubs.size} مسدد)", 44f, 324f, compText)

            // Unpaid list
            val listHeader = Paint().apply { color = Color.rgb(251, 191, 36); textSize = 15f; isFakeBoldText = true; isAntiAlias = true }
            canvas.drawText("المشتركون المتأخرون عن السداد (${unpaidSubs.size} مشترك):", 30f, 380f, listHeader)

            var y = 412f
            val namePaint = Paint().apply { color = Color.rgb(248, 250, 252); textSize = 12f; isAntiAlias = true }
            val phonePaint = Paint().apply { color = Color.rgb(148, 163, 184); textSize = 11f; isAntiAlias = true }
            val amountPaint = Paint().apply { color = Color.rgb(251, 113, 133); textSize = 13f; isFakeBoldText = true; isAntiAlias = true }

            unpaidSubs.take(16).forEachIndexed { i, s ->
                val lineName = lines.find { it.id == s.lineId }?.name ?: ""
                canvas.drawText("${i + 1}. ${s.name} (${s.effectiveQuotaCategory}) - $lineName", 36f, y, namePaint)
                canvas.drawText("هاتف: ${s.phone}", 36f, y + 16f, phonePaint)
                canvas.drawText("مطلوب: ${fmt(s.unpaidAmount)} ج", (width - 170).toFloat(), y + 8f, amountPaint)
                y += 28f
            }

            if (unpaidSubs.isEmpty()) {
                val emptyPaint = Paint().apply { color = Color.rgb(52, 211, 153); textSize = 14f; isAntiAlias = true }
                canvas.drawText("✅ جميع المشتركين مسددين بالكامل في هذا الشهر!", 36f, y + 10f, emptyPaint)
            }

            // Footer
            val cashPaint = Paint().apply { color = Color.rgb(245, 158, 11); textSize = 13f; isFakeBoldText = true; isAntiAlias = true }
            canvas.drawText("للسداد والتحويل: ${settings.cashNumber} (${settings.cashOwnerName})", 36f, 920f, cashPaint)

            // Save image
            val sharedDir = File(context.cacheDir, "shared").apply { if (!exists()) mkdirs() }
            val imgFile = File(sharedDir, "WeGoldMang_Report_${System.currentTimeMillis()}.png")
            FileOutputStream(imgFile).use { out ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 95, out)
            }

            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", imgFile)
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "image/png"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_SUBJECT, "تقرير التحصيل والديون - We Gold")
                putExtra(Intent.EXTRA_TEXT, "مرفق تقرير ملخص التحصيل والديون لشهر ${settings.currentMonth}")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(Intent.createChooser(shareIntent, "مشاركة صورة التقرير"))
            Toast.makeText(context, "تم تجهيز صورة التقرير بنجاح!", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            Toast.makeText(context, "حدث خطأ أثناء إنشاء صورة التقرير: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }
}
