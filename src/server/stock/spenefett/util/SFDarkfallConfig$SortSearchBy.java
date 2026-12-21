// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

public enum SFDarkfallConfig$SortSearchBy {
    PLAYER_NAME,
    CITY_NAME,
    TILE_NAME,
    POPULATION,
    POWER,
    VULNERABLE,
    RACE,
    GENDER,
    RANK,
    ALIGNMENT,
    CLAN_NAME,
    COUNTER,
    TIMEDATA,
    RESOURCE_NAME,
    SOURCE,
    RESULT,
    QUANTITY,
    TITLE,
    TEXT,
    TITLETEXT,
    SKILL,
    GAME_STATUS,
    MONSTER_KILLS,
    DEATHS,
    RATIO,
    FORTRESS_NAME,
    STATION_NAME,
    VILLAGE_NAME;

    public static SFDarkfallConfig$SortSearchBy[] Values;

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFDarkfallConfig$SortSearchBy.getValueCount();
    }

    public static final SFDarkfallConfig$SortSearchBy getValueByOrdinal(int n2) {
        return Values[n2];
    }

    static {
        Values = (SFDarkfallConfig$SortSearchBy[])SFDarkfallConfig$SortSearchBy.class.getEnumConstants();
    }
}

