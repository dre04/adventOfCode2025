import org.example.findPassword
import org.example.turnDial
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

class PasswordTest {

    @ParameterizedTest
    @CsvSource(
        "L30, 20",
        "R30, 80",
        "L50, 0",
        "L51, 99", // 50 -51 = -1 --> 1 mod 100 = 1
        "R50, 0",
        "R51, 1",
        "R68, 18",
        "L68, 82",
        "L168, 82" // 50-168 = -118 --> 118 mod 100 = 18
    )
    fun `dialing works as expected`(input: String, expected: Int) {
        assertEquals(expected, turnDial(50,input))
    }

    @Test
    fun `password is 3 for example file`() {
        val result = findPassword(File("src/test/resources/inputMock.txt"))
        assertEquals(3, result)
    }
}