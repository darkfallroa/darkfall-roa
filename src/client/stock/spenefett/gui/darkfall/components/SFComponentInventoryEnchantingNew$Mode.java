// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

public final class SFComponentInventoryEnchantingNew$Mode
extends Enum {
    public static final /* enum */ SFComponentInventoryEnchantingNew$Mode ENCHANT = new SFComponentInventoryEnchantingNew$Mode("ENCHANT", 0);
    public static final /* enum */ SFComponentInventoryEnchantingNew$Mode TRANSMUTE = new SFComponentInventoryEnchantingNew$Mode("TRANSMUTE", 1);
    private static final /* synthetic */ SFComponentInventoryEnchantingNew$Mode[] arfe;

    public static SFComponentInventoryEnchantingNew$Mode[] values() {
        return (SFComponentInventoryEnchantingNew$Mode[])arfe.clone();
    }

    public static SFComponentInventoryEnchantingNew$Mode valueOf(String string) {
        return Enum.valueOf(SFComponentInventoryEnchantingNew$Mode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentInventoryEnchantingNew$Mode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentInventoryEnchantingNew$Mode[] nev() {
        return new SFComponentInventoryEnchantingNew$Mode[]{ENCHANT, TRANSMUTE};
    }

    static {
        arfe = SFComponentInventoryEnchantingNew$Mode.nev();
    }
}

