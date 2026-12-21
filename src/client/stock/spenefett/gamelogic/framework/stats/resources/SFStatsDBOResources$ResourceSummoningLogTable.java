// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.resources;

public final class SFStatsDBOResources$ResourceSummoningLogTable
extends Enum {
    public static final /* enum */ SFStatsDBOResources$ResourceSummoningLogTable RowID = new SFStatsDBOResources$ResourceSummoningLogTable("RowID", 0);
    public static final /* enum */ SFStatsDBOResources$ResourceSummoningLogTable GameID = new SFStatsDBOResources$ResourceSummoningLogTable("GameID", 1);
    public static final /* enum */ SFStatsDBOResources$ResourceSummoningLogTable WorldID = new SFStatsDBOResources$ResourceSummoningLogTable("WorldID", 2);
    public static final /* enum */ SFStatsDBOResources$ResourceSummoningLogTable TimeStamp = new SFStatsDBOResources$ResourceSummoningLogTable("TimeStamp", 3);
    public static final /* enum */ SFStatsDBOResources$ResourceSummoningLogTable CharacterID = new SFStatsDBOResources$ResourceSummoningLogTable("CharacterID", 4);
    public static final /* enum */ SFStatsDBOResources$ResourceSummoningLogTable PositionX = new SFStatsDBOResources$ResourceSummoningLogTable("PositionX", 5);
    public static final /* enum */ SFStatsDBOResources$ResourceSummoningLogTable PositionY = new SFStatsDBOResources$ResourceSummoningLogTable("PositionY", 6);
    public static final /* enum */ SFStatsDBOResources$ResourceSummoningLogTable PositionZ = new SFStatsDBOResources$ResourceSummoningLogTable("PositionZ", 7);
    public static final /* enum */ SFStatsDBOResources$ResourceSummoningLogTable ResourceName = new SFStatsDBOResources$ResourceSummoningLogTable("ResourceName", 8);
    public static final /* enum */ SFStatsDBOResources$ResourceSummoningLogTable IsSpawn = new SFStatsDBOResources$ResourceSummoningLogTable("IsSpawn", 9);
    public static final /* enum */ SFStatsDBOResources$ResourceSummoningLogTable TileID = new SFStatsDBOResources$ResourceSummoningLogTable("TileID", 10);
    private static final /* synthetic */ SFStatsDBOResources$ResourceSummoningLogTable[] aaur;

    public static SFStatsDBOResources$ResourceSummoningLogTable[] values() {
        return (SFStatsDBOResources$ResourceSummoningLogTable[])aaur.clone();
    }

    public static SFStatsDBOResources$ResourceSummoningLogTable valueOf(String string) {
        return Enum.valueOf(SFStatsDBOResources$ResourceSummoningLogTable.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStatsDBOResources$ResourceSummoningLogTable() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFStatsDBOResources$ResourceSummoningLogTable[] kht() {
        return new SFStatsDBOResources$ResourceSummoningLogTable[]{RowID, GameID, WorldID, TimeStamp, CharacterID, PositionX, PositionY, PositionZ, ResourceName, IsSpawn, TileID};
    }

    static {
        aaur = SFStatsDBOResources$ResourceSummoningLogTable.kht();
    }
}

