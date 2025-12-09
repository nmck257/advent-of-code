package com.github.nmck257.aoc.y2025

import com.github.nmck257.aoc.solveInput
import com.github.nmck257.aoc.testFun
import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day09Test {
    @Test
    fun solvePart1() = solveInput("/Day09.txt", ::largestRectangleArea)
    
    @Test
    fun solvePart2() = solveInput("/Day09.txt", ::largestRectangleArea2)
    
    @TestFactory
    fun testPart1() = testFun(::largestRectangleArea,
        50L to """
            7,1
            11,1
            11,7
            9,7
            9,5
            2,5
            2,3
            7,3
        """.trimIndent(),
    )

    @TestFactory
    fun testPart2() = testFun(::largestRectangleArea2,
        24L to """
            7,1
            11,1
            11,7
            9,7
            9,5
            2,5
            2,3
            7,3
        """.trimIndent(),
    )
}