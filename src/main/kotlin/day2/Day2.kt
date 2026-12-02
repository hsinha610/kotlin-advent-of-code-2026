package day2

import java.io.File

class Day2(private val input: File = File("src/main/kotlin/day2/input.txt")) {

    fun getSolution1(): Int {

        val program = input.readText().trim()

        return getSteps(program)

    }

    private fun getSteps(program: String): Int {
        val position = mapOf<Char, Int>('r' to 1, 'o' to 2, 'y' to 3, 'g' to 4, 'b' to 5, 'v' to 6)

        var currentChar = 'r'
        var ans = 0

        program.forEach {
            val currentCharPosition = position[currentChar] ?: 0
            val nextCharPosition = position[it] ?: 0

            ans += if (nextCharPosition > currentCharPosition) {
                nextCharPosition - currentCharPosition
            } else {
                6 - currentCharPosition + nextCharPosition
            }
            currentChar = it
        }

        return ans
    }

    fun getSolution2(): Int {

        val stringBuilder = StringBuilder()
        val program = input.readText().trim().toList()
        val programFrequency = program.groupingBy { it }.eachCount()

        listOf('r', 'v', 'b', 'g', 'y', 'o').forEach { c ->
            repeat(programFrequency.getOrDefault(c, 0)) {
                stringBuilder.append(c)
            }
        }

        val finalProgram = stringBuilder.toString()

        return getSteps(finalProgram)
    }
}

private fun main() {
    val day2 = Day2()

    println(day2.getSolution1())
    println(day2.getSolution2())
}