// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter;

public class SFAISpawnpointLimiter {
    private static int geq;
    public static int iyo;
    private static boolean cdye;

    public static boolean asg(int n) {
        boolean bl;
        boolean bl2 = bl = geq + n > iyo;
        if (bl) {
            if (!cdye) {
                nhv.aav(5, "SFAISpawnpointLimiter", "isOverSpawnsLimit() We have reached max capacity for spawns!");
                cdye = true;
            }
        } else {
            cdye = false;
        }
        return bl;
    }

    public static void aaa(SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter sFAISpawnpointLimiter$SFAISpawnpointLimiterCounter) {
        switch (sFAISpawnpointLimiter$SFAISpawnpointLimiterCounter.ordinal()) {
            case 0: {
                --geq;
                break;
            }
            case 1: {
                ++geq;
            }
        }
    }

    private SFAISpawnpointLimiter() {
    }

    static {
        iyo = 160;
        cdye = false;
    }
}

