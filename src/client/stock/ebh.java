// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$NewsReelTimeFilters;

class ebh {
    static final /* synthetic */ int[] abaa;

    static {
        abaa = new int[Filters$NewsReelTimeFilters.values().length];
        try {
            ebh.abaa[Filters$NewsReelTimeFilters.ONE_DAY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ebh.abaa[Filters$NewsReelTimeFilters.THREE_DAYS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ebh.abaa[Filters$NewsReelTimeFilters.MAXIMUM_DAYS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

