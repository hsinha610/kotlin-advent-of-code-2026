package day7

import org.junit.jupiter.api.Test
import java.io.File
import kotlin.test.assertEquals

class Day3Test {

    val sut = Day7(input = File("src/test/kotlin/day7/input.txt"))

    @Test
    fun `solution 1`() {
        val actual = sut.getSolution1()
        val expected = "10185,13797"
        assertEquals(expected, actual)
    }

    @Test
    fun `solution 2`() {
        val actual = sut.getSolution2()
        val expected = "0"
        assertEquals(expected, actual)
    }
}
