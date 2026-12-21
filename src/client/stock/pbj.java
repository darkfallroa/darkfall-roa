// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$EAtomParameterFloat;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$EAtomParameterVector;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponentBezierFloat;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponentBezierVector;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

class pbj {
    private SFSpecialEffect bzjf = null;
    private SFSpecialEffectComponent bzjg = null;

    public pbj(ozk ozk2, SFSpecialEffectComponent sFSpecialEffectComponent) {
        this.bzjg = sFSpecialEffectComponent;
    }

    public pbj(ozk ozk2, SFSpecialEffect sFSpecialEffect) {
        this.bzjf = sFSpecialEffect;
    }

    public SFSpecialEffect tvy() {
        return this.bzjf;
    }

    public SFSpecialEffectComponent tvz() {
        return this.bzjg;
    }

    public String acj() {
        if (this.bzjf != null) {
            Integer n = this.bzjf.getEffectClassType();
            String string = SFSpecialEffectConstants.cca(n);
            return string;
        }
        if (this.bzjg != null) {
            short s = this.bzjg.getComponentType();
            String string = SFSpecialEffectConstants.aaa(s);
            return string;
        }
        return "?";
    }

    public String toString() {
        Object object = this.acj();
        if (this.bzjg != null) {
            if (this.bzjg.getComponentType() == 0) {
                SFSpecialEffectComponentBezierFloat sFSpecialEffectComponentBezierFloat = (SFSpecialEffectComponentBezierFloat)this.bzjg;
                object = (String)object + "(" + SFSpecialEffectConstants$EAtomParameterFloat.values()[sFSpecialEffectComponentBezierFloat.getAtomParameterFloat1()].toString() + ")";
            } else if (this.bzjg.getComponentType() == 1) {
                SFSpecialEffectComponentBezierVector sFSpecialEffectComponentBezierVector = (SFSpecialEffectComponentBezierVector)this.bzjg;
                object = (String)object + "(" + SFSpecialEffectConstants$EAtomParameterVector.values()[sFSpecialEffectComponentBezierVector.getAtomParameterVector1()].toString() + ")";
            }
        }
        return object;
    }
}

