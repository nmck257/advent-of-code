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

fun whereOnGrid(
    input: String,
    goal: Int,
    c1: Triple<Long, Long, Long>,
    c2: Triple<Long, Long, Long>,
    c3: Triple<Long, Long, Long>
): Long {
    val connections = parseConnections(input)
    val corner = connections.entries.first { it.value.size == 2 }.key
    val gridEdge = walkAnEdge(corner, connections)
    assert(gridEdge.size % 2 == 1)
    
    val (e1, d1) = walkToEdge(c1.first, gridEdge, connections)
    val (e2, d2) = walkToEdge(c2.first, gridEdge, connections)
    val (e3, d3) = walkToEdge(c3.first, gridEdge, connections)
    val (eg, dg) = walkToEdge(goal.toLong(), gridEdge, connections)
    // call bottom left = 0,0
    var x: Long
    var y: Long
    /*
        TODO so this logic is slightly busted. I fussed in the debugger to get the answer.
        It reliably identifies one axis (eg x), but then makes a faulty assumption about
        which end of the gridEdge is which for the other axis (eg y).
        Fortunately, it can only be one of two, so I just tried both possible y values and got my star.
        To fully solve, I think I'd need to walk a second gridEdge (perpendicular to first)
        and then check distances for (all?) points to that edge.
    */
    // our edge is left
    if (c1.second - d1 == c2.second - d2 && c2.second - d2 == c3.second - d3) {
        x = c1.second - d1 + dg
        y = c1.third - gridEdge.indexOf(e1) + gridEdge.indexOf(eg)
    }
    // our edge is right
    else if (c1.second + d1 == c2.second + d2 && c2.second + d2 == c3.second + d3) {
        x = c1.second + d1 - dg
        y = c1.third - gridEdge.indexOf(e1) + gridEdge.indexOf(eg)
    }
    // our edge is bottom
    else if (c1.third - d1 == c2.third - d2 && c2.third - d2 == c3.third - d3) {
        x = c1.second - gridEdge.indexOf(e1) + gridEdge.indexOf(eg)
        y = c1.third - d1 + dg
    }
    // our edge is top
    else if (c1.third + d1 == c2.third + d2 && c2.third + d2 == c3.third + d3) {
        x = c1.second + gridEdge.indexOf(e1) - gridEdge.indexOf(eg)
        y = c1.third - d1 + dg
    } else error("my logic is bad")
    return x * 1000 + y
}

private fun walkToEdge(
    start: Long,
    gridEdge: List<Long>,
    connections: Map<Long, Set<Long>>
): Pair<Long, Long> {
    when (val orientation = orient(start, connections)) {
        is Neighbors4 -> {
            walkToEdge(start, orientation, connections)
                .apply { if (gridEdge.contains(first)) return this }
            walkToEdge(start, orientation.goEast(), connections)
                .apply { if (gridEdge.contains(first)) return this }
            walkToEdge(start, orientation.goWest(), connections)
                .apply { if (gridEdge.contains(first)) return this }
            walkToEdge(start, orientation.goSouth(), connections)
                .apply { if (gridEdge.contains(first)) return this }
            error("bad walk from neighbors 4")
        }
        is Neighbors3 -> {
            if (gridEdge.contains(start)) return start to 0
            walkToCorner(start, orientation.west, connections)
                .apply { if (gridEdge.contains(first)) return this }
            walkToCorner(start, orientation.east, connections)
                .apply { if (gridEdge.contains(first)) return this }
            // walk to other edge
            val rawOneFromEdgeOrientation = orient(orientation.north, connections) as Neighbors4
            val nextOrientation = when (start) {
                rawOneFromEdgeOrientation.north -> rawOneFromEdgeOrientation.goSouth() 
                rawOneFromEdgeOrientation.east -> rawOneFromEdgeOrientation.goWest() 
                rawOneFromEdgeOrientation.west -> rawOneFromEdgeOrientation.goEast()
                rawOneFromEdgeOrientation.south -> rawOneFromEdgeOrientation
                else -> error("bad spin")
            }
            walkToEdge(start, nextOrientation, connections)
                .apply { if (gridEdge.contains(first)) return this }
            error("bad walk from neighbors 3")
        }
        is Neighbors2 -> {
            if (gridEdge.contains(start)) return start to 0
            walkToCorner(start, orientation.west, connections)
                .apply { if (gridEdge.contains(first)) return this }
            walkToCorner(start, orientation.north, connections)
                .apply { if (gridEdge.contains(first)) return this }
            error("bad walk from neighbors 2")
        }
    }
}

private fun walkToEdge(start: Long, neighbors4: Neighbors4, connections: Map<Long, Set<Long>>): Pair<Long, Long> {
    val nextConnections = connections[neighbors4.north]!!
    if (nextConnections.size == 3) return neighbors4.north to 1
    
    val nextWest = nextConnections.single { it != start && connections[neighbors4.west]!!.contains(it) }
    val nextEast = nextConnections.single { it != start && connections[neighbors4.east]!!.contains(it) }
    val nextNorth = nextConnections.single { it != start && it != nextEast && it != nextWest }
    return walkToEdge(neighbors4.north, Neighbors4(nextNorth, nextWest, nextEast, start), connections)
        .let { it.first to it.second + 1 }
}

private fun walkToCorner(start: Long, next: Long, connections: Map<Long, Set<Long>>): Pair<Long, Long> {
    val nextConnections = connections[next]!!
    if (nextConnections.size == 2) return next to 1
    
    return walkToCorner(next, nextConnections.single { connections[it]!!.size < 4 && it != start}, connections)
        .let { it.first to it.second + 1 }
}

private fun orient(root: Long, connections: Map<Long, Set<Long>>): Neighbors {
    val neighbors = connections[root]!!
    return when (neighbors.size) {
        2 -> {
            Neighbors2(neighbors.first(), neighbors.last())
        }
        3 -> {
            val north = neighbors.first { connections[it]!!.size == 4}
            val others = neighbors.filter { it != north }.toList()
            Neighbors3(north, others.first(), others.last())
        }
        4 -> {
            val north = neighbors.first()
            val northNeighborNeighbors = connections[north]!!.filter { it != root }.flatMap { connections[it]!! }
            val south = neighbors.single { !northNeighborNeighbors.contains(it) }
            val others = neighbors.filter { it != north && it != south }.toList()
            Neighbors4(north, others.first(), others.last(), south)
        }
        else -> error("what")
    }
}

sealed interface Neighbors
data class Neighbors2(val north: Long, val west: Long): Neighbors
data class Neighbors3(val north: Long, val west: Long, val east: Long): Neighbors
data class Neighbors4(val north: Long, val west: Long, val east: Long, val south: Long): Neighbors {
    fun goEast() = Neighbors4(east, north, south, west)
    fun goWest() = Neighbors4(west, south, north, east)
    fun goSouth() = Neighbors4(south, east, west, north)
}