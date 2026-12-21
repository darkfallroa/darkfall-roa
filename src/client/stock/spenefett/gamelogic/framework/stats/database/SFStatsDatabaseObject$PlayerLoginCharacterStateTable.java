// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.database;

public final class SFStatsDatabaseObject$PlayerLoginCharacterStateTable
extends Enum {
    public static final /* enum */ SFStatsDatabaseObject$PlayerLoginCharacterStateTable GameID = new SFStatsDatabaseObject$PlayerLoginCharacterStateTable("GameID", 0);
    public static final /* enum */ SFStatsDatabaseObject$PlayerLoginCharacterStateTable WorldID = new SFStatsDatabaseObject$PlayerLoginCharacterStateTable("WorldID", 1);
    public static final /* enum */ SFStatsDatabaseObject$PlayerLoginCharacterStateTable CharacterID = new SFStatsDatabaseObject$PlayerLoginCharacterStateTable("CharacterID", 2);
    public static final /* enum */ SFStatsDatabaseObject$PlayerLoginCharacterStateTable State = new SFStatsDatabaseObject$PlayerLoginCharacterStateTable("State", 3);
    public static final /* enum */ SFStatsDatabaseObject$PlayerLoginCharacterStateTable Time_Change_State = new SFStatsDatabaseObject$PlayerLoginCharacterStateTable("Time_Change_State", 4);
    private static final /* synthetic */ SFStatsDatabaseObject$PlayerLoginCharacterStateTable[] aatq;

    public static SFStatsDatabaseObject$PlayerLoginCharacterStateTable[] values() {
        return (SFStatsDatabaseObject$PlayerLoginCharacterStateTable[])aatq.clone();
    }

    public static SFStatsDatabaseObject$PlayerLoginCharacterStateTable valueOf(String string) {
        return Enum.valueOf(SFStatsDatabaseObject$PlayerLoginCharacterStateTable.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStatsDatabaseObject$PlayerLoginCharacterStateTable() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFStatsDatabaseObject$PlayerLoginCharacterStateTable[] khe() {
        return new SFStatsDatabaseObject$PlayerLoginCharacterStateTable[]{GameID, WorldID, CharacterID, State, Time_Change_State};
    }

    static {
        aatq = SFStatsDatabaseObject$PlayerLoginCharacterStateTable.khe();
    }
}

