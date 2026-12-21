// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDirection1D;

class ljl {
    static final /* synthetic */ int[] fCs;

    static {
        fCs = new int[SFDirection1D.values().length];
        try {
            ljl.fCs[SFDirection1D.BACKWARD.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ljl.fCs[SFDirection1D.FORWARD.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

