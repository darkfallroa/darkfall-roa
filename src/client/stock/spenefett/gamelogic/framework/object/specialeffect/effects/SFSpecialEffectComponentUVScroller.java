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
        this.EffectClassType = 98;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.setInheritDuration(true);
        float f = 0.0f;
        float f2 = 1.0f;
        float f3 = 0.0f;
        float f4 = 5.0f;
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
        int n = this.ParentEffect.getAtomCount();
        for (int i = 0; i < n; ++i) {
            SFSpecialEffectAtom sFSpecialEffectAtom = this.ParentEffect.getAtom(i);
            if (!this.First || sFSpecialEffectAtom == null || sFSpecialEffectAtom.getAtomClassType() != 11) continue;
            SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = (SFSpecialEffectMeshAtom)sFSpecialEffectAtom;
            sFSpecialEffectMeshAtom.setAmbientColor(new SFColorRGBA(this.StartAtTime, this.EndAtTime - this.StartAtTime, this.StartValue, this.EndValue, true));
            this.First = false;
        }
    }

    public void setStartAtTime(float f) {
        this.StartAtTime = f;
    }

    public float getStartAtTime() {
        return this.StartAtTime;
    }

    public void setEndAtTime(float f) {
        this.EndAtTime = f;
    }

    public float getEndAtTime() {
        return this.EndAtTime;
    }

    public void setStartValue(float f) {
        this.StartValue = f;
    }

    public float getStartValue() {
        return this.StartValue;
    }

    public void setEndValue(float f) {
        this.EndValue = f;
    }

    public float getEndValue() {
        return this.EndValue;
    }
}

