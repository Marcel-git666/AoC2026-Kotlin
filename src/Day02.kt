enum class TravelRainbow {
    R, O, Y, G, B, V;

    fun distance(other: TravelRainbow): Int {
        val diff = other.ordinal - ordinal
        return if (diff > 0) {
            diff
        } else {
            diff + entries.size
        }
    }

    companion object {
        fun from(c: Char): TravelRainbow = valueOf(c.uppercase())
    }
}

fun main() {

    fun part1(input: List<String>): Int {
        var distance = 0
        var current = TravelRainbow.R
        for (c in input.first()) {
            val next = TravelRainbow.from(c)
            distance += current.distance(next)
            current = next
        }
        return distance
    }

    fun part2(input: List<String>): Int {
        val order = "rvbgyo"
        val newList = input.first().toList().sortedBy { order.indexOf(it) }
        var distance = 0
        var current = TravelRainbow.R
        for (c in newList) {
            val next = TravelRainbow.from(c)
            distance += current.distance(next)
            current = next
        }
        return distance
    }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day02_test")
    part1(testInput).println()
    part2(testInput).println()

    part1(testInput).expect(33)
    part2(testInput).expect(33)

//     Read the input from the `src/Day02.txt` file.
    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}
