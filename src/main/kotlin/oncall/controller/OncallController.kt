package oncall.controller

import oncall.constant.message.InputMessage
import oncall.model.Start
import oncall.model.WorkTurn
import oncall.parser.parser.StartParser
import oncall.parser.parser.TurnParser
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

    private fun inputWorkTurn(): WorkTurn {
        while (true) {
            try {
                val rawWeekdayTurn = InputView.input(InputMessage.WEEKDAY_TURN.toString())
                InputValidator.validateWeekdayTurn(rawWeekdayTurn)
                val parseWeekdayTurn = TurnParser.parse(rawWeekdayTurn)
            } catch (e: Exception) {
                println(e.message)
            }
        }
    }
}