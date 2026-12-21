// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceSaveAllPhase;

class aom {
    static final /* synthetic */ int[] frv;

    static {
        frv = new int[SFPersistenceSaveAllPhase.values().length];
        try {
            aom.frv[SFPersistenceSaveAllPhase.SAVEALL_PHASE_INITIALIZE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aom.frv[SFPersistenceSaveAllPhase.SAVEALL_PHASE_PSO.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aom.frv[SFPersistenceSaveAllPhase.SAVEALL_PHASE_CLAN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aom.frv[SFPersistenceSaveAllPhase.SAVEALL_PHASE_CITY.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aom.frv[SFPersistenceSaveAllPhase.SAVEALL_PHASE_PLAYER_VILLAGE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aom.frv[SFPersistenceSaveAllPhase.SAVEALL_PHASE_FORTRESS.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aom.frv[SFPersistenceSaveAllPhase.SAVEALL_PHASE_SPAWNABLE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aom.frv[SFPersistenceSaveAllPhase.SAVEALL_PHASE_FINALIZE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

