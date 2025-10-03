package com.snoonu.merchantlistcmpswift.domain

// Platform factory: each platform provides its own Merchants implementation
expect fun makeMerchants(list: List<MerchantModel>): Merchants
