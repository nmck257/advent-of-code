package com.github.nmck257.aoc.y2025

import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day03Test {
    @TestFactory
    fun testPart1() = listOf(
        98 to "987654321111111",
        89 to "811111111111119",
        78 to "234234234234278",
        92 to "818181911112111",
        45 to "12345",
        54 to "54321",
        55 to "1234512345",
        55 to "5432154321",
        357 to """
            987654321111111
            811111111111119
            234234234234278
            818181911112111
        """.trimIndent(),
    ).map(aocTest(::maxJoltage))

    @Test
    fun solvePart1() = resourceReader("/Day03.txt")
        .readText()
        .let(::maxJoltage)
        .println()
}