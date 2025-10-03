package com.snoonu.merchantlistcmpswift.domain

class MerchantsSwiftImpl1(
    merchants: List<MerchantModel>
) : Merchants {
    // Internal state (mutation is possible)
    private val merchants: MutableList<MerchantModel> = merchants.toMutableList()
    private val _selectedTags: MutableSet<String> = mutableSetOf()

    // Properties
    override val allMerchants: List<MerchantModel> get() = merchants.toList()
    override val selectedMerchants: List<MerchantModel> get() =
        if (_selectedTags.isEmpty()) merchants.toList() else filterByAnyTags()

    override val allTags: Set<String> get() = merchants.flatMap { it.tags }.toSet()
    override val selectedTags: Set<String> get() = _selectedTags.toSet()

    // Operations implemented by default
    override fun add(merchant: MerchantModel) {
        merchants.add(merchant)
    }

    private fun filterByAllTags() = merchants.filter { it.tags.containsAll(selectedTags) }

    private fun filterByAnyTags() = merchants.filter { merchant ->
        merchant.tags.any { it in _selectedTags }
    }

    override fun toggleTag(tag: String) {
        if (!_selectedTags.add(tag)) {
            _selectedTags.remove(tag)
        }
    }

    override fun clearSelectedTags() {
        _selectedTags.clear()
    }

    // Extensibility via strategy pattern
    override fun filterWith(rule: MerchantRule): List<MerchantModel> =
        merchants.filter { rule.matches(it) }
}
