import java.io.File

// Day 11: Sprawling Warehouse
// https://adventofcode.com/2026/day/11

private const val ACCUMULATOR = "acc"

fun main() {
    val instructions = File("src/main/resources/Day11.txt").readLines()

    println(runInstructions(instructions, 2026L))

    //TODO Part 2
}

private fun runInstructions(instructions: List<String>, input: Long): Long {
    var output = input
    instructions.forEach { instruction ->
        output = runInstruction(instruction, output)
    }
    return output
}

private fun runInstruction(instruction: String, input: Long): Long {
    val number1 = instruction.substringAfter("$ACCUMULATOR = ").substringBefore(" ")
    val operation = instruction.substringAfter("$ACCUMULATOR = $number1 ").substringBefore(" ")
    val number2 = instruction.substringAfter("$operation ").substringBefore(" ")
    val n1 = if (number1 == ACCUMULATOR) input else number1.toLong()
    val n2 = if (number2 == ACCUMULATOR) input else number2.toLong()

    val condition = instruction.substringAfter("$operation $number2", "")
    return if (condition.isNotEmpty()) {
        val (operand1, operator, operand2) = condition.substringAfter(" if ").split(" ")
        val c1 = if (operand1 == ACCUMULATOR) input else operand1.toLong()
        val c2 = if (operand2 == ACCUMULATOR) input else operand2.toLong()
        when (operator) {
            "=" if c1 == c2 -> {
                runArithmetic(n1, n2, operation)
            }

            "<" if c1 < c2 -> {
                runArithmetic(n1, n2, operation)
            }

            ">" if c1 > c2 -> {
                runArithmetic(n1, n2, operation)
            }

            else -> {
                input
            }
        }
    } else {
        runArithmetic(n1, n2, operation)
    }
}

private fun runArithmetic(n1: Long, n2: Long, operation: String): Long {
    return when (operation) {
        "+" -> {
            n1 + n2
        }

        "*" -> {
            n1 * n2
        }

        "-" -> {
            n1 - n2
        }

        "/" -> {
            n1 / n2
        }

        else -> {
            0
        }
    }
}
