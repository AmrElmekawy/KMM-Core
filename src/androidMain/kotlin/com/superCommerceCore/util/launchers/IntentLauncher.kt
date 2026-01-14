package com.superCommerceCore.util.launchers

import android.content.ContentUris
import android.content.Context
import android.content.Intent
import android.net.Uri

class IntentLauncher(private val context: Context) : IIntentLauncher {

    override fun launchEmail(
        email: String,
        subject: String?,
        body: String?,
    ) = try {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:")
            flags = Intent.FLAG_ACTIVITY_NEW_TASK

            putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
            subject?.let {
                putExtra(Intent.EXTRA_SUBJECT, it)
            }
            body?.let {
                putExtra(Intent.EXTRA_TEXT, it)
            }
        }

        context.startActivity(intent)
    } catch (_: Throwable) {
        // TODO will handle this issue
//        Toast.makeText(
//            context,
//            MR.strings.no_email_apps_found_on_your_device,
//            Toast.LENGTH_LONG
//        ).show()
    }


    override fun launchShareText(text: String) {
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, text)
            type = "text/plain"
        }

        val shareIntent = Intent.createChooser(sendIntent, null).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }

        context.startActivity(shareIntent)
    }

    override fun launchPhone(phone: String) = try {
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:$phone")
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        context.startActivity(intent)
    } catch (t: Throwable) {
        // TODO will handle this issue
//        Toast.makeText(
//            context,
//            MR.strings.no_phone_apps_found_on_your_device,
//            Toast.LENGTH_LONG
//        ).show()
    }

    override fun launchBrowser(url: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            context.startActivity(intent)
        } catch (_: Throwable) {
            // TODO will handle this issue
//            Toast.makeText(
//                context,
//                MR.strings.no_browser_installed,
//                Toast.LENGTH_LONG
//            ).show()
        }
    }

    override fun launchMaps(latitude: Double, longitude: Double) {
        try {
            val uri = Uri.parse("google.navigation:q=$latitude,$longitude")
            val intent = Intent(Intent.ACTION_VIEW, uri).apply {
                setPackage("com.google.android.apps.maps")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            if (intent.resolveActivity(context.packageManager) != null) {
                context.startActivity(intent)
            }
        } catch (t: Throwable) {
            println("launchMaps: error ${t.message}")
            // TODO will handle this issue
//            Toast.makeText(
//                context,
//                MR.strings.no_browser_installed,
//                Toast.LENGTH_LONG
//            ).show()
        }
    }

    override fun killApp() {
        Runtime.getRuntime().exit(0)
    }

    override fun launchMessenger(chatToken: String): Boolean {
        return try {
            var uri = Uri.parse("fb-messenger://user/")
            uri = ContentUris.withAppendedId(uri, chatToken.toLongOrNull() ?: 0L)
            val intent = Intent(Intent.ACTION_VIEW, uri).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            context.startActivity(intent)
            true
        } catch (e: Exception) {
            println("launchMessenger: error ${e.message}")
            false
        }
    }
}