package com.kreedaankana.data.local

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Database(
    entities = [
        BookingEntity::class,
        ChallengeEntity::class,
        MatchHistoryEntity::class,
        TeamEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class KreedaAnkanaDatabase : RoomDatabase() {
    abstract fun bookingDao(): BookingDao
    abstract fun challengeDao(): ChallengeDao
    abstract fun matchHistoryDao(): MatchHistoryDao
    abstract fun teamDao(): TeamDao
}

@Dao
interface BookingDao {
    @Query("SELECT * FROM bookings ORDER BY date ASC, startHour ASC")
    fun observeBookings(): Flow<List<BookingEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(booking: BookingEntity)

    @Query("UPDATE bookings SET isSynced = 1 WHERE id = :id")
    suspend fun markSynced(id: String)

    @Query("DELETE FROM bookings WHERE id = :id")
    suspend fun deleteById(id: String)
}

@Dao
interface ChallengeDao {
    @Query("SELECT * FROM challenges ORDER BY timestamp DESC")
    fun observeChallenges(): Flow<List<ChallengeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(challenge: ChallengeEntity)

    @Query("UPDATE challenges SET status = :status, acceptedByTeamName = :acceptedByTeamName WHERE id = :id")
    suspend fun updateStatus(id: String, status: String, acceptedByTeamName: String?)
}

@Dao
interface MatchHistoryDao {
    @Query("SELECT * FROM match_history ORDER BY playedOn DESC")
    fun observeResults(): Flow<List<MatchHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(result: MatchHistoryEntity)
}

@Dao
interface TeamDao {
    @Query("SELECT * FROM teams ORDER BY village ASC, name ASC")
    fun observeTeams(): Flow<List<TeamEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(team: TeamEntity)
}
