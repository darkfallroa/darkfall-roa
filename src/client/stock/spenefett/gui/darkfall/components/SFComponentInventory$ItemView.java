// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

public final class SFComponentInventory$ItemView
extends Enum {
    public static final /* enum */ SFComponentInventory$ItemView ALL = new SFComponentInventory$ItemView("ALL", 0);
    public static final /* enum */ SFComponentInventory$ItemView EXCLUDE_DRAWER = new SFComponentInventory$ItemView("EXCLUDE_DRAWER", 1);
    public static final /* enum */ SFComponentInventory$ItemView ONLY_DRAWER = new SFComponentInventory$ItemView("ONLY_DRAWER", 2);
    private static final /* synthetic */ SFComponentInventory$ItemView[] ctoc;

    public static SFComponentInventory$ItemView[] values() {
        return (SFComponentInventory$ItemView[])ctoc.clone();
    }

    public static SFComponentInventory$ItemView valueOf(String string) {
        return Enum.valueOf(SFComponentInventory$ItemView.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentInventory$ItemView() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentInventory$ItemView[] ydy() {
        return new SFComponentInventory$ItemView[]{ALL, EXCLUDE_DRAWER, ONLY_DRAWER};
    }

    static {
        ctoc = SFComponentInventory$ItemView.ydy();
    }
}

