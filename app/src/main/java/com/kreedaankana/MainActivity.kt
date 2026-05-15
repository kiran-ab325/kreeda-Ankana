package com.kreedaankana

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room
import com.kreedaankana.data.local.KreedaAnkanaDatabase
import com.kreedaankana.data.remote.ChallengeRemoteDataSource
import com.kreedaankana.data.repository.AuthRepositoryImpl
import com.kreedaankana.data.repository.ChallengeRepositoryImpl
import com.kreedaankana.data.repository.GroundRepositoryImpl
import com.kreedaankana.data.repository.ScoreRepositoryImpl
import com.kreedaankana.data.repository.TeamRepositoryImpl
import com.kreedaankana.ui.KreedaAnkanaApp
import com.kreedaankana.ui.KreedaAppContainer

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = Room.databaseBuilder(
            applicationContext,
            KreedaAnkanaDatabase::class.java,
            "kreeda_ankana.db"
        ).build()

        val remoteDataSource = ChallengeRemoteDataSource()
        val container = KreedaAppContainer(
            authRepository = AuthRepositoryImpl(applicationContext),
            groundRepository = GroundRepositoryImpl(database.bookingDao(), remoteDataSource),
            challengeRepository = ChallengeRepositoryImpl(database.challengeDao(), remoteDataSource),
            scoreRepository = ScoreRepositoryImpl(database.matchHistoryDao()),
            teamRepository = TeamRepositoryImpl(database.teamDao())
        )

        setContent {
            KreedaAnkanaApp(container = container)
        }
    }
}
