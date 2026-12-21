// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

public final class SFHideBackgroundBinding$Mode
extends Enum {
    public static final /* enum */ SFHideBackgroundBinding$Mode Shown = new SFHideBackgroundBinding$Mode("Shown", 0);
    public static final /* enum */ SFHideBackgroundBinding$Mode HiddenInCombat = new SFHideBackgroundBinding$Mode("HiddenInCombat", 1);
    public static final /* enum */ SFHideBackgroundBinding$Mode HiddenAlways = new SFHideBackgroundBinding$Mode("HiddenAlways", 2);
    private static final /* synthetic */ SFHideBackgroundBinding$Mode[] cvca;

    public static SFHideBackgroundBinding$Mode[] values() {
        return (SFHideBackgroundBinding$Mode[])cvca.clone();
    }

    public static SFHideBackgroundBinding$Mode valueOf(String string) {
        return Enum.valueOf(SFHideBackgroundBinding$Mode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFHideBackgroundBinding$Mode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFHideBackgroundBinding$Mode[] ykf() {
        return new SFHideBackgroundBinding$Mode[]{Shown, HiddenInCombat, HiddenAlways};
    }

    static {
        cvca = SFHideBackgroundBinding$Mode.ykf();
    }
}

