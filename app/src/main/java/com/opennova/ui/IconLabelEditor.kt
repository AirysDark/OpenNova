package com.opennova.ui

import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.opennova.storage.CustomIconLabelStore

@Composable
fun IconLabelEditor(
    packageName: String,
    currentLabel: String
) {
    var label by remember {
        mutableStateOf(currentLabel)
    }

    TextField(
        value = label,
        onValueChange = {
            label = it
            CustomIconLabelStore.setLabel(
                packageName,
                it
            )
        },
        label = {
            Text("Edit Label")
        }
    )
}
