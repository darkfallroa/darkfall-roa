// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage;

class lal {
    static final /* synthetic */ int[] kTc;

    static {
        kTc = new int[SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.values().length];
        try {
            lal.kTc[SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.CREATE_SQL_DATA.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lal.kTc[SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.STORE_SQL_DATA.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lal.kTc[SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.CLEANUP_DATABASE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lal.kTc[SFPersistenceWorkerExpireOneCharacter$SFExpireCharacterStage.REMOVE_PERSISTENT_OBJECTS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

