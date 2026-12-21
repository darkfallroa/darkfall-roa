// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.persist;

public final class SFPersistenceStartupPhase
extends Enum {
    public static final /* enum */ SFPersistenceStartupPhase STARTUP_PHASE_INITIALIZE = new SFPersistenceStartupPhase("STARTUP_PHASE_INITIALIZE", 0);
    public static final /* enum */ SFPersistenceStartupPhase STARTUP_PHASE_RETRIEVE_GUID_RANGES_GLD = new SFPersistenceStartupPhase("STARTUP_PHASE_RETRIEVE_GUID_RANGES_GLD", 1);
    public static final /* enum */ SFPersistenceStartupPhase STARTUP_PHASE_LOAD_ALL_PSO = new SFPersistenceStartupPhase("STARTUP_PHASE_LOAD_ALL_PSO", 2);
    public static final /* enum */ SFPersistenceStartupPhase STARTUP_PHASE_LOAD_ALL_CLANS = new SFPersistenceStartupPhase("STARTUP_PHASE_LOAD_ALL_CLANS", 3);
    public static final /* enum */ SFPersistenceStartupPhase STARTUP_PHASE_LOAD_ALL_CLAN_COMPONENTS = new SFPersistenceStartupPhase("STARTUP_PHASE_LOAD_ALL_CLAN_COMPONENTS", 4);
    public static final /* enum */ SFPersistenceStartupPhase STARTUP_PHASE_LOAD_ALL_CITIES = new SFPersistenceStartupPhase("STARTUP_PHASE_LOAD_ALL_CITIES", 5);
    public static final /* enum */ SFPersistenceStartupPhase STARTUP_PHASE_LOAD_ALL_CLAN_CONQUESTS = new SFPersistenceStartupPhase("STARTUP_PHASE_LOAD_ALL_CLAN_CONQUESTS", 6);
    public static final /* enum */ SFPersistenceStartupPhase STARTUP_PHASE_LOAD_ALL_ALLIANCES = new SFPersistenceStartupPhase("STARTUP_PHASE_LOAD_ALL_ALLIANCES", 7);
    public static final /* enum */ SFPersistenceStartupPhase STARTUP_PHASE_LOAD_LOCALSTORAGE = new SFPersistenceStartupPhase("STARTUP_PHASE_LOAD_LOCALSTORAGE", 8);
    public static final /* enum */ SFPersistenceStartupPhase STARTUP_PHASE_LOAD_VILLAGES = new SFPersistenceStartupPhase("STARTUP_PHASE_LOAD_VILLAGES", 9);
    public static final /* enum */ SFPersistenceStartupPhase STARTUP_PHASE_LOAD_FORTRESS = new SFPersistenceStartupPhase("STARTUP_PHASE_LOAD_FORTRESS", 10);
    public static final /* enum */ SFPersistenceStartupPhase STARTUP_PHASE_LOAD_SPAWNABLE = new SFPersistenceStartupPhase("STARTUP_PHASE_LOAD_SPAWNABLE", 11);
    public static final /* enum */ SFPersistenceStartupPhase STARTUP_PHASE_LOAD_OBELISKS = new SFPersistenceStartupPhase("STARTUP_PHASE_LOAD_OBELISKS", 12);
    public static final /* enum */ SFPersistenceStartupPhase STARTUP_PHASE_POST_INIT = new SFPersistenceStartupPhase("STARTUP_PHASE_POST_INIT", 13);
    public static final /* enum */ SFPersistenceStartupPhase STARTUP_PHASE_FINALIZE = new SFPersistenceStartupPhase("STARTUP_PHASE_FINALIZE", 14);
    public static final SFPersistenceStartupPhase[] VALUES;
    private static final /* synthetic */ SFPersistenceStartupPhase[] ffo;

    public static SFPersistenceStartupPhase[] values() {
        return (SFPersistenceStartupPhase[])ffo.clone();
    }

    public static SFPersistenceStartupPhase valueOf(String string) {
        return Enum.valueOf(SFPersistenceStartupPhase.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPersistenceStartupPhase() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFPersistenceStartupPhase[] blz() {
        return new SFPersistenceStartupPhase[]{STARTUP_PHASE_INITIALIZE, STARTUP_PHASE_RETRIEVE_GUID_RANGES_GLD, STARTUP_PHASE_LOAD_ALL_PSO, STARTUP_PHASE_LOAD_ALL_CLANS, STARTUP_PHASE_LOAD_ALL_CLAN_COMPONENTS, STARTUP_PHASE_LOAD_ALL_CITIES, STARTUP_PHASE_LOAD_ALL_CLAN_CONQUESTS, STARTUP_PHASE_LOAD_ALL_ALLIANCES, STARTUP_PHASE_LOAD_LOCALSTORAGE, STARTUP_PHASE_LOAD_VILLAGES, STARTUP_PHASE_LOAD_FORTRESS, STARTUP_PHASE_LOAD_SPAWNABLE, STARTUP_PHASE_LOAD_OBELISKS, STARTUP_PHASE_POST_INIT, STARTUP_PHASE_FINALIZE};
    }

    static {
        ffo = SFPersistenceStartupPhase.blz();
        VALUES = SFPersistenceStartupPhase.values();
    }
}

