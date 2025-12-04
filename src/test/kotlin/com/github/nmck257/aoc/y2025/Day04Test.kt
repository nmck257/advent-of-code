package com.github.nmck257.aoc.y2025

import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day04Test {
    @Test
    fun solvePart1() = countMovablePaper(resourceReader("/Day04.txt").readText()).println()

    @TestFactory
    fun testPart1() = listOf(
        13 to """
            ..@@.@@@@.
            @@@.@.@.@@
            @@@@@.@.@@
            @.@@@@..@.
            @@.@@@@.@@
            .@@@@@@@.@
            .@.@.@.@@@
            @.@@@.@@@@
            .@@@@@@@@.
            @.@.@@@.@.
        """.trimIndent()
    ).map(aocTest(::countMovablePaper))

    @TestFactory
    fun highlightPart1() = listOf(
        """
            ..xx.xx@x.
            x@@.@.@.@@
            @@@@@.x.@@
            @.@@@@..@.
            x@.@@@@.@x
            .@@@@@@@.@
            .@.@.@.@@@
            x.@@@.@@@@
            .@@@@@@@@.
            x.x.@@@.x.
        """.trimIndent() to """
            ..@@.@@@@.
            @@@.@.@.@@
            @@@@@.@.@@
            @.@@@@..@.
            @@.@@@@.@@
            .@@@@@@@.@
            .@.@.@.@@@
            @.@@@.@@@@
            .@@@@@@@@.
            @.@.@@@.@.
        """.trimIndent()
    ).map(aocTest(::highlightMovablePaper))
}