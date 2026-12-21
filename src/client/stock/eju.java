// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class eju {
    static final /* synthetic */ int[] acmd;

    static {
        acmd = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            eju.acmd[SFDarkfallConfig$SortSearchBy.TEXT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eju.acmd[SFDarkfallConfig$SortSearchBy.TITLE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eju.acmd[SFDarkfallConfig$SortSearchBy.TITLETEXT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eju.acmd[SFDarkfallConfig$SortSearchBy.TIMEDATA.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

