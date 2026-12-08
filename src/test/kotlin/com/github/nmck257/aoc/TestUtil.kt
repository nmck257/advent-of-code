package com.github.nmck257.aoc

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

fun solveInput(inputResourcePath: String, transform: (String) -> Long) = solveInputTo(inputResourcePath, transform)

fun <T> solveInputTo(inputResourcePath: String, transform: (String) -> T) = resourceReader(inputResourcePath)
    .readText()
    .let(transform)
    .println()

fun <T> T.println() = println(this)