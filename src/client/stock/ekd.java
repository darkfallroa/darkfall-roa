// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class ekd {
    static final /* synthetic */ int[] acnt;

    static {
        acnt = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            ekd.acnt[SFDarkfallConfig$SortSearchBy.RESOURCE_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ekd.acnt[SFDarkfallConfig$SortSearchBy.SKILL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ekd.acnt[SFDarkfallConfig$SortSearchBy.TILE_NAME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ekd.acnt[SFDarkfallConfig$SortSearchBy.TIMEDATA.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

