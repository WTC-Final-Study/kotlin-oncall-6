package oncall.model

import oncall.constant.WeekOfDay

data class DayInfo(
    val weekOfDay: WeekOfDay,
    val isHoliday: Boolean
)
