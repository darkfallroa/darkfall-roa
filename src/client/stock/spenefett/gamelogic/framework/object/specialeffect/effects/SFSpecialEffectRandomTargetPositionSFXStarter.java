// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFVector3;

public class SFSpecialEffectRandomTargetPositionSFXStarter
extends SFSpecialEffect {
    private String TargetPositionSFXName = null;
    private SFVector3 MaxRadius = null;
    private SFVector3 MinRadius = null;
    private float MinStartTime = 0.0f;
    private float MaxStartTime = 0.0f;
    private SFVector3 TargetOffset = null;
    private double NextEffectStartTime = 0.0;

    SFSpecialEffectRandomTargetPositionSFXStarter() {
        this.EffectClassType = 81;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (this.NextEffectStartTime <= this.MessageDelegator.fcs().TotalTime) {
            this.NextEffectStartTime = this.MessageDelegator.fcs().TotalTime + (double)nhd.abv(this.MinStartTime, this.MaxStartTime);
            SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
            sFVector3.add(this.TargetOffset);
            sFVector3.add(SFVector3.getRandomVectorFromMinMax(this.MinRadius, this.MaxRadius));
            if (!this.isRelationEffect()) {
                this.startGenericMainEffect(this.TargetPositionSFXName, sFVector3);
            } else {
                this.startGenericRelationEffect(this.TargetPositionSFXName, sFVector3, this.getTargetObjectGUID());
            }
        }
    }

    @Override
    protected int getMainEffectObjectType() {
        return 6;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.NextEffectStartTime = this.MessageDelegator.fcs().TotalTime;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectRandomTargetPositionSFXStarter sFSpecialEffectRandomTargetPositionSFXStarter = (SFSpecialEffectRandomTargetPositionSFXStarter)sFSpecialEffect;
        sFSpecialEffectRandomTargetPositionSFXStarter.TargetPositionSFXName = this.TargetPositionSFXName;
        sFSpecialEffectRandomTargetPositionSFXStarter.MaxRadius = this.MaxRadius;
        sFSpecialEffectRandomTargetPositionSFXStarter.MinRadius = this.MinRadius;
        sFSpecialEffectRandomTargetPositionSFXStarter.MinStartTime = this.MinStartTime;
        sFSpecialEffectRandomTargetPositionSFXStarter.MaxStartTime = this.MaxStartTime;
        sFSpecialEffectRandomTargetPositionSFXStarter.TargetOffset = this.TargetOffset;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.TargetPositionSFXName = null;
        this.MaxRadius = new SFVector3();
        this.MinRadius = new SFVector3();
        this.MinStartTime = 0.1f;
        this.MaxStartTime = 0.5f;
        this.TargetOffset = new SFVector3();
    }

    public String getTargetPositionSFXName() {
        return this.TargetPositionSFXName;
    }

    public void setTargetPositionSFXName(String string) {
        this.TargetPositionSFXName = string;
    }

    public SFVector3 getMaxRadius() {
        return this.MaxRadius;
    }

    public void setMaxRadius(SFVector3 sFVector3) {
        this.MaxRadius = sFVector3;
    }

    public SFVector3 getMinRadius() {
        return this.MinRadius;
    }

    public void setMinRadius(SFVector3 sFVector3) {
        this.MinRadius = sFVector3;
    }

    public float getMinStartTime() {
        return this.MinStartTime;
    }

    public void setMinStartTime(float f) {
        this.MinStartTime = f;
    }

    public float getMaxStartTime() {
        return this.MaxStartTime;
    }

    public void setMaxStartTime(float f) {
        this.MaxStartTime = f;
    }

    public SFVector3 getTargetOffset() {
        return this.TargetOffset;
    }

    public void setTargetOffset(SFVector3 sFVector3) {
        this.TargetOffset = sFVector3;
    }
}

