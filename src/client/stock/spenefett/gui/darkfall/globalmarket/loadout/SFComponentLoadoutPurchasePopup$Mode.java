// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.globalmarket.loadout;

public final class SFComponentLoadoutPurchasePopup$Mode
extends Enum {
    public static final /* enum */ SFComponentLoadoutPurchasePopup$Mode CONFIRM = new SFComponentLoadoutPurchasePopup$Mode("CONFIRM", 0);
    public static final /* enum */ SFComponentLoadoutPurchasePopup$Mode RESULT = new SFComponentLoadoutPurchasePopup$Mode("RESULT", 1);
    private static final /* synthetic */ SFComponentLoadoutPurchasePopup$Mode[] atzc;

    public static SFComponentLoadoutPurchasePopup$Mode[] values() {
        return (SFComponentLoadoutPurchasePopup$Mode[])atzc.clone();
    }

    public static SFComponentLoadoutPurchasePopup$Mode valueOf(String string) {
        return Enum.valueOf(SFComponentLoadoutPurchasePopup$Mode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentLoadoutPurchasePopup$Mode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentLoadoutPurchasePopup$Mode[] nxa() {
        return new SFComponentLoadoutPurchasePopup$Mode[]{CONFIRM, RESULT};
    }

    static {
        atzc = SFComponentLoadoutPurchasePopup$Mode.nxa();
    }
}

