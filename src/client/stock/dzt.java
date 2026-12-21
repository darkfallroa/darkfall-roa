// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestAttacker;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestAttacker$DBField;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestAttackerSiegeStone$DBField;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestBindStoneDamager$DBField;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestChallenge;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestChallenge$DBField;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters_Newest;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class dzt
extends SFStatsDatabaseObject {
    public static Filters$ChallengeStatusFilters_Newest aaa(noj noj2) {
        return noj2 == null || noj2.sqi() || !(noj2 instanceof nom) ? null : Filters$ChallengeStatusFilters_Newest.getValueByOrdinal(((nom)noj2).getValue());
    }

    public static String bfi(SFGUID sFGUID) {
        return sFGUID == null ? null : "SELECT " + SFStatsDBOConquestChallenge$DBField.getSQLFieldList("c") + " FROM conquest AS c WHERE (" + dzt.atc("c") + " AND " + dzt.aaa(SFStatsDBOConquestChallenge$DBField.DefenderGUID, "c") + " = " + sFGUID.getGUID() + ") OR (" + dzt.aaa(SFStatsDBOConquestChallenge$DBField.ChallengeKey, "c") + " IN (SELECT " + dzt.aaa(SFStatsDBOConquestAttacker$DBField.ChallengeKey, "a") + " FROM conquest_attackers AS a WHERE " + dzt.atc("a") + " AND " + dzt.aaa(SFStatsDBOConquestAttacker$DBField.AttackerGUID, "a") + " = " + sFGUID.getGUID() + ")) ORDER BY " + dzt.aaa(SFStatsDBOConquestChallenge$DBField.StartTime, "c") + ", " + dzt.aaa(SFStatsDBOConquestChallenge$DBField.EndTime, "c");
    }

    public static String bfj(SFGUID sFGUID) {
        return sFGUID == null ? null : "SELECT " + SFStatsDBOConquestChallenge$DBField.getSQLFieldList("c") + " FROM conquest AS c WHERE " + dzt.atc("c") + " AND " + dzt.aaa(SFStatsDBOConquestChallenge$DBField.CityGUID, "c") + " = " + sFGUID.getGUID() + " ORDER BY " + dzt.aaa(SFStatsDBOConquestChallenge$DBField.StartTime, "c") + ", " + dzt.aaa(SFStatsDBOConquestChallenge$DBField.EndTime, "c");
    }

    public static String aaa(SFStatsDBOConquestChallenge ... sFStatsDBOConquestChallengeArray) {
        return sFStatsDBOConquestChallengeArray == null || sFStatsDBOConquestChallengeArray.length == 0 ? null : "SELECT " + SFStatsDBOConquestAttacker$DBField.getSQLFieldList(null) + " FROM conquest_attackers WHERE " + dzt.atc(null) + " AND " + dzt.aaa(SFStatsDBOConquestAttacker$DBField.ChallengeKey, null) + " " + dzt.aac(sFStatsDBOConquestChallengeArray) + " ORDER BY " + dzt.aaa(SFStatsDBOConquestAttacker$DBField.ChallengeKey, null) + ", " + dzt.aaa(SFStatsDBOConquestAttacker$DBField.JoinedTime, null);
    }

    public static String aaa(SFStatsDBOConquestAttacker ... sFStatsDBOConquestAttackerArray) {
        return sFStatsDBOConquestAttackerArray == null || sFStatsDBOConquestAttackerArray.length == 0 ? null : "SELECT " + SFStatsDBOConquestAttackerSiegeStone$DBField.getSQLFieldList(null) + " FROM conquest_attackers_siege_stones WHERE " + dzt.atc(null) + " AND " + dzt.aaa(SFStatsDBOConquestAttackerSiegeStone$DBField.AttackerKey, null) + " " + dzt.aab(sFStatsDBOConquestAttackerArray) + " ORDER BY " + dzt.aaa(SFStatsDBOConquestAttackerSiegeStone$DBField.AttackerKey, null) + ", " + dzt.aaa(SFStatsDBOConquestAttackerSiegeStone$DBField.PlacedTime, null);
    }

    public static String aab(SFStatsDBOConquestChallenge ... sFStatsDBOConquestChallengeArray) {
        return sFStatsDBOConquestChallengeArray == null || sFStatsDBOConquestChallengeArray.length == 0 ? null : "SELECT " + SFStatsDBOConquestBindStoneDamager$DBField.getSQLFieldList(null) + " FROM conquest_bind_stone_damagers WHERE " + dzt.atc(null) + " AND " + dzt.aaa(SFStatsDBOConquestBindStoneDamager$DBField.ChallengeKey, null) + " " + dzt.aac(sFStatsDBOConquestChallengeArray) + " ORDER BY " + dzt.aaa(SFStatsDBOConquestBindStoneDamager$DBField.ChallengeKey, null) + ", " + dzt.aaa(SFStatsDBOConquestBindStoneDamager$DBField.DamageDone, null);
    }

    public static String aaa(SFGUID sFGUID, String string, int n, SFGUID sFGUID2, String string2) {
        return sFGUID == null || string == null || n < 0 || sFGUID2 == null || string2 == null ? null : "CALL conquestStartChallenge(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + sFGUID.getGUID() + ", " + dzt.aoj(string) + ", " + n + ", " + sFGUID2.getGUID() + ", " + dzt.aoj(string2) + ")";
    }

    public static String aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, String string, int n, SFGUID sFGUID4, String string2, int n2, int n3) {
        return sFGUID == null || sFGUID2 == null || sFGUID3 == null || string == null || sFGUID4 == null || string2 == null ? null : "CALL conquest_attackersCreateAttacker(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + sFGUID.getGUID() + ", " + sFGUID2.getGUID() + ", " + sFGUID3.getGUID() + ", " + dzt.aoj(string) + ", " + n + ", " + sFGUID4.getGUID() + ", " + dzt.aoj(string2) + ", " + n2 + ", " + n3 + ")";
    }

    public static String aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, int n, SFVector3 sFVector3, String string, SFGUID sFGUID4, String string2) {
        return sFGUID == null || sFGUID2 == null || sFGUID3 == null || sFVector3 == null || string == null || sFGUID4 == null || string2 == null ? null : "CALL conquest_attackers_siege_stonesPlaceSiegeStone(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + sFGUID.getGUID() + ", " + sFGUID2.getGUID() + ", " + sFGUID3.getGUID() + ", " + n + ", " + dzt.aoj(sFVector3.toString()) + ", " + dzt.aoj(string) + ", " + sFGUID4.getGUID() + ", " + dzt.aoj(string2) + ")";
    }

    public static String aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFVector3 sFVector3, SFGUID sFGUID4, String string, int n) {
        return sFGUID == null || sFGUID2 == null || sFGUID3 == null || sFVector3 == null || sFGUID4 == null || string == null ? null : "CALL conquest_attackers_siege_stonesDestroySiegeStone(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + sFGUID.getGUID() + ", " + sFGUID2.getGUID() + ", " + sFGUID3.getGUID() + ", " + dzt.aoj(sFVector3.toString()) + ", " + sFGUID4.getGUID() + ", " + dzt.aoj(string) + ", " + n + ")";
    }

    public static String aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, Filters$ChallengeStatusFilters_Newest filters$ChallengeStatusFilters_Newest) {
        return sFGUID == null || sFGUID2 == null || sFGUID3 == null || filters$ChallengeStatusFilters_Newest == null ? null : "CALL conquest_attackersRemoveAttacker(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + sFGUID.getGUID() + ", " + sFGUID2.getGUID() + ", " + sFGUID3.getGUID() + ", " + filters$ChallengeStatusFilters_Newest.ordinal() + ")";
    }

    public static String aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, Filters$ChallengeStatusFilters_Newest filters$ChallengeStatusFilters_Newest, int n) {
        return sFGUID == null || sFGUID2 == null || sFGUID3 == null || filters$ChallengeStatusFilters_Newest == null ? null : "CALL conquest_attackersAttackerWon(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + sFGUID.getGUID() + ", " + sFGUID2.getGUID() + ", " + sFGUID3.getGUID() + ", " + filters$ChallengeStatusFilters_Newest.ordinal() + ", " + n + ")";
    }

    public static String aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, String string, String string2, String string3, String string4, int n) {
        return sFGUID == null || sFGUID2 == null || sFGUID3 == null || string == null || string2 == null || string3 == null || string4 == null ? null : "CALL conquest_bind_stone_damagersInsertClan(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + sFGUID.getGUID() + ", " + sFGUID2.getGUID() + ", " + sFGUID3.getGUID() + ", " + dzt.aoj(string) + ", " + dzt.aoj(string2) + ", " + dzt.aoj(string3) + ", " + dzt.aoj(string4) + ", " + n + ")";
    }

    public static String aaa(SFGUID sFGUID, SFGUID sFGUID2, String string, String string2, String string3, int n) {
        return sFGUID == null || sFGUID2 == null || string == null || string2 == null || string3 == null ? null : "CALL conquest_bind_stone_damagersInsertPlayers(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + sFGUID.getGUID() + ", " + sFGUID2.getGUID() + ", " + dzt.aoj(string) + ", " + dzt.aoj(string2) + ", " + dzt.aoj(string3) + ", " + n + ")";
    }

    public static String aaa(SFGUID sFGUID, SFGUID sFGUID2, Filters$ChallengeStatusFilters_Newest filters$ChallengeStatusFilters_Newest) {
        return sFGUID == null || sFGUID2 == null || filters$ChallengeStatusFilters_Newest == null ? null : "CALL conquestEndChallenge(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + sFGUID.getGUID() + ", " + sFGUID2.getGUID() + ", " + filters$ChallengeStatusFilters_Newest.ordinal() + ")";
    }

    private static String aac(SFStatsDBOConquestChallenge ... sFStatsDBOConquestChallengeArray) {
        if (sFStatsDBOConquestChallengeArray == null || sFStatsDBOConquestChallengeArray.length < 1) {
            return null;
        }
        String string = null;
        if (sFStatsDBOConquestChallengeArray.length == 1) {
            string = "= " + sFStatsDBOConquestChallengeArray[0].kfo();
        } else {
            string = "IN (" + sFStatsDBOConquestChallengeArray[0].kfo();
            for (int i = 1; i < sFStatsDBOConquestChallengeArray.length; ++i) {
                string = string + ", " + sFStatsDBOConquestChallengeArray[i].kfo();
            }
            string = string + ")";
        }
        return string;
    }

    private static String aab(SFStatsDBOConquestAttacker ... sFStatsDBOConquestAttackerArray) {
        if (sFStatsDBOConquestAttackerArray == null || sFStatsDBOConquestAttackerArray.length < 1) {
            return null;
        }
        String string = null;
        if (sFStatsDBOConquestAttackerArray.length == 1) {
            string = "= " + sFStatsDBOConquestAttackerArray[0].kfn();
        } else {
            string = "IN (" + sFStatsDBOConquestAttackerArray[0].kfn();
            for (int i = 1; i < sFStatsDBOConquestAttackerArray.length; ++i) {
                string = string + ", " + sFStatsDBOConquestAttackerArray[i].kfn();
            }
            string = string + ")";
        }
        return string;
    }
}

