package com.kreedaankana.data.local

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.kreedaankana.domain.model.Booking

@Entity(
    tableName = "bookings",
    indices = [Index(value = ["groundId", "date", "startHour"], unique = true)]
)
data class BookingEntity(
    @PrimaryKey val id: String,
    val groundId: String,
    val teamId: String,
    val teamName: String,
    val date: String,
    val startHour: Int,
    val endHour: Int,
    val sport: String,
    val isSynced: Int
) {
    fun toDomain(): Booking = Booking(
        id = id,
        groundId = groundId,
        teamId = teamId,
        teamName = teamName,
        date = date,
        startHour = startHour,
        endHour = endHour,
        sport = sport,
        isSynced = isSynced == 1
    )
}

fun Booking.toEntity(): BookingEntity = BookingEntity(
    id = id,
    groundId = groundId,
    teamId = teamId,
    teamName = teamName,
    date = date,
    startHour = startHour,
    endHour = endHour,
    sport = sport,
    isSynced = if (isSynced) 1 else 0
)
