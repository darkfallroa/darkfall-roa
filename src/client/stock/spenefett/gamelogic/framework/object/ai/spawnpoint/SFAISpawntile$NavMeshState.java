// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

public final class SFAISpawntile$NavMeshState
extends Enum {
    public static final /* enum */ SFAISpawntile$NavMeshState INIT = new SFAISpawntile$NavMeshState("INIT", 0);
    public static final /* enum */ SFAISpawntile$NavMeshState READY = new SFAISpawntile$NavMeshState("READY", 1);
    public static final /* enum */ SFAISpawntile$NavMeshState NOT_AVAILABLE = new SFAISpawntile$NavMeshState("NOT_AVAILABLE", 2);
    public static final /* enum */ SFAISpawntile$NavMeshState REQUEST_LOAD = new SFAISpawntile$NavMeshState("REQUEST_LOAD", 3);
    public static final /* enum */ SFAISpawntile$NavMeshState REQUEST_INIT_POS = new SFAISpawntile$NavMeshState("REQUEST_INIT_POS", 4);
    private static final /* synthetic */ SFAISpawntile$NavMeshState[] izi;

    public static SFAISpawntile$NavMeshState[] values() {
        return (SFAISpawntile$NavMeshState[])izi.clone();
    }

    public static SFAISpawntile$NavMeshState valueOf(String string) {
        return Enum.valueOf(SFAISpawntile$NavMeshState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAISpawntile$NavMeshState() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAISpawntile$NavMeshState[] dkm() {
        return new SFAISpawntile$NavMeshState[]{INIT, READY, NOT_AVAILABLE, REQUEST_LOAD, REQUEST_INIT_POS};
    }

    static {
        izi = SFAISpawntile$NavMeshState.dkm();
    }
}

