package com.opennova.core

import android.util.Log

object LauncherCrashHandler : Thread.UncaughtExceptionHandler {

    override fun uncaughtException(
        thread: Thread,
        throwable: Throwable
    ) {

        Log.e("OpenNovaCrash", throwable.stackTraceToString())

    }

}
