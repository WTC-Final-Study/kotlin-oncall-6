package oncall.service

import oncall.constant.WeekOfDay
import oncall.model.Start
import oncall.parser.parser.StartParser
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class StartParserTest {

    @Test
    fun `입력값이 Start 객체로 변환된다`() {
        val expect = Start(12, WeekOfDay.MONDAY)
        assertEquals(expect,
            StartParser.parse("12,월"))
    }
}