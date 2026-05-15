package com.kreedaankana.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0016J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lcom/kreedaankana/data/repository/TeamRepositoryImpl;", "Lcom/kreedaankana/domain/repository/TeamRepository;", "teamDao", "Lcom/kreedaankana/data/local/TeamDao;", "(Lcom/kreedaankana/data/local/TeamDao;)V", "observeTeams", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/kreedaankana/domain/model/Team;", "saveTeam", "", "team", "(Lcom/kreedaankana/domain/model/Team;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class TeamRepositoryImpl implements com.kreedaankana.domain.repository.TeamRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.kreedaankana.data.local.TeamDao teamDao = null;
    
    public TeamRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.kreedaankana.data.local.TeamDao teamDao) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.kreedaankana.domain.model.Team>> observeTeams() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object saveTeam(@org.jetbrains.annotations.NotNull()
    com.kreedaankana.domain.model.Team team, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}