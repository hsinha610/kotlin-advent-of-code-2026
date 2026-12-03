package day3

import org.junit.jupiter.api.Test
import java.io.File
import kotlin.test.assertEquals

class Day3Test {

    val sut = Day3(input = File("src/test/kotlin/day3/input.txt"))

    @Test
    fun `solution 1`() {
        val actual = sut.getSolution1()
        val expected = 91
        assertEquals(expected, actual)
    }

    @Test
    fun `solution 2`() {
        val actual = sut.getSolution2()
        val expected = 196
        assertEquals(expected, actual)
    }
}
