// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.applicationmanager;

public enum SFPlayerApplicationCheckResult {
    SYSTEM_NOT_READY,
    PLAYER_IS_BANNED,
    PLAYER_HAS_ANOTHER_ACTIVE_CHECK,
    PLAYER_RACE_NOT_ALLOWED,
    PLAYER_ALIGNMENT_TOO_HIGH,
    PLAYER_ALIGNMENT_TOO_LOW,
    CLAN_DOES_NOT_ACCEPT_APPLICATIONS,
    PLAYER_HAS_ALREADY_APPLIED,
    PLAYER_CAN_APPLY,
    PLAYER_IN_KOS,
    PLAYER_ALREADY_A_MEMBER,
    SOURCE_PLAYER_NOT_A_MEMBER,
    SOURCE_PLAYER_NOT_ENOUGH_RANK;

    private static final SFPlayerApplicationCheckResult[] kPr;

    public static final int getValueCount() {
        return kPr.length;
    }

    public static SFPlayerApplicationCheckResult getValueByOrdinal(int n2) {
        if (n2 >= 0 && n2 < SFPlayerApplicationCheckResult.getValueCount()) {
            return kPr[n2];
        }
        return null;
    }

    static {
        kPr = (SFPlayerApplicationCheckResult[])SFPlayerApplicationCheckResult.class.getEnumConstants();
    }
}

