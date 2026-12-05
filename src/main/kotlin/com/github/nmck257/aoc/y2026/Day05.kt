package com.github.nmck257.aoc.y2026

fun fancyMicrowaveTotal(input: String): Long {
    val buttons: List<(Long) -> Long> = input
        .substring(1, input.lastIndex).split("] [")
        .map { btn ->
            if (btn == "bksp") {{ if (it < 10L) 0L else it.toString().dropLast(1).toLong()}}
            else if (btn == "oct") {{ it.toString(8).toLong() }}
            else if (btn.length == 4) {{ it.toString().replace(btn.first(), btn.last()).toLong() }}
            else if (btn.first() == '*') {{ it * btn.last().toString().toLong()}}
            else if (btn.first() == '/') {{ it / btn.last().toString().toLong()}}
            else {{ it * 10 + btn.last().toString().toLong() }}
        }
    val presses = 3
    val seen = mutableMapOf(0L to presses)
    press(0L, buttons, presses, seen)
    return seen.keys.sumOf { it }
}

private fun press(screen: Long, buttons: List<(Long) -> Long>, presses: Int, seen: MutableMap<Long, Int>) {
    if (presses == 0) return
    for (button in buttons) {
        val newScreen = button(screen)
        val oldPressesLeft = seen[newScreen] ?: -1
        if (presses > oldPressesLeft) {
            seen[newScreen] = presses
        } else continue
        press(newScreen, buttons, presses - 1, seen)
    }
}