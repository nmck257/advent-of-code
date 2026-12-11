package com.github.nmck257.aoc.y2026

fun logistics(input: String, item: Long = 2026L): Long {
    val instructions = input.lines().map { parseInstruction(it) }
    var result = item
    for (instruction in instructions) {
        result = instruction(result)
    }
    return result
}

fun parseInstruction(line: String): (Long) -> Long {
    val operation: (Long) -> Long = 
        if (line[6] == 'a') {
            Regex("(-?\\d+).*").matchAt(line, 12)!!.groupValues[1].toLong()
                .let { number -> { it: Long -> it + number } }
        } else {
            Regex("(-?\\d+).*").matchAt(line, 6)!!.groupValues[1].toLong()
                .let { number -> { it: Long -> number - it } }
        }

    val condition = Regex(".+([><]) (-?\\d+)").matchEntire(line)
        ?.let { matchResult ->
            val sign = matchResult.groupValues[1]
            val number = matchResult.groupValues[2].toLong()
            if (sign == ">") {{ it: Long -> it > number }}
            else {{ it: Long -> it < number }}
        }
    
    return {
        if (condition == null || condition(it)) operation(it) else it
    }
}