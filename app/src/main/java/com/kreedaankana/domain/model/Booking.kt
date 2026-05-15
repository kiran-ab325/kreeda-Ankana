package com.kreedaankana.domain.model

data class Booking(
    val id: String,
    val groundId: String,
    val teamId: String,
    val teamName: String,
    val date: String,
    val startHour: Int,
    val endHour: Int,
    val sport: String,
    val isSynced: Boolean
)
