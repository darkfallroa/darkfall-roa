// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect;

public final class SFSpecialEffectConstants$EInterpolationType
extends Enum {
    public static final /* enum */ SFSpecialEffectConstants$EInterpolationType Constant = new SFSpecialEffectConstants$EInterpolationType("Constant", 0);
    public static final /* enum */ SFSpecialEffectConstants$EInterpolationType Linear = new SFSpecialEffectConstants$EInterpolationType("Linear", 1);
    public static final /* enum */ SFSpecialEffectConstants$EInterpolationType Quadratic = new SFSpecialEffectConstants$EInterpolationType("Quadratic", 2);
    public static final /* enum */ SFSpecialEffectConstants$EInterpolationType Cubic = new SFSpecialEffectConstants$EInterpolationType("Cubic", 3);
    private static final /* synthetic */ SFSpecialEffectConstants$EInterpolationType[] yic;

    public static SFSpecialEffectConstants$EInterpolationType[] values() {
        return (SFSpecialEffectConstants$EInterpolationType[])yic.clone();
    }

    public static SFSpecialEffectConstants$EInterpolationType valueOf(String string) {
        return Enum.valueOf(SFSpecialEffectConstants$EInterpolationType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSpecialEffectConstants$EInterpolationType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFSpecialEffectConstants$EInterpolationType[] jdd() {
        return new SFSpecialEffectConstants$EInterpolationType[]{Constant, Linear, Quadratic, Cubic};
    }

    static {
        yic = SFSpecialEffectConstants$EInterpolationType.jdd();
    }
}

