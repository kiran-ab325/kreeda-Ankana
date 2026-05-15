package com.kreedaankana.domain.repository

import com.kreedaankana.domain.model.Booking
import com.kreedaankana.domain.model.Ground
import kotlinx.coroutines.flow.Flow

interface GroundRepository {
    fun observeGrounds(): Flow<List<Ground>>
    fun observeBookings(): Flow<List<Booking>>
    suspend fun bookSlot(booking: Booking): Result<Unit>
}
