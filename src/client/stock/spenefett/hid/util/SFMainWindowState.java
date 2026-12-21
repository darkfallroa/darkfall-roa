// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.util;

public final class SFMainWindowState
extends Enum {
    public static final /* enum */ SFMainWindowState MINIMIZED = new SFMainWindowState("MINIMIZED", 0);
    public static final /* enum */ SFMainWindowState WINDOWED = new SFMainWindowState("WINDOWED", 1);
    public static final /* enum */ SFMainWindowState FULLSCREEN = new SFMainWindowState("FULLSCREEN", 2);
    private static final /* synthetic */ SFMainWindowState[] bczi;

    public static SFMainWindowState[] values() {
        return (SFMainWindowState[])bczi.clone();
    }

    public static SFMainWindowState valueOf(String string) {
        return Enum.valueOf(SFMainWindowState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFMainWindowState() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFMainWindowState[] qfo() {
        return new SFMainWindowState[]{MINIMIZED, WINDOWED, FULLSCREEN};
    }

    static {
        bczi = SFMainWindowState.qfo();
    }
}

