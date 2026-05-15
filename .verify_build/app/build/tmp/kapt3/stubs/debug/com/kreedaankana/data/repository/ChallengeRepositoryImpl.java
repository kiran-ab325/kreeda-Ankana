package com.kreedaankana.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fH\u0016J$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0013\u001a\u00020\u0011H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0016"}, d2 = {"Lcom/kreedaankana/data/repository/ChallengeRepositoryImpl;", "Lcom/kreedaankana/domain/repository/ChallengeRepository;", "challengeDao", "Lcom/kreedaankana/data/local/ChallengeDao;", "remoteDataSource", "Lcom/kreedaankana/data/remote/ChallengeRemoteDataSource;", "(Lcom/kreedaankana/data/local/ChallengeDao;Lcom/kreedaankana/data/remote/ChallengeRemoteDataSource;)V", "acceptChallenge", "Lkotlin/Result;", "", "reply", "Lcom/kreedaankana/domain/model/ChallengeReply;", "acceptChallenge-gIAlu-s", "(Lcom/kreedaankana/domain/model/ChallengeReply;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeChallenges", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/kreedaankana/domain/model/Challenge;", "postChallenge", "challenge", "postChallenge-gIAlu-s", "(Lcom/kreedaankana/domain/model/Challenge;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ChallengeRepositoryImpl implements com.kreedaankana.domain.repository.ChallengeRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.kreedaankana.data.local.ChallengeDao challengeDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.kreedaankana.data.remote.ChallengeRemoteDataSource remoteDataSource = null;
    
    public ChallengeRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.kreedaankana.data.local.ChallengeDao challengeDao, @org.jetbrains.annotations.NotNull()
    com.kreedaankana.data.remote.ChallengeRemoteDataSource remoteDataSource) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.kreedaankana.domain.model.Challenge>> observeChallenges() {
        return null;
    }
}