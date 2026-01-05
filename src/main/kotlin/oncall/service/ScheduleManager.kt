package oncall.service

import oncall.model.DayInfo
import oncall.model.WorkTurn
import kotlin.math.sign

object ScheduleManager {

    private val schedule = mutableListOf<String>()

    fun getSchedule() = schedule

    fun generateSchedule(workTurn: WorkTurn, calendar: Map<Int, DayInfo>) {
        var weekdayIndex = 0
        var weekendIndex = 0
        calendar.forEach { day, info ->
            // 평일일때
            if (info.weekOfDay.id in 0..4 && !info.isHoliday) {
                setWorker(workTurn.weekday, weekdayIndex)
                weekdayIndex = (weekdayIndex + 1) % workTurn.weekday.size
            }
            // 휴일일때
            else {
                setWorker(workTurn.weekend, weekendIndex)
                weekendIndex = (weekendIndex + 1) % workTurn.weekend.size
            }
        }
        println(schedule)
    }

    private fun setWorker(turn: List<String>, index: Int) {
        val yesterdayWorker = getYesterdayWorker()
        var startIndex = index
        while (yesterdayWorker == turn[startIndex % turn.size]) {
            startIndex++
        }
        schedule.add(turn[startIndex % turn.size])
    }

    private fun getYesterdayWorker(): String {
        if(schedule.isEmpty()) return ""
        return schedule.last()
    }
}