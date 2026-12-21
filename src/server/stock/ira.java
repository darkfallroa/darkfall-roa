// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.workers.managing.SFPersistenceWorkerExportAllCharacters$ExportCharacterStage;

class ira {
    static final /* synthetic */ int[] jeh;

    static {
        jeh = new int[SFPersistenceWorkerExportAllCharacters$ExportCharacterStage.values().length];
        try {
            ira.jeh[SFPersistenceWorkerExportAllCharacters$ExportCharacterStage.STAGE_COLLECT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ira.jeh[SFPersistenceWorkerExportAllCharacters$ExportCharacterStage.STAGE_EXPORT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

