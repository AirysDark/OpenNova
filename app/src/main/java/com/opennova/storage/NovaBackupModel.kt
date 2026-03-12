package com.opennova.storage

data class NovaBackup(
    val settings: Map<String, String>,
    val layout: String,
    val folders: String
)
