package com.kreedaankana.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ.\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fJ\u001e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u000fJ\u0006\u0010\u001b\u001a\u00020\rJ\u0006\u0010\u001c\u001a\u00020\rJ\u0016\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fJ&\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fJ\u0010\u0010#\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u001e\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000fR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\'"}, d2 = {"Lcom/kreedaankana/ui/KreedaViewModel;", "Landroidx/lifecycle/ViewModel;", "container", "Lcom/kreedaankana/ui/KreedaAppContainer;", "(Lcom/kreedaankana/ui/KreedaAppContainer;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/kreedaankana/ui/KreedaUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "acceptChallenge", "", "challengeId", "", "message", "addResult", "sport", "teamA", "teamB", "scoreA", "scoreB", "bookSlot", "groundId", "hour", "", "clearMessage", "logout", "postChallenge", "targetDate", "saveTeam", "name", "village", "captain", "showMessage", "signIn", "teamName", "captainName", "app_debug"})
public final class KreedaViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.kreedaankana.ui.KreedaAppContainer container = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.kreedaankana.ui.KreedaUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.kreedaankana.ui.KreedaUiState> uiState = null;
    
    public KreedaViewModel(@org.jetbrains.annotations.NotNull()
    com.kreedaankana.ui.KreedaAppContainer container) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.kreedaankana.ui.KreedaUiState> getUiState() {
        return null;
    }
    
    public final void signIn(@org.jetbrains.annotations.NotNull()
    java.lang.String teamName, @org.jetbrains.annotations.NotNull()
    java.lang.String village, @org.jetbrains.annotations.NotNull()
    java.lang.String captainName) {
    }
    
    public final void bookSlot(@org.jetbrains.annotations.NotNull()
    java.lang.String groundId, int hour, @org.jetbrains.annotations.NotNull()
    java.lang.String sport) {
    }
    
    public final void postChallenge(@org.jetbrains.annotations.NotNull()
    java.lang.String sport, @org.jetbrains.annotations.NotNull()
    java.lang.String targetDate) {
    }
    
    public final void acceptChallenge(@org.jetbrains.annotations.NotNull()
    java.lang.String challengeId, @org.jetbrains.annotations.NotNull()
    java.lang.String message) {
    }
    
    public final void addResult(@org.jetbrains.annotations.NotNull()
    java.lang.String sport, @org.jetbrains.annotations.NotNull()
    java.lang.String teamA, @org.jetbrains.annotations.NotNull()
    java.lang.String teamB, @org.jetbrains.annotations.NotNull()
    java.lang.String scoreA, @org.jetbrains.annotations.NotNull()
    java.lang.String scoreB) {
    }
    
    public final void saveTeam(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    java.lang.String village, @org.jetbrains.annotations.NotNull()
    java.lang.String captain, @org.jetbrains.annotations.NotNull()
    java.lang.String sport) {
    }
    
    public final void logout() {
    }
    
    public final void clearMessage() {
    }
    
    private final void showMessage(java.lang.String message) {
    }
}