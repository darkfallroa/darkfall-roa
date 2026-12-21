// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.politics;

public enum SFClanPlayerBindManagementOperationType {
    NO_OPERATION,
    AddPlayerToAllowedBindList,
    RemovePlayerFromAllowedBindList;

    private static SFClanPlayerBindManagementOperationType[] jTN;

    public static final int getValueCount() {
        return jTN.length;
    }

    public static final SFClanPlayerBindManagementOperationType getValueByOrdinal(int n2) {
        return jTN[n2];
    }

    public static boolean isSafeOrdinal(int n2) {
        return n2 >= 0 && n2 < SFClanPlayerBindManagementOperationType.getValueCount();
    }

    static {
        jTN = (SFClanPlayerBindManagementOperationType[])SFClanPlayerBindManagementOperationType.class.getEnumConstants();
    }
}

