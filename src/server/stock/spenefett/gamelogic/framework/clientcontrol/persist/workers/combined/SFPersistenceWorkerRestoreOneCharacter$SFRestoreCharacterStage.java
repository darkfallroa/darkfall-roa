// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist.workers.combined;

public enum SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage {
    INIT,
    READ_SQL_DATA,
    CREATE_CHARACTER_IN_DB,
    STORE_PERSISTENT_DATA,
    STORE_MEDITATION,
    RESTORE_HISTORIC_DATA,
    LOAD_PSO,
    UPDATE_SQL_DATA,
    CLEANUP;

}

