package com.github.nmck257.aoc.y2025

import com.github.nmck257.aoc.y2025.Direction.*
import kotlin.math.abs

fun getInputRotations(string: String) = getInputRotations(string.lines())

fun getInputRotations(lines: List<String>) = lines.map {
    Rotation(
        Direction.valueOf(it[0].toString()),
        it.substring(1).toInt(),
    )
}

fun getPasswordFromSafePart1(rotations: List<Rotation>): Int {
    var zeroCount = 0
    var dialPosition = initialDialPosition
    rotations.forEach {
        dialPosition = when (it.direction) {
            L -> (dialPosition - it.size) % safeDialSize
            R -> (dialPosition + it.size) % safeDialSize
        }
        if (dialPosition == 0) zeroCount++
    }
    return zeroCount
}

fun getPasswordFromSafePart2(rotations: List<Rotation>): Int {
    var totalZeroCount = 0
    var dialPosition = initialDialPosition
    rotations.forEach {
        val rawDialPosition = when (it.direction) {
            L -> dialPosition - it.size
            R -> dialPosition + it.size
        }
        val newDialPosition = Math.floorMod(rawDialPosition, safeDialSize)
        var zeros = abs(Math.floorDiv(rawDialPosition, safeDialSize))
        if (it.direction == L) {
            if (dialPosition == 0) zeros -= 1
            if (newDialPosition == 0) zeros += 1
        }
        totalZeroCount += zeros
        dialPosition = newDialPosition
    }
    return totalZeroCount
}

const val initialDialPosition = 50
const val safeDialSize = 100

data class Rotation(
    val direction: Direction,
    val size: Int,
)

enum class Direction { L, R }
