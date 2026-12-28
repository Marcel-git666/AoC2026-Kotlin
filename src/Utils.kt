import java.math.BigInteger
import java.security.MessageDigest
import kotlin.io.path.Path
import kotlin.io.path.readText

/**
 * Reads lines from the given input txt file.
 */
fun readInput(name: String) = Path("src/$name.txt").readText().trim().lines()

/**
 * Converts string to md5 hash.
 */
fun String.md5() = BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
    .toString(16)
    .padStart(32, '0')

/**
 * The cleaner shorthand for printing output.
 */
fun Any?.println() = println(this)

private const val GREEN = "\u001B[32m"
private const val RED = "\u001B[31m"
private const val RESET = "\u001B[0m"

/**
 * Prints OK (green) or FAIL (red) instead of throwing like `check`.
 */
fun Any?.expect(expected: Any?) =
    println(
        if (this == expected) "${GREEN}OK: $this$RESET"
        else "${RED}FAIL: got $this, expected $expected$RESET"
    )

data class Coord(
    val x: Int,
    val y: Int,
) {
    operator fun plus(other: Coord) = Coord(x + other.x, y + other.y)
    operator fun minus(other: Coord) = Coord(x - other.x, y - other.y)
    operator fun div(n: Int) = Coord(x / n, y / n)
}