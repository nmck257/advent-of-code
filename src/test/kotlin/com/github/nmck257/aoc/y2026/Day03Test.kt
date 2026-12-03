package com.github.nmck257.aoc.y2026

import com.github.nmck257.aoc.solveInput
import com.github.nmck257.aoc.testFun
import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day03Test {
    private val input = "/y2026/Day03.txt"
    private val part1Fun: (String) -> Long = ::treeSquares
    private val part2Fun: (String) -> Long = ::twistedTreeSquares

    @Test
    fun solvePart1() = solveInput(input, part1Fun)

    @Test
    fun solvePart2() = solveInput(input, part2Fun)

    @TestFactory
    fun testPart1() = testFun(
        part1Fun,
        1L to """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent(),
        1L to """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent(),
        2L to """
            #..#
            .##.
            .##.
            #..#
        """.trimIndent(),
        5L to """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
        """.trimIndent(),
        30L to """
            #####
            #####
            #####
            #####
            #####
        """.trimIndent()
    )

    @TestFactory
    fun testPart2() = testFun(
        part2Fun,
        1L to """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent(),
        1L to """
            .#...
            ....#
            .....
            #....
            ...#.
        """.trimIndent(),
        1L to """
            ..#..
            .....
            #...#
            .....
            ..#..
        """.trimIndent(),
        1L to """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
        """.trimIndent(),
        6L to """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
        """.trimIndent(),
        6L to """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
        """.trimIndent()
    )
}