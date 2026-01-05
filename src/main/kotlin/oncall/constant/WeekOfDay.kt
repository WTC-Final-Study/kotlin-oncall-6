package oncall.constant

enum class WeekOfDay(val text: String, val id: Int) {
    MONDAY("월", 0),
    TUESDAY("화", 1),
    WEDNESDAY("수", 2),
    THURSDAY("목", 3),
    FRIDAY("금", 4),
    SATURDAY("토", 5),
    SUNDAY("일", 6);

    companion object {
        fun getDayByText(text: String): WeekOfDay? {
            return entries.firstOrNull { it.text == text }
        }

        fun getDayById(id: Int): WeekOfDay {
            return entries.first() { it.id == id }
        }
    }
}