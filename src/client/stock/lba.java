// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDirection1D;

class lba {
    static final /* synthetic */ int[] bbds;

    static {
        bbds = new int[SFDirection1D.values().length];
        try {
            lba.bbds[SFDirection1D.FORWARD.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lba.bbds[SFDirection1D.BACKWARD.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lba.bbds[SFDirection1D.NONE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

