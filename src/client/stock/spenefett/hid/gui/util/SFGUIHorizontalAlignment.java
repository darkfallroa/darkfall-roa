// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.gui.util;

public final class SFGUIHorizontalAlignment
extends Enum {
    public static final /* enum */ SFGUIHorizontalAlignment HORIZONTAL_LEFT = new SFGUIHorizontalAlignment("HORIZONTAL_LEFT", 0);
    public static final /* enum */ SFGUIHorizontalAlignment HORIZONTAL_CENTRE = new SFGUIHorizontalAlignment("HORIZONTAL_CENTRE", 1);
    public static final /* enum */ SFGUIHorizontalAlignment HORIZONTAL_RIGHT = new SFGUIHorizontalAlignment("HORIZONTAL_RIGHT", 2);
    private static final /* synthetic */ SFGUIHorizontalAlignment[] bcmb;

    public static SFGUIHorizontalAlignment[] values() {
        return (SFGUIHorizontalAlignment[])bcmb.clone();
    }

    public static SFGUIHorizontalAlignment valueOf(String string) {
        return Enum.valueOf(SFGUIHorizontalAlignment.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGUIHorizontalAlignment() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFGUIHorizontalAlignment[] qen() {
        return new SFGUIHorizontalAlignment[]{HORIZONTAL_LEFT, HORIZONTAL_CENTRE, HORIZONTAL_RIGHT};
    }

    static {
        bcmb = SFGUIHorizontalAlignment.qen();
    }
}

