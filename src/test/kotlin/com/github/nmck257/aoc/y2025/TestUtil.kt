package com.github.nmck257.aoc.y2025

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.DynamicTest

inline fun <T, R> aocTest(crossinline transform: (T) -> R): (Pair<R, T>) -> DynamicTest = { (r: R, t: T) ->
    DynamicTest.dynamicTest("Expect '$r' from ${t.toString().take(50)}") {
        Assertions.assertEquals(r, transform(t))
    }
}

inline fun <T, R> testFun(crossinline transform: (T) -> R, vararg cases: Pair<R, T>): List<DynamicTest> = listOf(*cases)
    .map{ (r: R, t: T) ->
        DynamicTest.dynamicTest("Expect '$r' from ${t.toString().take(50)}") {
            Assertions.assertEquals(r, transform(t))
        }
    }

fun solveInput(inputResourcePath: String, transform: (String) -> Long) = resourceReader(inputResourcePath)
    .readText()
    .let(transform)
    .println()

fun <T> T.println() = println(this)