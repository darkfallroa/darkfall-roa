// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.kills;

import java.sql.Timestamp;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.framework.stats.kills.SFStatsDBOKills$PlayerSuicideLogTable;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class SFStatsDBOKills
extends SFStatsDatabaseObject {
    protected SFStatsDBOKills() {
    }

    public static String aaa(int n, Timestamp timestamp, SFVector3 sFVector3) {
        return timestamp == null || sFVector3 == null ? null : "INSERT INTO player_suicide_log (" + SFStatsDBOKills.aaa(new Enum[]{SFStatsDBOKills$PlayerSuicideLogTable.GameID, SFStatsDBOKills$PlayerSuicideLogTable.WorldID, SFStatsDBOKills$PlayerSuicideLogTable.CharacterID, SFStatsDBOKills$PlayerSuicideLogTable.TimeStamp, SFStatsDBOKills$PlayerSuicideLogTable.PositionX, SFStatsDBOKills$PlayerSuicideLogTable.PositionY, SFStatsDBOKills$PlayerSuicideLogTable.PositionZ, SFStatsDBOKills$PlayerSuicideLogTable.TileID}, null) + ") VALUES(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + n + ", " + SFStatsDBOKills.aoj(timestamp.toString()) + ", " + sFVector3.x + ", " + sFVector3.y + ", " + sFVector3.z + ", " + SFStatsDBOKills.aoj(SFStatsDBOKills.agw(sFVector3)) + ") ON DUPLICATE KEY UPDATE " + SFStatsDBOKills.aaa(SFStatsDBOKills$PlayerSuicideLogTable.Counter, null) + " = " + SFStatsDBOKills.aaa(SFStatsDBOKills$PlayerSuicideLogTable.Counter, null) + " + 1";
    }

    public static String aaa(Timestamp timestamp, int n, String string, String string2, SFVector3 sFVector3, float f) {
        return timestamp == null || string == null || string2 == null || sFVector3 == null ? null : "CALL updatePlayerKilledMonsterTable(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + SFStatsDBOKills.aoj(timestamp.toString()) + ", " + n + ", " + SFStatsDBOKills.aoj(string) + ", " + SFStatsDBOKills.aoj(string2) + ", " + sFVector3.x + ", " + sFVector3.y + ", " + sFVector3.z + ", " + SFStatsDBOKills.aoj(SFStatsDBOKills.agw(sFVector3)) + ", " + f + ")";
    }

    public static String aaa(Timestamp timestamp, SFGUID sFGUID, String string, String string2, int n, SFGUID sFGUID2, SFVector3 sFVector3) {
        return timestamp == null || sFGUID == null || string == null || string2 == null || sFVector3 == null ? null : "CALL updateMonsterKilledPlayerTable(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + SFStatsDBOKills.aoj(timestamp.toString()) + ", " + sFGUID.getGUID() + ", " + SFStatsDBOKills.aoj(string) + ", " + SFStatsDBOKills.aoj(string2) + ", " + n + ", " + (sFGUID2 == null ? null : Long.valueOf(sFGUID2.getGUID())) + ", " + sFVector3.x + ", " + sFVector3.y + ", " + sFVector3.z + ", " + SFStatsDBOKills.aoj(SFStatsDBOKills.agw(sFVector3)) + ")";
    }

    public static String aaa(Timestamp timestamp, int n, int n2, int n3, String string, String string2, int n4, int n5, int n6, String string3, SFVector3 sFVector3) {
        return timestamp == null || string2 == null || sFVector3 == null ? null : "CALL updatePvPTables(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + SFStatsDBOKills.aoj(timestamp.toString()) + ", " + n + ", " + n2 + ", " + n3 + ", " + (string == null ? "''" : SFStatsDBOKills.aoj(string)) + ", " + SFStatsDBOKills.aoj(string2) + ", " + n4 + ", " + n5 + ", " + n6 + ", " + (string3 == null ? "''" : SFStatsDBOKills.aoj(string3)) + ", " + sFVector3.x + ", " + sFVector3.y + ", " + sFVector3.z + ", " + SFStatsDBOKills.aoj(SFStatsDBOKills.agw(sFVector3)) + ")";
    }

    public static String aaa(Timestamp timestamp, int n, String string, int n2, String string2, SFVector3 sFVector3, boolean bl) {
        return timestamp == null || sFVector3 == null ? null : "CALL updatePlayerGankReviveTables(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + SFStatsDBOKills.aoj(timestamp.toString()) + ", " + n + ", " + (string == null ? "''" : SFStatsDBOKills.aoj(string)) + ", " + n2 + ", " + (string2 == null ? "''" : SFStatsDBOKills.aoj(string2)) + ", " + sFVector3.x + ", " + sFVector3.y + ", " + sFVector3.z + ", " + (bl ? 1 : 0) + ", " + SFStatsDBOKills.aoj(SFStatsDBOKills.agw(sFVector3)) + ")";
    }

    public static String aaa(Timestamp timestamp, SFGUID sFGUID, int n, int n2) {
        return timestamp == null || sFGUID == null ? null : "CALL updateClanMemberReviveTables(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + SFStatsDBOKills.aoj(timestamp.toString()) + ", " + sFGUID.getGUID() + ", " + n + ", " + n2 + ")";
    }

    public static String aaa(Timestamp timestamp, int n, String string, String string2, String string3, String string4, SFVector3 sFVector3, float f) {
        return timestamp == null || string == null || string2 == null || string3 == null || sFVector3 == null ? null : "CALL updateDestroyedResourcesTable(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + SFStatsDBOKills.aoj(timestamp.toString()) + ", " + n + ", " + SFStatsDBOKills.aoj(string) + ", " + SFStatsDBOKills.aoj(string2) + ", " + SFStatsDBOKills.aoj(string3) + ", " + (string4 == null ? null : SFStatsDBOKills.aoj(string4)) + ", " + sFVector3.x + ", " + sFVector3.y + ", " + sFVector3.z + ", " + SFStatsDBOKills.aoj(SFStatsDBOKills.agw(sFVector3)) + ", " + f + ")";
    }
}

