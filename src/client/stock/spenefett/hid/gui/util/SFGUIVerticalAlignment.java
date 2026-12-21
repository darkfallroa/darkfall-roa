// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.gui.util;

public final class SFGUIVerticalAlignment
extends Enum {
    public static final /* enum */ SFGUIVerticalAlignment VERTICAL_TOP = new SFGUIVerticalAlignment("VERTICAL_TOP", 0);
    public static final /* enum */ SFGUIVerticalAlignment VERTICAL_CENTRE = new SFGUIVerticalAlignment("VERTICAL_CENTRE", 1);
    public static final /* enum */ SFGUIVerticalAlignment VERTICAL_BOTTOM = new SFGUIVerticalAlignment("VERTICAL_BOTTOM", 2);
    private static final /* synthetic */ SFGUIVerticalAlignment[] bcmd;

    public static SFGUIVerticalAlignment[] values() {
        return (SFGUIVerticalAlignment[])bcmd.clone();
    }

    public static SFGUIVerticalAlignment valueOf(String string) {
        return Enum.valueOf(SFGUIVerticalAlignment.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGUIVerticalAlignment() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFGUIVerticalAlignment[] qep() {
        return new SFGUIVerticalAlignment[]{VERTICAL_TOP, VERTICAL_CENTRE, VERTICAL_BOTTOM};
    }

    static {
        bcmd = SFGUIVerticalAlignment.qep();
    }
}

