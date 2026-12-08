package com.github.nmck257.aoc.y2026

import com.github.nmck257.aoc.solveInput
import com.github.nmck257.aoc.testFun
import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day07Test {
    private val input = "/y2026/Day07.txt"
    private val part1Fun: (String) -> Long = { whereIs(it, "SHOVEL") }
    private val part2Fun: (String) -> Long = { whereIs(it, "X") }

    @Test
    fun solvePart1() = solveInput(input, part1Fun)

    @Test
    fun solvePart2() = solveInput(input, part2Fun)

    @TestFactory
    fun testPart1() = testFun(
        part1Fun,
        10185013797L to """
            A is at 10606,13707
            B is +17,-161 from A
            C is -91,+60 from D
            E is at 10379,13888
            G is +0,-0 from H
            SHOVEL is between F and C
            F is at 9960,13817
            D is between E and B
        """.trimIndent()
    )

    @TestFactory
    fun testPart2() = testFun(
        part2Fun,
//        0L to """
//        """.trimIndent(),
    )
}