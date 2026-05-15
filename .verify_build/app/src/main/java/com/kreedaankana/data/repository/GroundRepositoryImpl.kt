package com.kreedaankana.data.repository

import android.database.sqlite.SQLiteConstraintException
import com.kreedaankana.data.local.BookingDao
import com.kreedaankana.data.local.toEntity
import com.kreedaankana.data.remote.ChallengeRemoteDataSource
import com.kreedaankana.data.remote.RemoteWriteResult
import com.kreedaankana.domain.model.Booking
import com.kreedaankana.domain.model.Ground
import com.kreedaankana.domain.repository.GroundRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map

class GroundRepositoryImpl(
    private val bookingDao: BookingDao,
    private val remoteDataSource: ChallengeRemoteDataSource
) : GroundRepository {
    override fun observeGrounds(): Flow<List<Ground>> = flowOf(defaultGrounds)

    override fun observeBookings(): Flow<List<Booking>> =
        bookingDao.observeBookings().map { bookings -> bookings.map { it.toDomain() } }

    override suspend fun bookSlot(booking: Booking): Result<Unit> {
        return runCatching {
            bookingDao.insert(booking.copy(isSynced = false).toEntity())
            when (remoteDataSource.reserveBooking(booking)) {
                RemoteWriteResult.CONFIRMED -> bookingDao.markSynced(booking.id)
                RemoteWriteResult.CONFLICT -> {
                    bookingDao.deleteById(booking.id)
                    error("Slot already booked on the community ledger.")
                }
                RemoteWriteResult.DEFERRED -> Unit
            }
        }.recoverCatching { error ->
            if (error is SQLiteConstraintException) {
                throw IllegalStateException("This ground slot is already reserved locally.")
            }
            throw error
        }
    }

    private companion object {
        val defaultGrounds = listOf(
            Ground(
                id = "ground_janapura",
                name = "Janapura Main Field",
                village = "Janapura",
                sports = listOf("Volleyball", "Kabaddi", "Cricket"),
                openHour = 6,
                closeHour = 21
            ),
            Ground(
                id = "ground_hosahalli",
                name = "Hosahalli School Ground",
                village = "Hosahalli",
                sports = listOf("Cricket", "Football", "Kho Kho"),
                openHour = 7,
                closeHour = 20
            ),
            Ground(
                id = "ground_mallige",
                name = "Mallige Sports Yard",
                village = "Mallige",
                sports = listOf("Kabaddi", "Volleyball"),
                openHour = 6,
                closeHour = 19
            )
        )
    }
}
