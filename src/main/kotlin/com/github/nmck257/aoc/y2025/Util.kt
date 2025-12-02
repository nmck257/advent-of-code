package com.github.nmck257.aoc.y2025

fun resourceReader(path: String) = object{}.javaClass.getResourceAsStream(path)!!
    .bufferedReader()