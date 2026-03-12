package com.opennova.storage

object HiddenAppsStore {

    val hidden = mutableSetOf<String>()

    fun hide(packageName: String) {

        hidden.add(packageName)

    }

    fun isHidden(packageName: String): Boolean {

        return hidden.contains(packageName)

    }

}
