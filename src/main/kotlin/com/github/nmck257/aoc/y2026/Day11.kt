package com.github.nmck257.aoc.y2026

fun logistics(input: String, item: Long = 2026L): Long {
    val instructions = input.lines().map { parseInstruction(it) }
    var result = item
    for (instruction in instructions) {
        result = instruction.apply(result)
    }
    return result
}

fun parseInstruction(line: String): Instruction {
    val isAdd: Boolean
    val number: Long
    if (line[6] == 'a') {
        isAdd = true
        number = Regex("(-?\\d+).*").matchAt(line, 12)!!.groupValues[1].toLong()
    } else {
        isAdd = false
        number = Regex("(-?\\d+).*").matchAt(line, 6)!!.groupValues[1].toLong()
    }

    var isGreaterThan: Boolean? = null
    var comparisonNumber: Long? = null
    Regex(".+([><]) (-?\\d+)").matchEntire(line)?.let { matchResult ->
        comparisonNumber = matchResult.groupValues[2].toLong()
        val sign = matchResult.groupValues[1]
        isGreaterThan = sign == ">"
    }
    
    return Instruction(isAdd, number, isGreaterThan, comparisonNumber)
}

data class Instruction(
    val isAdd: Boolean,
    val number: Long,
    val isGreaterThan: Boolean?,
    val comparisonNumber: Long?,
) {
    fun apply(input: Long): Long {
        if (isGreaterThan != null) {
            if (isGreaterThan && input < comparisonNumber!!) return input
            else if (!isGreaterThan && input > comparisonNumber!!) return input
        }
        return if (isAdd) input + number
        else number - input
    }
}