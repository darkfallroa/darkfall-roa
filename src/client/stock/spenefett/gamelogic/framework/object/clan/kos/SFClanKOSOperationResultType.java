// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.kos;

public final class SFClanKOSOperationResultType
extends Enum {
    public static final /* enum */ SFClanKOSOperationResultType UNKNOWN_RESULT = new SFClanKOSOperationResultType("UNKNOWN_RESULT", 0);
    public static final /* enum */ SFClanKOSOperationResultType ERROR_IN_PROCESSING = new SFClanKOSOperationResultType("ERROR_IN_PROCESSING", 1);
    public static final /* enum */ SFClanKOSOperationResultType PLAYER_MEMBER_OF_CLAN = new SFClanKOSOperationResultType("PLAYER_MEMBER_OF_CLAN", 2);
    public static final /* enum */ SFClanKOSOperationResultType PLAYER_ALREADY_ON_KOSLIST = new SFClanKOSOperationResultType("PLAYER_ALREADY_ON_KOSLIST", 3);
    public static final /* enum */ SFClanKOSOperationResultType PLAYER_NOT_IN_KOS_LIST = new SFClanKOSOperationResultType("PLAYER_NOT_IN_KOS_LIST", 4);
    public static final /* enum */ SFClanKOSOperationResultType KOS_LIST_FULL = new SFClanKOSOperationResultType("KOS_LIST_FULL", 5);
    public static final /* enum */ SFClanKOSOperationResultType REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK = new SFClanKOSOperationResultType("REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK", 6);
    public static final /* enum */ SFClanKOSOperationResultType REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN = new SFClanKOSOperationResultType("REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN", 7);
    public static final /* enum */ SFClanKOSOperationResultType VALUE_ALREADY_SET = new SFClanKOSOperationResultType("VALUE_ALREADY_SET", 8);
    public static final /* enum */ SFClanKOSOperationResultType PLAYER_ADDED_IN_KOS_LIST = new SFClanKOSOperationResultType("PLAYER_ADDED_IN_KOS_LIST", 9);
    public static final /* enum */ SFClanKOSOperationResultType PLAYER_REMOVED_FROM_KOS_LIST = new SFClanKOSOperationResultType("PLAYER_REMOVED_FROM_KOS_LIST", 10);
    public static final /* enum */ SFClanKOSOperationResultType GUARD_KOS_POLICY_CHANGED = new SFClanKOSOperationResultType("GUARD_KOS_POLICY_CHANGED", 11);
    public static final /* enum */ SFClanKOSOperationResultType OPERATION_SUCCESSFULL = new SFClanKOSOperationResultType("OPERATION_SUCCESSFULL", 12);
    private static SFClanKOSOperationResultType[] mas;
    private static final /* synthetic */ SFClanKOSOperationResultType[] mat;

    public static SFClanKOSOperationResultType[] values() {
        return (SFClanKOSOperationResultType[])mat.clone();
    }

    public static SFClanKOSOperationResultType valueOf(String string) {
        return Enum.valueOf(SFClanKOSOperationResultType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanKOSOperationResultType() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return mas.length;
    }

    public static final SFClanKOSOperationResultType getValueByOrdinal(int n) {
        return mas[n];
    }

    private static /* synthetic */ SFClanKOSOperationResultType[] erl() {
        return new SFClanKOSOperationResultType[]{UNKNOWN_RESULT, ERROR_IN_PROCESSING, PLAYER_MEMBER_OF_CLAN, PLAYER_ALREADY_ON_KOSLIST, PLAYER_NOT_IN_KOS_LIST, KOS_LIST_FULL, REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK, REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN, VALUE_ALREADY_SET, PLAYER_ADDED_IN_KOS_LIST, PLAYER_REMOVED_FROM_KOS_LIST, GUARD_KOS_POLICY_CHANGED, OPERATION_SUCCESSFULL};
    }

    static {
        mat = SFClanKOSOperationResultType.erl();
        mas = (SFClanKOSOperationResultType[])SFClanKOSOperationResultType.class.getEnumConstants();
    }
}

