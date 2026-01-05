package oncall.model

import oncall.constant.WeekOfDay

data class Start(
    val month: Int,
    val weekOfDay: WeekOfDay
)
