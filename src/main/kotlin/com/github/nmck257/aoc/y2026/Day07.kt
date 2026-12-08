package com.github.nmck257.aoc.y2026

fun whereIs(input: String, node: String): Long {
    val facts = input.lines().map(Fact::parse)
    val factsByNode = mutableMapOf<String, MutableSet<Fact>>()
    facts.forEach { it.nodes().forEach { n -> factsByNode.add(n, it) } }
    return whereIs(node, factsByNode)
        .let { it.first * 1000000 + it.second }
}

private fun <K, V> MutableMap<K, MutableSet<V>>.add(k: K, v: V) =
    compute(k) { _, set -> (set ?: mutableSetOf()).apply { add(v) } }

private fun whereIs(
    destination: String,
    factsByNode: Map<String, Set<Fact>>,
): Pair<Long, Long> {
    val breadcrumbs = mutableMapOf<String, MutableSet<Fact>>()
        .apply { this[destination] = mutableSetOf() }
    val locations = mutableMapOf<String, Pair<Long, Long>>()
    
    var checkNow = mutableListOf(destination)
    var nextToCheck = mutableListOf<String>()
    var depth = 0
    while (true) {
        for (node in checkNow) {
            val (isAtFacts, otherFacts) = factsByNode[node]!!.partition { it is IsAt }
            if (isAtFacts.isNotEmpty()) {
                locations[node] = isAtFacts.filterIsInstance<IsAt>().single().coords
                walkBack(node, breadcrumbs, locations)
                locations[destination].let { if (it != null) return it }
                continue
            }
            otherFacts.forEach { fact ->
                val otherNodes = fact.nodes().filter { it != node }
                otherNodes.forEach { otherNode ->
                    if (!breadcrumbs.contains(otherNode)) {
                        nextToCheck.add(otherNode)
                    }
                    breadcrumbs.add(otherNode, fact)
                }
                if (otherNodes.all(locations::contains)) {
                    otherNodes.forEach { otherNode ->
                        walkBack(otherNode, breadcrumbs, locations)
                        locations[destination].let { if (it != null) return it }
                    }
                }
            }
        }
        if (depth > 5000 || nextToCheck.isEmpty()) {
            error("infinite loop")
        }
        checkNow = nextToCheck
        nextToCheck = mutableListOf()
        depth++
    }
}

private fun walkBack(
    node: String,
    breadcrumbs: Map<String, Set<Fact>>,
    locations: MutableMap<String, Pair<Long, Long>>
) {
    breadcrumbs[node]?.forEach { fact -> 
        when (fact) {
            is IsNear -> {
                val other = fact.nodes().single { it != node }
                if (locations[other] == null) {
                    val vector = fact.vectorFrom(node)
                    val nodeLocation = locations[node]!!
                    locations[other] =
                        nodeLocation.first - vector.first to nodeLocation.second - vector.second
                    walkBack(other, breadcrumbs, locations)
                }
            }
            is IsBetween -> {
                val (knownLocations, unknownLocations) = fact.nodes().partition(locations::contains)
                if (knownLocations.size == 2) {
                    if (knownLocations.contains(fact.node)) {
                        val unknownEndNode = unknownLocations.single()
                        val knownEndNode = if (fact.end1 == unknownEndNode) fact.end2 else fact.end1
                        val middleLocation = locations[fact.node]!!
                        val endLocation = locations[knownEndNode]!!
                        val vector = endLocation.first - middleLocation.first to
                                endLocation.second - middleLocation.second
                        locations[unknownEndNode] =
                            middleLocation.first - vector.first to middleLocation.second - vector.second
                        walkBack(unknownEndNode, breadcrumbs, locations)
                    } else {
                        val unknownMiddleNode = unknownLocations.single()
                        val end1Location = locations[fact.end1]!!
                        val end2Location = locations[fact.end2]!!
                        assert(((end1Location.first + end2Location.first) % 2).toInt() == 0)
                        assert(((end1Location.second + end2Location.second) % 2).toInt() == 0)
                        locations[unknownMiddleNode] =
                            (end1Location.first + end2Location.first) / 2 to
                                    (end1Location.second + end2Location.second) / 2
                        walkBack(unknownMiddleNode, breadcrumbs, locations)
                    }
                }
            }
            else -> error("bad walkback logic")
        }
    }
}

private sealed interface Fact {
    val node: String
    fun nodes(): List<String>
    companion object {
        val isAtRegex = Regex("([A-Z]+) is at (\\d+),(\\d+)")
        val isNearRegex = Regex("([A-Z]+) is ([+|-]\\d+),([+|-]\\d+) from ([A-Z]+)")
        val isBetweenRegex = Regex("([A-Z]+) is between ([A-Z]+) and ([A-Z]+)")
        fun parse(string: String): Fact = when {
            isAtRegex.matches(string) -> {
                val groups = isAtRegex.matchEntire(string)!!.groupValues
                IsAt(groups[1], groups[2].toLong() to groups[3].toLong())
            }
            isNearRegex.matches(string) -> {
                val groups = isNearRegex.matchEntire(string)!!.groupValues
                IsNear(groups[1], groups[4], groups[2].toLong() to groups[3].toLong())
            }
            isBetweenRegex.matches(string) -> {
                val groups = isBetweenRegex.matchEntire(string)!!.groupValues
                IsBetween(groups[1], groups[2], groups[3])
            }
            else -> error("bad regexes: $string")
        }
    }
}
private class IsAt(
    override val node: String,
    val coords: Pair<Long, Long>,
): Fact {
    override fun nodes() = listOf(node)
}
private class IsNear(
    override val node: String,
    val other: String,
    val vector: Pair<Long, Long>
): Fact {
    override fun nodes() = listOf(node, other)
    fun vectorFrom(n: String) = when(n) {
        node -> vector
        other -> vector.first * -1 to vector.second * -1
        else -> error("bad IsNear vectorFrom")
    }
}
private class IsBetween(
    override val node: String,
    val end1: String,
    val end2: String,
): Fact {
    override fun nodes() = listOf(node, end1, end2)
}