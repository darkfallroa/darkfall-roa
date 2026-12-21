// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

public final class SFAIConstants$SFAIMonsterAttackSpeed
extends Enum {
    public static final /* enum */ SFAIConstants$SFAIMonsterAttackSpeed FAST = new SFAIConstants$SFAIMonsterAttackSpeed("FAST", 0);
    public static final /* enum */ SFAIConstants$SFAIMonsterAttackSpeed NORMAL = new SFAIConstants$SFAIMonsterAttackSpeed("NORMAL", 1);
    public static final /* enum */ SFAIConstants$SFAIMonsterAttackSpeed SLOW = new SFAIConstants$SFAIMonsterAttackSpeed("SLOW", 2);
    public static final /* enum */ SFAIConstants$SFAIMonsterAttackSpeed VERY_FAST = new SFAIConstants$SFAIMonsterAttackSpeed("VERY_FAST", 3);
    public static final /* enum */ SFAIConstants$SFAIMonsterAttackSpeed VERY_SLOW = new SFAIConstants$SFAIMonsterAttackSpeed("VERY_SLOW", 4);
    private static final /* synthetic */ SFAIConstants$SFAIMonsterAttackSpeed[] jap;

    public static SFAIConstants$SFAIMonsterAttackSpeed[] values() {
        return (SFAIConstants$SFAIMonsterAttackSpeed[])jap.clone();
    }

    public static SFAIConstants$SFAIMonsterAttackSpeed valueOf(String string) {
        return Enum.valueOf(SFAIConstants$SFAIMonsterAttackSpeed.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIConstants$SFAIMonsterAttackSpeed() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIConstants$SFAIMonsterAttackSpeed[] dla() {
        return new SFAIConstants$SFAIMonsterAttackSpeed[]{FAST, NORMAL, SLOW, VERY_FAST, VERY_SLOW};
    }

    static {
        jap = SFAIConstants$SFAIMonsterAttackSpeed.dla();
    }
}

