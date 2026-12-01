package org.aoc.day.one

import org.aoc.helpers.InputFileHelpers.Companion.parseInputFile

class CommonIds(
    input: List<Int>? = null,
) {
    private val inputFilePath = "/inputs/day_one/ids.txt"
    private val ids = input ?: parseInputFile(inputFilePath).map { it.toInt() }

    fun getCommonIds(n: Int) =
        ids
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .map { it.key }
            .subList(0, n)

    companion object {
        fun multiplyIds(ids: List<Int>): Int = ids.reduce { acc, n -> acc * n }
    }
}
