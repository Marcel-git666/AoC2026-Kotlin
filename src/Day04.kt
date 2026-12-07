fun main() {

    fun matches(chunk: String, referenceChunk: String): Boolean {
        for (c in chunk.indices) {
            if (chunk[c] != referenceChunk[c] && (chunk[c] != '?' && referenceChunk[c] != '?')) {
                return false
            }
        }
        return true
    }

    fun makeReferenceChunk(barcode: String, k: Int): String {
        val chunks = barcode.chunked(k)
        val referenceChunk = chunks.first().toCharArray()
        for (c in chunks.first().indices) {
            if (chunks.first()[c] == '?') {
                for (chunk in chunks.drop(1)) {
                    if (c < chunk.length && chunk[c] != '?') {
                        referenceChunk[c] = chunk[c]
                        break
                    }
                }
            }
        }
        return referenceChunk.concatToString()
    }

    fun fits(barcode: String, k: Int): Boolean {
        val chunks = barcode.chunked(k)
        var result = true
        for (chunk in chunks) {
            if (matches(chunk, makeReferenceChunk(barcode, k))) {
                if (result) { result = true }
            } else {
                result = false
                break
            }
        }
        return result
    }

    fun part1(input: List<String>): Int {
        var sum = 0
        for (line in input) {
            var k = 1
            while (k < line.length && !fits(line, k)) {
                k++
            }
            println("k: $k")
            sum += k
        }
        return sum
    }

    fun part2(input: List<String>): Int {
        val line = input.joinToString("")
        var k = 1
        while (k < line.length && !fits(line, k)) {
            k++
        }
        return k
    }

    // Or read a large test input from the `src/Day04_test.txt` file:
    val testInput = readInput("Day04_test")
    fits("rgbrgbrgbr", 3).expect(true)
    fits("rgbrgbrgbr", 2).expect(false)
    matches("rgb", "rgb").expect(true)
    matches("r?b", "rgb").expect(true)
    matches("rgb", "r?b").expect(true)
    part1(testInput).expect(16)
//    part2(testInput).expect(30)

//     Read the input from the `src/Day04.txt` file.
    val input = readInput("Day04")
    part1(input).println()
    part2(input).println()
}
