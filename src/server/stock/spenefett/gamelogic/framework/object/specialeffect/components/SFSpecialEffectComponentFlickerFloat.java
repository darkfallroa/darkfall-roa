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
    public void updateAtom(float f2) {
        if (this.LastTime < 0.0f || MyTime - this.LastTime > this.Period) {
            this.LastTime = MyTime;
            float f3 = this.CenterValue + 2.0f * ((float)Math.random() - 0.5f) * this.Range;
            if (this.Add) {
                float f4 = SFSpecialEffectComponentFlickerFloat.getAtomValueFloat(Atom, this.AtomParameterFloat1);
                SFSpecialEffectComponentFlickerFloat.setAtomValueFloat(Atom, this.AtomParameterFloat1, f4 + f3);
                f4 = SFSpecialEffectComponentFlickerFloat.getAtomValueFloat(Atom, this.AtomParameterFloat2);
                SFSpecialEffectComponentFlickerFloat.setAtomValueFloat(Atom, this.AtomParameterFloat2, f4 + f3);
            } else {
                SFSpecialEffectComponentFlickerFloat.setAtomValueFloat(Atom, this.AtomParameterFloat1, f3);
                SFSpecialEffectComponentFlickerFloat.setAtomValueFloat(Atom, this.AtomParameterFloat2, f3);
            }
        }
    }

    public float getCenterValue() {
        return this.CenterValue;
    }

    public void setCenterValue(float f2) {
        this.CenterValue = f2;
    }

    public float getRange() {
        return this.Range;
    }

    public void setRange(float f2) {
        this.Range = f2;
    }

    public float getPeriod() {
        return this.Period;
    }

    public void setPeriod(float f2) {
        this.Period = f2;
    }

    public boolean isAdd() {
        return this.Add;
    }

    public void setAdd(boolean bl2) {
        this.Add = bl2;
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

