// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityConverter$CityRace;
import spenefett.gamelogic.framework.object.city.SFCityType;

class gsn {
    static final /* synthetic */ int[] hCH;
    static final /* synthetic */ int[] hCI;

    static {
        hCI = new int[SFCityType.values().length];
        try {
            gsn.hCI[SFCityType.ClanCity.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsn.hCI[SFCityType.ClanHamlet.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsn.hCI[SFCityType.Unknown.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        hCH = new int[SFCityConverter$CityRace.values().length];
        try {
            gsn.hCH[SFCityConverter$CityRace.UNKNOWN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsn.hCH[SFCityConverter$CityRace.ALFAR.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsn.hCH[SFCityConverter$CityRace.DWARF.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsn.hCH[SFCityConverter$CityRace.HUMAN.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsn.hCH[SFCityConverter$CityRace.MAHIRIM.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsn.hCH[SFCityConverter$CityRace.MIRDAIN.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsn.hCH[SFCityConverter$CityRace.ORK.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

