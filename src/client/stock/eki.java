// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class eki {
    static final /* synthetic */ int[] acog;

    static {
        acog = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            eki.acog[SFDarkfallConfig$SortSearchBy.RESOURCE_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eki.acog[SFDarkfallConfig$SortSearchBy.MONSTER_KILLS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eki.acog[SFDarkfallConfig$SortSearchBy.DEATHS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eki.acog[SFDarkfallConfig$SortSearchBy.RATIO.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

