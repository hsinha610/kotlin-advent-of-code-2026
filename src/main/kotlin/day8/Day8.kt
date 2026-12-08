package day8

import java.io.File

class Day8(private val input: File = File("src/main/kotlin/day8/input.txt")) {

    fun getSolution1(): String {
        val info = input.readLines().map { it.split(" ") }
        val seed = info.first().last()
        val start = info[1].last().toInt()
        val length = info[2].last().toInt()

        val longString = get(seed)

        return longString.substring(start-1,start+length-1)

    }

    private fun get(seed: String): String{
        val sb = StringBuilder().append(seed)

        for(i in 0..1000){
            val extra = sb.substring(i,i+i+1).reversed()
            sb.append(extra)
        }

        return sb.toString()
    }

    fun getSolution2(): String {
        return "0"
    }
}

private fun main() {
    val day8 = Day8()

    println(day8.getSolution1())
    println(day8.getSolution2())
}