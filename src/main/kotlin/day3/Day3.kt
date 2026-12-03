package day3

import java.io.File
import kotlin.math.abs

class Day3(private val input: File = File("src/main/kotlin/day3/input.txt")) {

    fun getSolution1(): Int {

        val forest = input.readLines()

        val rows = forest.size
        val cols = forest.first().length

        val trees = mutableListOf<List<Pair<Int, Int>>>()
        for (i in 0..<rows) {
            val row = mutableListOf<Pair<Int, Int>>()
            for (j in 0..<cols) {
                if (forest[i][j] == '#') {
                    row += i to j
                }
            }
            trees += row
        }

        val treeSet = trees.flatten().toSet()

        var ans = 0

        trees.forEach { rowOfTree ->

            for (i in rowOfTree.indices) {
                for (j in i + 1..rowOfTree.lastIndex) {
                    val tree1 = rowOfTree[i]
                    val tree2 = rowOfTree[j]
                    val distance = tree2.second - tree1.second

                    if (tree1.first + distance to tree1.second in treeSet && tree2.first + distance to tree2.second in treeSet) {
                        ans++
                    }
                }
            }
        }

        return ans

    }

    fun getSolution2(): Int {
        val forest = input.readLines()

        val rows = forest.size
        val cols = forest.first().length

        val trees = mutableListOf<List<Pair<Int, Int>>>()

        for (i in 0..<rows) {
            val row = mutableListOf<Pair<Int, Int>>()
            for (j in 0..<cols) {
                if (forest[i][j] == '#') {
                    row += i to j
                }
            }
            trees += row
        }

        val treeSet = trees.flatten().toSet()
        var ans = 0

        val seen = mutableSetOf<List<Pair<Int, Int>>>()

        trees.forEachIndexed { currentRowIndex, treeRow ->

            treeRow.forEach { tree1 ->

                for(nextRowIndex in currentRowIndex+1..trees.lastIndex){
                    trees[nextRowIndex].forEach { tree2 ->
                        val distanceHorizontal = abs(tree2.second-tree1.second)
                        val distanceVertical = tree2.first - tree1.first
                        val directionHorizontal = if(tree1.second <= tree2.second) -1 else 1

                        val newPoint1 = tree1.first + distanceHorizontal to tree1.second + distanceVertical*directionHorizontal
                        val newPoint2 = tree2.first + distanceHorizontal to tree2.second + distanceVertical*directionHorizontal

                        if(newPoint1 in treeSet && newPoint2 in treeSet){
                            if(seen.add(listOf(tree1,tree2,newPoint1,newPoint2).sortedWith(compareBy<Pair<Int, Int>> { it.first }.thenBy { it.second })))
                                ans++
                        }

                    }
                }
            }
        }
        return ans
    }
}

private fun main() {
    val day3 = Day3()

    println(day3.getSolution1())
    println(day3.getSolution2())
}