// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter;

public class glo {
    private static int bxF;
    public static int hsr;

    public static boolean wx(int n2) {
        return bxF + n2 > hsr;
    }

    public static void a(SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter sFAISpawnpointLimiter$SFAISpawnpointLimiterCounter) {
        switch (sFAISpawnpointLimiter$SFAISpawnpointLimiterCounter) {
            case COUNT_DOWN: {
                --bxF;
                break;
            }
            case COUNT_UP: {
                ++bxF;
            }
        }
    }

    private glo() {
    }

    static {
        hsr = 120;
    }
}

