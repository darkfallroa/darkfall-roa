// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

public class SFSpecialEffectSwitchSourceTargetInformation
extends SFSpecialEffect {
    private String NewSpecialEffectName = null;

    SFSpecialEffectSwitchSourceTargetInformation() {
        this.EffectClassType = 79;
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
        this.startGenericFullEffect(this.NewSpecialEffectName, this.getSourcePosition(), this.getTargetPosition(), this.getSourceObjectGUID(), this.getTargetObjectGUID(), this.getSourceRotation());
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectSwitchSourceTargetInformation sFSpecialEffectSwitchSourceTargetInformation = (SFSpecialEffectSwitchSourceTargetInformation)sFSpecialEffect;
        sFSpecialEffectSwitchSourceTargetInformation.NewSpecialEffectName = this.NewSpecialEffectName;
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

