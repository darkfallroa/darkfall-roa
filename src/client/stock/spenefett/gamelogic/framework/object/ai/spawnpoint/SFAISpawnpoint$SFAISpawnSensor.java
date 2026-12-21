// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

public final class SFAISpawnpoint$SFAISpawnSensor
extends Enum {
    public static final /* enum */ SFAISpawnpoint$SFAISpawnSensor REGISTERED = new SFAISpawnpoint$SFAISpawnSensor("REGISTERED", 0);
    public static final /* enum */ SFAISpawnpoint$SFAISpawnSensor UNREGISTERED = new SFAISpawnpoint$SFAISpawnSensor("UNREGISTERED", 1);
    public static final /* enum */ SFAISpawnpoint$SFAISpawnSensor WAITING_REG = new SFAISpawnpoint$SFAISpawnSensor("WAITING_REG", 2);
    public static final /* enum */ SFAISpawnpoint$SFAISpawnSensor WAITING_UNREG = new SFAISpawnpoint$SFAISpawnSensor("WAITING_UNREG", 3);
    private static final /* synthetic */ SFAISpawnpoint$SFAISpawnSensor[] iyj;

    public static SFAISpawnpoint$SFAISpawnSensor[] values() {
        return (SFAISpawnpoint$SFAISpawnSensor[])iyj.clone();
    }

    public static SFAISpawnpoint$SFAISpawnSensor valueOf(String string) {
        return Enum.valueOf(SFAISpawnpoint$SFAISpawnSensor.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAISpawnpoint$SFAISpawnSensor() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAISpawnpoint$SFAISpawnSensor[] dke() {
        return new SFAISpawnpoint$SFAISpawnSensor[]{REGISTERED, UNREGISTERED, WAITING_REG, WAITING_UNREG};
    }

    static {
        iyj = SFAISpawnpoint$SFAISpawnSensor.dke();
    }
}

