// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.duel;

public final class SFDuelStatus
extends Enum {
    public static final /* enum */ SFDuelStatus WAITING_FOR_MEMBERS_TO_JOIN_TEAMS = new SFDuelStatus("WAITING_FOR_MEMBERS_TO_JOIN_TEAMS", 0);
    public static final /* enum */ SFDuelStatus WAITING_FOR_TEAMS_TO_BE_READY = new SFDuelStatus("WAITING_FOR_TEAMS_TO_BE_READY", 1);
    public static final /* enum */ SFDuelStatus COUNTING_DOWN = new SFDuelStatus("COUNTING_DOWN", 2);
    public static final /* enum */ SFDuelStatus FIGHTING = new SFDuelStatus("FIGHTING", 3);
    private static final /* synthetic */ SFDuelStatus[] mjt;

    public static SFDuelStatus[] values() {
        return (SFDuelStatus[])mjt.clone();
    }

    public static SFDuelStatus valueOf(String string) {
        return Enum.valueOf(SFDuelStatus.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDuelStatus() {
        void var2_-1;
        void var1_-1;
    }

    public static SFDuelStatus fromOrdinal(int n) {
        if (n < 0) {
            n = 0;
        }
        if (n >= SFDuelStatus.values().length) {
            n = SFDuelStatus.values().length - 1;
        }
        return SFDuelStatus.values()[n];
    }

    public String utterDisplayName() {
        return new nmc("DUEL_STATUS_" + this.name()).fjh();
    }

    private static /* synthetic */ SFDuelStatus[] evq() {
        return new SFDuelStatus[]{WAITING_FOR_MEMBERS_TO_JOIN_TEAMS, WAITING_FOR_TEAMS_TO_BE_READY, COUNTING_DOWN, FIGHTING};
    }

    static {
        mjt = SFDuelStatus.evq();
    }
}

