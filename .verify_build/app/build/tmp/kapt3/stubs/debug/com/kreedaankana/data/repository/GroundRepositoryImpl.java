package com.kreedaankana.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00100\u000fH\u0016J\u0014\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00100\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0014"}, d2 = {"Lcom/kreedaankana/data/repository/GroundRepositoryImpl;", "Lcom/kreedaankana/domain/repository/GroundRepository;", "bookingDao", "Lcom/kreedaankana/data/local/BookingDao;", "remoteDataSource", "Lcom/kreedaankana/data/remote/ChallengeRemoteDataSource;", "(Lcom/kreedaankana/data/local/BookingDao;Lcom/kreedaankana/data/remote/ChallengeRemoteDataSource;)V", "bookSlot", "Lkotlin/Result;", "", "booking", "Lcom/kreedaankana/domain/model/Booking;", "bookSlot-gIAlu-s", "(Lcom/kreedaankana/domain/model/Booking;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeBookings", "Lkotlinx/coroutines/flow/Flow;", "", "observeGrounds", "Lcom/kreedaankana/domain/model/Ground;", "Companion", "app_debug"})
public final class GroundRepositoryImpl implements com.kreedaankana.domain.repository.GroundRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.kreedaankana.data.local.BookingDao bookingDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.kreedaankana.data.remote.ChallengeRemoteDataSource remoteDataSource = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<com.kreedaankana.domain.model.Ground> defaultGrounds = null;
    @org.jetbrains.annotations.NotNull()
    private static final com.kreedaankana.data.repository.GroundRepositoryImpl.Companion Companion = null;
    
    public GroundRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.kreedaankana.data.local.BookingDao bookingDao, @org.jetbrains.annotations.NotNull()
    com.kreedaankana.data.remote.ChallengeRemoteDataSource remoteDataSource) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.kreedaankana.domain.model.Ground>> observeGrounds() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.kreedaankana.domain.model.Booking>> observeBookings() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/kreedaankana/data/repository/GroundRepositoryImpl$Companion;", "", "()V", "defaultGrounds", "", "Lcom/kreedaankana/domain/model/Ground;", "getDefaultGrounds", "()Ljava/util/List;", "app_debug"})
    static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.kreedaankana.domain.model.Ground> getDefaultGrounds() {
            return null;
        }
    }
}