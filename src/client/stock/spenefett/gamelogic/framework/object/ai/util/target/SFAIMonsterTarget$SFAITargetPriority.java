// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util.target;

public final class SFAIMonsterTarget$SFAITargetPriority
extends Enum {
    public static final /* enum */ SFAIMonsterTarget$SFAITargetPriority HIGH = new SFAIMonsterTarget$SFAITargetPriority("HIGH", 0);
    public static final /* enum */ SFAIMonsterTarget$SFAITargetPriority HIGHEST = new SFAIMonsterTarget$SFAITargetPriority("HIGHEST", 1);
    public static final /* enum */ SFAIMonsterTarget$SFAITargetPriority LOW = new SFAIMonsterTarget$SFAITargetPriority("LOW", 2);
    public static final /* enum */ SFAIMonsterTarget$SFAITargetPriority LOWEST = new SFAIMonsterTarget$SFAITargetPriority("LOWEST", 3);
    public static final /* enum */ SFAIMonsterTarget$SFAITargetPriority NORMAL = new SFAIMonsterTarget$SFAITargetPriority("NORMAL", 4);
    private static final /* synthetic */ SFAIMonsterTarget$SFAITargetPriority[] jiv;

    public static SFAIMonsterTarget$SFAITargetPriority[] values() {
        return (SFAIMonsterTarget$SFAITargetPriority[])jiv.clone();
    }

    public static SFAIMonsterTarget$SFAITargetPriority valueOf(String string) {
        return Enum.valueOf(SFAIMonsterTarget$SFAITargetPriority.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIMonsterTarget$SFAITargetPriority() {
        void var2_-1;
        void var1_-1;
    }

    public static int getMaxPriorityValue() {
        return 48;
    }

    public int getPriorityValue() {
        switch (this.ordinal()) {
            case 3: {
                return 2;
            }
            case 2: {
                return 4;
            }
            case 4: {
                return 8;
            }
            case 0: {
                return 16;
            }
            case 1: {
                return 48;
            }
        }
        return 0;
    }

    private static /* synthetic */ SFAIMonsterTarget$SFAITargetPriority[] dpx() {
        return new SFAIMonsterTarget$SFAITargetPriority[]{HIGH, HIGHEST, LOW, LOWEST, NORMAL};
    }

    static {
        jiv = SFAIMonsterTarget$SFAITargetPriority.dpx();
    }
}

