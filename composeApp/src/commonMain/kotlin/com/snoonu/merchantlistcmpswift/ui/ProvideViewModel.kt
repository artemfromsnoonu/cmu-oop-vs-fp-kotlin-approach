package com.snoonu.merchantlistcmpswift.ui

import androidx.compose.runtime.Composable

// Expect a platform-specific way to obtain MerchantListViewModel
@Composable
expect fun rememberMerchantListViewModel(): MerchantListViewModel
