// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist;

public enum SFPersistenceStartupPhase {
    STARTUP_PHASE_INITIALIZE,
    STARTUP_PHASE_RETRIEVE_GUID_RANGES_GLD,
    STARTUP_PHASE_LOAD_ALL_PSO,
    STARTUP_PHASE_LOAD_ALL_CLANS,
    STARTUP_PHASE_LOAD_ALL_CLAN_COMPONENTS,
    STARTUP_PHASE_LOAD_ALL_CITIES,
    STARTUP_PHASE_LOAD_ALL_CLAN_CONQUESTS,
    STARTUP_PHASE_LOAD_LOCALSTORAGE,
    STARTUP_PHASE_LOAD_VILLAGES,
    STARTUP_PHASE_LOAD_FORTRESS,
    STARTUP_PHASE_LOAD_SPAWNABLE,
    STARTUP_PHASE_POST_INIT,
    STARTUP_PHASE_FINALIZE;

    public static final SFPersistenceStartupPhase[] VALUES;

    static {
        VALUES = SFPersistenceStartupPhase.values();
    }
}

