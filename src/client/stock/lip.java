// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.util.SFHIDInterfaceMode;

class lip {
    static final /* synthetic */ int[] bcet;

    static {
        bcet = new int[SFHIDInterfaceMode.values().length];
        try {
            lip.bcet[SFHIDInterfaceMode.DISABLED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lip.bcet[SFHIDInterfaceMode.BINDING_MODE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lip.bcet[SFHIDInterfaceMode.CHAT_MODE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lip.bcet[SFHIDInterfaceMode.GAME_MODE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lip.bcet[SFHIDInterfaceMode.GUI_MODE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

