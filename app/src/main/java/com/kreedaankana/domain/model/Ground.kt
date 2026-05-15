package com.kreedaankana.domain.model

data class Ground(
    val id: String,
    val name: String,
    val village: String,
    val sports: List<String>,
    val openHour: Int,
    val closeHour: Int
)
