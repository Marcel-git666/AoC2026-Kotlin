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
        val middleDistance = distances[0].values.max()/2
        val middles = distances.map { map -> map.filter { (node, dist) -> dist == middleDistance }.keys }
        val result = middles.reduce { acc, set -> acc.intersect(set) }.single()
        return result
    }

    fun part2(input: List<String>): Int {
        return input.size
    }

    // Or read a large test input from the `src/Day06_test.txt` file:
    val testInput = readInput("Day06_test")

    part1(testInput).expect(6)
//    part2(testInput).expect(0)

//     Read the input from the `src/Day06.txt` file.
    val input = readInput("Day06")
    part1(input).println()
//    part2(input).println()
}
