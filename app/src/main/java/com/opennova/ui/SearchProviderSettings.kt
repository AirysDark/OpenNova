package com.opennova.ui

import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.opennova.core.SearchProvider
import com.opennova.core.SearchProviderEngine

@Composable
fun SearchProviderSettings() {

    var provider by remember {
        mutableStateOf(
            SearchProviderEngine.provider
        )
    }

    DropdownMenu(
        expanded = true,
        onDismissRequest = {}
    ) {
        SearchProvider.entries.forEach {
            DropdownMenuItem(
                text = {
                    Text(it.name)
                },
                onClick = {
                    provider = it
                    SearchProviderEngine.provider = it
                }
            )
        }
    }

}
