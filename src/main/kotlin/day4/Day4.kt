package day4

import java.io.File

class Day4(private val input: File = File("src/main/kotlin/day4/input.txt")) {

    fun getSolution1(): Int {
        var ans = 0
        input.readLines().map { it.trim() }.forEachIndexed { index, barcode ->

            val length = barcode.length
            val missingCount = barcode.count { it == '?' }

            if (missingCount >= length - 1) {
                println("${index+1}. $barcode - 1")
                ans += 1
            } else {
                val uniqueCharacters = barcode.toHashSet().apply { remove('?') }

                val s = mutableListOf<Char>()
                val possibleCandidates = mutableListOf<String>()

                fun helper(s: MutableList<Char>) {
                    if (s.size > length) return
                    if (s.size == length) {
                        val newBarcode = s.joinToString("")
                        if (barcode.mapIndexed { index, ch -> if (ch == '?') true else ch == newBarcode[index] }
                                .all { it }) {
                            possibleCandidates += newBarcode
                        }
                        return
                    }
                    uniqueCharacters.forEach { c ->
                        s.addLast(c)
                        helper(s)
                        s.removeLast()
                    }
                }

                helper(s)

//                println(possibleCandidates)

                var possibleAns = 0
                var finalCandidate = ""

                possibleCandidates.forEach { candidate ->
                    for (chunkSize in 1..candidate.lastIndex+1) {
                        val slices = candidate.chunked(chunkSize)
                        if (slices.first().length == slices.last().length) {
                            slices.zipWithNext().all { it.first == it.second }.let {
                                if (it && possibleAns == 0) {
                                    possibleAns = chunkSize
                                    finalCandidate = candidate
                                } else if(it && chunkSize < possibleAns){
                                    possibleAns = chunkSize
                                    finalCandidate = candidate
                                }
                            }
                        } else {
                            slices.zipWithNext { a, b ->
                                if (a.length > b.length) {
                                    a to b + a.drop(b.length)
                                } else {
                                    a to b
                                }
                            }.all { it.first == it.second }.let {
                                if (it && possibleAns == 0) {
                                    possibleAns = chunkSize
                                    finalCandidate = candidate
                                } else if(it && chunkSize < possibleAns){
                                    possibleAns = chunkSize
                                    finalCandidate = candidate
                                }
                            }
                        }
                    }
                }
                println("${index + 1}. $finalCandidate - $possibleAns")
                ans += possibleAns
            }
        }

        return ans
    }

    fun getSolution2(): Int {
        return 0
    }
}

private fun main() {
    val day4 = Day4()

    println(day4.getSolution1())
    println(day4.getSolution2())
}