// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class boh {
    static final /* synthetic */ int[] lnm;
    static final /* synthetic */ int[] lnn;

    static {
        lnn = new int[SFCityType.values().length];
        try {
            boh.lnn[SFCityType.ClanCity.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            boh.lnn[SFCityType.ClanHamlet.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        lnm = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            boh.lnm[SFDarkfallConfig$SortSearchBy.CITY_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            boh.lnm[SFDarkfallConfig$SortSearchBy.TILE_NAME.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            boh.lnm[SFDarkfallConfig$SortSearchBy.VULNERABLE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            boh.lnm[SFDarkfallConfig$SortSearchBy.POPULATION.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            boh.lnm[SFDarkfallConfig$SortSearchBy.POWER.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

