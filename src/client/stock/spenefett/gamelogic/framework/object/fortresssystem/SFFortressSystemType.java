// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.fortresssystem;

public final class SFFortressSystemType
extends Enum {
    public static final /* enum */ SFFortressSystemType NO_TYPE = new SFFortressSystemType("NO_TYPE", 0);
    public static final /* enum */ SFFortressSystemType SEA_FORTRESS = new SFFortressSystemType("SEA_FORTRESS", 1);
    public static final /* enum */ SFFortressSystemType LAND_TOWER = new SFFortressSystemType("LAND_TOWER", 2);
    public static SFFortressSystemType[] Values;
    private static final /* synthetic */ SFFortressSystemType[] nhh;

    public static SFFortressSystemType[] values() {
        return (SFFortressSystemType[])nhh.clone();
    }

    public static SFFortressSystemType valueOf(String string) {
        return Enum.valueOf(SFFortressSystemType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFFortressSystemType() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFFortressSystemType.getValueCount();
    }

    public static final SFFortressSystemType getValueByOrdinal(int n) {
        return Values[n];
    }

    public static final SFFortressSystemType getValueFromString(String string) {
        if (string.toLowerCase().equals("land")) {
            return LAND_TOWER;
        }
        return SEA_FORTRESS;
    }

    private static /* synthetic */ SFFortressSystemType[] fcl() {
        return new SFFortressSystemType[]{NO_TYPE, SEA_FORTRESS, LAND_TOWER};
    }

    static {
        nhh = SFFortressSystemType.fcl();
        Values = (SFFortressSystemType[])SFFortressSystemType.class.getEnumConstants();
    }
}

