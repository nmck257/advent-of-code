package com.github.nmck257.aoc.y2025

import com.github.nmck257.aoc.aocTest
import com.github.nmck257.aoc.println
import com.github.nmck257.aoc.resourceReader
import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day04Test {
    @Test
    fun solvePart1() = countMovablePaper(resourceReader("/y2025/Day04.txt").readText()).println()

    @Test
    fun solvePart2() = naiveCountRemovablePaper2(resourceReader("/y2025/Day04.txt").readText()).println()

    @TestFactory
    fun testPart2() = listOf(
        43 to """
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
    ).map(aocTest(::naiveCountRemovablePaper2))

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