// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.fortresssystem;

public enum SFFortressSystemType {
    NO_TYPE,
    SEA_FORTRESS;

    public static SFFortressSystemType[] Values;

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFFortressSystemType.getValueCount();
    }

    public static final SFFortressSystemType getValueByOrdinal(int n2) {
        return Values[n2];
    }

    static {
        Values = (SFFortressSystemType[])SFFortressSystemType.class.getEnumConstants();
    }
}

