data class Point(val row: Int, val col: Int)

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

    fun isTree(grid: List<String>, p: Point): Boolean =
        p.row in grid.indices && p.col in grid[0].indices && grid[p.row][p.col] == '#'

    fun searchDiagonalSquares(grid: List<String>, p1: Point): Set<Set<Point>> {
        var dc = 0
        var dr = 0
        val squares = mutableSetOf<Set<Point>>()
        val row = p1.row
        val col = p1.col

        for (r in row..<grid.size) {
            for (c in col + 1..<grid[0].length) {
                if (grid[r][c] == '#') {
                    dc = c - col
                    dr = r - row
                    val p2 = Point(r, c)
                    var p3 = Point(r + dc, c - dr)
                    var p4 = Point(row + dc, col - dr)
                    if (isTree(grid, p2) && isTree(grid, p3) && isTree(grid, p4)) {
                        squares.add(setOf(p1, p2, p3, p4))
                    }
                    p3 = Point(r - dc, c + dr)
                    p4 = Point(row - dc, col + dr)
                    if (isTree(grid, p2) && isTree(grid, p3) && isTree(grid, p4)) {
                        squares.add(setOf(p1, p2, p3, p4))
                    }
                }
            }
        }
        return squares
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

    fun part2(grid: List<String>): Int {
        val allSquares = mutableSetOf<Set<Point>>()
        for (row in grid.indices) {
            for (col in grid[row].indices) {
                if (grid[row][col] == '#') {
                    val p = Point(row, col)
                    allSquares.addAll(searchDiagonalSquares(grid, p))
                }
            }
        }
        return allSquares.size
    }

    // Or read a large test input from the `src/Day03_test.txt` file:
    val testInput = readInput("Day03_test")

    part1(testInput).expect(91)
    part2(testInput).expect(196)

//     Read the input from the `src/Day03.txt` file.
    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}
