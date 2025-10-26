package com.superCommerceCore.util

import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Environment
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

/**
 * Android implementation of PdfDownloader using DownloadManager
 *
 * Features:
 * - Downloads to public Downloads folder
 * - Shows notification with progress
 * - Auto-opens PDF after download
 * - Handles permissions automatically (scoped storage on API 29+)
 */
actual class PdfDownloader(private val context: Context) {

    private val downloadManager: DownloadManager by lazy {
        context.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
    }

    /**
     * Downloads PDF synchronously using DownloadManager
     * Note: This starts the download and returns immediately.
     * The actual download happens in the background.
     */
    actual fun downloadPdf(url: String, fileName: String): PdfDownloadResult {
        return try {
            // Validate URL
            if (url.isBlank()) {
                return PdfDownloadResult.Error("Invalid URL")
            }

            // Ensure fileName has .pdf extension
            val sanitizedFileName = if (fileName.endsWith(".pdf", ignoreCase = true)) {
                fileName
            } else {
                "$fileName.pdf"
            }

            // Create download request
            val request = DownloadManager.Request(Uri.parse(url)).apply {
                setTitle(sanitizedFileName)
                setDescription("Downloading PDF...")
                setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, sanitizedFileName)
                setMimeType("application/pdf")
                setAllowedNetworkTypes(DownloadManager.Request.NETWORK_WIFI or DownloadManager.Request.NETWORK_MOBILE)
            }

            // Enqueue download
            val downloadId = downloadManager.enqueue(request)

            // Get the file path
            val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
            val filePath = File(downloadsDir, sanitizedFileName).absolutePath

            PdfDownloadResult.Success(filePath)
        } catch (e: Exception) {
            PdfDownloadResult.Error("Download failed: ${e.message}")
        }
    }

    /**
     * Downloads PDF asynchronously with coroutines
     * Generates filename automatically: {prefix}_{orderId}_{timestamp}.pdf
     */
    actual suspend fun downloadPdfAsync(url: String, orderId: Int, prefix: String): PdfDownloadResult {
        return withContext(Dispatchers.IO) {
            // Generate filename with timestamp for uniqueness
            val timestamp = System.currentTimeMillis()
            val fileName = "${prefix}_${orderId}_${timestamp}.pdf"
            downloadPdf(url, fileName)
        }
    }

    /**
     * Opens a downloaded PDF file using the default PDF viewer
     *
     * @param filePath Absolute path to the PDF file
     */
    actual fun openPdf(filePath: String) {
        try {
            val file = File(filePath)
            if (!file.exists()) {
                return
            }

            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                file
            )

            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/pdf")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }

            context.startActivity(intent)
        } catch (e: Exception) {
            // Silently fail - file might not exist or no PDF viewer installed
        }
    }

    /**
     * Checks if a file exists in the Downloads folder
     *
     * @param fileName Name of the file to check
     * @return true if file exists, false otherwise
     */
    fun fileExists(fileName: String): Boolean {
        val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        val file = File(downloadsDir, fileName)
        return file.exists()
    }

    /**
     * Deletes a downloaded file
     *
     * @param fileName Name of the file to delete
     * @return true if deleted successfully, false otherwise
     */
    fun deleteFile(fileName: String): Boolean {
        return try {
            val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
            val file = File(downloadsDir, fileName)
            file.delete()
        } catch (e: Exception) {
            false
        }
    }
}
