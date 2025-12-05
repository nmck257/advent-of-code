package com.github.nmck257.aoc.y2025

import kotlin.math.max

fun countFreshIngredients(input: String) = identifyFreshIngredients(input).size
fun identifyFreshIngredients(input: String): List<Long> {
    val (ranges, ingredients) = parseIngredientInfo(input)
    val freshTracker = sortAndSimplify(ranges)
    return ingredients.filter(freshTracker::isFresh)
}

fun sortAndSimplify(ranges: List<LongRange>): FreshTracker {
    val rawSorted = ranges.sortedBy { it.first }
    val result = mutableListOf<Long>()
    var i = 0
    while (i < rawSorted.size) {
        val freshStart = rawSorted[i].first
        var staleStart = rawSorted[i].last + 1
        while (i + 1 < rawSorted.size && rawSorted[i + 1].first <= staleStart) {
            staleStart = max(staleStart, rawSorted[i + 1].last + 1)
            i++
        }
        result.add(freshStart)
        result.add(staleStart)
        i++
    }
    return result
}

typealias FreshTracker = List<Long>
private fun FreshTracker.isFresh(id: Long): Boolean {
    var i = 0
    while (i <= lastIndex && id >= this[i]) i++
    return i % 2 == 1
}

private fun parseIngredientInfo(input: String): Pair<MutableList<LongRange>, MutableList<Long>> {
    val ranges = mutableListOf<LongRange>()
    val ingredients = mutableListOf<Long>()
    input.lines().forEach { line ->
        when {
            line.isBlank() -> Unit
            line.contains("-") -> line.split('-').let { splits -> splits.first().toLong().rangeTo(splits.last().toLong())}
                .apply { ranges.add(this) }
            else -> line.toLong()
                .apply { ingredients.add(this) }
        }
    }
    return ranges to ingredients
}