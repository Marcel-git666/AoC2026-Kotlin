fun main() {
    fun part1(input: List<String>): Int =
        input.groupingBy { it.toInt() }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .take(3)
            .fold(1) { acc, entry -> acc * entry.key }

    fun part2(input: List<String>): Int =
        input.groupingBy { it.toInt() }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .takeLast(3)
            .fold(1) { acc, entry -> acc * entry.key }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    part1(testInput).println()
    part2(testInput).println()

    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

//     Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
