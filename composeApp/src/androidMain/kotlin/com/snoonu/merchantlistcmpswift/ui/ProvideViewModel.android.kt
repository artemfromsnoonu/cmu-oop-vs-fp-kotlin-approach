package com.snoonu.merchantlistcmpswift.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
actual fun rememberMerchantListViewModel(): MerchantListViewModel {
    return viewModel()
}
