package day5

import java.io.File

class Day5(private val input: File = File("src/main/kotlin/day5/input.txt")) {

    fun getSolution1(): Int {
        val instructions = input.readText().trim().split(" ")

        var ans = 0

        val distinctGeneratedNumbers = mutableSetOf<Int>()

        fun helper(currentInstruction: MutableList<String>) {
            if (currentInstruction.size > 3) return
            if (currentInstruction.isNotEmpty()) {
                distinctGeneratedNumbers += getNumber(currentInstruction).toInt()
            }

            instructions.forEach {
                currentInstruction.addLast(it)

                helper(currentInstruction)

                currentInstruction.removeLast()
            }
        }

        helper(mutableListOf())

        return distinctGeneratedNumbers.sum()
    }

    private fun getNumber(instructions: List<String>): String {
        var num = "0"

        instructions.forEach {
            when {
                it == "[bksp]" -> {
                    if (num == "0") {
                        //
                    } else if (num.toInt() in 1..9) {
                        num = "0"
                    } else {
                        num = num.dropLast(1)
                    }
                }

                it == "[oct]" -> {
                    num = num.toInt().toString(8)
                }

                it.contains("*") -> {
                    num = (num.toInt() * it.drop(2).dropLast(1).toInt()).toString()
                }

                it.contains("/") -> {
                    num = (num.toInt() / it.drop(2).dropLast(1).toInt()).toString()
                }

                it.contains("->") -> {
                    val a = it.split("->").first().drop(1)
                    val b = it.split("->").last().dropLast(1)
                    num = num.replace(a, b)
                }

                else -> {
                    if (num == "0") {
                        num = it.drop(1).dropLast(1)
                    } else {
                        num += it.drop(1).dropLast(1)
                    }
                }
            }
        }

        return num
    }

    fun getSolution2(): Int {
        return 0
    }
}

private fun main() {
    val day5 = Day5()

    println(day5.getSolution1())
    println(day5.getSolution2())
}