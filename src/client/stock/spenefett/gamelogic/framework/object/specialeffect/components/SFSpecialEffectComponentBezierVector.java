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
    protected void updateAtom(float f) {
        SFVector3 sFVector3 = new SFVector3();
        if (this.InterpolationType == SFSpecialEffectConstants$EInterpolationType.Constant.ordinal()) {
            sFVector3.x = this.Val1.x;
            sFVector3.y = this.Val1.y;
            sFVector3.z = this.Val1.z;
        } else if (this.InterpolationType == SFSpecialEffectConstants$EInterpolationType.Linear.ordinal()) {
            float f2 = 1.0f - f;
            sFVector3.x = f2 * this.Val1.x + f * this.Val2.x;
            sFVector3.y = f2 * this.Val1.y + f * this.Val2.y;
            sFVector3.z = f2 * this.Val1.z + f * this.Val2.z;
        } else if (this.InterpolationType == SFSpecialEffectConstants$EInterpolationType.Quadratic.ordinal()) {
            float f3 = 1.0f - f;
            float f4 = f3 * f3;
            float f5 = 2.0f * f3 * f;
            float f6 = f * f;
            sFVector3.x = f4 * this.Val1.x + f5 * this.Val2.x + f6 * this.Val3.x;
            sFVector3.y = f4 * this.Val1.y + f5 * this.Val2.y + f6 * this.Val3.y;
            sFVector3.z = f4 * this.Val1.z + f5 * this.Val2.z + f6 * this.Val3.z;
        } else if (this.InterpolationType == SFSpecialEffectConstants$EInterpolationType.Cubic.ordinal()) {
            float f7 = 1.0f - f;
            float f8 = f7 * f7 * f7;
            float f9 = 3.0f * f7 * f7 * f;
            float f10 = 3.0f * f7 * f * f;
            float f11 = f * f * f;
            sFVector3.x = this.Val1.x * f8 + this.Val2.x * f9 + this.Val3.x * f10 + this.Val4.x * f11;
            sFVector3.y = this.Val1.y * f8 + this.Val2.y * f9 + this.Val3.y * f10 + this.Val4.y * f11;
            sFVector3.z = this.Val1.z * f8 + this.Val2.z * f9 + this.Val3.z * f10 + this.Val4.z * f11;
        }
        this.updateAtomParameter(this.AtomParameterVector1, sFVector3);
        this.updateAtomParameter(this.AtomParameterVector2, sFVector3);
    }

    private void updateAtomParameter(int n, SFVector3 sFVector3) {
        if (n == 0) {
            return;
        }
        if (n == SFSpecialEffectConstants$EAtomParameterVector.Position.ordinal()) {
            if (Relation != null) {
                Relation.abu(sFVector3);
            } else {
                SFVector3 sFVector32 = WorldPosition.createCopy();
                sFVector32.add(sFVector3);
                SFSpecialEffectComponentBezierVector.setAtomPosition(Atom, sFVector32);
            }
        } else if (n == SFSpecialEffectConstants$EAtomParameterVector.Rotation.ordinal()) {
            if (Relation != null) {
                nir nir2 = new nir();
                nir2.akb(sFVector3);
                Relation.aac(nir2);
            }
        } else if (n == SFSpecialEffectConstants$EAtomParameterVector.ParticleStartDirection.ordinal()) {
            if (Atom.getAtomClassType() == 14) {
                SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)Atom;
                sFSpecialEffectParticleAtom.setParticleStartDirection(sFVector3);
            } else {
                nhv.aav(5, this.getClass().getName(), "updateAtomParameter() : parameter #" + n + " not supported for atom type " + Atom.getAtomClassType());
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

    public void setInterpolationType(int n) {
        this.InterpolationType = n;
    }

    public int getAtomParameterVector1() {
        return this.AtomParameterVector1;
    }

    public void setAtomParameterVector1(int n) {
        this.AtomParameterVector1 = n;
    }

    public int getAtomParameterVector2() {
        return this.AtomParameterVector2;
    }

    public void setAtomParameterVector2(int n) {
        this.AtomParameterVector2 = n;
    }
}

