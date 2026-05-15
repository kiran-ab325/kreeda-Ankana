package com.kreedaankana.data.remote;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fR\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lcom/kreedaankana/data/remote/ChallengeRemoteDataSource;", "", "firebaseDatabaseProvider", "Lkotlin/Function0;", "Lcom/google/firebase/database/FirebaseDatabase;", "(Lkotlin/jvm/functions/Function0;)V", "pushChallenge", "", "challenge", "Lcom/kreedaankana/domain/model/Challenge;", "(Lcom/kreedaankana/domain/model/Challenge;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reserveBooking", "Lcom/kreedaankana/data/remote/RemoteWriteResult;", "booking", "Lcom/kreedaankana/domain/model/Booking;", "(Lcom/kreedaankana/domain/model/Booking;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ChallengeRemoteDataSource {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function0<com.google.firebase.database.FirebaseDatabase> firebaseDatabaseProvider = null;
    
    public ChallengeRemoteDataSource(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<? extends com.google.firebase.database.FirebaseDatabase> firebaseDatabaseProvider) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object reserveBooking(@org.jetbrains.annotations.NotNull()
    com.kreedaankana.domain.model.Booking booking, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.kreedaankana.data.remote.RemoteWriteResult> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object pushChallenge(@org.jetbrains.annotations.NotNull()
    com.kreedaankana.domain.model.Challenge challenge, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    public ChallengeRemoteDataSource() {
        super();
    }
}