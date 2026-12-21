// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist.workers.combined;

final class SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage
extends Enum {
    public static final /* enum */ SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage INIT = new SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage("INIT", 0);
    public static final /* enum */ SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage READ_SQL_DATA = new SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage("READ_SQL_DATA", 1);
    public static final /* enum */ SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage CREATE_CHARACTER_IN_DB = new SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage("CREATE_CHARACTER_IN_DB", 2);
    public static final /* enum */ SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage STORE_PERSISTENT_DATA = new SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage("STORE_PERSISTENT_DATA", 3);
    public static final /* enum */ SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage STORE_MEDITATION = new SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage("STORE_MEDITATION", 4);
    public static final /* enum */ SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage RESTORE_HISTORIC_DATA = new SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage("RESTORE_HISTORIC_DATA", 5);
    public static final /* enum */ SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage LOAD_PSO = new SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage("LOAD_PSO", 6);
    public static final /* enum */ SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage UPDATE_SQL_DATA = new SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage("UPDATE_SQL_DATA", 7);
    public static final /* enum */ SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage CLEANUP = new SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage("CLEANUP", 8);
    private static final /* synthetic */ SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage[] fod;

    public static SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage[] values() {
        return (SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage[])fod.clone();
    }

    public static SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage valueOf(String string) {
        return Enum.valueOf(SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage[] bqb() {
        return new SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage[]{INIT, READ_SQL_DATA, CREATE_CHARACTER_IN_DB, STORE_PERSISTENT_DATA, STORE_MEDITATION, RESTORE_HISTORIC_DATA, LOAD_PSO, UPDATE_SQL_DATA, CLEANUP};
    }

    static {
        fod = SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.bqb();
    }
}

