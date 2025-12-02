package com.github.nmck257.aoc.y2025

val part1 = ::sumInvalidIds
val part2 = ::sumInvalidIdsPart2
fun parse(string: String) = string.split(',').map { it.split('-')
    .let { rangeEnds -> rangeEnds.first().toLong().rangeTo(rangeEnds.last().toLong()) } }

fun sumInvalidIds(ranges: List<LongRange>) = ranges.sumOf { range ->
    range.sumOf { it.takeIf(::isInvalidId) ?: 0}
}

fun isInvalidId(n: Long): Boolean {
    val digits = n.toString()
    if (digits.length % 2 == 1) return false
    val halfwayIndex = digits.length / 2
    return digits.take(halfwayIndex) == digits.substring(halfwayIndex)
}

fun sumInvalidIdsPart2(ranges: List<LongRange>) = ranges.sumOf { range ->
    range.sumOf { it.takeIf(::isInvalidIdPart2) ?: 0}
}

fun isInvalidIdPart2(n: Long): Boolean {
    val digits = n.toString()
    val halfwayIndex = digits.length / 2
    val repeatedSequenceCandidates = mutableMapOf<Int, String>()
    0.rangeUntil(halfwayIndex).forEach {
        if (digits.length % (it + 1) == 0) repeatedSequenceCandidates[it] = ""
    }
    for ((i, d) in digits.withIndex()) {
        i.rangeUntil(halfwayIndex).forEach {
            repeatedSequenceCandidates.computeIfPresent(it) { _, value ->
                value + d
            }
        }
        0.rangeUntil(i).forEach {
            repeatedSequenceCandidates.computeIfPresent(it) { sequenceIndex, candidateSequence ->
                candidateSequence.takeIf {
                    d == candidateSequence[i % (sequenceIndex + 1)]
                }
            }
        }
        if (repeatedSequenceCandidates.isEmpty()) return false
    }
    return true
}
