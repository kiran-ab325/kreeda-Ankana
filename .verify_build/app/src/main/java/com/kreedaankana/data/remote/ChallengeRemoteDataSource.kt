package com.kreedaankana.data.remote

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.MutableData
import com.google.firebase.database.Transaction
import com.google.firebase.database.ktx.database
import com.google.firebase.ktx.Firebase
import com.kreedaankana.domain.model.Booking
import com.kreedaankana.domain.model.Challenge
import kotlinx.coroutines.tasks.await
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

enum class RemoteWriteResult {
    CONFIRMED,
    CONFLICT,
    DEFERRED
}

class ChallengeRemoteDataSource(
    private val firebaseDatabaseProvider: () -> FirebaseDatabase? = {
        runCatching { Firebase.database }.getOrNull()
    }
) {
    suspend fun reserveBooking(booking: Booking): RemoteWriteResult = suspendCoroutine { continuation ->
        val firebaseDatabase = firebaseDatabaseProvider()
        if (firebaseDatabase == null) {
            continuation.resume(RemoteWriteResult.DEFERRED)
            return@suspendCoroutine
        }
        val remotePath = "bookings/${booking.groundId}/${booking.date}/${booking.startHour}"
        val nodeReference = firebaseDatabase.getReference(remotePath)

        nodeReference.runTransaction(object : Transaction.Handler {
            override fun doTransaction(currentData: MutableData): Transaction.Result {
                if (currentData.value != null) {
                    return Transaction.abort()
                }

                currentData.value = mapOf(
                    "id" to booking.id,
                    "teamId" to booking.teamId,
                    "teamName" to booking.teamName,
                    "startHour" to booking.startHour,
                    "endHour" to booking.endHour,
                    "sport" to booking.sport
                )
                return Transaction.success(currentData)
            }

            override fun onComplete(
                error: DatabaseError?,
                committed: Boolean,
                snapshot: DataSnapshot?
            ) {
                val result = when {
                    error != null -> RemoteWriteResult.DEFERRED
                    committed -> RemoteWriteResult.CONFIRMED
                    else -> RemoteWriteResult.CONFLICT
                }
                continuation.resume(result)
            }
        })
    }

    suspend fun pushChallenge(challenge: Challenge) {
        runCatching {
            val firebaseDatabase = firebaseDatabaseProvider() ?: return@runCatching
            firebaseDatabase.getReference("challenges/${challenge.id}")
                .setValue(
                    mapOf(
                        "id" to challenge.id,
                        "challengerTeamId" to challenge.challengerTeamId,
                        "challengerTeamName" to challenge.challengerTeamName,
                        "challengerVillage" to challenge.challengerVillage,
                        "sport" to challenge.sport,
                        "targetDate" to challenge.targetDate,
                        "status" to challenge.status.name,
                        "timestamp" to challenge.timestamp
                    )
                )
                .await()
        }
    }
}
