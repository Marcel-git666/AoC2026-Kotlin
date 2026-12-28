fun main() {

    fun parseInstructions(input: List<String>): Map<String, String> {
        val parsed = mutableMapOf<String, String>()
        for (line in input) {
            val (name, instruction) = line.split(" is ")
            parsed[name] = instruction
        }
        return parsed
    }

    fun locate(name: String, map: Map<String, String>): Coord {
        val instruction = map.getValue(name)
        when  {
            instruction.startsWith("at") -> {
                val (x, y) = instruction.removePrefix("at ").split(",")
                return Coord(x.toInt(), y.toInt())
            }
            instruction.startsWith("between") -> {
                val (name, otherName) = instruction.removePrefix("between ").split(" and ")
                return (locate(name, map) + locate(otherName, map)) / 2
            }
            else -> {
                val (numbers, name) = instruction.split(" from ")
                val (x, y) = numbers.split(",")
                return (Coord(x.toInt(), y.toInt()) + locate(name, map))
            }
        }
    }

    fun part1(input: List<String>): Int {
        val parsed = parseInstructions(input)
        println(parsed)
        println(locate("SHOVEL", parsed))
        return input.size
    }

    fun part2(input: List<String>): Int {
        val parsed = parseInstructions(input)
        println(parsed)
        println(locate("X", parsed))
        return input.size
    }

    // Or read a large test input from the `src/Day07_test.txt` file:
    val testInput = readInput("Day07_test")

//    part1(testInput).expect(0)
//    part2(testInput).expect(0)

//     Read the input from the `src/Day07.txt` file.
    val input = readInput("Day07")
    part1(input).println()
    part2(input).println()
}
