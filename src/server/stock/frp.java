// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class frp {
    static final /* synthetic */ int[] cQb;

    static {
        cQb = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            frp.cQb[SFDarkfallConfig$SortSearchBy.RESOURCE_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            frp.cQb[SFDarkfallConfig$SortSearchBy.SKILL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            frp.cQb[SFDarkfallConfig$SortSearchBy.TILE_NAME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

