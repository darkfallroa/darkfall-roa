// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

public class SFSpecialEffectComponentParticleSystemScaleY
extends SFSpecialEffect {
    private float ScaleY = 1.0f;

    public SFSpecialEffectComponentParticleSystemScaleY() {
        this.EffectClassType = 96;
    }

    @Override
    public void initializeSpecialEffect() {
        super.initializeSpecialEffect();
    }

    @Override
    public void overideParentAtomParameters(SFSpecialEffectAtom sFSpecialEffectAtom) {
        if (sFSpecialEffectAtom != null && sFSpecialEffectAtom.getAtomClassType() == 14) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)sFSpecialEffectAtom;
            sFSpecialEffectParticleAtom.setScaleY(this.ScaleY);
        }
    }

    @Override
    public void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectComponentParticleSystemScaleY sFSpecialEffectComponentParticleSystemScaleY = (SFSpecialEffectComponentParticleSystemScaleY)sFSpecialEffect;
        sFSpecialEffectComponentParticleSystemScaleY.setScaleY(this.ScaleY);
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.setInheritDuration(true);
        this.ScaleY = 1.0f;
    }

    public void setScaleY(float f2) {
        this.ScaleY = f2;
    }

    public float getScaleY() {
        return this.ScaleY;
    }
}

