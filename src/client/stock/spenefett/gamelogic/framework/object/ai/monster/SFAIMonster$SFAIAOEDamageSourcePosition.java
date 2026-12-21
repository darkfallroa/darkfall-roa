// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster;

public final class SFAIMonster$SFAIAOEDamageSourcePosition
extends Enum {
    public static final /* enum */ SFAIMonster$SFAIAOEDamageSourcePosition BACK = new SFAIMonster$SFAIAOEDamageSourcePosition("BACK", 0);
    public static final /* enum */ SFAIMonster$SFAIAOEDamageSourcePosition FRONT = new SFAIMonster$SFAIAOEDamageSourcePosition("FRONT", 1);
    public static final /* enum */ SFAIMonster$SFAIAOEDamageSourcePosition ONPLACE = new SFAIMonster$SFAIAOEDamageSourcePosition("ONPLACE", 2);
    public static final /* enum */ SFAIMonster$SFAIAOEDamageSourcePosition RANDOM = new SFAIMonster$SFAIAOEDamageSourcePosition("RANDOM", 3);
    private static final /* synthetic */ SFAIMonster$SFAIAOEDamageSourcePosition[] iit;

    public static SFAIMonster$SFAIAOEDamageSourcePosition[] values() {
        return (SFAIMonster$SFAIAOEDamageSourcePosition[])iit.clone();
    }

    public static SFAIMonster$SFAIAOEDamageSourcePosition valueOf(String string) {
        return Enum.valueOf(SFAIMonster$SFAIAOEDamageSourcePosition.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIMonster$SFAIAOEDamageSourcePosition() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIMonster$SFAIAOEDamageSourcePosition[] cwe() {
        return new SFAIMonster$SFAIAOEDamageSourcePosition[]{BACK, FRONT, ONPLACE, RANDOM};
    }

    static {
        iit = SFAIMonster$SFAIAOEDamageSourcePosition.cwe();
    }
}

