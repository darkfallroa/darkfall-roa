// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.util;

public final class SFHIDActionType
extends Enum {
    public static final /* enum */ SFHIDActionType TOGGLE_GUI_MODE = new SFHIDActionType("TOGGLE_GUI_MODE", 0);
    private static final /* synthetic */ SFHIDActionType[] bczf;

    public static SFHIDActionType[] values() {
        return (SFHIDActionType[])bczf.clone();
    }

    public static SFHIDActionType valueOf(String string) {
        return Enum.valueOf(SFHIDActionType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFHIDActionType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFHIDActionType[] qfm() {
        return new SFHIDActionType[]{TOGGLE_GUI_MODE};
    }

    static {
        bczf = SFHIDActionType.qfm();
    }
}

