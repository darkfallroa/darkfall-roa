// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.applicationmanager;

public final class SFPlayerApplicationCheckResult
extends Enum {
    public static final /* enum */ SFPlayerApplicationCheckResult SYSTEM_NOT_READY = new SFPlayerApplicationCheckResult("SYSTEM_NOT_READY", 0);
    public static final /* enum */ SFPlayerApplicationCheckResult PLAYER_IS_BANNED = new SFPlayerApplicationCheckResult("PLAYER_IS_BANNED", 1);
    public static final /* enum */ SFPlayerApplicationCheckResult PLAYER_HAS_ANOTHER_ACTIVE_CHECK = new SFPlayerApplicationCheckResult("PLAYER_HAS_ANOTHER_ACTIVE_CHECK", 2);
    public static final /* enum */ SFPlayerApplicationCheckResult PLAYER_RACE_NOT_ALLOWED = new SFPlayerApplicationCheckResult("PLAYER_RACE_NOT_ALLOWED", 3);
    public static final /* enum */ SFPlayerApplicationCheckResult PLAYER_ALIGNMENT_TOO_HIGH = new SFPlayerApplicationCheckResult("PLAYER_ALIGNMENT_TOO_HIGH", 4);
    public static final /* enum */ SFPlayerApplicationCheckResult PLAYER_ALIGNMENT_TOO_LOW = new SFPlayerApplicationCheckResult("PLAYER_ALIGNMENT_TOO_LOW", 5);
    public static final /* enum */ SFPlayerApplicationCheckResult CLAN_DOES_NOT_ACCEPT_APPLICATIONS = new SFPlayerApplicationCheckResult("CLAN_DOES_NOT_ACCEPT_APPLICATIONS", 6);
    public static final /* enum */ SFPlayerApplicationCheckResult PLAYER_HAS_ALREADY_APPLIED = new SFPlayerApplicationCheckResult("PLAYER_HAS_ALREADY_APPLIED", 7);
    public static final /* enum */ SFPlayerApplicationCheckResult PLAYER_CAN_APPLY = new SFPlayerApplicationCheckResult("PLAYER_CAN_APPLY", 8);
    public static final /* enum */ SFPlayerApplicationCheckResult PLAYER_IN_KOS = new SFPlayerApplicationCheckResult("PLAYER_IN_KOS", 9);
    public static final /* enum */ SFPlayerApplicationCheckResult PLAYER_ALREADY_A_MEMBER = new SFPlayerApplicationCheckResult("PLAYER_ALREADY_A_MEMBER", 10);
    public static final /* enum */ SFPlayerApplicationCheckResult SOURCE_PLAYER_NOT_A_MEMBER = new SFPlayerApplicationCheckResult("SOURCE_PLAYER_NOT_A_MEMBER", 11);
    public static final /* enum */ SFPlayerApplicationCheckResult SOURCE_PLAYER_NOT_ENOUGH_RANK = new SFPlayerApplicationCheckResult("SOURCE_PLAYER_NOT_ENOUGH_RANK", 12);
    private static final SFPlayerApplicationCheckResult[] llh;
    private static final /* synthetic */ SFPlayerApplicationCheckResult[] lli;

    public static SFPlayerApplicationCheckResult[] values() {
        return (SFPlayerApplicationCheckResult[])lli.clone();
    }

    public static SFPlayerApplicationCheckResult valueOf(String string) {
        return Enum.valueOf(SFPlayerApplicationCheckResult.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPlayerApplicationCheckResult() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return llh.length;
    }

    public static SFPlayerApplicationCheckResult getValueByOrdinal(int n) {
        if (n >= 0 && n < SFPlayerApplicationCheckResult.getValueCount()) {
            return llh[n];
        }
        return null;
    }

    private static /* synthetic */ SFPlayerApplicationCheckResult[] ehl() {
        return new SFPlayerApplicationCheckResult[]{SYSTEM_NOT_READY, PLAYER_IS_BANNED, PLAYER_HAS_ANOTHER_ACTIVE_CHECK, PLAYER_RACE_NOT_ALLOWED, PLAYER_ALIGNMENT_TOO_HIGH, PLAYER_ALIGNMENT_TOO_LOW, CLAN_DOES_NOT_ACCEPT_APPLICATIONS, PLAYER_HAS_ALREADY_APPLIED, PLAYER_CAN_APPLY, PLAYER_IN_KOS, PLAYER_ALREADY_A_MEMBER, SOURCE_PLAYER_NOT_A_MEMBER, SOURCE_PLAYER_NOT_ENOUGH_RANK};
    }

    static {
        lli = SFPlayerApplicationCheckResult.ehl();
        llh = (SFPlayerApplicationCheckResult[])SFPlayerApplicationCheckResult.class.getEnumConstants();
    }
}

