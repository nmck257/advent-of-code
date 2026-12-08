package com.github.nmck257.aoc.y2026

import com.github.nmck257.aoc.solveInputTo
import com.github.nmck257.aoc.testFun
import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day08Test {
    private val input = "/y2026/Day08.txt"
    private val part1Fun: (String) -> String = ::mountainPass
    private val part2Fun: (String) -> String = { mountainPass(it, 100000000000000) }

    @Test
    fun solvePart1() = solveInputTo(input, part1Fun)

    @Test
    fun solvePart2() = solveInputTo(input, part2Fun)

    @TestFactory
    fun testPart1() = testFun(
        part1Fun,
        "dceacbed" to """
            Seed: abcde
            Password start: 60
            Password length: 8
        """.trimIndent(),
        "d" to """
            Seed: abcde
            Password start: 4
            Password length: 1
        """.trimIndent(),
        "a" to """
            Seed: abcde
            Password start: 6
            Password length: 1
        """.trimIndent(),
        "c" to """
            Seed: abcde
            Password start: 7
            Password length: 1
        """.trimIndent(),
        "b" to """
            Seed: abcde
            Password start: 8
            Password length: 1
        """.trimIndent(),
        "e" to """
            Seed: abcde
            Password start: 9
            Password length: 1
        """.trimIndent(),
        "d" to """
            Seed: abcde
            Password start: 10
            Password length: 1
        """.trimIndent(),
    )

    @TestFactory
    fun testPart2() = testFun(
        part2Fun,
        "edebcaac" to """
            Seed: abcde
            Password start: 60
            Password length: 8
        """.trimIndent(),
    )
}