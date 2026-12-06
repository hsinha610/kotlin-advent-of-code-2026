package day5

import org.junit.jupiter.api.Test
import java.io.File
import kotlin.test.assertEquals

class Day3Test {

    val sut = Day5(input = File("src/test/kotlin/day5/input.txt"))

    @Test
    fun `solution 1`() {
        val actual = sut.getSolution1()
        val expected = 4268
        assertEquals(expected, actual)
    }

    @Test
    fun `solution 2`() {
        val actual = sut.getSolution2()
        val expected = 0
        assertEquals(expected, actual)
    }
}
