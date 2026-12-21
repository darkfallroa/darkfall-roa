// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;

class lik {
    static final /* synthetic */ int[] bcdy;
    static final /* synthetic */ int[] bcdz;

    static {
        bcdz = new int[SFComponentText$ALIGNMENT_Y.values().length];
        try {
            lik.bcdz[SFComponentText$ALIGNMENT_Y.TOP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lik.bcdz[SFComponentText$ALIGNMENT_Y.BOTTOM.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lik.bcdz[SFComponentText$ALIGNMENT_Y.MIDDLE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bcdy = new int[SFComponentText$ALIGNMENT_X.values().length];
        try {
            lik.bcdy[SFComponentText$ALIGNMENT_X.LEFT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lik.bcdy[SFComponentText$ALIGNMENT_X.RIGHT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lik.bcdy[SFComponentText$ALIGNMENT_X.CENTER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

