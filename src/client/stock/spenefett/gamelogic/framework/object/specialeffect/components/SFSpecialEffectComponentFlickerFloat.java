// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.components;

import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;

public class SFSpecialEffectComponentFlickerFloat
extends SFSpecialEffectComponent {
    private int AtomParameterFloat1 = 0;
    private int AtomParameterFloat2 = 0;
    private float CenterValue = 0.5f;
    private float Range = 0.5f;
    private float Period = 0.01f;
    private boolean Add = false;
    private float LastTime = -1.0f;

    public SFSpecialEffectComponentFlickerFloat() {
        this.ComponentType = (short)2;
    }

    @Override
    public void updateAtom(float f) {
        if (this.LastTime < 0.0f || MyTime - this.LastTime > this.Period) {
            this.LastTime = MyTime;
            float f2 = this.CenterValue + 2.0f * ((float)Math.random() - 0.5f) * this.Range;
            if (this.Add) {
                float f3 = SFSpecialEffectComponentFlickerFloat.getAtomValueFloat(Atom, this.AtomParameterFloat1);
                SFSpecialEffectComponentFlickerFloat.setAtomValueFloat(Atom, this.AtomParameterFloat1, f3 + f2);
                f3 = SFSpecialEffectComponentFlickerFloat.getAtomValueFloat(Atom, this.AtomParameterFloat2);
                SFSpecialEffectComponentFlickerFloat.setAtomValueFloat(Atom, this.AtomParameterFloat2, f3 + f2);
            } else {
                SFSpecialEffectComponentFlickerFloat.setAtomValueFloat(Atom, this.AtomParameterFloat1, f2);
                SFSpecialEffectComponentFlickerFloat.setAtomValueFloat(Atom, this.AtomParameterFloat2, f2);
            }
        }
    }

    public float getCenterValue() {
        return this.CenterValue;
    }

    public void setCenterValue(float f) {
        this.CenterValue = f;
    }

    public float getRange() {
        return this.Range;
    }

    public void setRange(float f) {
        this.Range = f;
    }

    public float getPeriod() {
        return this.Period;
    }

    public void setPeriod(float f) {
        this.Period = f;
    }

    public boolean isAdd() {
        return this.Add;
    }

    public void setAdd(boolean bl) {
        this.Add = bl;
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

