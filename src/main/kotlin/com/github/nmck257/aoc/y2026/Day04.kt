package com.github.nmck257.aoc.y2026

fun totalMinBarcodeInstructions2(input: String): Long =
    totalMinBarcodeInstructions(input.lines().joinToString(""))

fun totalMinBarcodeInstructions(input: String): Long =
    input.lines().map(::minBarcodeInstructions).sumOf { it }

fun minBarcodeInstructions(barcode: String) : Long {
    patternLength@ for (length in 1.rangeTo(barcode.length)) {
        val pattern = "?".repeat(length).toCharArray()
        val chunked = barcode.chunked(length)
        for (chunk in chunked) {
            for ((i, color) in chunk.withIndex()) {
                if (color != '?') {
                    if (pattern[i] == '?')
                        pattern[i] = color
                    else if (pattern[i] != color)
                        continue@patternLength
                }
            }
        }
        return length.toLong()
    }
    throw IllegalStateException("my logic is bad")
}