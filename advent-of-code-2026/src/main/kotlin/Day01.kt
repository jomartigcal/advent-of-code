import java.io.File

// Day 01: Dusty Shed
// https://adventofcode.com/2026/day/1

fun main() {
    val ids = File("src/main/resources/Day01.txt").readLines().map { it.toInt() }
    val sortedIds = ids.groupingBy { it }.eachCount().toList().sortedByDescending { it.second }
    println(multiplyIds(sortedIds))
    println(multiplyIds(sortedIds.reversed()))
}

private fun multiplyIds(ids: List<Pair<Int, Int>>): Int {
    return ids.take(3).fold(1) { acc, id -> acc * id.first }
}
