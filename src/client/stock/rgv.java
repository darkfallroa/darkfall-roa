// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.instrument.SFMidiCommand$Kind;

class rgv {
    static final /* synthetic */ int[] cmrc;

    static {
        cmrc = new int[SFMidiCommand$Kind.values().length];
        try {
            rgv.cmrc[SFMidiCommand$Kind.ALL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rgv.cmrc[SFMidiCommand$Kind.ON.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rgv.cmrc[SFMidiCommand$Kind.OFF.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rgv.cmrc[SFMidiCommand$Kind.SELECT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rgv.cmrc[SFMidiCommand$Kind.INVALID.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

