package com.github.nmck257.aoc.y2025

fun countPathsToOut(input: String) = parse(input)
    .paths("you", "out")
    .count()
    .toLong()

fun countSusPaths(input: String): Long {
    val paths = parse(input)
        .paths("svr", "out")
    return paths
        .count { it.contains("dac") && it.contains("fft") }
        .toLong()
}

private fun parse(input: String): Devices = input.lines().associate { line ->
    line.take(3) to line.substring(5).split(' ')
}
private typealias Devices = Map<String, List<String>>
private fun Devices.paths(start: String, end: String, memo: MutableMap<Pair<String, String>, List<List<String>>> = mutableMapOf()): List<List<String>> {
    val recurse = { s: String, e: String ->
        val result = memo[s to e]
        if (result == loopDetector) throw IllegalArgumentException("loops")
        else if (result != null) result
        else {
            memo[s to e] = loopDetector
            paths(s, e, memo).also { memo[s to e] = it }
        }
    }
    if (start == end) return listOf(listOf(end))
    return this[start]!!
        .flatMap { nextDevice -> recurse(nextDevice, end).map { listOf(nextDevice) + it } }
}
private val loopDetector = listOf(listOf("oops"))