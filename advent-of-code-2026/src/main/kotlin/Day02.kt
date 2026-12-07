import java.io.File

// Day 02: Fulminating Farmland
// https://adventofcode.com/2026/day/2

fun main() {
    fun <T> Sequence<T>.repeat(): Sequence<T> = sequence {
        while (true) {
            yieldAll(this@repeat)
        }
    }

    val program = File("src/main/resources/Day02.txt").readLines().single()
    val road = "roygbv".toList().asSequence().repeat().take(program.length * 4)

    var distance = 0
    var index = 0
    program.toList().forEach { item ->
        val delta = road.toList().drop(index + 1).indexOfFirst { it == item } + index + 1
        distance += (delta - index)
        index = delta
    }
    println(distance)

    //TODO Part 2
}
