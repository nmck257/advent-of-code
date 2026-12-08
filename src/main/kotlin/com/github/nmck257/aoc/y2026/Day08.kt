package com.github.nmck257.aoc.y2026

import kotlin.math.sqrt

fun mountainPass(input: String): String {
    with(input.lines()) {
        return mountainPass(
            this[0].split(": ")[1],
            this[1].split(": ")[1].toInt(),
            this[2].split(": ")[1].toInt(),
        )
    }
}

fun mountainPass(seed: String, startPos: Int, length: Int): String = startPos
    .rangeUntil(startPos + length)
    .map { charAt(it, seed) }
    .let { String(it.toCharArray()) }

private fun charAt(position: Int, seed: String): Char {
    if (position <= seed.length) return seed[position - 1]
    
    val positionInGrowth = position - seed.length
    fun summation(n: Int) = n * (n + 1) / 2
    var foundInStep = sqrt(2.0 * positionInGrowth).toInt() + 1 // will be >= the real stepNumber
    while (summation(foundInStep - 1) >= positionInGrowth) {
        foundInStep--
        assert(foundInStep > 0) { "looped too low" }
        assert(foundInStep < position) { "looped too high" }
    }
    val positionsInGrowthAfterStep = summation(foundInStep)
    val stepOutputPositions = (positionsInGrowthAfterStep - foundInStep + seed.length + 1)
        .rangeUntil(positionsInGrowthAfterStep + seed.length + 1)
    val stepInputPositions = foundInStep.rangeUntil(foundInStep * 2)
    
    assert(stepOutputPositions.contains(position)) { "$position not in step $foundInStep's positions: $stepOutputPositions" }
    return charAt(stepInputPositions.reversed().toList()[stepOutputPositions.indexOf(position)], seed)
    
    // positionInGrowth = 40
    // -> 40, 80, foundInStep 8
    // summation(8) = 36, -8
    
    // positionInGrowth = 42
    // -> 42, 84, foundInStep 9
    // summation(9) = 45
}