// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.components;

import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$EAtomParameterFloat;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$EInterpolationType;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;

public class SFSpecialEffectComponentBezierFloat
extends SFSpecialEffectComponent {
    private int AtomParameterFloat1 = SFSpecialEffectConstants$EAtomParameterFloat.None.ordinal();
    private int AtomParameterFloat2 = SFSpecialEffectConstants$EAtomParameterFloat.None.ordinal();
    private int InterpolationType = SFSpecialEffectConstants$EInterpolationType.Cubic.ordinal();
    private float Val1 = 0.0f;
    private float Val2 = 0.3f;
    private float Val3 = 0.7f;
    private float Val4 = 1.0f;

    public SFSpecialEffectComponentBezierFloat() {
        this.ComponentType = 0;
    }

    @Override
    protected void updateAtom(float f2) {
        float f3 = 0.0f;
        if (this.InterpolationType == SFSpecialEffectConstants$EInterpolationType.Constant.ordinal()) {
            f3 = this.Val1;
        } else if (this.InterpolationType == SFSpecialEffectConstants$EInterpolationType.Linear.ordinal()) {
            f3 = this.Val1 * (1.0f - f2) + f2 * this.Val2;
        } else if (this.InterpolationType == SFSpecialEffectConstants$EInterpolationType.Quadratic.ordinal()) {
            float f4 = 1.0f - f2;
            f3 = this.Val1 * f4 * f4 + 2.0f * f4 * f2 * this.Val2 + f2 * f2 * this.Val3;
        } else if (this.InterpolationType == SFSpecialEffectConstants$EInterpolationType.Cubic.ordinal()) {
            float f5 = 1.0f - f2;
            float f6 = f5 * f5 * f5;
            float f7 = 3.0f * f5 * f5 * f2;
            float f8 = 3.0f * f5 * f2 * f2;
            float f9 = f2 * f2 * f2;
            f3 = this.Val1 * f6 + this.Val2 * f7 + this.Val3 * f8 + this.Val4 * f9;
        }
        if (this.AtomParameterFloat1 != SFSpecialEffectConstants$EAtomParameterFloat.None.ordinal()) {
            SFSpecialEffectComponentBezierFloat.setAtomValueFloat(Atom, this.AtomParameterFloat1, f3);
        }
        if (this.AtomParameterFloat2 != SFSpecialEffectConstants$EAtomParameterFloat.None.ordinal()) {
            SFSpecialEffectComponentBezierFloat.setAtomValueFloat(Atom, this.AtomParameterFloat2, f3);
        }
    }

    public float getVal1() {
        return this.Val1;
    }

    public void setVal1(float f2) {
        this.Val1 = f2;
    }

    public float getVal2() {
        return this.Val2;
    }

    public void setVal2(float f2) {
        this.Val2 = f2;
    }

    public float getVal3() {
        return this.Val3;
    }

    public void setVal3(float f2) {
        this.Val3 = f2;
    }

    public float getVal4() {
        return this.Val4;
    }

    public void setVal4(float f2) {
        this.Val4 = f2;
    }

    public int getInterpolationType() {
        return this.InterpolationType;
    }

    public void setInterpolationType(int n2) {
        this.InterpolationType = n2;
    }

    public int getAtomParameterFloat1() {
        return this.AtomParameterFloat1;
    }

    public void setAtomParameterFloat1(int n2) {
        this.AtomParameterFloat1 = n2;
    }

    public int getAtomParameterFloat2() {
        return this.AtomParameterFloat2;
    }

    public void setAtomParameterFloat2(int n2) {
        this.AtomParameterFloat2 = n2;
    }
}

