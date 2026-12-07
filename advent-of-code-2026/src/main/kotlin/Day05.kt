import java.io.File

// Day 05: Rhythmic Factory
// https://adventofcode.com/2026/day/5

fun main() {
    val commands = File("src/main/resources/Day05.txt").readLines().single()
        .replace("[", "")
        .replace("]", "")
        .split(" ")

    val results = mutableSetOf<Int>()
    getStartCommands(commands).forEach { command ->
        // first pass
        var display = ""
        val result = runCommand(command, display = display)
        results.add(result)

        //second pass
        display = result.toString()
        results.add(display.toInt())
        commands.forEach { command2 ->
            val pass2 = runCommand(command2, display = display)
            results.add(pass2)
            val displayAtPass2 = pass2.toString()

            //third pass
            commands.forEach { command3 ->
                val pass3 = runCommand(command3, display = displayAtPass2)
                results.add(pass3)
            }
        }
    }
    println(results.sum())

    //TODO Part 2
}

private fun getStartCommands(commands: List<String>): List<String> {
    return commands.filter {
        val number = it.toIntOrNull() ?: 0
        number > 0 || (it.startsWith("0->"))
    }
}

private fun runCommand(command: String, display: String = ""): Int {
    if (display.isEmpty()) {
        return if (command.startsWith("0->")) {
            command.substringAfter("->").toInt()
        } else if (command.toIntOrNull() != null) {
            command.toInt()
        } else {
            0
        }
    }

    val number = display.toIntOrNull() ?: 0

    if (command.startsWith("*")) {
        return number * command.substringAfter("*").toInt()
    } else if (command.startsWith("/")) {
        return number / command.substringAfter("/").toInt()
    } else if (command.contains("->")) {
        val toReplace = command.substringBefore("->")
        val replacement = command.substringAfter("->")
        return display.replace(toReplace, replacement).toInt()
    } else if ("oct" == command) {
        return number.toString(8).toInt()
    } else if ("bksp" == command && display.length > 1) {
        return display.toList().dropLast(1).joinToString().toInt()
    } else if ("bksp" == command) {
        return 0
    } else {
        return "$display$command".toInt()
    }
}
