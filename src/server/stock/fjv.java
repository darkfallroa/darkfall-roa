// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

class fjv {
    static final /* synthetic */ int[] gfH;

    static {
        gfH = new int[SFPersistenceWorkerType.values().length];
        try {
            fjv.gfH[SFPersistenceWorkerType.EXPIRE_ALL_CHARACTERS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fjv.gfH[SFPersistenceWorkerType.EXPORT_ALL_CHARACTERS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fjv.gfH[SFPersistenceWorkerType.RESTORE_ALL_CHARACTERS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fjv.gfH[SFPersistenceWorkerType.IMPORT_ALL_CHARACTERS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fjv.gfH[SFPersistenceWorkerType.MEDITATION_SCAN.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

