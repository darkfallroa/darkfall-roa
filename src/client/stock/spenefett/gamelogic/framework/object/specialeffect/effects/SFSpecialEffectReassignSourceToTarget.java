// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

public class SFSpecialEffectReassignSourceToTarget
extends SFSpecialEffect {
    private String NewSpecialEffectName = null;

    SFSpecialEffectReassignSourceToTarget() {
        this.EffectClassType = 63;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 6;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        if (!this.isRelationEffect()) {
            this.startGenericMainEffect(this.NewSpecialEffectName, this.getSourcePosition());
        } else {
            this.startGenericRelationEffect(this.NewSpecialEffectName, this.getSourcePosition(), this.getSourceObjectGUID());
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectReassignSourceToTarget sFSpecialEffectReassignSourceToTarget = (SFSpecialEffectReassignSourceToTarget)sFSpecialEffect;
        sFSpecialEffectReassignSourceToTarget.NewSpecialEffectName = this.NewSpecialEffectName;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.NewSpecialEffectName = "";
    }

    public String getNewSpecialEffectName() {
        return this.NewSpecialEffectName;
    }

    public void setNewSpecialEffectName(String string) {
        this.NewSpecialEffectName = string;
    }
}

