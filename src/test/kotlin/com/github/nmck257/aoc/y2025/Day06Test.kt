package com.github.nmck257.aoc.y2025

import com.github.nmck257.aoc.solveInput
import com.github.nmck257.aoc.testFun
import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day06Test {

    @Test
    fun solvePart1() = solveInput("/y2025/Day06.txt", ::cephalopodSum)

    @Test
    fun solvePart2() = solveInput("/y2025/Day06.txt", ::cephalopodSum2)

    @TestFactory
    fun testPart1() = testFun(
        ::cephalopodSum,
        4277556L to """
            123 328  51 64 
             45 64  387 23 
              6 98  215 314
            *   +   *   +  
        """.trimIndent(),
    )

    @TestFactory
    fun testPart2() = testFun(
        ::cephalopodSum2,
        3263827L to """
            123 328  51 64 
             45 64  387 23 
              6 98  215 314
            *   +   *   +  
        """.trimIndent(),
    )
}