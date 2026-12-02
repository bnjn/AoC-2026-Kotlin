package org.aoc.day.one

import org.aoc.helpers.InputFileHelpers.Companion.parseInputFile

class ItemIds(
    input: List<Int>? = null,
) {
    private val inputFilePath = "/inputs/day_one/ids.txt"
    private val ids = input ?: parseInputFile(inputFilePath).map { it.toInt() }

    fun getCommonIds(n: Int) =
        ids
            .idCounts()
            .sortedByDescending { it.value }
            .map { it.key }
            .subList(0, n)

    fun getLeastCommonIds(n: Int) =
        ids
            .idCounts()
            .sortedBy { it.value }
            .map { it.key }
            .subList(0, n)

    private fun List<Int>.idCounts(): Set<Map.Entry<Int, Int>> = this.groupingBy { it }.eachCount().entries

    companion object {
        fun multiplyIds(ids: List<Int>): Int = ids.reduce { acc, n -> acc * n }
    }
}
