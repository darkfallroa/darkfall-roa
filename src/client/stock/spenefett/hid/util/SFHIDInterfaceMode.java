// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.util;

public final class SFHIDInterfaceMode
extends Enum {
    public static final /* enum */ SFHIDInterfaceMode DISABLED = new SFHIDInterfaceMode("DISABLED", 0);
    public static final /* enum */ SFHIDInterfaceMode GAME_MODE = new SFHIDInterfaceMode("GAME_MODE", 1);
    public static final /* enum */ SFHIDInterfaceMode CHAT_MODE = new SFHIDInterfaceMode("CHAT_MODE", 2);
    public static final /* enum */ SFHIDInterfaceMode GUI_MODE = new SFHIDInterfaceMode("GUI_MODE", 3);
    public static final /* enum */ SFHIDInterfaceMode BINDING_MODE = new SFHIDInterfaceMode("BINDING_MODE", 4);
    private static final /* synthetic */ SFHIDInterfaceMode[] bczh;

    public static SFHIDInterfaceMode[] values() {
        return (SFHIDInterfaceMode[])bczh.clone();
    }

    public static SFHIDInterfaceMode valueOf(String string) {
        return Enum.valueOf(SFHIDInterfaceMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFHIDInterfaceMode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFHIDInterfaceMode[] qfn() {
        return new SFHIDInterfaceMode[]{DISABLED, GAME_MODE, CHAT_MODE, GUI_MODE, BINDING_MODE};
    }

    static {
        bczh = SFHIDInterfaceMode.qfn();
    }
}

