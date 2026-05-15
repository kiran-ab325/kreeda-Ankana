package com.kreedaankana.ui.navigation;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/kreedaankana/ui/navigation/Routes;", "", "()V", "Auth", "", "BookSlot", "ChallengeBoard", "Dashboard", "GroundCalendar", "GroundSelection", "PostChallenge", "Profile", "ReplyChallenge", "ScoreWall", "TeamManagement", "bookSlot", "groundId", "hour", "", "groundCalendar", "replyChallenge", "challengeId", "app_debug"})
public final class Routes {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String Auth = "auth";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String Dashboard = "dashboard";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String GroundSelection = "grounds";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String GroundCalendar = "groundCalendar/{groundId}";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String BookSlot = "bookSlot/{groundId}/{hour}";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ChallengeBoard = "challengeBoard";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PostChallenge = "postChallenge";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ReplyChallenge = "replyChallenge/{challengeId}";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ScoreWall = "scoreWall";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TeamManagement = "teamManagement";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String Profile = "profile";
    @org.jetbrains.annotations.NotNull()
    public static final com.kreedaankana.ui.navigation.Routes INSTANCE = null;
    
    private Routes() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String groundCalendar(@org.jetbrains.annotations.NotNull()
    java.lang.String groundId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String bookSlot(@org.jetbrains.annotations.NotNull()
    java.lang.String groundId, int hour) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String replyChallenge(@org.jetbrains.annotations.NotNull()
    java.lang.String challengeId) {
        return null;
    }
}