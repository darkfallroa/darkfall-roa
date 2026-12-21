// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class fwn {
    static final /* synthetic */ int[] cQb;

    static {
        cQb = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            fwn.cQb[SFDarkfallConfig$SortSearchBy.TEXT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwn.cQb[SFDarkfallConfig$SortSearchBy.TITLE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwn.cQb[SFDarkfallConfig$SortSearchBy.TITLETEXT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwn.cQb[SFDarkfallConfig$SortSearchBy.TIMEDATA.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

