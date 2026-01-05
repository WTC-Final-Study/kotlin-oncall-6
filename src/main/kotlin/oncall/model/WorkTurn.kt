package oncall.model

data class WorkTurn(
    val weekday: List<String>,
    val weekend: List<String>
)
