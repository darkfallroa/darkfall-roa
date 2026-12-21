// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class ein {
    static final /* synthetic */ int[] acid;

    static {
        acid = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            ein.acid[SFDarkfallConfig$SortSearchBy.PLAYER_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ein.acid[SFDarkfallConfig$SortSearchBy.GENDER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ein.acid[SFDarkfallConfig$SortSearchBy.RACE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

