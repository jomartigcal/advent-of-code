import java.io.File

// Day 08: Word Pass
// https://adventofcode.com/2026/day/8

fun main() {
    val input = File("src/main/resources/Day08.txt").readLines()
    val seed = input[0].substringAfter("Seed: ")
    val start = input[1].substringAfter("start: ").toInt()
    val length = input[2].substringAfter("length: ").toInt()

    val part1String = generateString(seed, start + length)
    println(part1String.substring(start - 1, start + length - 1))

    //TODO Part 2
}

private fun generateString(seed: String, end: Int): String {
    var string = seed
    var counter = 0
    while (string.length < end) {
        val toAdd = string.substring(counter, counter + counter + 1).reversed()
        string += toAdd
        counter++
    }
    return string
}
