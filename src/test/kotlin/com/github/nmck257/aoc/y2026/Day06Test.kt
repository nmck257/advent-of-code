package com.github.nmck257.aoc.y2026

import com.github.nmck257.aoc.solveInput
import com.github.nmck257.aoc.testFun
import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day06Test {
    private val input = "/y2026/Day06.txt"
    private val part1Fun: (String) -> Long = ::wireCenter
    private val part2Fun: (String) -> Long = { whereOnGrid(
        it,
        2026,
        Triple(1, 47, 30),
        Triple(2, 29, 59),
        Triple(3, 56, 35)
    ) }

    @Test
    fun solvePart1() = solveInput(input, part1Fun)

    @Test
    fun solvePart2() = solveInput(input, part2Fun)

    @TestFactory
    fun testPart1() = testFun(
        part1Fun,
        6L to """
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
        """.trimIndent()
    )

    @TestFactory
    fun testPart2() = testFun(
        { whereOnGrid(
            it,
            7,
            Triple(1, 11, 20),
            Triple(2, 10, 22),
            Triple(3, 12, 20)
        ) },
        12022 to """
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
        """.trimIndent()
    )
}