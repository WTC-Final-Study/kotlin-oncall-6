package oncall.view

import oncall.model.DayInfo

object OutputView {

    fun printResult(
        calendar: Map<Int, DayInfo>,
        schedule: List<String>,
        month: Int
    ) {
        var index = 0
        calendar.forEach { (day, info) ->
            var isWeekend = ""
            if (info.weekOfDay.id in 0..4 && info.isHoliday) {
                isWeekend = "(휴일)"
            }
            println("${month}월 ${day}일 ${info.weekOfDay.text}$isWeekend ${schedule[index]}")
            index = (index + 1) % schedule.size
        }
    }
}