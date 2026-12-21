// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStartupPhase;

class ckr {
    static final /* synthetic */ int[] dHP;

    static {
        dHP = new int[SFPersistenceStartupPhase.values().length];
        try {
            ckr.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_INITIALIZE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckr.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_RETRIEVE_GUID_RANGES_GLD.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckr.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_ALL_PSO.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckr.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_ALL_CLANS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckr.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_ALL_CLAN_COMPONENTS.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckr.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_ALL_CITIES.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckr.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_ALL_CLAN_CONQUESTS.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckr.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_LOCALSTORAGE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckr.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_VILLAGES.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckr.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_FORTRESS.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckr.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_LOAD_SPAWNABLE.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckr.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_POST_INIT.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ckr.dHP[SFPersistenceStartupPhase.STARTUP_PHASE_FINALIZE.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

