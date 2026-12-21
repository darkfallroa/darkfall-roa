// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class eiz {
    static final /* synthetic */ int[] acjs;

    static {
        acjs = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            eiz.acjs[SFDarkfallConfig$SortSearchBy.PLAYER_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eiz.acjs[SFDarkfallConfig$SortSearchBy.GENDER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eiz.acjs[SFDarkfallConfig$SortSearchBy.RACE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

