// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$CityHamletFilters;
import spenefett.gamelogic.framework.webgate.Filters$CityHamletStatusFilters;

class anj {
    static final /* synthetic */ int[] aJP;
    static final /* synthetic */ int[] aJQ;

    static {
        aJQ = new int[Filters$CityHamletStatusFilters.values().length];
        try {
            anj.aJQ[Filters$CityHamletStatusFilters.Lost.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            anj.aJQ[Filters$CityHamletStatusFilters.TakenOver.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aJP = new int[Filters$CityHamletFilters.values().length];
        try {
            anj.aJP[Filters$CityHamletFilters.City.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            anj.aJP[Filters$CityHamletFilters.Hamlet.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

