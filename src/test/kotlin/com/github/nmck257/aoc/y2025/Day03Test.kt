package com.github.nmck257.aoc.y2025

import com.github.nmck257.aoc.aocTest
import com.github.nmck257.aoc.println
import com.github.nmck257.aoc.resourceReader
import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day03Test {
    @TestFactory
    fun testPart1() = listOf(
        98L to "987654321111111",
        89L to "811111111111119",
        78L to "234234234234278",
        92L to "818181911112111",
        45L to "12345",
        54L to "54321",
        55L to "1234512345",
        55L to "5432154321",
        357L to """
            987654321111111
            811111111111119
            234234234234278
            818181911112111
        """.trimIndent(),
    ).map(aocTest { maxJoltage(it, 2) })

    @Test
    fun solvePart1() = resourceReader("/y2025/Day03.txt")
        .readText()
        .let { maxJoltage(it, 2) }
        .println()

    @Test
    fun solvePart2() = resourceReader("/y2025/Day03.txt")
        .readText()
        .let { maxJoltage(it, 12) }
        .println()
}