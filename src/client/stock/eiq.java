// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class eiq {
    static final /* synthetic */ int[] acin;

    static {
        acin = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            eiq.acin[SFDarkfallConfig$SortSearchBy.PLAYER_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eiq.acin[SFDarkfallConfig$SortSearchBy.GENDER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eiq.acin[SFDarkfallConfig$SortSearchBy.RACE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eiq.acin[SFDarkfallConfig$SortSearchBy.GAME_STATUS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

