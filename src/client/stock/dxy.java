// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace$States;

class dxy {
    static final /* synthetic */ int[] aami;

    static {
        aami = new int[SFSystemObjectSpace$States.values().length];
        try {
            dxy.aami[SFSystemObjectSpace$States.STATE_SYNCHRONIZING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxy.aami[SFSystemObjectSpace$States.STATE_LOGGED_IN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxy.aami[SFSystemObjectSpace$States.STATE_PLAYING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxy.aami[SFSystemObjectSpace$States.STATE_IDLE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxy.aami[SFSystemObjectSpace$States.STATE_LOGGED_OUT.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

