// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist.workers.combined;

final class SFPersistenceWorkerNewCharacter$NewCharacterStage
extends Enum {
    public static final /* enum */ SFPersistenceWorkerNewCharacter$NewCharacterStage STAGE_COUNT_CHARACTERS_FIRST = new SFPersistenceWorkerNewCharacter$NewCharacterStage("STAGE_COUNT_CHARACTERS_FIRST", 0);
    public static final /* enum */ SFPersistenceWorkerNewCharacter$NewCharacterStage STAGE_CREATE_CHARACTER_IN_DB = new SFPersistenceWorkerNewCharacter$NewCharacterStage("STAGE_CREATE_CHARACTER_IN_DB", 1);
    public static final /* enum */ SFPersistenceWorkerNewCharacter$NewCharacterStage STAGE_COUNT_CHARACTERS_SECOND = new SFPersistenceWorkerNewCharacter$NewCharacterStage("STAGE_COUNT_CHARACTERS_SECOND", 2);
    public static final /* enum */ SFPersistenceWorkerNewCharacter$NewCharacterStage STAGE_CREATE_PERSISTENT_OBJECTS = new SFPersistenceWorkerNewCharacter$NewCharacterStage("STAGE_CREATE_PERSISTENT_OBJECTS", 3);
    public static final /* enum */ SFPersistenceWorkerNewCharacter$NewCharacterStage STAGE_UPDATE_PLAYER_INFO = new SFPersistenceWorkerNewCharacter$NewCharacterStage("STAGE_UPDATE_PLAYER_INFO", 4);
    public static final /* enum */ SFPersistenceWorkerNewCharacter$NewCharacterStage STAGE_LOAD_PSO = new SFPersistenceWorkerNewCharacter$NewCharacterStage("STAGE_LOAD_PSO", 5);
    public static final /* enum */ SFPersistenceWorkerNewCharacter$NewCharacterStage STAGE_CLEANUP = new SFPersistenceWorkerNewCharacter$NewCharacterStage("STAGE_CLEANUP", 6);
    private static final /* synthetic */ SFPersistenceWorkerNewCharacter$NewCharacterStage[] fno;

    public static SFPersistenceWorkerNewCharacter$NewCharacterStage[] values() {
        return (SFPersistenceWorkerNewCharacter$NewCharacterStage[])fno.clone();
    }

    public static SFPersistenceWorkerNewCharacter$NewCharacterStage valueOf(String string) {
        return Enum.valueOf(SFPersistenceWorkerNewCharacter$NewCharacterStage.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPersistenceWorkerNewCharacter$NewCharacterStage() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFPersistenceWorkerNewCharacter$NewCharacterStage[] bpe() {
        return new SFPersistenceWorkerNewCharacter$NewCharacterStage[]{STAGE_COUNT_CHARACTERS_FIRST, STAGE_CREATE_CHARACTER_IN_DB, STAGE_COUNT_CHARACTERS_SECOND, STAGE_CREATE_PERSISTENT_OBJECTS, STAGE_UPDATE_PLAYER_INFO, STAGE_LOAD_PSO, STAGE_CLEANUP};
    }

    static {
        fno = SFPersistenceWorkerNewCharacter$NewCharacterStage.bpe();
    }
}

