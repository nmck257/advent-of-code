package com.github.nmck257.aoc.y2025

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestFactory

class Day02Test {

    @TestFactory
    fun testPart1() = listOf(
        1227775554L to "11-22,95-115,998-1012,1188511880-1188511890,222220-222224," +
                "1698522-1698528,446443-446449,38593856-38593862,565653-565659," +
                "824824821-824824827,2121212118-2121212124",
    ).map {
        DynamicTest.dynamicTest(it.toString()) {
            assertEquals(it.first, it.second.let(::parse).let(part1))
        }
    }

    @TestFactory
    fun testPart2() = listOf(
        4174379265L to "11-22,95-115,998-1012,1188511880-1188511890,222220-222224," +
                "1698522-1698528,446443-446449,38593856-38593862,565653-565659," +
                "824824821-824824827,2121212118-2121212124",
    ).map {
        DynamicTest.dynamicTest(it.toString()) {
            assertEquals(it.first, it.second.let(::parse).let(part2))
        }
    }

    @Test
    fun solutionPart1() = resourceReader("/Day02.txt")
        .readText()
        .let(::parse)
        .let(part1)
        .let(::println)

    @Test
    fun solutionPart2() = resourceReader("/Day02.txt")
        .readText()
        .let(::parse)
        .let(part2)
        .let(::println)

}