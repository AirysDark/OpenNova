package com.opennova.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.opennova.core.DockEngine

@Composable
fun DockPager() {
    val pagerState = rememberPagerState(
        pageCount = { 3 }
    )

    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxWidth()
    ) { page ->
        DockBar()
    }
}
