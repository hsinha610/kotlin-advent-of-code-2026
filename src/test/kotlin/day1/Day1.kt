package day1

import org.junit.jupiter.api.Test
import java.io.File
import kotlin.test.assertEquals

class Day1Test {

    val sut = Day1(input = File("src/test/kotlin/day1/input.txt"))

    @Test
    fun `solution 1`() {
        val actual = sut.getSolution1()
        val expected = 186276
        assertEquals(actual, expected)
    }

    @Test
    fun `solution 2`() {
        val actual = sut.getSolution2()
        val expected = 193050
        assertEquals(actual, expected)
    }
}
