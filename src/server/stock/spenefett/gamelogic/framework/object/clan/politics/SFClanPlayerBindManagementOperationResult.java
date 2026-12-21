// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.politics;

public enum SFClanPlayerBindManagementOperationResult {
    UNKNOWN_RESULT,
    ERROR_IN_PROCESSING,
    PLAYER_MEMBER_OF_CLAN,
    PLAYER_BANNED,
    PLAYER_ALREADY_ON_BINDLIST,
    PLAYER_NOT_IN_BINDLIST,
    BIND_LIST_FULL,
    REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK,
    REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN,
    OPERATION_SUCCESSFUL;

    private static SFClanPlayerBindManagementOperationResult[] fAn;

    public static final int getValueCount() {
        return fAn.length;
    }

    public static final SFClanPlayerBindManagementOperationResult getValueByOrdinal(int n2) {
        return fAn[n2];
    }

    public static boolean isSafeOrdinal(int n2) {
        return n2 >= 0 && n2 < SFClanPlayerBindManagementOperationResult.getValueCount();
    }

    static {
        fAn = (SFClanPlayerBindManagementOperationResult[])SFClanPlayerBindManagementOperationResult.class.getEnumConstants();
    }
}

