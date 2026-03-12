package com.opennova.core

enum class SearchProvider {
    GOOGLE,
    DUCKDUCKGO
}

object SearchProviderEngine {
    var provider: SearchProvider = SearchProvider.GOOGLE
}
