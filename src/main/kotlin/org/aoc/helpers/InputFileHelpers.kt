package org.aoc.helpers

class InputFileHelpers {
    companion object {
        fun parseInputFile(filePath: String): List<String> {
            val output =
                this::class.java
                    .getResourceAsStream(filePath)
                    ?.bufferedReader()
                    ?.useLines { it.toList() }

            return output ?: error("Error parsing $filePath")
        }
    }
}
