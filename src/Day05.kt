sealed interface Button {
    fun press(value: Long): Long

    data class Multiply(val a: Long) : Button {
        override fun press(value: Long): Long = a * value
    }

    data class Divide(val a: Long) : Button {
        override fun press(value: Long): Long = value / a
    }

    data class Append(val a: Long) : Button {
        override fun press(value: Long): Long {
            val number = value.toString() + a.toString()
            return number.toLong()
        }
    }

    data class Replace(val a: String, val b: String) : Button {
        override fun press(value: Long): Long = value.toString().replace(a, b).toLong()
    }

    data object Oct : Button {
        override fun press(value: Long): Long = value.toString(8).toLong()
    }

    data object Backspace : Button {
        override fun press(value: Long): Long {
            if ( value.toString().length == 1) { return 0 } else return value.toString().dropLast(1).toLong()
        }
    }
}


fun main() {

    fun parseButton(s: String): Button = when {
        s == "oct" -> Button.Oct
        s.startsWith("*") -> Button.Multiply(s.drop(1).toLong())
        s.startsWith("/") -> Button.Divide(s.drop(1).toLong())
        s.length == 1 -> Button.Append(s.toLong())
        s.startsWith("bks") -> Button.Backspace
        else -> Button.Replace(s.take(1), s.drop(3))
    }

    fun parse(input: List<String>): List<Button> {
        val line = input.first().split(" ").map { it.removeSurrounding("[", "]") }
        return line.map { parseButton(it) }
    }

    fun part1(input: List<String>): Int {
        val numbers = mutableSetOf<Long>()
        numbers.add(0)
        val buttons = parse(input)
        println(buttons)
        val startingValue = 0L
        for (first in buttons) {
            val result = first.press(startingValue)
            numbers.add(result)
            for (second in buttons) {
                val secondResult = second.press(result)
                numbers.add(secondResult)
                for (third in buttons) {
                    val thirdResult = third.press(secondResult)
                    numbers.add(thirdResult)
                }
            }
        }
        return numbers.sum().toInt()
    }

    fun recursivePress(value: Long, buttons: List<Button>, seen: MutableSet<Long>) {
        for (button in buttons) {
            val result = button.press(value)
            if (result < 10000 && seen.add(result)) {
                recursivePress(result, buttons, seen)
            }
        }
    }

    fun part2(input: List<String>): Int {
        val numbers = mutableSetOf<Long>()
        numbers.add(0)
        val buttons = parse(input)
        println(buttons)
        recursivePress(0, buttons, numbers)
        return numbers.sum().toInt()
    }

    // Or read a large test input from the `src/Day05_test.txt` file:
    val testInput = readInput("Day05_test")

    part1(testInput).expect(4268)
    part2(testInput).expect(35332647)

//     Read the input from the `src/Day05.txt` file.
    val input = readInput("Day05")
    part1(input).println()
    part2(input).println()
}
