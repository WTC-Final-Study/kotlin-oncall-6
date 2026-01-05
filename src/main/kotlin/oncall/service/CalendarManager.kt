package oncall.service

import oncall.constant.WeekOfDay
import oncall.model.DayInfo
import oncall.model.Start

object CalendarManager {
    private val calendar: MutableMap<Int, DayInfo> = mutableMapOf()

    fun getCalendar() = calendar

    fun generateCalendar(startValue: Start) {
        val holidays = getHoliday(startValue.month)
        var weekOfDayId = startValue.weekOfDay.id
        val maxDays = getMaxDays(startValue.month)
        for(day in 1..maxDays) {
            val weekOfDay = WeekOfDay.getDayById(weekOfDayId % 7)
            val isWeekend = getIsWeekend(weekOfDay, holidays, day)
            val dayInfo = DayInfo(weekOfDay, isWeekend)
            calendar[day] = dayInfo
            weekOfDayId++
        }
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

    private fun getMaxDays(month: Int): Int {
        when(month) {
            1,3,5,7,8,10,12 -> return 31
            4,6,9,11 -> return 30
            2 -> return 28
        }
        return 28
    }

    private fun getIsWeekend(weekOfDay: WeekOfDay, holidays: List<Int>, day: Int): Boolean {
        return weekOfDay.id in 5..6 || holidays.contains(day)
    }
}