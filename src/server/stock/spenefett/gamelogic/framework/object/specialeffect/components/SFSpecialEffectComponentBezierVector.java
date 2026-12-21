// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.components;

import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$EAtomParameterVector;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$EInterpolationType;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;
import spenefett.util.SFVector3;

public class SFSpecialEffectComponentBezierVector
extends SFSpecialEffectComponent {
    public int AtomParameterVector1 = 0;
    public int AtomParameterVector2 = 0;
    public int InterpolationType = SFSpecialEffectConstants$EInterpolationType.Cubic.ordinal();
    public SFVector3 Val1 = new SFVector3(0.0f, 0.0f, 0.0f);
    public SFVector3 Val2 = new SFVector3(0.0f, 0.0f, 0.0f);
    public SFVector3 Val3 = new SFVector3(0.0f, 0.0f, 0.0f);
    public SFVector3 Val4 = new SFVector3(0.0f, 0.0f, 0.0f);

    public SFSpecialEffectComponentBezierVector() {
        this.ComponentType = 1;
    }

    @Override
    protected void updateAtom(float f2) {
        SFVector3 sFVector3 = new SFVector3();
        if (this.InterpolationType == SFSpecialEffectConstants$EInterpolationType.Constant.ordinal()) {
            sFVector3.x = this.Val1.x;
            sFVector3.y = this.Val1.y;
            sFVector3.z = this.Val1.z;
        } else if (this.InterpolationType == SFSpecialEffectConstants$EInterpolationType.Linear.ordinal()) {
            float f3 = 1.0f - f2;
            sFVector3.x = f3 * this.Val1.x + f2 * this.Val2.x;
            sFVector3.y = f3 * this.Val1.y + f2 * this.Val2.y;
            sFVector3.z = f3 * this.Val1.z + f2 * this.Val2.z;
        } else if (this.InterpolationType == SFSpecialEffectConstants$EInterpolationType.Quadratic.ordinal()) {
            float f4 = 1.0f - f2;
            float f5 = f4 * f4;
            float f6 = 2.0f * f4 * f2;
            float f7 = f2 * f2;
            sFVector3.x = f5 * this.Val1.x + f6 * this.Val2.x + f7 * this.Val3.x;
            sFVector3.y = f5 * this.Val1.y + f6 * this.Val2.y + f7 * this.Val3.y;
            sFVector3.z = f5 * this.Val1.z + f6 * this.Val2.z + f7 * this.Val3.z;
        } else if (this.InterpolationType == SFSpecialEffectConstants$EInterpolationType.Cubic.ordinal()) {
            float f8 = 1.0f - f2;
            float f9 = f8 * f8 * f8;
            float f10 = 3.0f * f8 * f8 * f2;
            float f11 = 3.0f * f8 * f2 * f2;
            float f12 = f2 * f2 * f2;
            sFVector3.x = this.Val1.x * f9 + this.Val2.x * f10 + this.Val3.x * f11 + this.Val4.x * f12;
            sFVector3.y = this.Val1.y * f9 + this.Val2.y * f10 + this.Val3.y * f11 + this.Val4.y * f12;
            sFVector3.z = this.Val1.z * f9 + this.Val2.z * f10 + this.Val3.z * f11 + this.Val4.z * f12;
        }
        this.updateAtomParameter(this.AtomParameterVector1, sFVector3);
        this.updateAtomParameter(this.AtomParameterVector2, sFVector3);
    }

    private void updateAtomParameter(int n2, SFVector3 sFVector3) {
        if (n2 == 0) {
            return;
        }
        if (n2 == SFSpecialEffectConstants$EAtomParameterVector.Position.ordinal()) {
            if (Relation != null) {
                Relation.setDeltaPos(sFVector3);
            } else {
                SFVector3 sFVector32 = WorldPosition.createCopy();
                sFVector32.add(sFVector3);
                SFSpecialEffectComponentBezierVector.setAtomPosition(Atom, sFVector32);
            }
        } else if (n2 == SFSpecialEffectConstants$EAtomParameterVector.Rotation.ordinal()) {
            if (Relation != null) {
                jei jei2 = new jei();
                jei2.cw(sFVector3);
                Relation.setDeltaRot(jei2);
            }
        } else if (n2 == SFSpecialEffectConstants$EAtomParameterVector.ParticleStartDirection.ordinal()) {
            if (Atom.getAtomClassType() == 14) {
                SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)Atom;
                sFSpecialEffectParticleAtom.setParticleStartDirection(sFVector3);
            } else {
                dkh.c(5, this.getClass().getName(), "updateAtomParameter() : parameter #" + n2 + " not supported for atom type " + Atom.getAtomClassType());
            }
        }
    }

    public SFVector3 getVal1() {
        return this.Val1;
    }

    public void setVal1(SFVector3 sFVector3) {
        this.Val1 = sFVector3;
    }

    public SFVector3 getVal2() {
        return this.Val2;
    }

    public void setVal2(SFVector3 sFVector3) {
        this.Val2 = sFVector3;
    }

    public SFVector3 getVal3() {
        return this.Val3;
    }

    public void setVal3(SFVector3 sFVector3) {
        this.Val3 = sFVector3;
    }

    public SFVector3 getVal4() {
        return this.Val4;
    }

    public void setVal4(SFVector3 sFVector3) {
        this.Val4 = sFVector3;
    }

    public int getInterpolationType() {
        return this.InterpolationType;
    }

    public void setInterpolationType(int n2) {
        this.InterpolationType = n2;
    }

    public int getAtomParameterVector1() {
        return this.AtomParameterVector1;
    }

    public void setAtomParameterVector1(int n2) {
        this.AtomParameterVector1 = n2;
    }

    public int getAtomParameterVector2() {
        return this.AtomParameterVector2;
    }

    public void setAtomParameterVector2(int n2) {
        this.AtomParameterVector2 = n2;
    }
}

