package com.github.nmck257.aoc.y2025

import com.github.nmck257.aoc.aocTest
import com.github.nmck257.aoc.println
import com.github.nmck257.aoc.resourceReader
import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day05Test {

    @Test
    fun solvePart1() = resourceReader("/y2025/Day05.txt")
        .readText()
        .let(::countFreshIngredients)
        .println()

    @Test
    fun solvePart2() = resourceReader("/y2025/Day05.txt")
        .readText()
        .let(::countPossibleFreshIngredients)
        .println()

    @TestFactory
    fun testPart1() = listOf(
        3 to """
            3-5
            10-14
            16-20
            12-18

            1
            5
            8
            11
            17
            32
        """.trimIndent()
    ).map(aocTest(::countFreshIngredients))

    @TestFactory
    fun testPart2() = listOf(
        14L to """
            3-5
            10-14
            16-20
            12-18
        """.trimIndent(),
        15L to """
            3-5
            10-14
            16-20
            5-6
            12-18
        """.trimIndent(),
        15L to """
            3-5
            10-14
            16-20
            5-6
            12-18
            10-13
            10-15
            12-17
        """.trimIndent(),
    ).map(aocTest(::countPossibleFreshIngredients))
}