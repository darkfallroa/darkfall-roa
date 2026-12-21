// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.tactics;

public final class SFAIDiggerIdleTactic$SFAITeleportState
extends Enum {
    public static final /* enum */ SFAIDiggerIdleTactic$SFAITeleportState READY = new SFAIDiggerIdleTactic$SFAITeleportState("READY", 0);
    public static final /* enum */ SFAIDiggerIdleTactic$SFAITeleportState WAITING = new SFAIDiggerIdleTactic$SFAITeleportState("WAITING", 1);
    public static final /* enum */ SFAIDiggerIdleTactic$SFAITeleportState COMPLETED = new SFAIDiggerIdleTactic$SFAITeleportState("COMPLETED", 2);
    private static final /* synthetic */ SFAIDiggerIdleTactic$SFAITeleportState[] ira;

    public static SFAIDiggerIdleTactic$SFAITeleportState[] values() {
        return (SFAIDiggerIdleTactic$SFAITeleportState[])ira.clone();
    }

    public static SFAIDiggerIdleTactic$SFAITeleportState valueOf(String string) {
        return Enum.valueOf(SFAIDiggerIdleTactic$SFAITeleportState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIDiggerIdleTactic$SFAITeleportState() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIDiggerIdleTactic$SFAITeleportState[] dec() {
        return new SFAIDiggerIdleTactic$SFAITeleportState[]{READY, WAITING, COMPLETED};
    }

    static {
        ira = SFAIDiggerIdleTactic$SFAITeleportState.dec();
    }
}

