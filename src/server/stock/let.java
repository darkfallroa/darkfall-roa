// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.workers.combined.SFPersistenceWorkerCreateCharacterInDB$Stage;

class let {
    static final /* synthetic */ int[] kWn;

    static {
        kWn = new int[SFPersistenceWorkerCreateCharacterInDB$Stage.values().length];
        try {
            let.kWn[SFPersistenceWorkerCreateCharacterInDB$Stage.STAGE_CHECK_FOR_EXISTING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            let.kWn[SFPersistenceWorkerCreateCharacterInDB$Stage.STAGE_INSERT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            let.kWn[SFPersistenceWorkerCreateCharacterInDB$Stage.STAGE_VERIFY_NO_DUPLICATES.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            let.kWn[SFPersistenceWorkerCreateCharacterInDB$Stage.STAGE_CLEANUP.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

