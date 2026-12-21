// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$EAtomParameterFloat;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$EAtomParameterVector;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponentBezierFloat;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponentBezierVector;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

class cl {
    private SFSpecialEffect dz = null;
    private SFSpecialEffectComponent dA = null;
    final /* synthetic */ jah dB;

    public cl(jah jah2, SFSpecialEffectComponent sFSpecialEffectComponent) {
        this.dB = jah2;
        this.dA = sFSpecialEffectComponent;
    }

    public cl(jah jah2, SFSpecialEffect sFSpecialEffect) {
        this.dB = jah2;
        this.dz = sFSpecialEffect;
    }

    public SFSpecialEffect aY() {
        return this.dz;
    }

    public SFSpecialEffectComponent aZ() {
        return this.dA;
    }

    public String getClassName() {
        if (this.dz != null) {
            Integer n2 = this.dz.getEffectClassType();
            String string = lut.LO(n2);
            return string;
        }
        if (this.dA != null) {
            short s2 = this.dA.getComponentType();
            String string = lut.a(s2);
            return string;
        }
        return "?";
    }

    public String toString() {
        String string = this.getClassName();
        if (this.dA != null) {
            if (this.dA.getComponentType() == 0) {
                SFSpecialEffectComponentBezierFloat sFSpecialEffectComponentBezierFloat = (SFSpecialEffectComponentBezierFloat)this.dA;
                string = string + "(" + SFSpecialEffectConstants$EAtomParameterFloat.values()[sFSpecialEffectComponentBezierFloat.getAtomParameterFloat1()].toString() + ")";
            } else if (this.dA.getComponentType() == 1) {
                SFSpecialEffectComponentBezierVector sFSpecialEffectComponentBezierVector = (SFSpecialEffectComponentBezierVector)this.dA;
                string = string + "(" + SFSpecialEffectConstants$EAtomParameterVector.values()[sFSpecialEffectComponentBezierVector.getAtomParameterVector1()].toString() + ")";
            }
        }
        return string;
    }
}

