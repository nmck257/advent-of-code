package com.github.nmck257.aoc.y2025

import com.github.nmck257.aoc.solveInput
import com.github.nmck257.aoc.testFun
import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.TestFactory
import org.junit.jupiter.api.assertThrows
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
        176L to """
            10,5
            20,5
            20,10
            25,10
            25,15
            20,15
            20,20
            10,20
            10,15
            5,15
            5,10
            10,10
        """.trimIndent(),
        176L to """
            10,5
            20,5
            20,10
            25,10
            25,15
            25,20
            23,20
            23,15
            20,15
            20,20
            10,20
            10,15
            5,15
            5,10
            10,10
        """.trimIndent(),
        176L to """
            10,5
            25,5
            25,20
            23,20
            23,15
            20,15
            20,20
            10,20
            10,15
            5,15
            5,10
            10,10
        """.trimIndent(),
        231L to """
            10,5
            20,5
            20,10
            25,10
            25,5
            35,5
            35,10
            35,15
            30,15
            30,20
            10,20
            10,15
            5,15
            5,10
            10,10
        """.trimIndent(),
        121L to """
            10,10
            20,10
            20,28
            18,28
            18,20
            10,20
        """.trimIndent(),
        121L to """
            10,10
            18,10
            18,8
            20,8
            20,20
            10,20
        """.trimIndent(),
        121L to """
            10,10
            22,10
            22,12
            20,12
            20,20
            10,20
        """.trimIndent(),
        121L to """
            20,10
            8,10
            8,12
            10,12
            10,20
            20,20
        """.trimIndent(),
        121L to """
            10,10
            20,10
            20,24
            6,24
            6,8
            8,8
            8,22
            18,22
            18,20
            10,20
        """.trimIndent(),
    )
    
    @TestFactory
    fun testAdjacency() = listOf(
        """
            10,10
            20,10
            20,25
            19,25
            19,20
            10,20
        """.trimIndent(),
        """
            10,10
            20,10
            20,20
            16,20
            16,21
            15,21
            15,20
            10,20
        """.trimIndent()
    ).map { input -> DynamicTest.dynamicTest(input) {
        assertThrows<IllegalStateException> { largestRectangleArea2(input) }
    } }
}