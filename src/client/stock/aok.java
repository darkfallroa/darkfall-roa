// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStartupPhase;

class aok {
    static final /* synthetic */ int[] frk;

    static {
        frk = new int[SFPersistenceStartupPhase.values().length];
        try {
            aok.frk[SFPersistenceStartupPhase.STARTUP_PHASE_INITIALIZE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aok.frk[SFPersistenceStartupPhase.STARTUP_PHASE_RETRIEVE_GUID_RANGES_GLD.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aok.frk[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_ALL_PSO.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aok.frk[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_ALL_ALLIANCES.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aok.frk[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_ALL_CLANS.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aok.frk[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_ALL_CLAN_COMPONENTS.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aok.frk[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_ALL_CITIES.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aok.frk[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_ALL_CLAN_CONQUESTS.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aok.frk[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_LOCALSTORAGE.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aok.frk[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_VILLAGES.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aok.frk[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_FORTRESS.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aok.frk[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_SPAWNABLE.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aok.frk[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_OBELISKS.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aok.frk[SFPersistenceStartupPhase.STARTUP_PHASE_POST_INIT.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aok.frk[SFPersistenceStartupPhase.STARTUP_PHASE_FINALIZE.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

