package oncall.constant

enum class WeekOfDay(val text: String, val id: Int) {
    MONDAY("월", 1),
    TUESDAY("화", 2),
    WEDNESDAY("수", 3),
    THURSDAY("목", 4),
    FRIDAY("금", 5),
    SATURDAY("토", 6),
    SUNDAY("일", 7);

    companion object {
        fun getDayByText(text: String): WeekOfDay? {
            return entries.firstOrNull { it.text == text }
        }
    }
}