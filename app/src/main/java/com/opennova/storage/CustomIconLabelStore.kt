package com.opennova.storage

object CustomIconLabelStore {

    private val labels = mutableMapOf<String, String>()

    fun setLabel(
        packageName: String,
        label: String
    ) {
        labels[packageName] = label
    }

    fun getLabel(
        packageName: String,
        defaultLabel: String
    ): String {
        return labels[packageName] ?: defaultLabel
    }

}
