// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage;

class hut {
    static final /* synthetic */ int[] iAl;

    static {
        iAl = new int[SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.values().length];
        try {
            hut.iAl[SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.READ_SQL_DATA.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hut.iAl[SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.CREATE_CHARACTER_IN_DB.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hut.iAl[SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.STORE_PERSISTENT_DATA.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hut.iAl[SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.STORE_MEDITATION.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hut.iAl[SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.RESTORE_HISTORIC_DATA.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hut.iAl[SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.LOAD_PSO.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hut.iAl[SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.UPDATE_SQL_DATA.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hut.iAl[SFPersistenceWorkerRestoreOneCharacter$SFRestoreCharacterStage.CLEANUP.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

