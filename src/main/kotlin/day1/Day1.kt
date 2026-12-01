package day1

import java.io.File

class Day1(private val input: File = File("src/main/kotlin/day1/input.txt")) {

    fun getSolution1(): Int {
        val ids = input.readLines().map { it.toInt() }
        val idFrequency = ids.groupBy { it }.mapValues { it.value.count() }
        val top3MostFrequentIds = idFrequency.toList().sortedByDescending { it.second }.take(3).map { it.first }
        val product = top3MostFrequentIds.reduce { acc, i -> acc * i }

        return product
    }

    fun getSolution2(): Int {
        val ids = input.readLines().map { it.toInt() }
        val idFrequency = ids.groupBy { it }.mapValues { it.value.count() }
        val top3LeaseFrequentIds = idFrequency.toList().sortedBy { it.second }.take(3).map { it.first }
        val product = top3LeaseFrequentIds.reduce { acc, i -> acc * i }

        return product
    }
}

private fun main() {
    val day1 = Day1()

    println(day1.getSolution1())
    println(day1.getSolution2())
}