// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;

class egh {
    static final /* synthetic */ int[] acbd;

    static {
        acbd = new int[Filters$TimeFilters.values().length];
        try {
            egh.acbd[Filters$TimeFilters.AllTime.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            egh.acbd[Filters$TimeFilters.Day.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            egh.acbd[Filters$TimeFilters.Month.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            egh.acbd[Filters$TimeFilters.Week.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

