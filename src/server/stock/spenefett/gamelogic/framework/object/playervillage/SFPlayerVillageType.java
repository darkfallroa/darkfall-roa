// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.playervillage;

public enum SFPlayerVillageType {
    UNKNOWN_VILLAGE,
    NORMAL_VILLAGE;

    public static SFPlayerVillageType[] Values;

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFPlayerVillageType.getValueCount();
    }

    public static final SFPlayerVillageType getValueByOrdinal(int n2) {
        return Values[n2];
    }

    static {
        Values = (SFPlayerVillageType[])SFPlayerVillageType.class.getEnumConstants();
    }
}

