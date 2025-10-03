package com.snoonu.merchantlistcmpswift.domain

actual fun makeMerchants(list: List<MerchantModel>): Merchants = MerchantsSwiftImpl1(list)
