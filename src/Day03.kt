fun main() {

    fun searchSquare(grid: List<String>, row: Int, col: Int): Int {
        var numSquares = 0
        for (c in col + 1..<grid[0].length) {
            if (grid[row][c] == '#') {
                val squareSize = c - col + 1
                if (grid.size < row + squareSize) {
                    return numSquares
                } else {
                    if (grid[row + squareSize - 1][c] == '#' && grid[row + squareSize - 1][col] == '#') {
                        numSquares++
                    }
                }
            }
        }
        return numSquares
    }

    fun part1(grid: List<String>): Int {
        var numSquares = 0
        for (row in grid.indices) {
            for (col in grid[row].indices) {
                if (grid[row][col] == '#') {
                    numSquares += searchSquare(grid, row, col)
                }
            }
        }
        return numSquares
    }

//    fun part2(input: List<String>): Int {
//        val order = listOf(R, V, B, G, Y, O)
//        val sortedProgram = parse(input)
//            .sortedBy { order.indexOf(it) }
//        return travel(sortedProgram)
//    }

    // Or read a large test input from the `src/Day03_test.txt` file:
    val testInput = readInput("Day03_test")

    part1(testInput).expect(30)
//    part2(testInput).expect(33)

//     Read the input from the `src/Day03.txt` file.
    val input = readInput("Day03")
    part1(input).println()
//    part2(input).println()
}
