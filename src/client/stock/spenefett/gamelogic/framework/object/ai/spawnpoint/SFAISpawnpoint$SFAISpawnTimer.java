// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

final class SFAISpawnpoint$SFAISpawnTimer
extends Enum {
    public static final /* enum */ SFAISpawnpoint$SFAISpawnTimer GLOBAL_SPECIAL_DELAY = new SFAISpawnpoint$SFAISpawnTimer("GLOBAL_SPECIAL_DELAY", 0);
    public static final /* enum */ SFAISpawnpoint$SFAISpawnTimer UPDATE_SPAWN = new SFAISpawnpoint$SFAISpawnTimer("UPDATE_SPAWN", 1);
    private static final /* synthetic */ SFAISpawnpoint$SFAISpawnTimer[] iyk;

    public static SFAISpawnpoint$SFAISpawnTimer[] values() {
        return (SFAISpawnpoint$SFAISpawnTimer[])iyk.clone();
    }

    public static SFAISpawnpoint$SFAISpawnTimer valueOf(String string) {
        return Enum.valueOf(SFAISpawnpoint$SFAISpawnTimer.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAISpawnpoint$SFAISpawnTimer() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAISpawnpoint$SFAISpawnTimer[] dkf() {
        return new SFAISpawnpoint$SFAISpawnTimer[]{GLOBAL_SPECIAL_DELAY, UPDATE_SPAWN};
    }

    static {
        iyk = SFAISpawnpoint$SFAISpawnTimer.dkf();
    }
}

