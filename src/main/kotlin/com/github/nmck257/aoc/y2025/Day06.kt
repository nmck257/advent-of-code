package com.github.nmck257.aoc.y2025

fun cephalopodSum(input: String): Long {
    val lines = input.lines().map { it.split(Regex(" +")).filter { s -> !s.isEmpty() } }
    val plus = { x: Long, y: Long -> x + y}
    val times = { x: Long, y: Long -> x * y}

    var grandTotal = 0L
    for (i: Int in 0.rangeTo(lines[0].lastIndex)) {
        val op = if (lines.last()[i] == "+") plus else times
        grandTotal += lines.take(lines.lastIndex).map { l -> l[i].toLong() }
            .reduce { current, next -> op(current, next) }
    }
    return grandTotal
}

fun cephalopodSum2(input: String): Long {
    val lines = input.lines()
    val plus = { x: Long, y: Long -> x + y}
    val times = { x: Long, y: Long -> x * y}

    var grandTotal = 0L
    var operatorColumnIndex = 0
    while (operatorColumnIndex <= lines[0].lastIndex) {
        val operation = if (lines.last()[operatorColumnIndex] == '+') plus else times
        val operands = mutableListOf<Long>()
        var cursorIndex = operatorColumnIndex
        while (cursorIndex + 1 <= lines[0].length
            && (lines.last().lastIndex == cursorIndex // I added one space at the end of my puzzle input ensure all lines are equal length to make this work lol
                    || lines.last()[cursorIndex + 1] == ' '))
        {
            var operand = 0L
            for (lineIndex: Int in 0.rangeUntil(lines.lastIndex))
                lines[lineIndex][cursorIndex].takeIf { it != ' ' }?.apply {
                    operand = operand * 10 + this.digitToInt()
                }
            operands.add(operand)
            cursorIndex++
        }
        grandTotal += operands.reduce { current, next -> operation(current, next) }
        operatorColumnIndex = cursorIndex + 1
    }
    return grandTotal
}