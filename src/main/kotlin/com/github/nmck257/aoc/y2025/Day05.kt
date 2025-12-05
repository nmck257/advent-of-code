package com.github.nmck257.aoc.y2025

fun countFreshIngredients(input: String): Int {
    val (ranges, ingredients) = parseIngredientInfo(input)
    val freshIds = ranges.flatMapTo(mutableSetOf()) { it }
    return ingredients.count { freshIds.contains(it) }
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