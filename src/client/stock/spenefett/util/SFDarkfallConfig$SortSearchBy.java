// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

public final class SFDarkfallConfig$SortSearchBy
extends Enum {
    public static final /* enum */ SFDarkfallConfig$SortSearchBy PLAYER_NAME = new SFDarkfallConfig$SortSearchBy("PLAYER_NAME", 0);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy CITY_NAME = new SFDarkfallConfig$SortSearchBy("CITY_NAME", 1);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy TILE_NAME = new SFDarkfallConfig$SortSearchBy("TILE_NAME", 2);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy POPULATION = new SFDarkfallConfig$SortSearchBy("POPULATION", 3);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy POWER = new SFDarkfallConfig$SortSearchBy("POWER", 4);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy VULNERABLE = new SFDarkfallConfig$SortSearchBy("VULNERABLE", 5);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy RACE = new SFDarkfallConfig$SortSearchBy("RACE", 6);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy GENDER = new SFDarkfallConfig$SortSearchBy("GENDER", 7);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy RANK = new SFDarkfallConfig$SortSearchBy("RANK", 8);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy ALIGNMENT = new SFDarkfallConfig$SortSearchBy("ALIGNMENT", 9);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy CLAN_NAME = new SFDarkfallConfig$SortSearchBy("CLAN_NAME", 10);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy COUNTER = new SFDarkfallConfig$SortSearchBy("COUNTER", 11);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy TIMEDATA = new SFDarkfallConfig$SortSearchBy("TIMEDATA", 12);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy RESOURCE_NAME = new SFDarkfallConfig$SortSearchBy("RESOURCE_NAME", 13);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy SOURCE = new SFDarkfallConfig$SortSearchBy("SOURCE", 14);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy RESULT = new SFDarkfallConfig$SortSearchBy("RESULT", 15);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy QUANTITY = new SFDarkfallConfig$SortSearchBy("QUANTITY", 16);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy TITLE = new SFDarkfallConfig$SortSearchBy("TITLE", 17);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy TEXT = new SFDarkfallConfig$SortSearchBy("TEXT", 18);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy TITLETEXT = new SFDarkfallConfig$SortSearchBy("TITLETEXT", 19);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy SKILL = new SFDarkfallConfig$SortSearchBy("SKILL", 20);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy GAME_STATUS = new SFDarkfallConfig$SortSearchBy("GAME_STATUS", 21);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy MONSTER_KILLS = new SFDarkfallConfig$SortSearchBy("MONSTER_KILLS", 22);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy DEATHS = new SFDarkfallConfig$SortSearchBy("DEATHS", 23);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy RATIO = new SFDarkfallConfig$SortSearchBy("RATIO", 24);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy FORTRESS_NAME = new SFDarkfallConfig$SortSearchBy("FORTRESS_NAME", 25);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy STATION_NAME = new SFDarkfallConfig$SortSearchBy("STATION_NAME", 26);
    public static final /* enum */ SFDarkfallConfig$SortSearchBy VILLAGE_NAME = new SFDarkfallConfig$SortSearchBy("VILLAGE_NAME", 27);
    public static SFDarkfallConfig$SortSearchBy[] Values;
    private static final /* synthetic */ SFDarkfallConfig$SortSearchBy[] bqbd;

    public static SFDarkfallConfig$SortSearchBy[] values() {
        return (SFDarkfallConfig$SortSearchBy[])bqbd.clone();
    }

    public static SFDarkfallConfig$SortSearchBy valueOf(String string) {
        return Enum.valueOf(SFDarkfallConfig$SortSearchBy.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDarkfallConfig$SortSearchBy() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFDarkfallConfig$SortSearchBy.getValueCount();
    }

    public static final SFDarkfallConfig$SortSearchBy getValueByOrdinal(int n) {
        return Values[n];
    }

    private static /* synthetic */ SFDarkfallConfig$SortSearchBy[] sap() {
        return new SFDarkfallConfig$SortSearchBy[]{PLAYER_NAME, CITY_NAME, TILE_NAME, POPULATION, POWER, VULNERABLE, RACE, GENDER, RANK, ALIGNMENT, CLAN_NAME, COUNTER, TIMEDATA, RESOURCE_NAME, SOURCE, RESULT, QUANTITY, TITLE, TEXT, TITLETEXT, SKILL, GAME_STATUS, MONSTER_KILLS, DEATHS, RATIO, FORTRESS_NAME, STATION_NAME, VILLAGE_NAME};
    }

    static {
        bqbd = SFDarkfallConfig$SortSearchBy.sap();
        Values = (SFDarkfallConfig$SortSearchBy[])SFDarkfallConfig$SortSearchBy.class.getEnumConstants();
    }
}

