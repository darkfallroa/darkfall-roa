// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;

public class SFSpecialEffectComponentUVScroller
extends SFSpecialEffect {
    private float StartAtTime = 0.0f;
    private float EndAtTime = 1.0f;
    private float StartValue = 0.0f;
    private float EndValue = 5.0f;
    private boolean First = true;

    public SFSpecialEffectComponentUVScroller() {
        this.EffectClassType = 97;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.setInheritDuration(true);
        float f2 = 0.0f;
        float f3 = 1.0f;
        float f4 = 0.0f;
        float f5 = 5.0f;
    }

    @Override
    public void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectComponentUVScroller sFSpecialEffectComponentUVScroller = (SFSpecialEffectComponentUVScroller)sFSpecialEffect;
        sFSpecialEffectComponentUVScroller.setStartAtTime(this.getStartAtTime());
        sFSpecialEffectComponentUVScroller.setEndAtTime(this.getEndAtTime());
        sFSpecialEffectComponentUVScroller.setStartValue(this.getStartValue());
        sFSpecialEffectComponentUVScroller.setEndValue(this.getEndValue());
    }

    @Override
    public void overideParentAtomParameters(SFSpecialEffectAtom sFSpecialEffectAtom) {
        if (sFSpecialEffectAtom.getAtomClassType() == 11) {
            SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = (SFSpecialEffectMeshAtom)sFSpecialEffectAtom;
            sFSpecialEffectMeshAtom.setAmbientColor(new SFColorRGBA(this.StartAtTime, this.EndAtTime - this.StartAtTime, this.StartValue, this.EndValue, true));
        }
    }

    @Override
    public void doTickSpecialEffect() {
        int n2 = this.ParentEffect.getAtomCount();
        for (int i2 = 0; i2 < n2; ++i2) {
            SFSpecialEffectAtom sFSpecialEffectAtom = this.ParentEffect.getAtom(i2);
            if (!this.First || sFSpecialEffectAtom == null || sFSpecialEffectAtom.getAtomClassType() != 11) continue;
            SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = (SFSpecialEffectMeshAtom)sFSpecialEffectAtom;
            sFSpecialEffectMeshAtom.setAmbientColor(new SFColorRGBA(this.StartAtTime, this.EndAtTime - this.StartAtTime, this.StartValue, this.EndValue, true));
            this.First = false;
        }
    }

    public void setStartAtTime(float f2) {
        this.StartAtTime = f2;
    }

    public float getStartAtTime() {
        return this.StartAtTime;
    }

    public void setEndAtTime(float f2) {
        this.EndAtTime = f2;
    }

    public float getEndAtTime() {
        return this.EndAtTime;
    }

    public void setStartValue(float f2) {
        this.StartValue = f2;
    }

    public float getStartValue() {
        return this.StartValue;
    }

    public void setEndValue(float f2) {
        this.EndValue = f2;
    }

    public float getEndValue() {
        return this.EndValue;
    }
}

