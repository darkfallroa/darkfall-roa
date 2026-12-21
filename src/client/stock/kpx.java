// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFScrollMode;
import spenefett.util.SFDirection1D;

class kpx {
    static final /* synthetic */ int[] azpg;
    static final /* synthetic */ int[] azph;

    static {
        azph = new int[SFDirection1D.values().length];
        try {
            kpx.azph[SFDirection1D.BACKWARD.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kpx.azph[SFDirection1D.FORWARD.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        azpg = new int[SFScrollMode.values().length];
        try {
            kpx.azpg[SFScrollMode.LINE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kpx.azpg[SFScrollMode.PAGE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kpx.azpg[SFScrollMode.END.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

