package oncall.controller

import oncall.constant.message.InputMessage
import oncall.validator.InputValidator
import oncall.view.InputView
import java.lang.Exception

class OncallController {
    fun run() {
        inputStartValue()
    }

    private fun inputStartValue() {
        while (true) {
            try {
                val rawMonthAndWeekDay = InputView.input(InputMessage.START.toString())
                InputValidator.validateStartValue(rawMonthAndWeekDay)
            } catch (e: Exception) {
                println(e.message)
            }
        }
    }
}