package oncall.controller

import oncall.constant.message.InputMessage
import oncall.model.Start
import oncall.parser.parser.StartParser
import oncall.parser.validator.InputValidator
import oncall.view.InputView
import java.lang.Exception

class OncallController {
    fun run() {
        val startValue = inputStartValue()
        inputWorkTurn()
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

    private fun inputWorkTurn() {
        while (true) {
            try {
                val rawWeekDayTurn = InputView.input(InputMessage.WEEKDAY_TURN.toString())
                InputValidator.validateWeekdayTurn(rawWeekDayTurn)
            } catch (e: Exception) {
                println(e.message)
            }
        }
    }
}