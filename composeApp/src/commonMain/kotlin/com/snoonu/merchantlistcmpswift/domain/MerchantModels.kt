package com.snoonu.merchantlistcmpswift.domain

// Actually a data structure without logic, can be used in both approaches
data class MerchantModel(
    val id: Int,
    val name: String,
    val logo: String,
    val tags: List<String>,
    val rating: Double,
)

// OOP style
// Mental model: Merchant class knows how to act

interface MerchantRule {
    fun matches(m: MerchantModel): Boolean
}

interface Merchants {
    val allMerchants: List<MerchantModel>
    val selectedMerchants: List<MerchantModel>
    val allTags: Set<String>
    val selectedTags: Set<String>
    fun add(merchant: MerchantModel)
    fun toggleTag(tag: String)
    fun clearSelectedTags()
    fun filterWith(rule: MerchantRule): List<MerchantModel>
}

open class MerchantsKotlinImpl(
    merchants: List<MerchantModel>
) : Merchants {
    // Internal state (mutation is possible)
    private val merchants: MutableList<MerchantModel> = merchants.toMutableList()
    private val _selectedTags: MutableSet<String> = mutableSetOf()

    // Properties
    override val allMerchants: List<MerchantModel> get() = merchants.toList()
    override val selectedMerchants: List<MerchantModel> get() =
        if (_selectedTags.isEmpty()) merchants.toList()
        else filterByAnyTags()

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

class MinRatingRule(private val min: Double) : MerchantRule {
    override fun matches(m: MerchantModel) = m.rating >= min
}

// Extension via inheritance

class MerchantsWithMinRatingFiltering(
    merchants: List<MerchantModel>
): MerchantsKotlinImpl(merchants) {
    fun filterByMinRating(min: Double) = filterWith(MinRatingRule(min))
}

// Functional style: no shared data, immutable by default
// Mental model: Merchant list is data, logic lives outside

typealias MerchantsList = List<MerchantModel>
typealias Predicate = (MerchantModel) -> Boolean

// Operations implemented by default

fun add(merchants: List<MerchantModel>, merchant: MerchantModel): List<MerchantModel> {
    // Initial data is not mutated, new list is returned
    val result = ArrayList<MerchantModel>()
    result.addAll(merchants)
    result.add(merchant)
    return result
}


fun getTags(merchants: List<MerchantModel>): List<String> = merchants.flatMap { it.tags }.distinct()

fun filterByAllTags(merchants: List<MerchantModel>, tags: List<String>): List<MerchantModel> {
    return merchants.filter { it.tags.containsAll(tags) }
}

fun filterByAnyTags(merchants: List<MerchantModel>, tags: List<String>): List<MerchantModel> {
    return merchants.filter { merchant -> merchant.tags.any { it in tags } }
}

fun minRating(threshold: Double): Predicate = { it.rating >= threshold }

fun sortByRatingDesc(all: MerchantsList): MerchantsList =
    all.sortedByDescending { it.rating }

// Composition: build pipelines without modifying data
fun <A> pipe(vararg fns: (A) -> A): (A) -> A = { a -> fns.fold(a) { acc, f -> f(acc) } }

fun filterWith(pred: Predicate): (MerchantsList) -> MerchantsList = { list -> list.filter(pred) }

