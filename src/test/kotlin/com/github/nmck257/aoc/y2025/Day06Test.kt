package com.github.nmck257.aoc.y2025

import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day06Test {

    @Test
    fun solvePart1() = resourceReader("/Day06.txt")
        .readText()
        .let(::cephalopodSum)
        .println()

    @Test
    fun solvePart2() = resourceReader("/Day06.txt")
        .readText()
        .let(::cephalopodSum2)
        .println()

    @TestFactory
    fun testPart1() = testFun(::cephalopodSum,
        4277556L to """
            123 328  51 64 
             45 64  387 23 
              6 98  215 314
            *   +   *   +  
        """.trimIndent(),
    )

    @TestFactory
    fun testPart2() = testFun(::cephalopodSum2,
        3263827L to """
            123 328  51 64 
             45 64  387 23 
              6 98  215 314
            *   +   *   +  
        """.trimIndent(),
    )
}