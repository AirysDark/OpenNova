package com.opennova.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.opennova.storage.DrawerStore

@Composable
fun DrawerTabs() {

    var selected by remember { mutableStateOf(0) }

    if (DrawerStore.tabs.isNotEmpty()) {
        TabRow(selected) {

            DrawerStore.tabs.forEachIndexed { index, tab ->

                Tab(

                    selected = selected == index,

                    onClick = {

                        selected = index

                    },

                    text = {

                        Text(tab.name)

                    }

                )

            }

        }
    }

}
