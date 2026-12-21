// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.ai_tools;

public final class SFSpawnpointDistributionWorker$SFAIDistributionServers
extends Enum {
    public static final /* enum */ SFSpawnpointDistributionWorker$SFAIDistributionServers EU1 = new SFSpawnpointDistributionWorker$SFAIDistributionServers("EU1", 0);
    public static final /* enum */ SFSpawnpointDistributionWorker$SFAIDistributionServers INTERNAL = new SFSpawnpointDistributionWorker$SFAIDistributionServers("INTERNAL", 1);
    public static final /* enum */ SFSpawnpointDistributionWorker$SFAIDistributionServers US1 = new SFSpawnpointDistributionWorker$SFAIDistributionServers("US1", 2);
    private static final /* synthetic */ SFSpawnpointDistributionWorker$SFAIDistributionServers[] icc;

    public static SFSpawnpointDistributionWorker$SFAIDistributionServers[] values() {
        return (SFSpawnpointDistributionWorker$SFAIDistributionServers[])icc.clone();
    }

    public static SFSpawnpointDistributionWorker$SFAIDistributionServers valueOf(String string) {
        return Enum.valueOf(SFSpawnpointDistributionWorker$SFAIDistributionServers.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSpawnpointDistributionWorker$SFAIDistributionServers() {
        void var2_-1;
        void var1_-1;
    }

    public String toString() {
        return this.name().toLowerCase();
    }

    private static /* synthetic */ SFSpawnpointDistributionWorker$SFAIDistributionServers[] cqg() {
        return new SFSpawnpointDistributionWorker$SFAIDistributionServers[]{EU1, INTERNAL, US1};
    }

    static {
        icc = SFSpawnpointDistributionWorker$SFAIDistributionServers.cqg();
    }
}

