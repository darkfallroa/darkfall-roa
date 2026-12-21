// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist;

public enum SFPersistenceSaveAllPhase {
    SAVEALL_PHASE_INITIALIZE,
    SAVEALL_PHASE_PSO,
    SAVEALL_PHASE_CLAN,
    SAVEALL_PHASE_CITY,
    SAVEALL_PHASE_PLAYER_VILLAGE,
    SAVEALL_PHASE_FORTRESS,
    SAVEALL_PHASE_SPAWNABLE,
    SAVEALL_PHASE_GLOBALLOOT,
    SAVEALL_PHASE_FINALIZE;

    public static final SFPersistenceSaveAllPhase[] VALUES;

    static {
        VALUES = SFPersistenceSaveAllPhase.values();
    }
}

