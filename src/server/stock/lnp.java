// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStartupPhase;

class lnp {
    static final /* synthetic */ int[] dHP;

    static {
        dHP = new int[SFPersistenceStartupPhase.values().length];
        try {
            lnp.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_INITIALIZE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lnp.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_ALL_PSO.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lnp.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_ALL_CLAN_CONQUESTS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lnp.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_SPAWNABLE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lnp.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_POST_INIT.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lnp.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_FINALIZE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

