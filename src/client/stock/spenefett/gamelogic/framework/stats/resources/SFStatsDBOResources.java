// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.resources;

import java.sql.Timestamp;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public abstract class SFStatsDBOResources
extends SFStatsDatabaseObject {
    protected SFStatsDBOResources() {
    }

    public static String aaa(Timestamp timestamp, int n, SFVector3 sFVector3, String string, boolean bl) {
        return timestamp == null || sFVector3 == null || string == null ? null : "INSERT INTO resource_summoning_log (GameID, WorldID, TimeStamp, CharacterID, PositionX, PositionY, PositionZ, ResourceName, IsSpawn, TileID) VALUES(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + SFStatsDBOResources.aoj(timestamp.toString()) + ", " + n + ", " + sFVector3.x + ", " + sFVector3.y + ", " + sFVector3.z + ", " + SFStatsDBOResources.aoj(string) + ", " + (bl ? 1 : 0) + ", " + SFStatsDBOResources.aoj(SFStatsDBOResources.agw(sFVector3)) + ")";
    }

    public static String aaa(Timestamp timestamp, int n, SFVector3 sFVector3, String string, int n2, String string2) {
        return timestamp == null || sFVector3 == null || string == null || string2 == null ? null : "CALL updateHarvestingOverviewTable(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + SFStatsDBOResources.aoj(timestamp.toString()) + ", " + n + ", " + sFVector3.x + ", " + sFVector3.y + ", " + sFVector3.z + ", " + SFStatsDBOResources.aoj(string) + ", " + n2 + ", " + SFStatsDBOResources.aoj(string2) + ", " + SFStatsDBOResources.aoj(SFStatsDBOResources.agw(sFVector3)) + ")";
    }

    public static String aaa(Timestamp timestamp, int n, SFVector3 sFVector3, String string, int n2, String string2, float f) {
        return timestamp == null || sFVector3 == null || string == null || string2 == null ? null : "CALL updateCraftingOverviewTable(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + SFStatsDBOResources.aoj(timestamp.toString()) + ", " + n + ", " + sFVector3.x + ", " + sFVector3.y + ", " + sFVector3.z + ", " + SFStatsDBOResources.aoj(string) + ", " + n2 + ", " + SFStatsDBOResources.aoj(string2) + ", " + SFStatsDBOResources.aoj(SFStatsDBOResources.agw(sFVector3)) + ", " + f + ")";
    }

    public static String aaa(Timestamp timestamp, int n, SFVector3 sFVector3, String string, String string2, String string3, int n2, float f, float f2) {
        return timestamp == null || sFVector3 == null || string == null || string2 == null || string3 == null ? null : "CALL updateEnchantingTable(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + SFStatsDBOResources.aoj(timestamp.toString()) + ", " + n + ", " + sFVector3.x + ", " + sFVector3.y + ", " + sFVector3.z + ", " + SFStatsDBOResources.aoj(string) + ", " + SFStatsDBOResources.aoj(string2) + ", " + SFStatsDBOResources.aoj(string3) + ", " + n2 + ", " + f + ", " + f2 + ", " + SFStatsDBOResources.aoj(SFStatsDBOResources.agw(sFVector3)) + ")";
    }
}

