// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

public class SFSpecialEffectLoop
extends SFSpecialEffect {
    private String LoopedEffectName = null;
    private int LoopCount = 1;
    private float LoopDuration = 1.0f;
    private Double LastStartTime = null;

    public SFSpecialEffectLoop() {
        this.EffectClassType = 92;
    }

    @Override
    public void setDefaultValues() {
        this.LoopedEffectName = "";
        this.LoopCount = 1;
        this.LoopDuration = 1.0f;
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (this.LoopCount > 0 && (this.LastStartTime == null || this.MessageDelegator.yx().TotalTime > this.LastStartTime + (double)this.LoopDuration)) {
            if (!this.isRelationEffect()) {
                this.startGenericMainEffect(this.LoopedEffectName, this.getTargetPosition());
            } else {
                this.startGenericRelationEffect(this.LoopedEffectName, this.getTargetPosition(), this.getTargetObjectGUID());
            }
            this.LastStartTime = this.MessageDelegator.yx().TotalTime;
            --this.LoopCount;
        }
    }

    @Override
    public void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectLoop sFSpecialEffectLoop = (SFSpecialEffectLoop)sFSpecialEffect;
        sFSpecialEffectLoop.LoopedEffectName = this.LoopedEffectName;
        sFSpecialEffectLoop.LoopCount = this.LoopCount;
        sFSpecialEffectLoop.LoopDuration = this.LoopDuration;
    }

    public String getLoopedEffectName() {
        return this.LoopedEffectName;
    }

    public void setLoopedEffectName(String string) {
        this.LoopedEffectName = string;
    }

    public int getLoopCount() {
        return this.LoopCount;
    }

    public void setLoopCount(int n2) {
        this.LoopCount = n2;
    }

    public void setLoopDuration(float f2) {
        this.LoopDuration = f2;
    }

    public float getLoopDuration() {
        return this.LoopDuration;
    }
}

