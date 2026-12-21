// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components.controls;

public final class SFControlButton$Mode
extends Enum {
    public static final /* enum */ SFControlButton$Mode Click = new SFControlButton$Mode("Click", 0);
    public static final /* enum */ SFControlButton$Mode Keyboard = new SFControlButton$Mode("Keyboard", 1);
    public static final /* enum */ SFControlButton$Mode Toggle = new SFControlButton$Mode("Toggle", 2);
    private static final /* synthetic */ SFControlButton$Mode[] bbjg;

    public static SFControlButton$Mode[] values() {
        return (SFControlButton$Mode[])bbjg.clone();
    }

    public static SFControlButton$Mode valueOf(String string) {
        return Enum.valueOf(SFControlButton$Mode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFControlButton$Mode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFControlButton$Mode[] ptr() {
        return new SFControlButton$Mode[]{Click, Keyboard, Toggle};
    }

    static {
        bbjg = SFControlButton$Mode.ptr();
    }
}

