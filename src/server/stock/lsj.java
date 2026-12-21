// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerNewCharacter$NewCharacterStage;

class lsj {
    static final /* synthetic */ int[] ltg;

    static {
        ltg = new int[SFPersistenceWorkerNewCharacter$NewCharacterStage.values().length];
        try {
            lsj.ltg[SFPersistenceWorkerNewCharacter$NewCharacterStage.STAGE_COUNT_CHARACTERS_FIRST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lsj.ltg[SFPersistenceWorkerNewCharacter$NewCharacterStage.STAGE_CREATE_CHARACTER_IN_DB.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lsj.ltg[SFPersistenceWorkerNewCharacter$NewCharacterStage.STAGE_COUNT_CHARACTERS_SECOND.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lsj.ltg[SFPersistenceWorkerNewCharacter$NewCharacterStage.STAGE_CREATE_PERSISTENT_OBJECTS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lsj.ltg[SFPersistenceWorkerNewCharacter$NewCharacterStage.STAGE_LOAD_PSO.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lsj.ltg[SFPersistenceWorkerNewCharacter$NewCharacterStage.STAGE_CLEANUP.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

