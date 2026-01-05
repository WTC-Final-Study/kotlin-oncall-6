package oncall.parser.validator

import oncall.constant.WeekOfDay
import oncall.constant.message.ErrorMessage

object InputValidator {

    fun validateStartValue(input: String) {
        require(input.contains(",")) { ErrorMessage.INVALID_FORMAT.toString() }
        val month = input.split(",").first().toIntOrNull()
        val weekOfDay = input.split(",").last()
        require(month != null) { ErrorMessage.INVALID_FORMAT.toString() }
        require(month in 1..12) { ErrorMessage.INVALID_FORMAT.toString() }
        require(WeekOfDay.getDayByText(weekOfDay)?.id in 1..7) { ErrorMessage.INVALID_FORMAT.toString() }
    }

    fun validateWeekdayTurn(input: String) {
        require(input.contains(",")) { ErrorMessage.INVALID_FORMAT.toString() }
        val turns = input.split(",")
        require(turns.size in 5..35) { ErrorMessage.INVALID_FORMAT.toString() }
        require(turns.size == turns.toSet().size) { ErrorMessage.INVALID_FORMAT.toString() }
        require(turns.count { it.length in 1..5 } == turns.size) { ErrorMessage.INVALID_FORMAT.toString() }
    }

    fun validateWeekendTurn(input: String, weekdayTurn: String) {
        validateWeekdayTurn(input)
        val weekday = weekdayTurn.split(",")
        val weekend = input.split(",")
        weekday.forEach { name ->
            require(weekend.contains(name)) { ErrorMessage.INVALID_FORMAT.toString() }
        }
    }
}