import TravelRainbow.B
import TravelRainbow.G
import TravelRainbow.O
import TravelRainbow.R
import TravelRainbow.V
import TravelRainbow.Y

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

    fun parse(input: List<String>): List<TravelRainbow> =
        input.first().map { TravelRainbow.from(it) }

    fun travel(program: List<TravelRainbow>): Int {
        var distance = 0
        var current = R
        for (next in program) {
            distance += current.distance(next)
            current = next
        }
        return distance
    }

    fun part1(input: List<String>): Int =
        travel(parse(input))

    fun part2(input: List<String>): Int {
        val order = listOf(R, V, B, G, Y, O)
        val sortedProgram = parse(input)
            .sortedBy { order.indexOf(it) }
        return travel(sortedProgram)
    }

    // Or read a large test input from the `src/Day02_test.txt` file:
    val testInput = readInput("Day02_test")

    part1(testInput).expect(33)
    part2(testInput).expect(33)

//     Read the input from the `src/Day02.txt` file.
    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}
