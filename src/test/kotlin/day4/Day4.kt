package day4

import org.junit.jupiter.api.Test
import java.io.File
import kotlin.test.assertEquals

class Day3Test {

    val sut = Day4(input = File("src/test/kotlin/day4/input.txt"))

    @Test
    fun `solution 1`() {
        val actual = sut.getSolution1()
        val expected = 16
        assertEquals(expected, actual)
    }

    @Test
    fun `solution 2`() {
        val actual = sut.getSolution2()
        val expected = 0
        assertEquals(expected, actual)
    }
}
