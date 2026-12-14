package com.example.therunningtracker

object RunningData {
    val dates = listOf(
        "Mon 1 Dec", "Tue 2 Dec", "Wed 3 Dec", "Thur 4 Dec", "Fri 5 Dec", "Sat 6 Dec", "Sun 7 Dec"
    )

    val  morningSteps = listOf(2500, 3200, 1800, 4000,3500, 2900, 5200)
    val eveningSteps = listOf(3100, 4200, 2800, 3600, 2900, 3300, 4800)

    fun getWeeklyTotal(): Int {
        return morningSteps.sum() + eveningSteps.sum()
    }
    fun getDayTotal(index: Int): Int {
        return morningSteps[index] + eveningSteps[index]
    }
}