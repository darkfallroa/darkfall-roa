// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.kills;

public final class SFStatsDBOKills$PlayerSuicideLogTable
extends Enum {
    public static final /* enum */ SFStatsDBOKills$PlayerSuicideLogTable GameID = new SFStatsDBOKills$PlayerSuicideLogTable("GameID", 0);
    public static final /* enum */ SFStatsDBOKills$PlayerSuicideLogTable WorldID = new SFStatsDBOKills$PlayerSuicideLogTable("WorldID", 1);
    public static final /* enum */ SFStatsDBOKills$PlayerSuicideLogTable CharacterID = new SFStatsDBOKills$PlayerSuicideLogTable("CharacterID", 2);
    public static final /* enum */ SFStatsDBOKills$PlayerSuicideLogTable TimeStamp = new SFStatsDBOKills$PlayerSuicideLogTable("TimeStamp", 3);
    public static final /* enum */ SFStatsDBOKills$PlayerSuicideLogTable PositionX = new SFStatsDBOKills$PlayerSuicideLogTable("PositionX", 4);
    public static final /* enum */ SFStatsDBOKills$PlayerSuicideLogTable PositionY = new SFStatsDBOKills$PlayerSuicideLogTable("PositionY", 5);
    public static final /* enum */ SFStatsDBOKills$PlayerSuicideLogTable PositionZ = new SFStatsDBOKills$PlayerSuicideLogTable("PositionZ", 6);
    public static final /* enum */ SFStatsDBOKills$PlayerSuicideLogTable Counter = new SFStatsDBOKills$PlayerSuicideLogTable("Counter", 7);
    public static final /* enum */ SFStatsDBOKills$PlayerSuicideLogTable TileID = new SFStatsDBOKills$PlayerSuicideLogTable("TileID", 8);
    private static final /* synthetic */ SFStatsDBOKills$PlayerSuicideLogTable[] aaud;

    public static SFStatsDBOKills$PlayerSuicideLogTable[] values() {
        return (SFStatsDBOKills$PlayerSuicideLogTable[])aaud.clone();
    }

    public static SFStatsDBOKills$PlayerSuicideLogTable valueOf(String string) {
        return Enum.valueOf(SFStatsDBOKills$PlayerSuicideLogTable.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStatsDBOKills$PlayerSuicideLogTable() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFStatsDBOKills$PlayerSuicideLogTable[] khp() {
        return new SFStatsDBOKills$PlayerSuicideLogTable[]{GameID, WorldID, CharacterID, TimeStamp, PositionX, PositionY, PositionZ, Counter, TileID};
    }

    static {
        aaud = SFStatsDBOKills$PlayerSuicideLogTable.khp();
    }
}

