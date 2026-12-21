// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

class aoh {
    static final /* synthetic */ int[] fqs;

    static {
        fqs = new int[SFPersistenceWorkerType.values().length];
        try {
            aoh.fqs[SFPersistenceWorkerType.EXPIRE_ALL_CHARACTERS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aoh.fqs[SFPersistenceWorkerType.EXPORT_ALL_CHARACTERS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aoh.fqs[SFPersistenceWorkerType.RESTORE_ALL_CHARACTERS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aoh.fqs[SFPersistenceWorkerType.IMPORT_ALL_CHARACTERS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aoh.fqs[SFPersistenceWorkerType.MEDITATION_SCAN.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aoh.fqs[SFPersistenceWorkerType.MICROTRANSACION_SCAN.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aoh.fqs[SFPersistenceWorkerType.ANNOUNCEMENT_SCAN.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

