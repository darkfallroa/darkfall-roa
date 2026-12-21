// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class ehu {
    static final /* synthetic */ int[] acex;

    static {
        acex = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            ehu.acex[SFDarkfallConfig$SortSearchBy.TIMEDATA.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ehu.acex[SFDarkfallConfig$SortSearchBy.RESOURCE_NAME.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ehu.acex[SFDarkfallConfig$SortSearchBy.QUANTITY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ehu.acex[SFDarkfallConfig$SortSearchBy.TILE_NAME.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

