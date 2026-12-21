// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class ejk {
    static final /* synthetic */ int[] aclc;

    static {
        aclc = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            ejk.aclc[SFDarkfallConfig$SortSearchBy.PLAYER_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejk.aclc[SFDarkfallConfig$SortSearchBy.GENDER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejk.aclc[SFDarkfallConfig$SortSearchBy.RACE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

