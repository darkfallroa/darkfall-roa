// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

public final class SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter
extends Enum {
    public static final /* enum */ SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter COUNT_DOWN = new SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter("COUNT_DOWN", 0);
    public static final /* enum */ SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter COUNT_UP = new SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter("COUNT_UP", 1);
    private static final /* synthetic */ SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter[] iyp;

    public static SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter[] values() {
        return (SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter[])iyp.clone();
    }

    public static SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter valueOf(String string) {
        return Enum.valueOf(SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter[] dkj() {
        return new SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter[]{COUNT_DOWN, COUNT_UP};
    }

    static {
        iyp = SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter.dkj();
    }
}

