// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.politics;

public final class SFClanPlayerBindManagementOperationResult
extends Enum {
    public static final /* enum */ SFClanPlayerBindManagementOperationResult UNKNOWN_RESULT = new SFClanPlayerBindManagementOperationResult("UNKNOWN_RESULT", 0);
    public static final /* enum */ SFClanPlayerBindManagementOperationResult ERROR_IN_PROCESSING = new SFClanPlayerBindManagementOperationResult("ERROR_IN_PROCESSING", 1);
    public static final /* enum */ SFClanPlayerBindManagementOperationResult PLAYER_MEMBER_OF_CLAN = new SFClanPlayerBindManagementOperationResult("PLAYER_MEMBER_OF_CLAN", 2);
    public static final /* enum */ SFClanPlayerBindManagementOperationResult PLAYER_BANNED = new SFClanPlayerBindManagementOperationResult("PLAYER_BANNED", 3);
    public static final /* enum */ SFClanPlayerBindManagementOperationResult PLAYER_ALREADY_ON_BINDLIST = new SFClanPlayerBindManagementOperationResult("PLAYER_ALREADY_ON_BINDLIST", 4);
    public static final /* enum */ SFClanPlayerBindManagementOperationResult PLAYER_NOT_IN_BINDLIST = new SFClanPlayerBindManagementOperationResult("PLAYER_NOT_IN_BINDLIST", 5);
    public static final /* enum */ SFClanPlayerBindManagementOperationResult BIND_LIST_FULL = new SFClanPlayerBindManagementOperationResult("BIND_LIST_FULL", 6);
    public static final /* enum */ SFClanPlayerBindManagementOperationResult REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK = new SFClanPlayerBindManagementOperationResult("REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK", 7);
    public static final /* enum */ SFClanPlayerBindManagementOperationResult REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN = new SFClanPlayerBindManagementOperationResult("REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN", 8);
    public static final /* enum */ SFClanPlayerBindManagementOperationResult OPERATION_SUCCESSFUL = new SFClanPlayerBindManagementOperationResult("OPERATION_SUCCESSFUL", 9);
    private static SFClanPlayerBindManagementOperationResult[] may;
    private static final /* synthetic */ SFClanPlayerBindManagementOperationResult[] maz;

    public static SFClanPlayerBindManagementOperationResult[] values() {
        return (SFClanPlayerBindManagementOperationResult[])maz.clone();
    }

    public static SFClanPlayerBindManagementOperationResult valueOf(String string) {
        return Enum.valueOf(SFClanPlayerBindManagementOperationResult.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanPlayerBindManagementOperationResult() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return may.length;
    }

    public static final SFClanPlayerBindManagementOperationResult getValueByOrdinal(int n) {
        return may[n];
    }

    public static boolean isSafeOrdinal(int n) {
        return n >= 0 && n < SFClanPlayerBindManagementOperationResult.getValueCount();
    }

    private static /* synthetic */ SFClanPlayerBindManagementOperationResult[] erq() {
        return new SFClanPlayerBindManagementOperationResult[]{UNKNOWN_RESULT, ERROR_IN_PROCESSING, PLAYER_MEMBER_OF_CLAN, PLAYER_BANNED, PLAYER_ALREADY_ON_BINDLIST, PLAYER_NOT_IN_BINDLIST, BIND_LIST_FULL, REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK, REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN, OPERATION_SUCCESSFUL};
    }

    static {
        maz = SFClanPlayerBindManagementOperationResult.erq();
        may = (SFClanPlayerBindManagementOperationResult[])SFClanPlayerBindManagementOperationResult.class.getEnumConstants();
    }
}

