import java.io.File

// Day 07: Lava Flows
// https://adventofcode.com/2026/day/7

data class Location(
    val name: String,
    val x: Int? = null,
    val y: Int? = null,
    val delta: Triple<Int, Int, String>? = null,
    val between: Pair<String, String>? = null,
)

fun main() {
    val locations = File("src/main/resources/DayXX.txt").readLines().map {
        val name = it.substringBefore(" is")

        val (x, y) = if (it.contains("at")) {
            it.substringAfter("at ").substringBefore(",").toInt() to it.substringAfter(",").toInt()
        } else null to null

        val delta = if (it.contains("from")) {
            Triple(
                it.substringAfter("is ").substringBefore(",").toInt(),
                it.substringAfter(",").substringBefore(" from").toInt(),
                it.substringAfter("from ")
            )
        } else null

        Location(
            name = name,
            between = if (it.contains("between")) {
                it.substringAfter("between ").substringBefore(" and") to it.substringAfter("and ")
            } else null,
            x = x,
            y = y,
            delta = delta
        )
    }

    fun locate(location: Location): Pair<Int, Int> {
        if (location.x != null && location.y != null) {
            return location.x to location.y
        }

        if (location.between != null) {
            val loc1 = locate(locations.find { it.name == location.between.first }
                ?: throw IllegalArgumentException("No location found"))
            val loc2 = locate(locations.find { it.name == location.between.second }
                ?: throw IllegalArgumentException("No location found"))
            return (loc1.first + loc2.first) / 2 to (loc1.second + loc2.second) / 2
        }

        if (location.delta != null) {
            val locX = locate(locations.find { it.name == location.delta.third }
                ?: throw IllegalArgumentException("No location found"))
            return locX.first + location.delta.first to locX.second + location.delta.second
        }

        return 0 to 0
    }

    val start = locations.find { it.name == "SHOVEL" } ?: throw IllegalArgumentException("No location found")
    val location = locate(start)
    println("${location.first},${location.second}")

    //TODO part 2
}
