// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class ehs {
    static final /* synthetic */ int[] aceo;
    static final /* synthetic */ int[] acep;

    static {
        acep = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            ehs.acep[SFDarkfallConfig$SortSearchBy.CLAN_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aceo = new int[Filters$TimeFilters.values().length];
        try {
            ehs.aceo[Filters$TimeFilters.Day.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ehs.aceo[Filters$TimeFilters.Week.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ehs.aceo[Filters$TimeFilters.Month.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ehs.aceo[Filters$TimeFilters.AllTime.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

