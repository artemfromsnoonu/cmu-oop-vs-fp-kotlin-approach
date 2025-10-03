package com.snoonu.merchantlistcmpswift.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember

@Composable
actual fun rememberMerchantListViewModel(): MerchantListViewModel {
    val vm = remember { MerchantListViewModel() }
    // Ensure resources are cleared when the composition leaves the screen on iOS
    DisposableEffect(Unit) {
        onDispose { vm.dispose() }
    }
    return vm
}
