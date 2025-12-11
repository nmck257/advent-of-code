package com.github.nmck257.aoc.y2025

fun countPathsToOut(input: String) = parse(input)
    .paths("you", "out")

fun countSusPaths(input: String): Long {
    val devices = parse(input)
    val svrToDac = devices.paths("svr", "dac")
    val dacToFft = devices.paths("dac", "fft")
    val fftToOut = devices.paths("fft", "out")
    val svrToFft = devices.paths("svr", "fft")
    val fftToDac = devices.paths("fft", "dac")
    val dacToOut = devices.paths("dac", "out")
    return svrToDac * dacToFft * fftToOut + svrToFft * fftToDac * dacToOut
}

private fun parse(input: String): Devices = input.lines().associate { line ->
    line.take(3) to line.substring(5).split(' ')
}
private typealias Devices = Map<String, List<String>>
private fun Devices.paths(start: String, end: String, memo: MutableMap<Pair<String, String>, Long> = mutableMapOf()): Long {
    val recurse = { s: String, e: String ->
        val result = memo[s to e]
        if (result == loopDetector) throw IllegalArgumentException("loops")
        else if (result != null) result
        else {
            memo[s to e] = loopDetector
            paths(s, e, memo).also { memo[s to e] = it }
        }
    }
    if (start == end) return 1L
    return this[start]
        ?.sumOf { recurse(it, end) }
        ?: 0L
}
private const val loopDetector = -1L