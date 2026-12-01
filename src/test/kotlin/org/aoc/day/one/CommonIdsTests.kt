package org.aoc.day.one

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertTrue

class CommonIdsTests {
    @Test
    fun `getCommonIds returns a non-empty list of IDs`() {
        val ids = CommonIds().getCommonIds(1)

        assertTrue(ids.isNotEmpty())
    }

    @Test
    fun `getCommonIds returns a list of 3 ids when given an input of 3`() {
        val ids = CommonIds().getCommonIds(3)

        assertEquals(3, ids.size)
    }

    @Test
    fun `getCommonIds throws when given an input larger than the id list size`() {
        assertThrows<IndexOutOfBoundsException> { CommonIds(listOf(1)).getCommonIds(3) }
    }

    @Test
    fun `getCommonIds returns a list of the most common ids`() {
        val ids =
            CommonIds(
                listOf(57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76),
            ).getCommonIds(3)

        assertEquals(listOf(57, 43, 76), ids)
    }

    @Test
    fun `multiplyIds returns the result of multiplying a list of integers`() {
        val result = CommonIds.multiplyIds(listOf(2, 2, 3))

        assertEquals(12, result)
    }
}
