package com.opennova.core

object BadgeEngine {

    private val badgeMap = mutableMapOf<String, Int>()

    fun setBadge(packageName: String, count: Int) {
        badgeMap[packageName] = count
    }

    fun getBadge(packageName: String): Int {
        return badgeMap[packageName] ?: 0
    }

}
