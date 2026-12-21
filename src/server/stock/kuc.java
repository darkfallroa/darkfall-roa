// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;

class kuc {
    static final /* synthetic */ int[] cQa;

    static {
        cQa = new int[Filters$TimeFilters.values().length];
        try {
            kuc.cQa[Filters$TimeFilters.AllTime.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kuc.cQa[Filters$TimeFilters.Month.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kuc.cQa[Filters$TimeFilters.Week.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kuc.cQa[Filters$TimeFilters.Day.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

