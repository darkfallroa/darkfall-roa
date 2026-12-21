// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.util.SFHIDInterfaceMode;

class bjw {
    static final /* synthetic */ int[] cwN;

    static {
        cwN = new int[SFHIDInterfaceMode.values().length];
        try {
            bjw.cwN[SFHIDInterfaceMode.DISABLED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bjw.cwN[SFHIDInterfaceMode.GAME_MODE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bjw.cwN[SFHIDInterfaceMode.CHAT_MODE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bjw.cwN[SFHIDInterfaceMode.BINDING_MODE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bjw.cwN[SFHIDInterfaceMode.GUI_MODE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

