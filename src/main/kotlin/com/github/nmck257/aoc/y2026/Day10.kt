package com.github.nmck257.aoc.y2026

import com.github.nmck257.aoc.*

fun minRobotInstructionsProduct(input: String): Long =
    parseFields(input)
        .map(::minTotalInstructions)
        .reduce(Long::times)

fun minRobotBroadcastInstructionsProduct(input: String): Long =
    parseFields(input)
        .map(::broadcastInstructions)
        .reduce(Long::times)

private fun parseFields(input: String): List<Grid<TimeShardSpot>> {
    val fields = mutableListOf<Grid<TimeShardSpot>>()
    var fieldLines = mutableListOf<String>()
    for (line in input.lines()) {
        if (line.isEmpty()) {
            fields.add(grid(fieldLines.joinToString("\n")) { c -> TimeShardSpot.entries.single { c == it.char } })
            fieldLines = mutableListOf()
        } else {
            fieldLines.add(line)
        }
    }
    fields.add(grid(fieldLines.joinToString("\n")) { c -> TimeShardSpot.entries.single { c == it.char } })
    return fields
}

private fun minTotalInstructions(field: Grid<TimeShardSpot>): Long =
    field.gridIterable().filter { it.value == TimeShardSpot.ROBOT }.sumOf { robot ->
        var checkStates = mutableListOf<Pair<GridItem<TimeShardSpot>, AbsoluteDirection?>>(robot to null)
        var instructions = 0L
        loop@ while (true) {
            val nextStates = mutableListOf<Pair<GridItem<TimeShardSpot>, AbsoluteDirection?>>()
            checkStates.forEach { (location, facing) ->
                if (location.value == TimeShardSpot.SHELTER) break@loop
                else if (location.value == TimeShardSpot.PATH || location.value == TimeShardSpot.ROBOT) {
                    nextStates.addAll(AbsoluteDirection.entries
                        .filter { it != facing?.turn(RelativeDirection.BACK) }
                        .mapNotNull { dir -> location.travel(dir)?.let { it to dir } })
                }
            }
            checkStates = nextStates
            instructions++
            if (instructions > 1000) error("infinite loop")
        }
        instructions
    }

private fun broadcastInstructions(field: Grid<TimeShardSpot>): Long = 0L

private enum class TimeShardSpot(val char: Char) {
    PATH('.'), CRYSTAL('#'), ROBOT('@'), SHELTER('S')
}