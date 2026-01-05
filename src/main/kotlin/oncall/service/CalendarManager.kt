package oncall.service

import oncall.model.DayInfo
import oncall.model.Start

object CalendarManager {
    val calendar: MutableMap<Int, DayInfo> = mutableMapOf()

    fun generateCalendar(startValue: Start) {
        val holidays = getHoliday(startValue.month)
        val startWeekOfDay = startValue.weekOfDay
    }

    private fun getHoliday(month: Int): List<Int> {
        when(month) {
            1,3 -> return listOf(1)
            5 -> return listOf(5)
            6 -> return listOf(6)
            8 -> return listOf(15)
            10 -> return listOf(3,9)
            12 -> return listOf(25)
        }
        return emptyList()
    }
}