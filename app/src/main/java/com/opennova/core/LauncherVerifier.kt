package com.opennova.core

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager

object LauncherVerifier {

    fun isDefaultLauncher(context: Context): Boolean {

        val intent = Intent(Intent.ACTION_MAIN)
        intent.addCategory(Intent.CATEGORY_HOME)

        val resolve = context.packageManager.resolveActivity(
            intent,
            PackageManager.MATCH_DEFAULT_ONLY
        )

        return resolve?.activityInfo?.packageName == context.packageName
    }

}
