package oncall.validator

import oncall.parser.validator.InputValidator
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

    @Test
    fun `순번에 포함된 인원이 5명 이하이면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "가가,나나,다다"
            InputValidator.validateWeekdayTurn(input)
        }
    }

    @Test
    fun `순번에 포함된 인원이 중복되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "가가,나나,다다,가가,가가"
            InputValidator.validateWeekdayTurn(input)
        }
    }

    @Test
    fun `닉네임이 5자를 초과하면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "가가,나나,다다,라라,마마마마마마마마,바바"
            InputValidator.validateWeekdayTurn(input)
        }
    }

    @Test
    fun `순번에 포함된 인원이 35명을 초과하면 예외가 발생한다`() {
        var input = ""
        for(i in 1..40) input += "$i,"
        assertThrows<IllegalArgumentException> {
            InputValidator.validateWeekdayTurn(input)
        }
    }

    @Test
    fun `순번을 제대로 입력하면 예외가 발생하지 않는다`() {
        assertDoesNotThrow {
            val input = "가가,나나,다다,라라,마마"
            InputValidator.validateWeekdayTurn(input)
        }
    }

    @Test
    fun `평일 순번에 있는 사람이 주말 순번에 없으면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val weekday = "가가,나나,다다,라라,마마"
            val weekend = "가가,다다,라라,미미,나나"
            InputValidator.validateWeekendTurn(weekend, weekday)
        }
    }
}