package com.snoonu.merchantlistcmpswift.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertFalse

class MerchantModelsTest {

    private val m1 = MerchantModel(
        id = 1,
        name = "Alpha",
        logo = "alpha.png",
        tags = listOf("food", "pizza"),
        rating = 4.6
    )
    private val m2 = MerchantModel(
        id = 2,
        name = "Beta",
        logo = "beta.png",
        tags = listOf("sushi", "food"),
        rating = 3.9
    )
    private val m3 = MerchantModel(
        id = 3,
        name = "Gamma",
        logo = "gamma.png",
        tags = listOf("burger"),
        rating = 4.9
    )

    // -------------------- OOP style: Merchants class --------------------

    @Test
    fun merchants_add_shouldAppendNewMerchant() {
        val merchants = MerchantsKotlinImpl(listOf(m1, m2))
        val m4 = MerchantModel(4, "Delta", "delta.png", listOf("dessert"), 4.2)

        merchants.add(m4)

        // verify tags contain the new tag too (indirectly checks size increased)
        val tags = merchants.allTags
        assertTrue("dessert" in tags)
    }

    @Test
    fun merchants_getTags_distinctUnion() {
        val merchants = MerchantsKotlinImpl(listOf(m1, m2, m3))

        val tags = merchants.allTags

        // Should be distinct set of all tags
        assertEquals(setOf("food", "pizza", "sushi", "burger"), tags)
    }

    @Test
    fun merchants_filterWith_usesProvidedRule() {
        val merchants = MerchantsKotlinImpl(listOf(m1, m2, m3))
        val rule = MinRatingRule(4.5)
        val filtered = merchants.filterWith(rule)
        assertEquals(listOf(m1, m3), filtered)
    }

    // -------------------- Functional style functions --------------------

    @Test
    fun fs_add_doesNotMutateOriginalAndAppends() {
        val original = listOf(m1, m2)
        val m4 = MerchantModel(4, "Delta", "delta.png", listOf("dessert"), 4.2)

        val result = add(original, m4)

        assertEquals(listOf(m1, m2), original, "Original list must remain unchanged")
        assertEquals(listOf(m1, m2, m4), result)
    }

    @Test
    fun fs_getTags_distinctUnionOrderNotImportant() {
        val list = listOf(m1, m2, m3)
        val tags = getTags(list).sorted()
        assertEquals(listOf("burger", "food", "pizza", "sushi"), tags)
    }

    @Test
    fun fs_filterByAllTags() {
        val list = listOf(m1, m2, m3)

        val onlyFoodAndPizza = filterByAllTags(list, listOf("food", "pizza"))
        assertEquals(listOf(m1), onlyFoodAndPizza)

        val none = filterByAllTags(list, listOf("pizza", "burger"))
        assertTrue(none.isEmpty())

        val emptyFilterReturnsAll = filterByAllTags(list, emptyList())
        assertEquals(listOf(m1, m2, m3), emptyFilterReturnsAll)
    }

    @Test
    fun fs_filterByAnyTags() {
        val list = listOf(m1, m2, m3)

        val withPizzaOrSushi = filterByAnyTags(list, listOf("pizza", "sushi"))
        assertEquals(listOf(m1, m2), withPizzaOrSushi)

        val none = filterByAnyTags(list, listOf("vegan"))
        assertTrue(none.isEmpty())

        val emptyAnyTags = filterByAnyTags(list, emptyList())
        assertTrue(emptyAnyTags.isEmpty())
    }

    @Test
    fun fs_minRating_predicate() {
        val pred45 = minRating(4.5)
        assertTrue(pred45(m1))
        assertFalse(pred45(m2))
        assertTrue(pred45(m3))
    }

    @Test
    fun fs_sortByRatingDesc() {
        val list = listOf(m1, m2, m3)
        val sorted = sortByRatingDesc(list)
        assertEquals(listOf(m3, m1, m2), sorted)
    }

    @Test
    fun fs_pipe_composesFunctions() {
        val list = listOf(m1, m2, m3)
        val pipeline = pipe<MerchantsList>(
            filterWith(minRating(4.5)),
            ::sortByRatingDesc
        )
        val result = pipeline(list)
        assertEquals(listOf(m3, m1), result)
    }

    @Test
    fun fs_filterWith_worksAsHigherOrderFunction() {
        val list = listOf(m1, m2, m3)
        val onlyHighRated = filterWith(minRating(4.7))
        val result = onlyHighRated(list)
        assertEquals(listOf(m3), result)
    }
}
