package com.github.nmck257.aoc.y2025

import com.github.nmck257.aoc.solveInput
import com.github.nmck257.aoc.testFun
import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day08Test {
    
    @Test
    fun solvePart1() = solveInput("/y2025/Day08.txt") { circuitSizeProduct(it, 1000) }

    @Test
    fun solvePart2() = solveInput("/y2025/Day08.txt") { circuitFinalXProduct(it) }
    
    @TestFactory
    fun testPart1() = testFun({ circuitSizeProduct(it, 10)},
        40L to """
            162,817,812
            57,618,57
            906,360,560
            592,479,940
            352,342,300
            466,668,158
            542,29,236
            431,825,988
            739,650,466
            52,470,668
            216,146,977
            819,987,18
            117,168,530
            805,96,715
            346,949,466
            970,615,88
            941,993,340
            862,61,35
            984,92,344
            425,690,689
        """.trimIndent())

    @TestFactory
    fun testPart2() = testFun({ circuitFinalXProduct(it) },
        25272L to """
            162,817,812
            57,618,57
            906,360,560
            592,479,940
            352,342,300
            466,668,158
            542,29,236
            431,825,988
            739,650,466
            52,470,668
            216,146,977
            819,987,18
            117,168,530
            805,96,715
            346,949,466
            970,615,88
            941,993,340
            862,61,35
            984,92,344
            425,690,689
        """.trimIndent())
}