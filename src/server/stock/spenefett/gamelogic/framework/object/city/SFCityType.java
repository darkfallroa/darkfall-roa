// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.city;

public enum SFCityType {
    Unknown,
    ClanCity,
    ClanHamlet;

    public static SFCityType[] Values;

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFCityType.getValueCount();
    }

    public static final SFCityType getValueByOrdinal(int n2) {
        return Values[n2];
    }

    static {
        Values = (SFCityType[])SFCityType.class.getEnumConstants();
    }
}

