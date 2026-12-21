// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.components;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;
import spenefett.util.SFColorRGBA;

public class SFSpecialEffectComponentUVScroll
extends SFSpecialEffectComponent {
    private float StartAtTime = 0.0f;
    private float EndAtTime = 1.0f;
    private float StartValue = 0.0f;
    private float EndValue = 5.0f;
    private boolean First = true;

    public SFSpecialEffectComponentUVScroll() {
        this.ComponentType = (short)3;
    }

    @Override
    public void updateAtom(float f2) {
        if (this.First && Atom != null && Atom.getAtomClassType() == 11) {
            SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = (SFSpecialEffectMeshAtom)Atom;
            sFSpecialEffectMeshAtom.setAmbientColor(new SFColorRGBA(this.StartAtTime, this.EndAtTime - this.StartAtTime, this.StartValue, this.EndValue, true));
            this.First = false;
        }
    }

    public float getStartAtTime() {
        return this.StartAtTime;
    }

    public void setStartAtTime(float f2) {
        this.StartAtTime = f2;
    }

    public float getEndAtTime() {
        return this.EndAtTime;
    }

    public void setEndAtTime(float f2) {
        this.EndAtTime = f2;
    }

    public float getStartValue() {
        return this.StartValue;
    }

    public void setStartValue(float f2) {
        this.StartValue = f2;
    }

    public float getEndValue() {
        return this.EndValue;
    }

    public void setEndValue(float f2) {
        this.EndValue = f2;
    }
}

