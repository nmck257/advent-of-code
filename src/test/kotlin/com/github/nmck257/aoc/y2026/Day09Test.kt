package com.github.nmck257.aoc.y2026

import com.github.nmck257.aoc.solveInput
import com.github.nmck257.aoc.testFun
import org.junit.jupiter.api.TestFactory
import kotlin.test.Test

class Day09Test {
    private val input = "/y2026/Day09.txt"
    private val part1Fun: (String) -> Long = ::rebuildAndTimeBoard
    private val part2Fun: (String) -> Long = {0}

    @Test
    fun solvePart1() = solveInput(input, part1Fun)

    @Test
    fun solvePart2() = solveInput(input, part2Fun)
    
    @TestFactory
    fun testTimeBoard() = testFun(
        ::timeBoard,
        50104L to """
            F-7
            |#|
            L-J
        """.trimIndent(),
        1853455L to """
            F7F-.....7
            |||F..|L..
            ..||FJL-..
            ...LJF-..J
            L..7#L..-7
            F..JF-.F7|
            |F7#L..|||
            |||F...JLJ
            ||||..---7
            LJLJL----J
        """.trimIndent()
    )

    @TestFactory
    fun testRebuildBoard() = testFun(
        ::rebuildBoard,
        """
            F-7
            |#|
            L-J
        """.trimIndent() to """
            F.7
            .#|
            L-J
        """.trimIndent(),
        
        """
            F-7
            |#|
            L-J
        """.trimIndent() to """
            F.7
            .#.
            L.J
        """.trimIndent(),
        
        """
            F-7
            |#|
            L-J
        """.trimIndent() to """
            .-.
            |#|
            .-.
        """.trimIndent(),
        
        """
            F-7#F7
            L.....
            F..JF.
            L..7..
            F.....
            L-J#LJ
        """.trimIndent() to """
            F-7#..
            ......
            F...F.
            L..7..
            ......
            ...#..
        """.trimIndent(),
        
        """
            F-7#F7
            L.....
            F..JF.
            L..7..
            F.....
            L-J#LJ
        """.trimIndent() to """
            F.7#..
            ......
            F...F.
            L..7..
            ......
            ...#..
        """.trimIndent(),
        
        """
            F-7#F7
            L.....
            F..JF.
            L..7..
            F.....
            L-J#LJ
        """.trimIndent() to """
            ...#..
            ......
            F...F.
            L..7..
            ......
            ...#..
        """.trimIndent(),
        
        """
            F7F-.....7
            |||F..|L..
            ..||FJL-..
            ...LJF-..J
            L..7#L..-7
            F..JF-.F7|
            |F7#L..|||
            |||F...JLJ
            ||||..---7
            LJLJL----J
        """.trimIndent() to """
            ..........
            .|.F..|...
            ..|....-..
            ...L.F-..J
            L...#...-.
            .....-...|
            ..7#L..|..
            |.........
            ..||..-.-.
            ..........
        """.trimIndent(),
            
        """
            ##F7
            F7||
            |LJ|
            L--J
        """.trimIndent() to """
            ##..
            .7..
            ..J.
            L...
        """.trimIndent(),
    )

    @TestFactory
    fun testPart2() = testFun(
        part2Fun,
        """
            F-7#F7
            L7|FJ|
            FJLJFJ
            L7F7L7
            FJ|L7|
            L-J#LJ
        """.trimIndent() to """
            F-7#F7
            L.....
            F..JF.
            L..7..
            F.....
            L-J#LJ
        """.trimIndent(),
        
        """
            F7F-7F7F-7
            |||FJ||L7|
            ||||FJL-J|
            |LJLJF---J
            L--7#L---7
            F--JF-7F7|
            |F7#L7||||
            |||F7|LJLJ
            |||||L---7
            LJLJL----J
        """.trimIndent() to """
            F7F-.....7
            |||F..|L..
            ..||FJL-..
            ...LJF-..J
            L..7#L..-7
            F..JF-.F7|
            |F7#L..|||
            |||F...JLJ
            ||||..---7
            LJLJL----J
        """.trimIndent(),
    )
}