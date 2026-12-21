// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.conquest;

import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SettingID;

public final class SFClanConquestConfig$SFClanConquestWagerDivision
extends Enum {
    public static final /* enum */ SFClanConquestConfig$SFClanConquestWagerDivision WINNER_TAKES_ALL = new SFClanConquestConfig$SFClanConquestWagerDivision("WINNER_TAKES_ALL", 0);
    public static final /* enum */ SFClanConquestConfig$SFClanConquestWagerDivision EVEN_SPLIT_FOR_WINNERS = new SFClanConquestConfig$SFClanConquestWagerDivision("EVEN_SPLIT_FOR_WINNERS", 1);
    public static final /* enum */ SFClanConquestConfig$SFClanConquestWagerDivision SLIDING_SCALE_FOR_WINNERS = new SFClanConquestConfig$SFClanConquestWagerDivision("SLIDING_SCALE_FOR_WINNERS", 2);
    public static final /* enum */ SFClanConquestConfig$SFClanConquestWagerDivision EVEN_SPLIT_FOR_WINNERS_EXCEPT_CITY_WINNER = new SFClanConquestConfig$SFClanConquestWagerDivision("EVEN_SPLIT_FOR_WINNERS_EXCEPT_CITY_WINNER", 3);
    public static final /* enum */ SFClanConquestConfig$SFClanConquestWagerDivision SLIDING_SCALE_FOR_WINNERS_EXCEPT_CITY_WINNER = new SFClanConquestConfig$SFClanConquestWagerDivision("SLIDING_SCALE_FOR_WINNERS_EXCEPT_CITY_WINNER", 4);
    public static final /* enum */ SFClanConquestConfig$SFClanConquestWagerDivision THE_BIG_GEORGE_SPLIT = new SFClanConquestConfig$SFClanConquestWagerDivision("THE_BIG_GEORGE_SPLIT", 5);
    private static final /* synthetic */ SFClanConquestConfig$SFClanConquestWagerDivision[] ltn;

    public static SFClanConquestConfig$SFClanConquestWagerDivision[] values() {
        return (SFClanConquestConfig$SFClanConquestWagerDivision[])ltn.clone();
    }

    public static SFClanConquestConfig$SFClanConquestWagerDivision valueOf(String string) {
        return Enum.valueOf(SFClanConquestConfig$SFClanConquestWagerDivision.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanConquestConfig$SFClanConquestWagerDivision() {
        void var2_-1;
        void var1_-1;
    }

    public boolean isWinnerTakesAll() {
        switch (this.ordinal()) {
            case 0: {
                return true;
            }
        }
        return false;
    }

    public boolean isSlidingScale() {
        switch (this.ordinal()) {
            case 2: 
            case 4: {
                return true;
            }
        }
        return false;
    }

    public boolean isEvenSplit() {
        switch (this.ordinal()) {
            case 1: 
            case 3: {
                return true;
            }
        }
        return false;
    }

    public boolean doesCityWinnerGetAShare() {
        switch (this.ordinal()) {
            case 0: 
            case 3: 
            case 4: {
                return false;
            }
        }
        return true;
    }

    public float getCityWinnerPercentage() {
        if (this.isWinnerTakesAll()) {
            return 1.0f;
        }
        if (!this.doesCityWinnerGetAShare()) {
            return 0.0f;
        }
        if (this == THE_BIG_GEORGE_SPLIT) {
            return ((Float)SFClanConquestConfig.ltc.get((Object)SFClanConquestConfig$SettingID.WAGER_DIVISION_BIG_GEORGE_SPLIT_WINNERS_PERCENTAGE)).floatValue();
        }
        return -1.0f;
    }

    public float getAllWinnersPercentage() {
        if (this.isWinnerTakesAll()) {
            return 0.0f;
        }
        if (this.isEvenSplit() && this.doesCityWinnerGetAShare()) {
            return 1.0f;
        }
        if (this == THE_BIG_GEORGE_SPLIT) {
            return ((Float)SFClanConquestConfig.ltc.get((Object)SFClanConquestConfig$SettingID.WAGER_DIVISION_BIG_GEORGE_SPLIT_ALL_ATTACKERS_PERCENTAGE)).floatValue();
        }
        return -1.0f;
    }

    public float getAllDamagersPercentage() {
        if (this.isWinnerTakesAll()) {
            return 0.0f;
        }
        if (this.isSlidingScale() && this.doesCityWinnerGetAShare()) {
            return 1.0f;
        }
        if (this == THE_BIG_GEORGE_SPLIT) {
            return ((Float)SFClanConquestConfig.ltc.get((Object)SFClanConquestConfig$SettingID.WAGER_DIVISION_BIG_GEORGE_SPLIT_DAMAGERS_PERCENTAGE)).floatValue();
        }
        return -1.0f;
    }

    public static SFClanConquestConfig$SFClanConquestWagerDivision getWagerDivisionByName(String string) {
        if (string == null || string.isEmpty()) {
            return null;
        }
        for (SFClanConquestConfig$SFClanConquestWagerDivision sFClanConquestConfig$SFClanConquestWagerDivision : SFClanConquestConfig$SFClanConquestWagerDivision.values()) {
            if (sFClanConquestConfig$SFClanConquestWagerDivision.name().compareToIgnoreCase(string) != 0) continue;
            return sFClanConquestConfig$SFClanConquestWagerDivision;
        }
        return null;
    }

    private static /* synthetic */ SFClanConquestConfig$SFClanConquestWagerDivision[] eoc() {
        return new SFClanConquestConfig$SFClanConquestWagerDivision[]{WINNER_TAKES_ALL, EVEN_SPLIT_FOR_WINNERS, SLIDING_SCALE_FOR_WINNERS, EVEN_SPLIT_FOR_WINNERS_EXCEPT_CITY_WINNER, SLIDING_SCALE_FOR_WINNERS_EXCEPT_CITY_WINNER, THE_BIG_GEORGE_SPLIT};
    }

    static {
        ltn = SFClanConquestConfig$SFClanConquestWagerDivision.eoc();
    }
}

