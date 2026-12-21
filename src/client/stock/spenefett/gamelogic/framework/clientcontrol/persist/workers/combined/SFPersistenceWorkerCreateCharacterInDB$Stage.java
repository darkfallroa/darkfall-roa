// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist.workers.combined;

final class SFPersistenceWorkerCreateCharacterInDB$Stage
extends Enum {
    public static final /* enum */ SFPersistenceWorkerCreateCharacterInDB$Stage STAGE_CHECK_FOR_EXISTING = new SFPersistenceWorkerCreateCharacterInDB$Stage("STAGE_CHECK_FOR_EXISTING", 0);
    public static final /* enum */ SFPersistenceWorkerCreateCharacterInDB$Stage STAGE_UPDATE_CHARACTER_STATE = new SFPersistenceWorkerCreateCharacterInDB$Stage("STAGE_UPDATE_CHARACTER_STATE", 1);
    public static final /* enum */ SFPersistenceWorkerCreateCharacterInDB$Stage STAGE_INSERT = new SFPersistenceWorkerCreateCharacterInDB$Stage("STAGE_INSERT", 2);
    public static final /* enum */ SFPersistenceWorkerCreateCharacterInDB$Stage STAGE_VERIFY_NO_DUPLICATES = new SFPersistenceWorkerCreateCharacterInDB$Stage("STAGE_VERIFY_NO_DUPLICATES", 3);
    public static final /* enum */ SFPersistenceWorkerCreateCharacterInDB$Stage STAGE_UPDATE_RESERVED_NAME = new SFPersistenceWorkerCreateCharacterInDB$Stage("STAGE_UPDATE_RESERVED_NAME", 4);
    public static final /* enum */ SFPersistenceWorkerCreateCharacterInDB$Stage STAGE_CLEANUP = new SFPersistenceWorkerCreateCharacterInDB$Stage("STAGE_CLEANUP", 5);
    private static final /* synthetic */ SFPersistenceWorkerCreateCharacterInDB$Stage[] fjj;

    public static SFPersistenceWorkerCreateCharacterInDB$Stage[] values() {
        return (SFPersistenceWorkerCreateCharacterInDB$Stage[])fjj.clone();
    }

    public static SFPersistenceWorkerCreateCharacterInDB$Stage valueOf(String string) {
        return Enum.valueOf(SFPersistenceWorkerCreateCharacterInDB$Stage.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPersistenceWorkerCreateCharacterInDB$Stage() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFPersistenceWorkerCreateCharacterInDB$Stage[] bnm() {
        return new SFPersistenceWorkerCreateCharacterInDB$Stage[]{STAGE_CHECK_FOR_EXISTING, STAGE_UPDATE_CHARACTER_STATE, STAGE_INSERT, STAGE_VERIFY_NO_DUPLICATES, STAGE_UPDATE_RESERVED_NAME, STAGE_CLEANUP};
    }

    static {
        fjj = SFPersistenceWorkerCreateCharacterInDB$Stage.bnm();
    }
}

