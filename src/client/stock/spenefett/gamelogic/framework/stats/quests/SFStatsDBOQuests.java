// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.quests;

import java.sql.Timestamp;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.framework.stats.quests.SFStatsDBOQuests$PlayerActiveQuestsTable;
import spenefett.gamelogic.framework.stats.quests.SFStatsDBOQuests$PlayerHighscoreQuestResultsTable;
import spenefett.gamelogic.framework.stats.quests.SFStatsDBOQuests$PlayerQuestResults;
import spenefett.util.SFDarkfallConfig;

public abstract class SFStatsDBOQuests
extends SFStatsDatabaseObject {
    protected SFStatsDBOQuests() {
    }

    public static String aaa(int n, int n2, int n3, String string, String string2) {
        if (string2 == null) {
            nhv.aav(4, SFStatsDBOQuests.class.getSimpleName(), "getSQLQueryToInsertPlayerActiveQuest() : Quest Has No 'ComplexQuestStartText'!!!... Quest ID = " + n2 + "... Vendor Name = " + string);
        }
        if (string == null) {
            nhv.aav(4, SFStatsDBOQuests.class.getSimpleName(), "getSQLQueryToInsertPlayerActiveQuest() : Quest Has No 'VendorName'!!!... Quest ID = " + n2 + "... Vendor Name = " + string);
        }
        return "INSERT INTO player_active_quests (" + SFStatsDBOQuests.aaa(new Enum[]{SFStatsDBOQuests$PlayerActiveQuestsTable.GameID, SFStatsDBOQuests$PlayerActiveQuestsTable.WorldID, SFStatsDBOQuests$PlayerActiveQuestsTable.CharacterID, SFStatsDBOQuests$PlayerActiveQuestsTable.QuestID, SFStatsDBOQuests$PlayerActiveQuestsTable.CurrentSubQuest, SFStatsDBOQuests$PlayerActiveQuestsTable.VendorGiverName, SFStatsDBOQuests$PlayerActiveQuestsTable.ComplexQuestStartText}, null) + ") VALUES(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + n + ", " + n2 + ", " + n3 + ", " + SFStatsDBOQuests.aoj(string) + ", " + (String)(string2 == null ? "NULL" : "'" + string2 + "'") + ") ON DUPLICATE KEY UPDATE " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerActiveQuestsTable.ScheduledForRemoval, null) + " = 0";
    }

    public static String aan(int n, int n2, int n3) {
        return "UPDATE player_active_quests SET " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerActiveQuestsTable.CurrentSubQuest, null) + " = " + n3 + " WHERE " + SFStatsDBOQuests.atc(null) + " AND " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerActiveQuestsTable.CharacterID, null) + " = " + n + " AND " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerActiveQuestsTable.QuestID, null) + " = " + n2;
    }

    public static String afo(int n, int n2) {
        return "UPDATE player_active_quests SET " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerActiveQuestsTable.ScheduledForRemoval, null) + " = 1 WHERE " + SFStatsDBOQuests.atc(null) + " AND " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerActiveQuestsTable.CharacterID, null) + " = " + n + " AND " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerActiveQuestsTable.QuestID, null) + " = " + n2;
    }

    public static String afp(int n, int n2) {
        return "DELETE FROM player_active_quests WHERE " + SFStatsDBOQuests.atc(null) + " AND " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerActiveQuestsTable.CharacterID, null) + " = " + n + " AND " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerActiveQuestsTable.QuestID, null) + " = " + n2;
    }

    public static String afq(int n, int n2) {
        return "SELECT " + SFStatsDBOQuests.aaa(new Enum[]{SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.BestScore, SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.TotalScore, SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.Counter}, null) + " FROM player_highscore_quest_results WHERE " + SFStatsDBOQuests.atc(null) + " AND " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.CharacterID, null) + " = " + n + " AND " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.QuestID, null) + " = " + n2;
    }

    public static String aaa(int n, int n2, int n3, int n4, Timestamp timestamp) {
        return timestamp == null ? null : "INSERT INTO player_highscore_quest_results (" + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.values(), null) + ") VALUES(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + n + ", " + n2 + ", " + n3 + ", " + n4 + ", " + n4 + ", 1, " + SFStatsDBOQuests.aoj(timestamp.toString()) + ")";
    }

    public static String aaa(int n, int n2, int n3, int n4, int n5, Timestamp timestamp) {
        return timestamp == null ? null : "UPDATE player_highscore_quest_results SET " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.BestScore, null) + " = " + n3 + ", " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.TotalScore, null) + " = " + n4 + ", " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.TimeStamp, null) + " = " + SFStatsDBOQuests.aoj(timestamp.toString()) + ", " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.Counter, null) + " = " + n5 + " WHERE " + SFStatsDBOQuests.atc(null) + " AND " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.CharacterID, null) + " = " + n + " AND " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.QuestID, null) + " = " + n2;
    }

    public static String aab(int n, int n2, int n3, int n4, Timestamp timestamp) {
        return "INSERT INTO player_quest_results (" + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerQuestResults.values(), null) + ") VALUES(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + n + ", " + n2 + ", " + n3 + ", " + n4 + ", " + SFStatsDBOQuests.aoj(timestamp.toString()) + ") ON DUPLICATE KEY UPDATE " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerQuestResults.QuestEndState, null) + " = " + n4 + ", " + SFStatsDBOQuests.aaa(SFStatsDBOQuests$PlayerQuestResults.TimeStamp, null) + " = " + SFStatsDBOQuests.aoj(timestamp.toString());
    }
}

