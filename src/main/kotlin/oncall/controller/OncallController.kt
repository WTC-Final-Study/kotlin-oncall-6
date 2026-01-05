package oncall.controller

import oncall.constant.message.InputMessage
import oncall.model.Start
import oncall.service.StartParser
import oncall.validator.InputValidator
import oncall.view.InputView
import java.lang.Exception

class OncallController {
    fun run() {
        val startValue = inputStartValue()
    }

    private fun inputStartValue(): Start {
        while (true) {
            try {
                val rawMonthAndWeekDay = InputView.input(InputMessage.START.toString())
                InputValidator.validateStartValue(rawMonthAndWeekDay)
                return StartParser.parse(rawMonthAndWeekDay)
            } catch (e: Exception) {
                println(e.message)
            }
        }
    }
}