// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;

class jff {
    static final /* synthetic */ int[] bBu;
    static final /* synthetic */ int[] fCs;

    static {
        fCs = new int[SFDirection1D.values().length];
        try {
            jff.fCs[SFDirection1D.FORWARD.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jff.fCs[SFDirection1D.BACKWARD.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jff.fCs[SFDirection1D.NONE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bBu = new int[SFDimension.values().length];
        try {
            jff.bBu[SFDimension.HORIZONTAL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jff.bBu[SFDimension.VERTICAL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

