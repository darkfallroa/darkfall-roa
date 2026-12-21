// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

public class SFSpecialEffectStartEffectOnCleanup
extends SFSpecialEffect {
    private String SFXName = null;

    SFSpecialEffectStartEffectOnCleanup() {
        this.EffectClassType = 80;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        if (this.ridesShipWorldPlaced()) {
            this.startGenericMainEffectOnShip(this.SFXName, this.getTargetPosition());
        } else if (!this.isRelationEffect()) {
            this.startGenericMainEffect(this.SFXName, this.getTargetPosition());
        } else {
            this.startGenericRelationEffect(this.SFXName, this.getTargetPosition(), this.getTargetObjectGUID());
        }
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
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectStartEffectOnCleanup sFSpecialEffectStartEffectOnCleanup = (SFSpecialEffectStartEffectOnCleanup)sFSpecialEffect;
        sFSpecialEffectStartEffectOnCleanup.SFXName = this.SFXName;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.SFXName = "";
    }

    public String getSFXName() {
        return this.SFXName;
    }

    public void setSFXName(String string) {
        this.SFXName = string;
    }
}

