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
        """.trimIndent(),
        10185013797L to """
            SHOVEL is between F and C
            F is at 9960,13817
            C is -91,+60 from D
            D is between E and B
            E is at 10379,13888
            B is +17,-161 from A
            A is at 10606,13707
            G is +0,-0 from H
        """.trimIndent(),
        10005010005L to """
            F is between SHOVEL and C
            F is at 10015,10015
            C is at 10025,10025
        """.trimIndent(),
    )

    @TestFactory
    fun testPart2() = testFun(
        part2Fun,
        10015010015L to """
            X is +10,+10 from A
            A is between END and B
            END is +10,+10 from B
            B is at 10000,10000
        """.trimIndent(),
        10040010040L to """
            X is +10,+10 from A
            A is between DEADEND and B
            B is at 10000,10000
            X is +10,+10 from C
            C is +10,+10 from D
            D is +10,+10 from E
            E is +10,+10 from B
        """.trimIndent(),
        10110010110L to """
            X is +10,+10 from A
            A is between DEADEND and B
            B is +10,+10 from BA
            BA is +10,+10 from BB
            BB is +10,+10 from BC
            BC is +10,+10 from BD
            BD is +10,+10 from BE
            BE is +10,+10 from BF
            BF is +10,+10 from BG
            BG is at 10000,10000
            X is +10,+10 from C
            C is +10,+10 from D
            D is +10,+10 from E
            E is +10,+10 from B
        """.trimIndent(),
        10035010035L to """
            X is +10,+10 from A
            A is between DEADA and B
            A is between DEADB and Z
            B is at 10000,10000
            Z is at 10010,10010
            X is +10,+10 from C
            C is +10,+10 from D
            D is +10,+10 from E
            E is between B and Z
        """.trimIndent(),
        10035010035L to """
            X is +10,+10 from A
            A is between DEADA and B
            B is at 10000,10000
            Z is at 10010,10010
            X is +10,+10 from C
            C is +10,+10 from D
            D is +10,+10 from E
            E is between B and Z
        """.trimIndent(),
    )
}