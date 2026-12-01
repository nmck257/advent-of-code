package com.github.nmck257.aoc.y2025

import com.github.nmck257.aoc.solveInput
import com.github.nmck257.aoc.testFun
import org.junit.jupiter.api.TestFactory
import org.junit.jupiter.api.assertThrows
import kotlin.test.Test

class Day11Test {
    @Test
    fun solvePart1() = solveInput("/y2025/Day11.txt", ::countPathsToOut)

    @Test
    fun solvePart2() = solveInput("/y2025/Day11.txt", ::countSusPaths)

    @TestFactory
    fun testPart1() = testFun(::countPathsToOut,
        5L to """
            aaa: you hhh
            you: bbb ccc
            bbb: ddd eee
            ccc: ddd eee fff
            ddd: ggg
            eee: out
            fff: out
            ggg: out
            hhh: ccc fff iii
            iii: out
        """.trimIndent(),
    )

    @TestFactory
    fun testPart2() = testFun(::countSusPaths,
        2L to """
            svr: aaa bbb
            aaa: fft
            fft: ccc
            bbb: tty
            tty: ccc
            ccc: ddd eee
            ddd: hub
            hub: fff
            eee: dac
            dac: fff
            fff: ggg hhh
            ggg: out
            hhh: out
        """.trimIndent(),
    )

    @Test
    fun testLoopDetection() {
        assertThrows<IllegalArgumentException> {
            countSusPaths(
                """
                    svr: aaa
                    aaa: bbb
                    bbb: aaa out
                """.trimIndent()
            )
        }
    }
}