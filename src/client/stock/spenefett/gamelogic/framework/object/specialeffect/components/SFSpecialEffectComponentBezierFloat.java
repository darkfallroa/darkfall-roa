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
    protected void updateAtom(float f) {
        float f2 = 0.0f;
        if (this.InterpolationType == SFSpecialEffectConstants$EInterpolationType.Constant.ordinal()) {
            f2 = this.Val1;
        } else if (this.InterpolationType == SFSpecialEffectConstants$EInterpolationType.Linear.ordinal()) {
            f2 = this.Val1 * (1.0f - f) + f * this.Val2;
        } else if (this.InterpolationType == SFSpecialEffectConstants$EInterpolationType.Quadratic.ordinal()) {
            float f3 = 1.0f - f;
            f2 = this.Val1 * f3 * f3 + 2.0f * f3 * f * this.Val2 + f * f * this.Val3;
        } else if (this.InterpolationType == SFSpecialEffectConstants$EInterpolationType.Cubic.ordinal()) {
            float f4 = 1.0f - f;
            float f5 = f4 * f4 * f4;
            float f6 = 3.0f * f4 * f4 * f;
            float f7 = 3.0f * f4 * f * f;
            float f8 = f * f * f;
            f2 = this.Val1 * f5 + this.Val2 * f6 + this.Val3 * f7 + this.Val4 * f8;
        }
        if (this.AtomParameterFloat1 != SFSpecialEffectConstants$EAtomParameterFloat.None.ordinal()) {
            SFSpecialEffectComponentBezierFloat.setAtomValueFloat(Atom, this.AtomParameterFloat1, f2);
        }
        if (this.AtomParameterFloat2 != SFSpecialEffectConstants$EAtomParameterFloat.None.ordinal()) {
            SFSpecialEffectComponentBezierFloat.setAtomValueFloat(Atom, this.AtomParameterFloat2, f2);
        }
    }

    public float getVal1() {
        return this.Val1;
    }

    public void setVal1(float f) {
        this.Val1 = f;
    }

    public float getVal2() {
        return this.Val2;
    }

    public void setVal2(float f) {
        this.Val2 = f;
    }

    public float getVal3() {
        return this.Val3;
    }

    public void setVal3(float f) {
        this.Val3 = f;
    }

    public float getVal4() {
        return this.Val4;
    }

    public void setVal4(float f) {
        this.Val4 = f;
    }

    public int getInterpolationType() {
        return this.InterpolationType;
    }

    public void setInterpolationType(int n) {
        this.InterpolationType = n;
    }

    public int getAtomParameterFloat1() {
        return this.AtomParameterFloat1;
    }

    public void setAtomParameterFloat1(int n) {
        this.AtomParameterFloat1 = n;
    }

    public int getAtomParameterFloat2() {
        return this.AtomParameterFloat2;
    }

    public void setAtomParameterFloat2(int n) {
        this.AtomParameterFloat2 = n;
    }
}

