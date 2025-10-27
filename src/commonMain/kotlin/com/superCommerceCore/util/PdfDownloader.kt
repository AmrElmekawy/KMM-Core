package com.superCommerceCore.util

/**
 * Platform-specific PDF downloader
 *
 * Downloads PDF files and saves them to the appropriate platform location:
 * - Android: Downloads folder
 * - iOS: Documents folder
 *
 * Usage:
 * ```kotlin
 * val pdfDownloader = PdfDownloader(context) // Android
 * val result = pdfDownloader.downloadPdf("https://example.com/invoice.pdf", "invoice.pdf")
 *
 * when (result) {
 *     is PdfDownloadResult.Success -> println("Saved to: ${result.filePath}")
 *     is PdfDownloadResult.Error -> println("Error: ${result.message}")
 * }
 * ```
 */
expect class PdfDownloader {
    /**
     * Downloads a PDF file synchronously (blocking)
     *
     * @param url The URL of the PDF file to download
     * @param fileName The desired filename (e.g., "invoice_123.pdf")
     * @return PdfDownloadResult indicating success or failure
     */
    fun downloadPdf(url: String, fileName: String): PdfDownloadResult

    /**
     * Downloads a PDF file asynchronously (non-blocking)
     *
     * @param url The URL of the PDF file to download
     * @param orderId The order ID to include in the filename
     * @param prefix The prefix for the filename (e.g., "Invoice", "ReturnedInvoice")
     * @return PdfDownloadResult indicating success or failure
     */
    suspend fun downloadPdfAsync(url: String, orderId: Int, prefix: String = "Invoice"): PdfDownloadResult

    /**
     * Opens a downloaded PDF file
     * - iOS: Shows share sheet with Quick Look, Save to Files, Share options
     * - Android: Opens with default PDF viewer
     *
     * @param filePath Absolute path to the PDF file
     */
    fun openPdf(filePath: String)
}

/**
 * Result of a PDF download operation
 */
sealed class PdfDownloadResult {
    /**
     * Download completed successfully
     * @property filePath The absolute path where the file was saved
     */
    data class Success(val filePath: String) : PdfDownloadResult()

    /**
     * Download failed
     * @property message Error message describing what went wrong
     */
    data class Error(val message: String) : PdfDownloadResult()
}
