package com.github.nmck257.aoc.y2026

import com.github.nmck257.aoc.solveInput
import com.github.nmck257.aoc.testFun
import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day05Test {
    private val input = "/y2026/Day05.txt"
    private val part1Fun: (String) -> Long = ::fancyMicrowaveTotal
    private val part2Fun: (String) -> Long = ::fancyMicrowaveTotal2

    @Test
    fun solvePart1() = solveInput(input, part1Fun)

    @Test
    fun solvePart2() = solveInput(input, part2Fun)

    @TestFactory
    fun testPart1() = testFun(
        part1Fun,
        4268L to "[9] [*9] [/2] [1->9] [oct] [bksp]"
    )

    @TestFactory
    fun testPart2() = testFun(
        part2Fun,
        35332647L to "[9] [*9] [/2] [1->9] [oct] [bksp]"
    )
}