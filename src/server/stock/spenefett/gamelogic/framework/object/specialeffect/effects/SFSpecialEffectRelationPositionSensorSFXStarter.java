// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFVector3;

public class SFSpecialEffectRelationPositionSensorSFXStarter
extends SFSpecialEffect {
    private String TargetSpecialEffectName = null;
    private boolean UseRandomTimeStarting = false;
    private float MinTimePass = 0.2f;
    private float MaxTimePass = 0.4f;
    private boolean UseDistanceToStart = false;
    private float DistancePass = 1.0f;
    private bds TargetObjectSensor = null;
    private double NextStartingTime = 0.0;
    private SFVector3 PreviousStartPosition = null;
    private int TargetSpecialEffectType = -1;

    SFSpecialEffectRelationPositionSensorSFXStarter() {
        this.EffectClassType = 70;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.checkSFXStarter();
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        if (!this.isRelationEffect()) {
            return;
        }
        this.TargetSpecialEffectType = lut.Q(this.TargetSpecialEffectName);
        if (this.TargetSpecialEffectType < 0) {
            return;
        }
        this.TargetObjectSensor = this.setupPositionalSensorOnTargetObject();
        if (this.TargetObjectSensor == null) {
            return;
        }
        this.PreviousStartPosition = new SFVector3(this.getTargetPosition());
        this.NextStartingTime = (double)izc.A(0.0f, this.MaxTimePass) + this.MessageDelegator.yx().TotalTime;
    }

    @Override
    protected int getMainEffectObjectType() {
        return 6;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectRelationPositionSensorSFXStarter sFSpecialEffectRelationPositionSensorSFXStarter = (SFSpecialEffectRelationPositionSensorSFXStarter)sFSpecialEffect;
        sFSpecialEffectRelationPositionSensorSFXStarter.TargetSpecialEffectName = this.TargetSpecialEffectName;
        sFSpecialEffectRelationPositionSensorSFXStarter.UseRandomTimeStarting = this.UseRandomTimeStarting;
        sFSpecialEffectRelationPositionSensorSFXStarter.MinTimePass = this.MinTimePass;
        sFSpecialEffectRelationPositionSensorSFXStarter.MaxTimePass = this.MaxTimePass;
        sFSpecialEffectRelationPositionSensorSFXStarter.UseDistanceToStart = this.UseDistanceToStart;
        sFSpecialEffectRelationPositionSensorSFXStarter.DistancePass = this.DistancePass;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.TargetSpecialEffectName = "";
        this.UseRandomTimeStarting = true;
        this.MinTimePass = 0.2f;
        this.MaxTimePass = 0.4f;
        this.UseDistanceToStart = false;
        this.DistancePass = 1.0f;
    }

    private void checkSFXStarter() {
        if (this.TargetObjectSensor == null) {
            return;
        }
        if (this.UseRandomTimeStarting) {
            if (this.NextStartingTime > this.MessageDelegator.yx().TotalTime) {
                return;
            }
            this.NextStartingTime = (double)izc.A(this.MinTimePass, this.MaxTimePass) + this.MessageDelegator.yx().TotalTime;
        } else if (this.UseDistanceToStart) {
            SFVector3 sFVector3 = new SFVector3(this.TargetObjectSensor.getPosition());
            sFVector3.subtract(this.PreviousStartPosition);
            float f2 = sFVector3.length();
            if (f2 < this.DistancePass) {
                return;
            }
        } else {
            return;
        }
        this.PreviousStartPosition = new SFVector3(this.TargetObjectSensor.getPosition());
        this.startGenericMainEffect(this.TargetSpecialEffectType, new SFVector3(this.PreviousStartPosition));
    }

    public String getTargetSpecialEffectName() {
        return this.TargetSpecialEffectName;
    }

    public void setTargetSpecialEffectName(String string) {
        this.TargetSpecialEffectName = string;
    }

    public boolean isUseRandomTimeStarting() {
        return this.UseRandomTimeStarting;
    }

    public void setUseRandomTimeStarting(boolean bl2) {
        this.UseRandomTimeStarting = bl2;
    }

    public float getMinTimePass() {
        return this.MinTimePass;
    }

    public void setMinTimePass(float f2) {
        this.MinTimePass = f2;
    }

    public float getMaxTimePass() {
        return this.MaxTimePass;
    }

    public void setMaxTimePass(float f2) {
        this.MaxTimePass = f2;
    }

    public boolean isUseDistanceToStart() {
        return this.UseDistanceToStart;
    }

    public void setUseDistanceToStart(boolean bl2) {
        this.UseDistanceToStart = bl2;
    }

    public float getDistancePass() {
        return this.DistancePass;
    }

    public void setDistancePass(float f2) {
        this.DistancePass = f2;
    }
}

