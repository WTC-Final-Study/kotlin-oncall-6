package oncall.parser.parser

object TurnParser {

    fun parse(input: String): List<String> {
        return input.split(",").map { it.trim() }
    }
}