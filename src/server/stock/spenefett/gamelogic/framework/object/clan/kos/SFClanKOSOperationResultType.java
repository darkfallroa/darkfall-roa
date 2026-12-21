// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.kos;

public enum SFClanKOSOperationResultType {
    UNKNOWN_RESULT,
    ERROR_IN_PROCESSING,
    PLAYER_MEMBER_OF_CLAN,
    PLAYER_ALREADY_ON_KOSLIST,
    PLAYER_NOT_IN_KOS_LIST,
    KOS_LIST_FULL,
    REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK,
    REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN,
    VALUE_ALREADY_SET,
    PLAYER_ADDED_IN_KOS_LIST,
    PLAYER_REMOVED_FROM_KOS_LIST,
    GUARD_KOS_POLICY_CHANGED,
    OPERATION_SUCCESSFULL;

    private static SFClanKOSOperationResultType[] cNu;

    public static final int getValueCount() {
        return cNu.length;
    }

    public static final SFClanKOSOperationResultType getValueByOrdinal(int n2) {
        return cNu[n2];
    }

    static {
        cNu = (SFClanKOSOperationResultType[])SFClanKOSOperationResultType.class.getEnumConstants();
    }
}

