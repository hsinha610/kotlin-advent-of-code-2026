package day2

import org.junit.jupiter.api.Test
import java.io.File
import kotlin.test.assertEquals

class Day2Test {

    val sut = Day2(input = File("src/test/kotlin/day2/input.txt"))

    @Test
    fun `solution 1`() {
        val actual = sut.getSolution1()
        val expected = 21
        assertEquals(expected, actual)
    }

    @Test
    fun `solution 2`() {
        val actual = sut.getSolution2()
        val expected = 33
        assertEquals(expected, actual)
    }
}
