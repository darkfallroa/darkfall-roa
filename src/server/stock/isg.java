// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class isg {
    static final /* synthetic */ int[] cQb;

    static {
        cQb = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            isg.cQb[SFDarkfallConfig$SortSearchBy.TIMEDATA.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            isg.cQb[SFDarkfallConfig$SortSearchBy.RESOURCE_NAME.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            isg.cQb[SFDarkfallConfig$SortSearchBy.QUANTITY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            isg.cQb[SFDarkfallConfig$SortSearchBy.TILE_NAME.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

