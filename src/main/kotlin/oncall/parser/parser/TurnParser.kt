package oncall.parser.parser

import oncall.model.WorkTurn

object TurnParser {

    fun parse(input: String): List<String> {
        return input.split(",").map { it.trim() }
    }

    fun parseWorkTurn(
        weekdayTurn: List<String>,
        weekendTurn: List<String>
    ): WorkTurn {
        return WorkTurn(
            weekdayTurn, weekendTurn
        )
    }
}