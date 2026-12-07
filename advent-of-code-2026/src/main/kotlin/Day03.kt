import java.io.File

// Day 03: Foggy Forest
// https://adventofcode.com/2026/day/3

private const val tree = '#'

fun main() {
    val map = File("src/main/resources/Day03.txt").readLines().map {
        it.toList()
    }
    val height = map.size
    val width = map.first().size

    fun isATree(x: Int, y: Int): Boolean {
        return map.getOrNull(x)?.getOrNull(y) == tree
    }

    var count = 0
    (1..height).forEach { size ->
        (0 until width - size).forEach { x ->
            (0 until height - size).forEach { y ->
                if (isATree(x, y) && isATree(x + size, y) && isATree(x + size, y) && isATree(x + size, y + size)) {
                    count++
                }
            }
        }
    }
    println(count)

    //TODO Part 2
}
