// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace$States;

class bzb {
    static final /* synthetic */ int[] nud;

    static {
        nud = new int[SFSystemObjectSpace$States.values().length];
        try {
            bzb.nud[SFSystemObjectSpace$States.STATE_LOGGED_IN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bzb.nud[SFSystemObjectSpace$States.STATE_SYNCHRONIZING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bzb.nud[SFSystemObjectSpace$States.STATE_IDLE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bzb.nud[SFSystemObjectSpace$States.STATE_PLAYING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bzb.nud[SFSystemObjectSpace$States.STATE_LOGGED_OUT.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

