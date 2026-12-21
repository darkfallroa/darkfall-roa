// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

public final class SFComponentInventory$PercentBarType
extends Enum {
    public static final /* enum */ SFComponentInventory$PercentBarType NONE = new SFComponentInventory$PercentBarType("NONE", 0);
    public static final /* enum */ SFComponentInventory$PercentBarType WEIGHT = new SFComponentInventory$PercentBarType("WEIGHT", 1);
    public static final /* enum */ SFComponentInventory$PercentBarType QUANTITY = new SFComponentInventory$PercentBarType("QUANTITY", 2);
    public static final /* enum */ SFComponentInventory$PercentBarType WEIGHT_AND_QUANTITY = new SFComponentInventory$PercentBarType("WEIGHT_AND_QUANTITY", 3);
    private static final /* synthetic */ SFComponentInventory$PercentBarType[] aram;

    public static SFComponentInventory$PercentBarType[] values() {
        return (SFComponentInventory$PercentBarType[])aram.clone();
    }

    public static SFComponentInventory$PercentBarType valueOf(String string) {
        return Enum.valueOf(SFComponentInventory$PercentBarType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentInventory$PercentBarType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentInventory$PercentBarType[] ndl() {
        return new SFComponentInventory$PercentBarType[]{NONE, WEIGHT, QUANTITY, WEIGHT_AND_QUANTITY};
    }

    static {
        aram = SFComponentInventory$PercentBarType.ndl();
    }
}

