// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.util.SFHIDInterfaceMode;

class lje {
    static final /* synthetic */ int[] bcgh;

    static {
        bcgh = new int[SFHIDInterfaceMode.values().length];
        try {
            lje.bcgh[SFHIDInterfaceMode.DISABLED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lje.bcgh[SFHIDInterfaceMode.GAME_MODE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lje.bcgh[SFHIDInterfaceMode.CHAT_MODE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lje.bcgh[SFHIDInterfaceMode.BINDING_MODE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lje.bcgh[SFHIDInterfaceMode.GUI_MODE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

