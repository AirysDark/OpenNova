package com.opennova.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.opennova.core.Folder

@Composable
fun FolderPreview(
    folder: Folder
) {
    Column {
        Text(folder.name)
        Text("${folder.apps.size} apps")
    }
}
