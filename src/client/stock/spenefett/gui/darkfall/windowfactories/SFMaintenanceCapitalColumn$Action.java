// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.windowfactories;

public final class SFMaintenanceCapitalColumn$Action
extends Enum {
    public static final /* enum */ SFMaintenanceCapitalColumn$Action MAKE = new SFMaintenanceCapitalColumn$Action("MAKE", 0);
    public static final /* enum */ SFMaintenanceCapitalColumn$Action CLEAR = new SFMaintenanceCapitalColumn$Action("CLEAR", 1);
    private static final /* synthetic */ SFMaintenanceCapitalColumn$Action[] cwal;

    public static SFMaintenanceCapitalColumn$Action[] values() {
        return (SFMaintenanceCapitalColumn$Action[])cwal.clone();
    }

    public static SFMaintenanceCapitalColumn$Action valueOf(String string) {
        return Enum.valueOf(SFMaintenanceCapitalColumn$Action.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFMaintenanceCapitalColumn$Action() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFMaintenanceCapitalColumn$Action[] yol() {
        return new SFMaintenanceCapitalColumn$Action[]{MAKE, CLEAR};
    }

    static {
        cwal = SFMaintenanceCapitalColumn$Action.yol();
    }
}

