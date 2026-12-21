// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$CityHamletFilters;
import spenefett.gamelogic.framework.webgate.Filters$CityHamletStatusFilters;

class edd {
    static final /* synthetic */ int[] absj;
    static final /* synthetic */ int[] absk;

    static {
        absk = new int[Filters$CityHamletStatusFilters.values().length];
        try {
            edd.absk[Filters$CityHamletStatusFilters.Lost.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            edd.absk[Filters$CityHamletStatusFilters.TakenOver.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        absj = new int[Filters$CityHamletFilters.values().length];
        try {
            edd.absj[Filters$CityHamletFilters.City.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            edd.absj[Filters$CityHamletFilters.Hamlet.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

