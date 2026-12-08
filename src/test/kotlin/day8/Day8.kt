package day8

import org.junit.jupiter.api.Test
import java.io.File
import kotlin.test.assertEquals

class Day8Test {

    val sut = Day8(input = File("src/test/kotlin/day8/input.txt"))

    @Test
    fun `solution 1`() {
        val actual = sut.getSolution1()
        val expected = "dceacbed"
        assertEquals(expected, actual)
    }

    @Test
    fun `solution 2`() {
        val actual = sut.getSolution2()
        val expected = "0"
        assertEquals(expected, actual)
    }
}
