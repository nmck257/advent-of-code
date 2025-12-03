package com.github.nmck257.aoc.y2025

fun maxJoltage(string: String, batteryCount: Int): Long =
    if (string.contains("\n")) string.lines().sumOf { s: String -> maxJoltage(s, batteryCount) }
    else string.toCharArray().map { it.digitToInt().toLong() }.let { maxJoltage(it, batteryCount) }

fun maxJoltage(digits: List<Long>, batteryCount: Int): Long {
    val maxDigits = 1.rangeTo(batteryCount).map { 0L }.toMutableList()
    digits.reversed().forEachIndexed { index, digit ->
        if (index < maxDigits.size) {
            maxDigits[maxDigits.lastIndex - index] = digit
        } else {
            maxDigits.offer(digit)
        }
    }
    return maxDigits.reduce { total, next -> total * 10L + next }
}

private fun MutableList<Long>.offer(digit: Long) {
    var offeredDigit = digit
    for (i in 0.rangeTo(lastIndex)) {
        if (offeredDigit < this[i]) return
        val nextOffer = this[i]
        this[i] = offeredDigit
        offeredDigit = nextOffer
    }
}