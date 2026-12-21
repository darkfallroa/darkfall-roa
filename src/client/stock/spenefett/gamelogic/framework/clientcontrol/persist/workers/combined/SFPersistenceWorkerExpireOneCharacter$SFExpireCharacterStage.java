// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist.workers.combined;

final class SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage
extends Enum {
    public static final /* enum */ SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage LOAD_PSO = new SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage("LOAD_PSO", 0);
    public static final /* enum */ SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage RESERVE_HISTORIC_ID = new SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage("RESERVE_HISTORIC_ID", 1);
    public static final /* enum */ SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage CREATE_SQL_DATA = new SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage("CREATE_SQL_DATA", 2);
    public static final /* enum */ SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage STORE_SQL_DATA = new SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage("STORE_SQL_DATA", 3);
    public static final /* enum */ SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage CLEANUP_PSO = new SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage("CLEANUP_PSO", 4);
    public static final /* enum */ SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage CLEANUP_DATABASE = new SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage("CLEANUP_DATABASE", 5);
    public static final /* enum */ SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage REMOVE_PERSISTENT_OBJECTS = new SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage("REMOVE_PERSISTENT_OBJECTS", 6);
    private static final /* synthetic */ SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage[] fjx;

    public static SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage[] values() {
        return (SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage[])fjx.clone();
    }

    public static SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage valueOf(String string) {
        return Enum.valueOf(SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage[] bnz() {
        return new SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage[]{LOAD_PSO, RESERVE_HISTORIC_ID, CREATE_SQL_DATA, STORE_SQL_DATA, CLEANUP_PSO, CLEANUP_DATABASE, REMOVE_PERSISTENT_OBJECTS};
    }

    static {
        fjx = SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.bnz();
    }
}

