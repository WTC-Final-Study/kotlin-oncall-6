package oncall.validator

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
}