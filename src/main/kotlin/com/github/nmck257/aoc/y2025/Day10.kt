package com.github.nmck257.aoc.y2025

fun fewestPresses(input: String): Long =
    parse(input).sumOf { it.fewestButtonPresses() }

private fun parse(input: String): List<Machine> = input.lines().map { line ->
    val endLightsIndex = line.indexOf(']')
    val startJoltageIndex = line.indexOf('{')
    Machine(
        line.substring(1, endLightsIndex).map { it == '#' },
        line.substring(endLightsIndex + 2, startJoltageIndex - 1).split(' ').map { buttonString ->
            buttonString.substring(1, buttonString.lastIndex).let(::parseNumberList)
        },
        line.substring(startJoltageIndex + 1, line.lastIndex).let(::parseNumberList),
    )
}
private fun parseNumberList(s: String) = s.split(',').map(String::toInt)
private typealias Button = List<Int>
private fun Button.press(lights: MutableList<Boolean>) {
    forEach { lights[it] = !lights[it] }
}
private data class Machine(
    val targetLights: List<Boolean>,
    val buttons: List<Button>,
    val joltages: List<Int>,
) { 
    fun fewestButtonPresses(): Long {
        val buttonCombos = getAllIntCombos(buttons.lastIndex)
            .map(::ButtonCombo)
        return buttonCombos
            .filter { targetLights == it.lights }
            .minBy { it.buttonIndices.size }
            .buttonIndices.size.toLong()
    }
    
    private fun getAllIntCombos(endAt: Int, startAt: Int = 0): List<List<Int>> {
        if (startAt == endAt) return listOf(emptyList(), listOf(startAt))
        val otherCombos = getAllIntCombos(endAt, startAt + 1)
        return otherCombos.plus(otherCombos.map { it.plus(startAt) })
    }
    
    private inner class ButtonCombo(val buttonIndices: List<Int>) {
        val lights: List<Boolean> = 0.rangeTo(targetLights.lastIndex).map { false }.toMutableList().apply {
            buttonIndices.forEach { 
                buttons[it].press(this)
            }
        }
    }
}