package com.jamalullail.unitconverterapp.screen.converter

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import com.jamalullail.unitconverterapp.data.ConversionResult

@Composable
fun HistoryScreen(
    list: State<List<ConversionResult>>,
    onCloseTask: (ConversionResult) -> Unit,
    modifier: Modifier = Modifier
) {
    HistoryList(
        list = list,
        onCloseTask = { item ->
            onCloseTask(item)
        })
}