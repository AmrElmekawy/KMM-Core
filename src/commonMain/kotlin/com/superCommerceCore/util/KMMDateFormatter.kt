package com.superCommerceCore.util

expect object KMMDateFormatter {
    fun format(timestamp: Long, format: String): String
}