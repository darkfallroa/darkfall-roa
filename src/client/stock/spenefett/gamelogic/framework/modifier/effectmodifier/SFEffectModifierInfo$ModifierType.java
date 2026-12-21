// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.modifier.effectmodifier;

public final class SFEffectModifierInfo$ModifierType
extends Enum {
    public static final /* enum */ SFEffectModifierInfo$ModifierType MAGNITUDE_MODIFIER_FLAT = new SFEffectModifierInfo$ModifierType("MAGNITUDE_MODIFIER_FLAT", 0);
    public static final /* enum */ SFEffectModifierInfo$ModifierType MAGNITUDE_MODIFIER_MULTIPLIER = new SFEffectModifierInfo$ModifierType("MAGNITUDE_MODIFIER_MULTIPLIER", 1);
    private static final /* synthetic */ SFEffectModifierInfo$ModifierType[] hks;

    public static SFEffectModifierInfo$ModifierType[] values() {
        return (SFEffectModifierInfo$ModifierType[])hks.clone();
    }

    public static SFEffectModifierInfo$ModifierType valueOf(String string) {
        return Enum.valueOf(SFEffectModifierInfo$ModifierType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFEffectModifierInfo$ModifierType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFEffectModifierInfo$ModifierType[] ckd() {
        return new SFEffectModifierInfo$ModifierType[]{MAGNITUDE_MODIFIER_FLAT, MAGNITUDE_MODIFIER_MULTIPLIER};
    }

    static {
        hks = SFEffectModifierInfo$ModifierType.ckd();
    }
}

