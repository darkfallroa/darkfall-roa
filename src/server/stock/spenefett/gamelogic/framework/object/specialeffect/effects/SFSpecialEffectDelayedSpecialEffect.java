// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

public class SFSpecialEffectDelayedSpecialEffect
extends SFSpecialEffect {
    private String DelayedSpecialEffectName = null;
    private float DelayTime = 0.0f;
    private boolean EffectStarted = false;

    SFSpecialEffectDelayedSpecialEffect() {
        this.EffectClassType = 62;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (this.EffectStarted) {
            return;
        }
        if (this.StartTime.TotalTime + (double)this.DelayTime < this.MessageDelegator.yx().TotalTime) {
            if (!this.isRelationEffect()) {
                this.startGenericMainEffect(this.DelayedSpecialEffectName, this.getTargetPosition());
            } else {
                this.startGenericRelationEffect(this.DelayedSpecialEffectName, this.getTargetPosition(), this.getTargetObjectGUID());
            }
            this.EffectStarted = true;
        }
    }

    @Override
    protected int getMainEffectObjectType() {
        return 6;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectDelayedSpecialEffect sFSpecialEffectDelayedSpecialEffect = (SFSpecialEffectDelayedSpecialEffect)sFSpecialEffect;
        sFSpecialEffectDelayedSpecialEffect.DelayedSpecialEffectName = this.DelayedSpecialEffectName;
        sFSpecialEffectDelayedSpecialEffect.DelayTime = this.DelayTime;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.DelayedSpecialEffectName = "";
        this.DelayTime = 0.0f;
    }

    public float getDelayTime() {
        return this.DelayTime;
    }

    public void setDelayTime(float f2) {
        this.DelayTime = f2;
    }

    public String getDelayedSpecialEffectName() {
        return this.DelayedSpecialEffectName;
    }

    public void setDelayedSpecialEffectName(String string) {
        this.DelayedSpecialEffectName = string;
    }
}

