// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist;

public final class SFPersistenceSaveAllPhase
extends Enum {
    public static final /* enum */ SFPersistenceSaveAllPhase SAVEALL_PHASE_INITIALIZE = new SFPersistenceSaveAllPhase("SAVEALL_PHASE_INITIALIZE", 0);
    public static final /* enum */ SFPersistenceSaveAllPhase SAVEALL_PHASE_PSO = new SFPersistenceSaveAllPhase("SAVEALL_PHASE_PSO", 1);
    public static final /* enum */ SFPersistenceSaveAllPhase SAVEALL_PHASE_CLAN = new SFPersistenceSaveAllPhase("SAVEALL_PHASE_CLAN", 2);
    public static final /* enum */ SFPersistenceSaveAllPhase SAVEALL_PHASE_CITY = new SFPersistenceSaveAllPhase("SAVEALL_PHASE_CITY", 3);
    public static final /* enum */ SFPersistenceSaveAllPhase SAVEALL_PHASE_PLAYER_VILLAGE = new SFPersistenceSaveAllPhase("SAVEALL_PHASE_PLAYER_VILLAGE", 4);
    public static final /* enum */ SFPersistenceSaveAllPhase SAVEALL_PHASE_FORTRESS = new SFPersistenceSaveAllPhase("SAVEALL_PHASE_FORTRESS", 5);
    public static final /* enum */ SFPersistenceSaveAllPhase SAVEALL_PHASE_SPAWNABLE = new SFPersistenceSaveAllPhase("SAVEALL_PHASE_SPAWNABLE", 6);
    public static final /* enum */ SFPersistenceSaveAllPhase SAVEALL_PHASE_GLOBALLOOT = new SFPersistenceSaveAllPhase("SAVEALL_PHASE_GLOBALLOOT", 7);
    public static final /* enum */ SFPersistenceSaveAllPhase SAVEALL_PHASE_OBELISKS = new SFPersistenceSaveAllPhase("SAVEALL_PHASE_OBELISKS", 8);
    public static final /* enum */ SFPersistenceSaveAllPhase SAVEALL_PHASE_FINALIZE = new SFPersistenceSaveAllPhase("SAVEALL_PHASE_FINALIZE", 9);
    public static final SFPersistenceSaveAllPhase[] VALUES;
    private static final /* synthetic */ SFPersistenceSaveAllPhase[] ffn;

    public static SFPersistenceSaveAllPhase[] values() {
        return (SFPersistenceSaveAllPhase[])ffn.clone();
    }

    public static SFPersistenceSaveAllPhase valueOf(String string) {
        return Enum.valueOf(SFPersistenceSaveAllPhase.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPersistenceSaveAllPhase() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFPersistenceSaveAllPhase[] bly() {
        return new SFPersistenceSaveAllPhase[]{SAVEALL_PHASE_INITIALIZE, SAVEALL_PHASE_PSO, SAVEALL_PHASE_CLAN, SAVEALL_PHASE_CITY, SAVEALL_PHASE_PLAYER_VILLAGE, SAVEALL_PHASE_FORTRESS, SAVEALL_PHASE_SPAWNABLE, SAVEALL_PHASE_GLOBALLOOT, SAVEALL_PHASE_OBELISKS, SAVEALL_PHASE_FINALIZE};
    }

    static {
        ffn = SFPersistenceSaveAllPhase.bly();
        VALUES = SFPersistenceSaveAllPhase.values();
    }
}

