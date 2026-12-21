// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFScrollMode;

class fvp {
    static final /* synthetic */ int[] gVj;

    static {
        gVj = new int[SFScrollMode.values().length];
        try {
            fvp.gVj[SFScrollMode.LINE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fvp.gVj[SFScrollMode.PAGE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fvp.gVj[SFScrollMode.END.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

