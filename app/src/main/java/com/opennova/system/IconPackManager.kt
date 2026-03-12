package com.opennova.system

object IconPackManager {

    private var activePack: String? = null

    fun setIconPack(packageName: String) {

        activePack = packageName

    }

    fun getIconPack(): String? {

        return activePack

    }

}
