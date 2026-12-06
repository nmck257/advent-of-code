package com.github.nmck257.aoc.y2026

fun wireCenter(input: String): Long {
    val connections = parseConnections(input)
    val corner = connections.entries.first { it.value.size == 2 }.key
    val gridEdge = walkAnEdge(corner, connections)
    assert(gridEdge.size % 2 == 1)
    val middleIndex = gridEdge.size / 2
    return walkToMiddle(
        gridEdge[middleIndex],
        gridEdge[middleIndex - 1],
        gridEdge[middleIndex + 1],
        gridEdge.size / 2,
        connections
    )
}

private fun walkToMiddle(
    from: Long,
    neighbor1: Long,
    neighbor2: Long,
    distance: Int,
    connections: Map<Long, Set<Long>>
): Long {
    var position = from
    var previous: Long? = null
    var n1 = neighbor1
    var n2 = neighbor2
    repeat(distance) {
        val next = connections[position]!!.first { it != previous && it != n1 && it != n2 }
        previous = position
        position = next
        n1 = connections[position]!!.first { it != previous && connections[n1]!!.contains(it) }
        n2 = connections[position]!!.first { it != previous && connections[n2]!!.contains(it) }
    }
    return position
}

private fun walkAnEdge(corner: Long, connections: Map<Long, Set<Long>>): List<Long> {
    var position = connections[corner]!!.first()
    var previous = corner
    val edge = mutableListOf(corner, position)
    while (connections[position]!!.size == 3) {
        val next = connections[position]!!.first { maybeNext ->
            maybeNext != previous && connections[maybeNext]!!.size < 4
        }
        edge.add(next)
        previous = position
        position = next
    }
    return edge
}

private fun parseConnections(input: String): Map<Long, Set<Long>> {
    val connections = mutableMapOf<Long, MutableSet<Long>>()
    input.lines().forEach {
        val nodes = it.split("-", ",").map(String::toLong)
        nodes.drop(1).forEach { node ->
            fun addConnection(n1: Long, n2: Long) = connections
                .compute(n1) { _, v -> (v ?: mutableSetOf()).apply { add(n2) } }
            addConnection(nodes.first(), node)
            addConnection(node, nodes.first())
        }
    }
    return connections
}