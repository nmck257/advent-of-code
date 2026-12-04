package com.github.nmck257.aoc.y2026

import com.github.nmck257.aoc.solveInput
import com.github.nmck257.aoc.testFun
import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day04Test {
    private val input = "/y2026/Day04.txt"
    private val part1Fun: (String) -> Long = ::totalMinBarcodeInstructions
    private val part2Fun: (String) -> Long = ::totalMinBarcodeInstructions2

    @Test
    fun solvePart1() = solveInput(input, part1Fun)

    @Test
    fun solvePart2() = solveInput(input, part2Fun)

    @TestFactory
    fun testPart1() = testFun(
        part1Fun,
        3L to "rgbrgbrgbr",
        2L to "?rv",
        5L to "o??v???y",
        4L to "??bg?v??",
        1L to "??b?????",
        1L to "???",
    )

    @TestFactory
    fun testPart2() = testFun(
        part2Fun,
        16L to """
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r
        """.trimIndent()
    )
}