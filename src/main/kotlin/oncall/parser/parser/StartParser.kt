package oncall.parser.parser

import oncall.constant.WeekOfDay
import oncall.model.Start

object StartParser {

    fun parse(input: String): Start {
        val month = input.split(",").first().toInt()
        val weekOfDay = WeekOfDay.Companion.getDayByText(input.split(",").last())
        return Start(month, weekOfDay!!)
    }
}