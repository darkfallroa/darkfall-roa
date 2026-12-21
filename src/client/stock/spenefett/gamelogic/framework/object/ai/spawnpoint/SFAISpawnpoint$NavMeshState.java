// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

public final class SFAISpawnpoint$NavMeshState
extends Enum {
    public static final /* enum */ SFAISpawnpoint$NavMeshState AWAITING_CREATION = new SFAISpawnpoint$NavMeshState("AWAITING_CREATION", 0);
    public static final /* enum */ SFAISpawnpoint$NavMeshState LOADED = new SFAISpawnpoint$NavMeshState("LOADED", 1);
    public static final /* enum */ SFAISpawnpoint$NavMeshState LOADING = new SFAISpawnpoint$NavMeshState("LOADING", 2);
    public static final /* enum */ SFAISpawnpoint$NavMeshState LOCK_AND_LOAD = new SFAISpawnpoint$NavMeshState("LOCK_AND_LOAD", 3);
    public static final /* enum */ SFAISpawnpoint$NavMeshState MISSING = new SFAISpawnpoint$NavMeshState("MISSING", 4);
    public static final /* enum */ SFAISpawnpoint$NavMeshState NOT_AVAILABLE = new SFAISpawnpoint$NavMeshState("NOT_AVAILABLE", 5);
    public static final /* enum */ SFAISpawnpoint$NavMeshState REQUEST_LOAD = new SFAISpawnpoint$NavMeshState("REQUEST_LOAD", 6);
    public static final /* enum */ SFAISpawnpoint$NavMeshState UNLOADED = new SFAISpawnpoint$NavMeshState("UNLOADED", 7);
    private static final /* synthetic */ SFAISpawnpoint$NavMeshState[] ixb;

    public static SFAISpawnpoint$NavMeshState[] values() {
        return (SFAISpawnpoint$NavMeshState[])ixb.clone();
    }

    public static SFAISpawnpoint$NavMeshState valueOf(String string) {
        return Enum.valueOf(SFAISpawnpoint$NavMeshState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAISpawnpoint$NavMeshState() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAISpawnpoint$NavMeshState[] dka() {
        return new SFAISpawnpoint$NavMeshState[]{AWAITING_CREATION, LOADED, LOADING, LOCK_AND_LOAD, MISSING, NOT_AVAILABLE, REQUEST_LOAD, UNLOADED};
    }

    static {
        ixb = SFAISpawnpoint$NavMeshState.dka();
    }
}

