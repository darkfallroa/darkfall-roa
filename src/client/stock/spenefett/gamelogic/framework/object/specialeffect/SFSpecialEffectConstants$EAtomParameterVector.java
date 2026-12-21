// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect;

public final class SFSpecialEffectConstants$EAtomParameterVector
extends Enum {
    public static final /* enum */ SFSpecialEffectConstants$EAtomParameterVector None = new SFSpecialEffectConstants$EAtomParameterVector("None", 0);
    public static final /* enum */ SFSpecialEffectConstants$EAtomParameterVector Position = new SFSpecialEffectConstants$EAtomParameterVector("Position", 1);
    public static final /* enum */ SFSpecialEffectConstants$EAtomParameterVector Rotation = new SFSpecialEffectConstants$EAtomParameterVector("Rotation", 2);
    public static final /* enum */ SFSpecialEffectConstants$EAtomParameterVector ParticleStartDirection = new SFSpecialEffectConstants$EAtomParameterVector("ParticleStartDirection", 3);
    private static final /* synthetic */ SFSpecialEffectConstants$EAtomParameterVector[] yib;

    public static SFSpecialEffectConstants$EAtomParameterVector[] values() {
        return (SFSpecialEffectConstants$EAtomParameterVector[])yib.clone();
    }

    public static SFSpecialEffectConstants$EAtomParameterVector valueOf(String string) {
        return Enum.valueOf(SFSpecialEffectConstants$EAtomParameterVector.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSpecialEffectConstants$EAtomParameterVector() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFSpecialEffectConstants$EAtomParameterVector[] jdc() {
        return new SFSpecialEffectConstants$EAtomParameterVector[]{None, Position, Rotation, ParticleStartDirection};
    }

    static {
        yib = SFSpecialEffectConstants$EAtomParameterVector.jdc();
    }
}

