// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist.workers.combined;

final class SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode
extends Enum {
    public static final /* enum */ SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode MODE_RESTORE = new SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode("MODE_RESTORE", 0);
    public static final /* enum */ SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode MODE_IMPORT = new SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode("MODE_IMPORT", 1);
    private static final /* synthetic */ SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode[] foe;

    public static SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode[] values() {
        return (SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode[])foe.clone();
    }

    public static SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode valueOf(String string) {
        return Enum.valueOf(SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode[] bqc() {
        return new SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode[]{MODE_RESTORE, MODE_IMPORT};
    }

    static {
        foe = SFPersistenceWorkerRestoreOneCharacter$SFRestoreMode.bqc();
    }
}

