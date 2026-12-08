package day7

import java.io.File

class Day7(private val input: File = File("src/main/kotlin/day7/input.txt")) {

    fun getSolution1(): String {
        val steps = input.readLines().map { it.split(" ").run { first() to this } }.toMap()

        fun getCoordinate(point: String): String {
            val value = steps[point] ?: return ""

            var ans = ""
            when{
                value.contains("at") -> {
                    ans = value.last()
                }
                value.contains("from") -> {
                    val (ax,ay) = value[2].split(",").map { it.toInt() }
                    val (bx,by) = getCoordinate(value[4]).split(",").map { it.toInt() }
                    ans = "${ax+bx},${ay+by}"

                }
                value.contains("between") -> {
                    val (ax,ay) = getCoordinate(value[3]).split(",").map { it.toInt() }
                    val (bx,by) = getCoordinate(value[5]).split(",").map { it.toInt() }
                    ans = "${(ax+bx)/2},${(ay+by)/2}"
                }
                else -> {}
            }

            return ans
        }

        return getCoordinate("SHOVEL")
    }
    
    fun getSolution2(): String {
        return "0"
    }
}

private fun main() {
    val day7 = Day7()

    println(day7.getSolution1())
    println(day7.getSolution2())
}