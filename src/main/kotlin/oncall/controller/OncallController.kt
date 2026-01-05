package oncall.controller

import oncall.constant.message.InputMessage
import oncall.model.DayInfo
import oncall.model.Start
import oncall.model.WorkTurn
import oncall.parser.parser.StartParser
import oncall.parser.parser.TurnParser
import oncall.parser.validator.InputValidator
import oncall.service.CalendarManager
import oncall.service.ScheduleManager
import oncall.view.InputView
import oncall.view.OutputView
import java.lang.Exception

class OncallController {
    fun run() {
        val startValue = inputStartValue()
        val workTurn = inputWorkTurn()
        generateCalendar(startValue)
        generateSchedule(workTurn)
        OutputView.printResult(CalendarManager.getCalendar(),
            ScheduleManager.getSchedule(),
            startValue.month)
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
                val rawWeekendTurn = InputView.input(InputMessage.WEEKEND_TURN.toString())
                InputValidator.validateWeekendTurn(rawWeekendTurn, rawWeekdayTurn)
                val parseWeekendTurn = TurnParser.parse(rawWeekendTurn)
                return TurnParser.parseWorkTurn(parseWeekdayTurn, parseWeekendTurn)
            } catch (e: Exception) {
                println(e.message)
            }
        }
    }

    private fun generateCalendar(startValue: Start) {
        CalendarManager.generateCalendar(startValue)
    }

    private fun generateSchedule(workTurn: WorkTurn) {
        val calendar = CalendarManager.getCalendar()
        ScheduleManager.generateSchedule(workTurn, calendar)
    }
}