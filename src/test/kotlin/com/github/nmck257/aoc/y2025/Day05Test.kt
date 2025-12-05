package com.github.nmck257.aoc.y2025

import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day05Test {

    @Test
    fun solvePart1() = resourceReader("/Day05.txt")
        .readText()
        .let(::countFreshIngredients)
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
}