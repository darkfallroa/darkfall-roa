// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFScrollMode;
import spenefett.util.SFDirection1D;

class ile {
    static final /* synthetic */ int[] gVj;
    static final /* synthetic */ int[] fCs;

    static {
        fCs = new int[SFDirection1D.values().length];
        try {
            ile.fCs[SFDirection1D.BACKWARD.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ile.fCs[SFDirection1D.FORWARD.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        gVj = new int[SFScrollMode.values().length];
        try {
            ile.gVj[SFScrollMode.LINE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ile.gVj[SFScrollMode.PAGE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ile.gVj[SFScrollMode.END.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

