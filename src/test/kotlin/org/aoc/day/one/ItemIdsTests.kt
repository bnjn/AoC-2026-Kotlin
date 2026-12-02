package org.aoc.day.one

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertTrue

class ItemIdsTests {
    @Test
    fun `getCommonIds returns a non-empty list of IDs`() {
        val ids = ItemIds().getCommonIds(1)

        assertTrue(ids.isNotEmpty())
    }

    @Test
    fun `getCommonIds returns a list of 3 ids when given an input of 3`() {
        val ids = ItemIds().getCommonIds(3)

        assertEquals(3, ids.size)
    }

    @Test
    fun `getCommonIds throws when given an input larger than the id list size`() {
        assertThrows<IndexOutOfBoundsException> { ItemIds(listOf(1)).getCommonIds(3) }
    }

    @Test
    fun `getCommonIds returns a list of the most common ids`() {
        val ids =
            ItemIds(sampleIds).getCommonIds(3)

        assertEquals(listOf(57, 43, 76), ids)
    }

    @Test
    fun `getLeastCommonIds returns a list of the least common ids`() {
        val ids =
            ItemIds(sampleIds).getLeastCommonIds(3)

        assertEquals(listOf(55, 45, 78), ids)
    }

    @Test
    fun `multiplyIds returns the result of multiplying a list of integers`() {
        val result = ItemIds.multiplyIds(listOf(2, 2, 3))

        assertEquals(12, result)
    }

    val sampleIds = listOf(57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76)
}
