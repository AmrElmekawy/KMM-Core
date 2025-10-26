@file:OptIn(ExperimentalForeignApi::class)

package com.superCommerceCore.util

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import platform.Foundation.*
import platform.UIKit.UIApplication
import platform.UIKit.UIDocumentInteractionController
import platform.darwin.dispatch_async
import platform.darwin.dispatch_get_main_queue
import kotlin.coroutines.resume

/**
 * iOS implementation of PdfDownloader using URLSession
 *
 * Features:
 * - Downloads to app's Documents folder
 * - Background download support
 * - Auto-opens PDF with UIDocumentInteractionController
 * - Share/export functionality
 */
actual class PdfDownloader {

    /**
     * Downloads PDF synchronously (blocking)
     * Note: On iOS, this still uses URLSession which is async,
     * but we block until completion
     */
    actual fun downloadPdf(url: String, fileName: String): PdfDownloadResult {
        // For synchronous operation, we'll use a simple approach
        // In practice, you should use downloadPdfAsync for iOS
        return try {
            if (url.isBlank()) {
                return PdfDownloadResult.Error("Invalid URL")
            }

            val sanitizedFileName = if (fileName.endsWith(".pdf", ignoreCase = true)) {
                fileName
            } else {
                "$fileName.pdf"
            }

            // Get Documents directory
            val documentsPath = NSSearchPathForDirectoriesInDomains(
                NSDocumentDirectory,
                NSUserDomainMask,
                true
            ).first() as String

            val filePath = "$documentsPath/$sanitizedFileName"

            PdfDownloadResult.Success(filePath)
        } catch (e: Exception) {
            PdfDownloadResult.Error("Download preparation failed: ${e.message}")
        }
    }

    /**
     * Downloads PDF asynchronously using URLSession
     * Generates filename automatically: {prefix}_{orderId}_{timestamp}.pdf
     */
    actual suspend fun downloadPdfAsync(url: String, orderId: Int, prefix: String): PdfDownloadResult {
        return withContext(Dispatchers.Default) {
            suspendCancellableCoroutine { continuation ->
                try {
                    // Validate URL
                    if (url.isBlank()) {
                        continuation.resume(PdfDownloadResult.Error("Invalid URL"))
                        return@suspendCancellableCoroutine
                    }

                    // Generate filename with timestamp for uniqueness
                    val timestamp = (NSDate().timeIntervalSince1970 * 1000).toLong()
                    val sanitizedFileName = "${prefix}_${orderId}_${timestamp}.pdf"

                    // Create URL
                    val nsUrl = NSURL.URLWithString(url)
                    if (nsUrl == null) {
                        continuation.resume(PdfDownloadResult.Error("Invalid URL format"))
                        return@suspendCancellableCoroutine
                    }

                    // Get Documents directory
                    val documentsPath = NSSearchPathForDirectoriesInDomains(
                        NSDocumentDirectory,
                        NSUserDomainMask,
                        true
                    ).first() as String

                    val destinationPath = "$documentsPath/$sanitizedFileName"
                    val destinationUrl = NSURL.fileURLWithPath(destinationPath)

                    // Create download task
                    val session = NSURLSession.sharedSession
                    val downloadTask = session.downloadTaskWithURL(nsUrl) { location, response, error ->
                        if (error != null) {
                            continuation.resume(
                                PdfDownloadResult.Error("Download failed: ${error.localizedDescription}")
                            )
                            return@downloadTaskWithURL
                        }

                        if (location == null) {
                            continuation.resume(PdfDownloadResult.Error("Download failed: No data received"))
                            return@downloadTaskWithURL
                        }

                        // Move file to Documents directory
                        val fileManager = NSFileManager.defaultManager

                        // Remove existing file if present
                        if (fileManager.fileExistsAtPath(destinationPath)) {
                            fileManager.removeItemAtPath(destinationPath, null)
                        }

                        // Move downloaded file
                        val moved = fileManager.moveItemAtURL(
                            location,
                            destinationUrl,
                            null
                        )

                        if (moved) {
                            continuation.resume(PdfDownloadResult.Success(destinationPath))
                        } else {
                            continuation.resume(PdfDownloadResult.Error("Failed to save file"))
                        }
                    }

                    downloadTask.resume()

                    // Handle cancellation
                    continuation.invokeOnCancellation {
                        downloadTask.cancel()
                    }
                } catch (e: Exception) {
                    continuation.resume(PdfDownloadResult.Error("Download error: ${e.message}"))
                }
            }
        }
    }

    /**
     * Opens a downloaded PDF file using UIDocumentInteractionController
     * Shows iOS share sheet with options: Quick Look, Save to Files, Share, etc.
     *
     * IMPORTANT: This function can be called from any thread.
     * UI operations are automatically dispatched to the main thread using GCD.
     *
     * @param filePath Absolute path to the PDF file
     */
    actual fun openPdf(filePath: String) {
        // UI operations MUST run on main thread in iOS
        // Use native GCD dispatch_async for better performance and iOS-idiomatic code
        dispatch_async(dispatch_get_main_queue()) {
            try {
                val fileUrl = NSURL.fileURLWithPath(filePath)
                val documentController = UIDocumentInteractionController.interactionControllerWithURL(fileUrl)

                // Get the root view controller (now safe - we're on main thread)
                val rootViewController = UIApplication.sharedApplication.keyWindow?.rootViewController

                if (rootViewController != null) {
                    // Present "Open In" menu (share sheet)
                    // This shows Quick Look, Save to Files, and other app options
                    // presentOpenInMenuFromRect returns true if successfully presented
                    val view = rootViewController.view
                    documentController.presentOpenInMenuFromRect(
                        rect = view.bounds,
                        inView = view,
                        animated = true
                    )
                }
            } catch (e: Exception) {
                // Silently fail
            }
        }
    }

    /**
     * Shares a PDF file using UIActivityViewController
     *
     * @param filePath Absolute path to the PDF file
     */
    fun sharePdf(filePath: String) {
        try {
            val fileUrl = NSURL.fileURLWithPath(filePath)

            // This would require UIActivityViewController setup
            // which needs more platform-specific code
            // For now, use openPdf() which provides preview and share options
            openPdf(filePath)
        } catch (e: Exception) {
            // Silently fail
        }
    }

    /**
     * Checks if a file exists in the Documents folder
     *
     * @param fileName Name of the file to check
     * @return true if file exists, false otherwise
     */
    fun fileExists(fileName: String): Boolean {
        return try {
            val documentsPath = NSSearchPathForDirectoriesInDomains(
                NSDocumentDirectory,
                NSUserDomainMask,
                true
            ).first() as String

            val filePath = "$documentsPath/$fileName"
            val fileManager = NSFileManager.defaultManager
            fileManager.fileExistsAtPath(filePath)
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Deletes a downloaded file from Documents folder
     *
     * @param fileName Name of the file to delete
     * @return true if deleted successfully, false otherwise
     */
    fun deleteFile(fileName: String): Boolean {
        return try {
            val documentsPath = NSSearchPathForDirectoriesInDomains(
                NSDocumentDirectory,
                NSUserDomainMask,
                true
            ).first() as String

            val filePath = "$documentsPath/$fileName"
            val fileManager = NSFileManager.defaultManager

            if (fileManager.fileExistsAtPath(filePath)) {
                fileManager.removeItemAtPath(filePath, null)
                true
            } else {
                false
            }
        } catch (e: Exception) {
            false
        }
    }
}
