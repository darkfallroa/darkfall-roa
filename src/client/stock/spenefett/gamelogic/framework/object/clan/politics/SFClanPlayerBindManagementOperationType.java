// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.politics;

public final class SFClanPlayerBindManagementOperationType
extends Enum {
    public static final /* enum */ SFClanPlayerBindManagementOperationType NO_OPERATION = new SFClanPlayerBindManagementOperationType("NO_OPERATION", 0);
    public static final /* enum */ SFClanPlayerBindManagementOperationType AddPlayerToAllowedBindList = new SFClanPlayerBindManagementOperationType("AddPlayerToAllowedBindList", 1);
    public static final /* enum */ SFClanPlayerBindManagementOperationType RemovePlayerFromAllowedBindList = new SFClanPlayerBindManagementOperationType("RemovePlayerFromAllowedBindList", 2);
    private static SFClanPlayerBindManagementOperationType[] mba;
    private static final /* synthetic */ SFClanPlayerBindManagementOperationType[] mbb;

    public static SFClanPlayerBindManagementOperationType[] values() {
        return (SFClanPlayerBindManagementOperationType[])mbb.clone();
    }

    public static SFClanPlayerBindManagementOperationType valueOf(String string) {
        return Enum.valueOf(SFClanPlayerBindManagementOperationType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanPlayerBindManagementOperationType() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return mba.length;
    }

    public static final SFClanPlayerBindManagementOperationType getValueByOrdinal(int n) {
        return mba[n];
    }

    public static boolean isSafeOrdinal(int n) {
        return n >= 0 && n < SFClanPlayerBindManagementOperationType.getValueCount();
    }

    private static /* synthetic */ SFClanPlayerBindManagementOperationType[] err() {
        return new SFClanPlayerBindManagementOperationType[]{NO_OPERATION, AddPlayerToAllowedBindList, RemovePlayerFromAllowedBindList};
    }

    static {
        mbb = SFClanPlayerBindManagementOperationType.err();
        mba = (SFClanPlayerBindManagementOperationType[])SFClanPlayerBindManagementOperationType.class.getEnumConstants();
    }
}

