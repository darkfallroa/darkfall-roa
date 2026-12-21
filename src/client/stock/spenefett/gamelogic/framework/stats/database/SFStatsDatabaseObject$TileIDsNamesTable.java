// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.database;

public final class SFStatsDatabaseObject$TileIDsNamesTable
extends Enum {
    public static final /* enum */ SFStatsDatabaseObject$TileIDsNamesTable TileID = new SFStatsDatabaseObject$TileIDsNamesTable("TileID", 0);
    public static final /* enum */ SFStatsDatabaseObject$TileIDsNamesTable TileName = new SFStatsDatabaseObject$TileIDsNamesTable("TileName", 1);
    private static final /* synthetic */ SFStatsDatabaseObject$TileIDsNamesTable[] aatr;

    public static SFStatsDatabaseObject$TileIDsNamesTable[] values() {
        return (SFStatsDatabaseObject$TileIDsNamesTable[])aatr.clone();
    }

    public static SFStatsDatabaseObject$TileIDsNamesTable valueOf(String string) {
        return Enum.valueOf(SFStatsDatabaseObject$TileIDsNamesTable.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStatsDatabaseObject$TileIDsNamesTable() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFStatsDatabaseObject$TileIDsNamesTable[] khf() {
        return new SFStatsDatabaseObject$TileIDsNamesTable[]{TileID, TileName};
    }

    static {
        aatr = SFStatsDatabaseObject$TileIDsNamesTable.khf();
    }
}

