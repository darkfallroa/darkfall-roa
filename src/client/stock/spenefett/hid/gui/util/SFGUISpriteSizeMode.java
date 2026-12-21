// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.gui.util;

public final class SFGUISpriteSizeMode
extends Enum {
    public static final /* enum */ SFGUISpriteSizeMode NONE = new SFGUISpriteSizeMode("NONE", 0);
    public static final /* enum */ SFGUISpriteSizeMode AUTOSIZE = new SFGUISpriteSizeMode("AUTOSIZE", 1);
    public static final /* enum */ SFGUISpriteSizeMode FIXED_SCALE = new SFGUISpriteSizeMode("FIXED_SCALE", 2);
    public static final /* enum */ SFGUISpriteSizeMode STRETCH_KEEP_RATIO = new SFGUISpriteSizeMode("STRETCH_KEEP_RATIO", 3);
    public static final /* enum */ SFGUISpriteSizeMode STRETCH = new SFGUISpriteSizeMode("STRETCH", 4);
    private static final /* synthetic */ SFGUISpriteSizeMode[] bcmc;

    public static SFGUISpriteSizeMode[] values() {
        return (SFGUISpriteSizeMode[])bcmc.clone();
    }

    public static SFGUISpriteSizeMode valueOf(String string) {
        return Enum.valueOf(SFGUISpriteSizeMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGUISpriteSizeMode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFGUISpriteSizeMode[] qeo() {
        return new SFGUISpriteSizeMode[]{NONE, AUTOSIZE, FIXED_SCALE, STRETCH_KEEP_RATIO, STRETCH};
    }

    static {
        bcmc = SFGUISpriteSizeMode.qeo();
    }
}

