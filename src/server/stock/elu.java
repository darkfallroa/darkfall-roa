// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;

class elu {
    static final /* synthetic */ int[] bwJ;
    static final /* synthetic */ int[] bwI;

    static {
        bwI = new int[SFComponentText$ALIGNMENT_X.values().length];
        try {
            elu.bwI[SFComponentText$ALIGNMENT_X.LEFT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            elu.bwI[SFComponentText$ALIGNMENT_X.RIGHT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            elu.bwI[SFComponentText$ALIGNMENT_X.CENTER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bwJ = new int[SFComponentText$ALIGNMENT_Y.values().length];
        try {
            elu.bwJ[SFComponentText$ALIGNMENT_Y.TOP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            elu.bwJ[SFComponentText$ALIGNMENT_Y.BOTTOM.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            elu.bwJ[SFComponentText$ALIGNMENT_Y.MIDDLE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

