package com.snoonu.merchantlistcmpswift.ui

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import com.snoonu.merchantlistcmpswift.data.KtorMerchantsRepository
import com.snoonu.merchantlistcmpswift.data.MerchantsRepository
import com.snoonu.merchantlistcmpswift.domain.MerchantModel
import com.snoonu.merchantlistcmpswift.domain.MerchantsKotlinImpl
import com.snoonu.merchantlistcmpswift.domain.Merchants
import com.snoonu.merchantlistcmpswift.domain.makeMerchants
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class MerchantListViewModel(
    private val repository: MerchantsRepository = KtorMerchantsRepository()
) : ViewModel() {
    // Domain holder with filtering logic and properties
    private var domain: Merchants? = null

    // Exposed, filtered merchants for UI consumption
    val merchants: SnapshotStateList<MerchantModel> = mutableStateListOf()

    // Distinct list of tags available
    val tags: SnapshotStateList<String> = mutableStateListOf()

    // Currently selected tags (multi-select)
    val selectedTags: SnapshotStateList<String> = mutableStateListOf()

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    init {
        scope.launch {
            runCatching { repository.fetchMerchants() }
                .onSuccess { list ->
                    domain = makeMerchants(list)
                    refreshFromDomain()
                }
                .onFailure {
                    // keep empty on failure; could log later
                }
        }
    }

    fun toggleTag(tag: String) {
        domain?.toggleTag(tag)
        refreshFromDomain()
    }

    fun clearSelectedTags() {
        domain?.clearSelectedTags()
        refreshFromDomain()
    }

    private fun refreshFromDomain() {
        val d = domain ?: return
        // sync tags
        tags.clear()
        tags.addAll(d.allTags.sorted())
        // sync selected tags
        selectedTags.clear()
        selectedTags.addAll(d.selectedTags.sorted())
        // sync merchants (selected/filtered)
        merchants.clear()
        merchants.addAll(d.selectedMerchants)
    }

    // Allow non-Android platforms to dispose resources explicitly
    fun dispose() {
        scope.cancel()
    }

    override fun onCleared() {
        super.onCleared()
        scope.cancel()
    }
}