package com.kreedaankana.data.local;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&\u00a8\u0006\u000b"}, d2 = {"Lcom/kreedaankana/data/local/KreedaAnkanaDatabase;", "Landroidx/room/RoomDatabase;", "()V", "bookingDao", "Lcom/kreedaankana/data/local/BookingDao;", "challengeDao", "Lcom/kreedaankana/data/local/ChallengeDao;", "matchHistoryDao", "Lcom/kreedaankana/data/local/MatchHistoryDao;", "teamDao", "Lcom/kreedaankana/data/local/TeamDao;", "app_debug"})
@androidx.room.Database(entities = {com.kreedaankana.data.local.BookingEntity.class, com.kreedaankana.data.local.ChallengeEntity.class, com.kreedaankana.data.local.MatchHistoryEntity.class, com.kreedaankana.data.local.TeamEntity.class}, version = 1, exportSchema = false)
public abstract class KreedaAnkanaDatabase extends androidx.room.RoomDatabase {
    
    public KreedaAnkanaDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.kreedaankana.data.local.BookingDao bookingDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.kreedaankana.data.local.ChallengeDao challengeDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.kreedaankana.data.local.MatchHistoryDao matchHistoryDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.kreedaankana.data.local.TeamDao teamDao();
}