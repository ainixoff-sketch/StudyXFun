package com.example.util

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream

object PdfGenerator {

    private fun pdfDir(context: Context): File {
        val dir = File(context.filesDir, "pdfs")
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    fun getDownloadedPdfs(context: Context): List<File> {
        return pdfDir(context)
            .listFiles { file -> file.isFile && file.extension.equals("pdf", ignoreCase = true) }
            ?.sortedByDescending { it.lastModified() }
            ?: emptyList()
    }

    fun generateStudyPdf(
        context: Context,
        fileNameSlug: String,
        title: String,
        subtitle: String,
        sections: List<Pair<String, String>>
    ): File {
        val safeName = fileNameSlug.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(60)
        val outFile = File(pdfDir(context), "$safeName.pdf")

        val pageWidth = 595
        val pageHeight = 842
        val margin = 40
        val contentWidth = pageWidth - margin * 2

        val document = PdfDocument()
        var pageNumber = 1
        var pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create()
        var page = document.startPage(pageInfo)
        var canvas = page.canvas

        val headerBgPaint = Paint().apply {
            color = Color.rgb(30, 58, 138)
            style = Paint.Style.FILL
        }
        val titlePaint = TextPaint().apply {
            color = Color.WHITE
            textSize = 18f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            isAntiAlias = true
        }
        val subtitlePaint = TextPaint().apply {
            color = Color.rgb(219, 234, 254)
            textSize = 11f
            isAntiAlias = true
        }
        val headingPaint = TextPaint().apply {
            color = Color.rgb(124, 58, 237)
            textSize = 13.5f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            isAntiAlias = true
        }
        val bodyPaint = TextPaint().apply {
            color = Color.rgb(15, 23, 42)
            textSize = 11f
            isAntiAlias = true
        }
        val footerPaint = TextPaint().apply {
            color = Color.rgb(100, 116, 139)
            textSize = 9.5f
            isAntiAlias = true
        }

        fun drawHeader() {
            canvas.drawRect(0f, 0f, pageWidth.toFloat(), 84f, headerBgPaint)
            canvas.drawText("StudyXFun | Class 9 CBSE & NCERT (2026-27)", margin.toFloat(), 28f, subtitlePaint)
            val titleLayout = StaticLayout.Builder.obtain(title, 0, title.length, titlePaint, contentWidth)
                .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                .setMaxLines(2)
                .build()
            canvas.save()
            canvas.translate(margin.toFloat(), 36f)
            titleLayout.draw(canvas)
            canvas.restore()
            canvas.drawText(subtitle, margin.toFloat(), 102f, footerPaint)
        }

        fun drawFooter(num: Int) {
            canvas.drawText("StudyXFun - Learn Smart. Practice More. Score Better.  |  Page $num", margin.toFloat(), (pageHeight - 24).toFloat(), footerPaint)
        }

        drawHeader()
        var cursorY = 122f

        for ((heading, body) in sections) {
            val headLayout = StaticLayout.Builder.obtain(heading, 0, heading.length, headingPaint, contentWidth)
                .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                .build()
            val bodyLayout = StaticLayout.Builder.obtain(body, 0, body.length, bodyPaint, contentWidth)
                .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                .setLineSpacing(2f, 1.15f)
                .build()

            val neededHeight = headLayout.height + bodyLayout.height + 20f
            if (cursorY + neededHeight > pageHeight - 50f) {
                drawFooter(pageNumber)
                document.finishPage(page)
                pageNumber++
                pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create()
                page = document.startPage(pageInfo)
                canvas = page.canvas
                cursorY = 48f
            }

            canvas.save()
            canvas.translate(margin.toFloat(), cursorY)
            headLayout.draw(canvas)
            canvas.restore()
            cursorY += headLayout.height + 6f

            canvas.save()
            canvas.translate(margin.toFloat(), cursorY)
            bodyLayout.draw(canvas)
            canvas.restore()
            cursorY += bodyLayout.height + 16f
        }

        drawFooter(pageNumber)
        document.finishPage(page)

        FileOutputStream(outFile).use { stream ->
            document.writeTo(stream)
        }
        document.close()
        return outFile
    }

    fun getUriForFile(context: Context, file: File): Uri {
        return FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
    }

    fun sharePdf(context: Context, file: File, chooserTitle: String) {
        val uri = getUriForFile(context, file)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, chooserTitle))
    }

    fun shareText(context: Context, subject: String, body: String, chooserTitle: String) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
        }
        context.startActivity(Intent.createChooser(intent, chooserTitle))
    }
}
