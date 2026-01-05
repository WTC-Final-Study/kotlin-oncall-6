package oncall.controller

import oncall.constant.message.InputMessage
import oncall.view.InputView

class OncallController {
    fun run() {
        inputStartValue()
    }

    private fun inputStartValue() {
        val rawMonthAndWeekDay = InputView.input(InputMessage.START.toString())
    }
}