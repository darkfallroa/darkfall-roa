// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class kuv {
    static final /* synthetic */ int[] cQb;
    static final /* synthetic */ int[] hCI;

    static {
        hCI = new int[SFCityType.values().length];
        try {
            kuv.hCI[SFCityType.ClanCity.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kuv.hCI[SFCityType.ClanHamlet.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cQb = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            kuv.cQb[SFDarkfallConfig$SortSearchBy.CITY_NAME.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kuv.cQb[SFDarkfallConfig$SortSearchBy.TILE_NAME.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kuv.cQb[SFDarkfallConfig$SortSearchBy.VULNERABLE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kuv.cQb[SFDarkfallConfig$SortSearchBy.POPULATION.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kuv.cQb[SFDarkfallConfig$SortSearchBy.POWER.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

