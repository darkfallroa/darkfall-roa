// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist.workers.combined;

public enum SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage {
    RESERVE_HISTORIC_ID,
    CREATE_SQL_DATA,
    STORE_SQL_DATA,
    CLEANUP_PSO,
    CLEANUP_DATABASE,
    REMOVE_PERSISTENT_OBJECTS;

}

