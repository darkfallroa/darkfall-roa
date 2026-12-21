// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

public final class SFAILinkedSpawnpointsGroup$InoperativeReason
extends Enum {
    public static final /* enum */ SFAILinkedSpawnpointsGroup$InoperativeReason INVALID = new SFAILinkedSpawnpointsGroup$InoperativeReason("INVALID", 0);
    public static final /* enum */ SFAILinkedSpawnpointsGroup$InoperativeReason NOPLAYERS = new SFAILinkedSpawnpointsGroup$InoperativeReason("NOPLAYERS", 1);
    public static final /* enum */ SFAILinkedSpawnpointsGroup$InoperativeReason NOSPAWNS = new SFAILinkedSpawnpointsGroup$InoperativeReason("NOSPAWNS", 2);
    public static final /* enum */ SFAILinkedSpawnpointsGroup$InoperativeReason DEFAULT = new SFAILinkedSpawnpointsGroup$InoperativeReason("DEFAULT", 3);
    public static final /* enum */ SFAILinkedSpawnpointsGroup$InoperativeReason GAMELOGIC_PROBLEM = new SFAILinkedSpawnpointsGroup$InoperativeReason("GAMELOGIC_PROBLEM", 4);
    public static final /* enum */ SFAILinkedSpawnpointsGroup$InoperativeReason CHAMPION_STAGE_FAILED = new SFAILinkedSpawnpointsGroup$InoperativeReason("CHAMPION_STAGE_FAILED", 5);
    public static final /* enum */ SFAILinkedSpawnpointsGroup$InoperativeReason CHAMPION_STAGE_PASSED = new SFAILinkedSpawnpointsGroup$InoperativeReason("CHAMPION_STAGE_PASSED", 6);
    private static final /* synthetic */ SFAILinkedSpawnpointsGroup$InoperativeReason[] ium;

    public static SFAILinkedSpawnpointsGroup$InoperativeReason[] values() {
        return (SFAILinkedSpawnpointsGroup$InoperativeReason[])ium.clone();
    }

    public static SFAILinkedSpawnpointsGroup$InoperativeReason valueOf(String string) {
        return Enum.valueOf(SFAILinkedSpawnpointsGroup$InoperativeReason.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAILinkedSpawnpointsGroup$InoperativeReason() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAILinkedSpawnpointsGroup$InoperativeReason[] dhr() {
        return new SFAILinkedSpawnpointsGroup$InoperativeReason[]{INVALID, NOPLAYERS, NOSPAWNS, DEFAULT, GAMELOGIC_PROBLEM, CHAMPION_STAGE_FAILED, CHAMPION_STAGE_PASSED};
    }

    static {
        ium = SFAILinkedSpawnpointsGroup$InoperativeReason.dhr();
    }
}

