package com.github.nmck257.aoc.y2025

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.DynamicTest.dynamicTest
import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day01Test {
    @Test
    fun solutionPart1() =
        object{}.javaClass.getResourceAsStream("/Day01.txt")!!
            .bufferedReader()
            .lines()
            .toList()
            .let(::getInputRotations)
            .let(::getPasswordFromSafePart1)
            .let(::println)

    @Test
    fun solutionPart2() =
        object{}.javaClass.getResourceAsStream("/Day01.txt")!!
            .bufferedReader()
            .lines()
            .toList()
            .let(::getInputRotations)
            .let(::getPasswordFromSafePart2)
            .let(::println)

    @Test
    fun part1sampleTest() {
        assertEquals(3, """
            L68
            L30
            R48
            L5
            R60
            L55
            L1
            L99
            R14
            L82
        """.trimIndent()
            .let(::getInputRotations)
            .let(::getPasswordFromSafePart1)
        )
    }

    @Test
    fun part2sampleTest() {
        assertEquals(6, """
            L68
            L30
            R48
            L5
            R60
            L55
            L1
            L99
            R14
            L82
        """.trimIndent()
            .let(::getInputRotations)
            .let(::getPasswordFromSafePart2)
        )
    }

    @TestFactory
    fun part2Test() = listOf(
        0 to "L49",
        0 to "R49",
        1 to "L50",
        1 to "R50",
        1 to "L51",
        1 to "R51",
        2 to "L150",
        2 to "R150",
        2 to "L151",
        2 to "R151",
        1 to "L50\nL1"
    ).mapIndexed { index, (expected, input) ->
        dynamicTest("Case $index") {
            assertEquals(expected, input.let(::getInputRotations).let(::getPasswordFromSafePart2))
        }
    }
}