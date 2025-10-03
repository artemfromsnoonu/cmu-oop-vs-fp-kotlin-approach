package com.snoonu.merchantlistcmpswift.domain

actual fun makeMerchants(list: List<MerchantModel>): Merchants = MerchantsKotlinImpl(list)
