// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist.workers.managing;

final class SFPersistenceWorkerExportAllCharacters$ExportCharacterStage
extends Enum {
    public static final /* enum */ SFPersistenceWorkerExportAllCharacters$ExportCharacterStage STAGE_COLLECT = new SFPersistenceWorkerExportAllCharacters$ExportCharacterStage("STAGE_COLLECT", 0);
    public static final /* enum */ SFPersistenceWorkerExportAllCharacters$ExportCharacterStage STAGE_EXPORT = new SFPersistenceWorkerExportAllCharacters$ExportCharacterStage("STAGE_EXPORT", 1);
    private static final /* synthetic */ SFPersistenceWorkerExportAllCharacters$ExportCharacterStage[] fpu;

    public static SFPersistenceWorkerExportAllCharacters$ExportCharacterStage[] values() {
        return (SFPersistenceWorkerExportAllCharacters$ExportCharacterStage[])fpu.clone();
    }

    public static SFPersistenceWorkerExportAllCharacters$ExportCharacterStage valueOf(String string) {
        return Enum.valueOf(SFPersistenceWorkerExportAllCharacters$ExportCharacterStage.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPersistenceWorkerExportAllCharacters$ExportCharacterStage() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFPersistenceWorkerExportAllCharacters$ExportCharacterStage[] bqm() {
        return new SFPersistenceWorkerExportAllCharacters$ExportCharacterStage[]{STAGE_COLLECT, STAGE_EXPORT};
    }

    static {
        fpu = SFPersistenceWorkerExportAllCharacters$ExportCharacterStage.bqm();
    }
}

