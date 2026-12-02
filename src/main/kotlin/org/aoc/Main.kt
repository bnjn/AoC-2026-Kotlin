package org.aoc

import org.aoc.day.one.ItemIds

fun main() {
    println("Welcome to Advent of Code 2026! (Kotlin Edition)\nPlease enter the day:")
    val dayNumber = readln().toIntOrNull() ?: throw IllegalStateException("Invalid day")

    println("Please enter the puzzle number for day $dayNumber:")
    val puzzleNumber = readln().toIntOrNull() ?: throw IllegalStateException("Invalid puzzle")

    when (dayNumber to puzzleNumber) {
        1 to 1 -> {
            val topThreeIds = ItemIds().getCommonIds(3)
            val answer = ItemIds.multiplyIds(topThreeIds)
            println("The answer is $answer")
        }

        1 to 2 -> {
            val bottomThreeIds = ItemIds().getLeastCommonIds(3)
            val answer = ItemIds.multiplyIds(bottomThreeIds)
            println("The answer is $answer")
        }

        else -> {
            println("Couldn't find the day and/or puzzle number. Christmas is cancelled...")
        }
    }
}
