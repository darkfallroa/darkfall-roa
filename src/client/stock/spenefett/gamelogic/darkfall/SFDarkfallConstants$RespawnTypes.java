// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall;

public final class SFDarkfallConstants$RespawnTypes
extends Enum {
    public static final /* enum */ SFDarkfallConstants$RespawnTypes Bindstone = new SFDarkfallConstants$RespawnTypes("Bindstone", 0);
    public static final /* enum */ SFDarkfallConstants$RespawnTypes House = new SFDarkfallConstants$RespawnTypes("House", 1);
    public static final /* enum */ SFDarkfallConstants$RespawnTypes Nearest = new SFDarkfallConstants$RespawnTypes("Nearest", 2);
    private static SFDarkfallConstants$RespawnTypes[] amt;
    private static final /* synthetic */ SFDarkfallConstants$RespawnTypes[] amu;

    public static SFDarkfallConstants$RespawnTypes[] values() {
        return (SFDarkfallConstants$RespawnTypes[])amu.clone();
    }

    public static SFDarkfallConstants$RespawnTypes valueOf(String string) {
        return Enum.valueOf(SFDarkfallConstants$RespawnTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDarkfallConstants$RespawnTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFDarkfallConstants$RespawnTypes getTypeFromOrdinal(int n) {
        int n2 = amt.length - 1;
        if (n < 0) {
            return amt[0];
        }
        if (n > n2) {
            return amt[n2];
        }
        return amt[n];
    }

    private static /* synthetic */ SFDarkfallConstants$RespawnTypes[] acx() {
        return new SFDarkfallConstants$RespawnTypes[]{Bindstone, House, Nearest};
    }

    static {
        amu = SFDarkfallConstants$RespawnTypes.acx();
        amt = SFDarkfallConstants$RespawnTypes.values();
    }
}

