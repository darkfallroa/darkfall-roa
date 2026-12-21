// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;

class kpt {
    static final /* synthetic */ int[] kGt;

    static {
        kGt = new int[SFControlButton$Mode.values().length];
        try {
            kpt.kGt[SFControlButton$Mode.Click.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kpt.kGt[SFControlButton$Mode.Keyboard.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kpt.kGt[SFControlButton$Mode.Toggle.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

