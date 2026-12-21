// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util.target;

public enum SFAIMonsterTarget$SFAITargetPriority {
    HIGH,
    HIGHEST,
    LOW,
    LOWEST,
    NORMAL;


    public static int getMaxPriorityValue() {
        return 48;
    }

    public int getPriorityValue() {
        switch (this) {
            case LOWEST: {
                return 2;
            }
            case LOW: {
                return 4;
            }
            case NORMAL: {
                return 8;
            }
            case HIGH: {
                return 16;
            }
            case HIGHEST: {
                return 48;
            }
        }
        return 0;
    }
}

