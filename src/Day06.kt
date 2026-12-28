fun main() {

    fun parseLine(line: String, graph: MutableMap<Int, MutableSet<Int>>) {
        val (a, vertices) = line.split("-")
        val nodeA = a.toInt()
        for (b in vertices.split(",")) {
            val nodeB = b.toInt()
            graph.getOrPut(nodeA) { mutableSetOf() }.add(nodeB)
            graph.getOrPut(nodeB) { mutableSetOf() }.add(nodeA)
        }
    }

    fun bfs(graph: Map<Int, Set<Int>>, start: Int): Map<Int, Int> {
        val queue = ArrayDeque<Pair<Int, Int>>()
        queue.add(start to 0)
        val distances = mutableMapOf(start to 0)
        while (queue.isNotEmpty()) {
            val (node, distance) = queue.removeFirst()
            for (neighbor in graph.getValue(node)) {
                if (neighbor !in distances) {
                    distances[neighbor] = distance + 1
                    queue.addLast(neighbor to distance + 1)
                }
            }
        }
        return distances
    }

    fun parse(input: List<String>): Map<Int, Set<Int>> {
        val graph = mutableMapOf<Int, MutableSet<Int>>()
        for (line in input) {
            parseLine(line, graph)
        }
        return graph
    }

    fun part1(input: List<String>): Int {
        val graph = parse(input)
        val corners = graph.filter { it.value.size == 2 }.keys
        val distances = corners.map { bfs(graph, it) }
        val middleDistance = distances[0].values.max() / 2
        val middles = distances.map { map -> map.filter { (_, dist) -> dist == middleDistance }.keys }

        return middles.reduce { acc, set -> acc.intersect(set) }.single()
    }

    data class Coord(
        val x: Int,
        val y: Int,
    ) {
        operator fun plus(other: Coord) = Coord(x + other.x, y + other.y)
        operator fun minus(other: Coord) = Coord(x - other.x, y - other.y)
    }

    fun getCoordinates(distances: List<Map<Int, Int>>): Map<Int, Coord> {
        val coords = mutableMapOf<Int, Coord>()
        val fromA = distances[0]
        // number of edges along one side (lights per side = side + 1)
        val side = fromA.values.max() / 2
        val idA = fromA.entries.first { it.value == 0 }.key
        println("iD A: $idA")
        val fromB = distances.first { it.getValue(idA) == side }
        for ((node, dA) in fromA) {
            val dB = fromB.getValue(node)
            val y = (dA + dB - side) / 2
            val x = (dA - dB + side) / 2
            coords[node] = Coord(x, y)
        }
        return coords
    }

    fun locate(coords: Map<Int, Coord>, node: Int): Coord {
        val orientations: List<(Coord) -> Coord> = listOf(
            { c -> Coord(c.x, c.y) },
            { c -> Coord(-c.x, c.y) },
            { c -> Coord(c.x, -c.y) },
            { c -> Coord(-c.x, -c.y) },
            { c -> Coord(c.y, c.x) },
            { c -> Coord(c.y, -c.x) },
            { c -> Coord(-c.y, c.x) },
            { c -> Coord(-c.y, -c.x) },
        )

        for (orient in orientations) {
            val shift = Coord(47, 30) - orient(coords.getValue(1))
            val placed2 = orient(coords.getValue(2)) + shift
            val placed3 = orient(coords.getValue(3)) + shift

            if (placed2 == Coord(29, 59) && placed3 == Coord(56, 35)) {
                println("corect orientation is: $orient")
                return orient(coords.getValue(2026)) + shift
            }
        }

        return Coord(0,0)
    }

    fun part2(input: List<String>): Int {
        val graph = parse(input)
        val corners = graph.filter { it.value.size == 2 }.keys
        val distances = corners.map { bfs(graph, it) }
        val coords = getCoordinates(distances)
        println(locate(coords, 2026))
        return 0
    }

    // Or read a large test input from the `src/Day06_test.txt` file:
    val testInput = readInput("Day06_test")

    part1(testInput).expect(6)
//    part2(testInput).expect(0)

//     Read the input from the `src/Day06.txt` file.
    val input = readInput("Day06")
    part1(input).println()
    part2(input).println()
}
