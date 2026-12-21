// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.modifier.effectmodifier;

public final class SFEffectModifierInfo$ModifierSourceObject
extends Enum {
    public static final /* enum */ SFEffectModifierInfo$ModifierSourceObject CAUSE_OBJECT = new SFEffectModifierInfo$ModifierSourceObject("CAUSE_OBJECT", 0);
    public static final /* enum */ SFEffectModifierInfo$ModifierSourceObject TARGET_OBJECT = new SFEffectModifierInfo$ModifierSourceObject("TARGET_OBJECT", 1);
    private static final /* synthetic */ SFEffectModifierInfo$ModifierSourceObject[] hkr;

    public static SFEffectModifierInfo$ModifierSourceObject[] values() {
        return (SFEffectModifierInfo$ModifierSourceObject[])hkr.clone();
    }

    public static SFEffectModifierInfo$ModifierSourceObject valueOf(String string) {
        return Enum.valueOf(SFEffectModifierInfo$ModifierSourceObject.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFEffectModifierInfo$ModifierSourceObject() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFEffectModifierInfo$ModifierSourceObject[] ckc() {
        return new SFEffectModifierInfo$ModifierSourceObject[]{CAUSE_OBJECT, TARGET_OBJECT};
    }

    static {
        hkr = SFEffectModifierInfo$ModifierSourceObject.ckc();
    }
}

