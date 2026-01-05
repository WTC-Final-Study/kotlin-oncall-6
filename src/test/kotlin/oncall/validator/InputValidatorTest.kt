package oncall.validator

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows

class InputValidatorTest {

    @Test
    fun `시작 값에 ,이 포함되지 않으면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "5화"
            InputValidator.validateStartValue(input)
        }
    }

    @Test
    fun `1~12월이 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "13,수"
            InputValidator.validateStartValue(input)
        }
    }

    @Test
    fun `요일이 제대로 입력되지 않으면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "6,가"
            InputValidator.validateStartValue(input)
        }
    }

    @Test
    fun `시작 값이 정상적으로 입력되면 예외가 발생하지 않는다`() {
        assertDoesNotThrow {
            val input = "1,월"
            InputValidator.validateStartValue(input)
        }
    }
}