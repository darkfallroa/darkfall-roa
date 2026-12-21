// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$NewsReelTimeFilters;

class eex {
    static final /* synthetic */ int[] abxh;

    static {
        abxh = new int[Filters$NewsReelTimeFilters.values().length];
        try {
            eex.abxh[Filters$NewsReelTimeFilters.ONE_DAY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eex.abxh[Filters$NewsReelTimeFilters.THREE_DAYS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eex.abxh[Filters$NewsReelTimeFilters.MAXIMUM_DAYS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

