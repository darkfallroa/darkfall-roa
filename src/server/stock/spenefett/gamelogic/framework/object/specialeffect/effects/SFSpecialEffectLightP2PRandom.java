// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectSphericalLightAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectLightP2PRandom
extends SFSpecialEffect {
    private SFSpecialEffectSphericalLightAtom SphericalLight = null;
    private kaj Trajectory = null;
    private SFVector3 Point1 = null;
    private SFVector3 Point2 = null;
    private float Speed = 1.0f;
    private float StepLengthMin = 1.0f;
    private float StepLengthMax = 2.0f;
    private float Radius = 2.0f;
    private float MaxTurnAngle = 1.0f;
    private boolean LinearInterpolation = false;
    private boolean UseSourceAndTargetPosition = false;
    private boolean SetupSourceAndTargetSensors = false;
    private boolean InnerOn = false;
    private boolean OuterOn = true;
    private float OuterRadius = 10.0f;
    private float InnerRadius = 3.0f;
    private String TextureName = null;
    private float InnerIntensity = 0.0f;
    private SFColorRGBA InnerColor = null;
    private int OuterColorNumber = 7;
    private float ExpandPercentTime = 0.0f;
    private float RetractPercentTime = 0.0f;
    private double EndStartTime;
    private double StartEndTime;
    private kli TheRelation = null;
    private bds TargetObjectSensor = null;
    private bds SourceObjectSensor = null;

    SFSpecialEffectLightP2PRandom() {
        this.EffectClassType = 22;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeLight();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateTrajectory();
        this.updateLight();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 2;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.setupTrajectory();
        this.setupLight();
        if (this.isRelationEffect()) {
            this.TheRelation = this.setupPositionalRelation(this.getTargetObjectGUID(), this.SphericalLight.getGUID(), this.getMainEffectObjectType());
        }
        if (this.SetupSourceAndTargetSensors) {
            assert (this.getTargetObjectGUID() != null);
            assert (this.getSourceObjectGUID() != null);
            this.TargetObjectSensor = this.setupPositionalSensorOnTargetObject();
            this.SourceObjectSensor = this.setupPositionalSensorOnSourceObject();
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectLightP2PRandom sFSpecialEffectLightP2PRandom = (SFSpecialEffectLightP2PRandom)sFSpecialEffect;
        sFSpecialEffectLightP2PRandom.Point1 = this.Point1;
        sFSpecialEffectLightP2PRandom.Point2 = this.Point2;
        sFSpecialEffectLightP2PRandom.Speed = this.Speed;
        sFSpecialEffectLightP2PRandom.StepLengthMin = this.StepLengthMin;
        sFSpecialEffectLightP2PRandom.StepLengthMax = this.StepLengthMax;
        sFSpecialEffectLightP2PRandom.Radius = this.Radius;
        sFSpecialEffectLightP2PRandom.MaxTurnAngle = this.MaxTurnAngle;
        sFSpecialEffectLightP2PRandom.LinearInterpolation = this.LinearInterpolation;
        sFSpecialEffectLightP2PRandom.UseSourceAndTargetPosition = this.UseSourceAndTargetPosition;
        sFSpecialEffectLightP2PRandom.SetupSourceAndTargetSensors = this.SetupSourceAndTargetSensors;
        sFSpecialEffectLightP2PRandom.InnerOn = this.InnerOn;
        sFSpecialEffectLightP2PRandom.OuterOn = this.OuterOn;
        sFSpecialEffectLightP2PRandom.OuterRadius = this.OuterRadius;
        sFSpecialEffectLightP2PRandom.InnerRadius = this.InnerRadius;
        sFSpecialEffectLightP2PRandom.TextureName = this.TextureName;
        sFSpecialEffectLightP2PRandom.InnerIntensity = this.InnerIntensity;
        sFSpecialEffectLightP2PRandom.InnerColor = this.InnerColor;
        sFSpecialEffectLightP2PRandom.OuterColorNumber = this.OuterColorNumber;
        sFSpecialEffectLightP2PRandom.ExpandPercentTime = this.ExpandPercentTime;
        sFSpecialEffectLightP2PRandom.RetractPercentTime = this.RetractPercentTime;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.Point1 = new SFVector3();
        this.Point2 = new SFVector3();
        this.Speed = 1.0f;
        this.StepLengthMin = 1.0f;
        this.StepLengthMax = 2.0f;
        this.Radius = 2.0f;
        this.MaxTurnAngle = 1.0f;
        this.LinearInterpolation = false;
        this.UseSourceAndTargetPosition = false;
        this.SetupSourceAndTargetSensors = false;
        this.InnerOn = false;
        this.OuterOn = true;
        this.OuterRadius = 10.0f;
        this.InnerRadius = 3.0f;
        this.TextureName = null;
        this.InnerIntensity = 1.0f;
        this.InnerColor = SFColorRGBA.BRIGHT_WHITE;
        this.OuterColorNumber = 7;
        this.ExpandPercentTime = 0.0f;
        this.RetractPercentTime = 0.0f;
    }

    private void setupTrajectory() {
        this.Trajectory = new kaj();
        if (this.UseSourceAndTargetPosition) {
            SFVector3 sFVector3 = new SFVector3(this.Point1);
            if (this.getSourcePosition() != null) {
                sFVector3.add(this.getSourcePosition());
            } else {
                sFVector3.add(this.getTargetPosition());
            }
            SFVector3 sFVector32 = new SFVector3(this.Point2);
            sFVector32.add(this.getTargetPosition());
            this.Trajectory.p(sFVector3, sFVector32);
        } else if (this.isRelationEffect()) {
            this.Trajectory.p(this.Point1, this.Point2);
        } else {
            SFVector3 sFVector3 = new SFVector3(this.Point1);
            sFVector3.add(this.getTargetPosition());
            SFVector3 sFVector33 = new SFVector3(this.Point2);
            sFVector33.add(this.getTargetPosition());
            this.Trajectory.p(sFVector3, sFVector33);
        }
        this.Trajectory.setMaxTurnAngle(this.MaxTurnAngle);
        this.Trajectory.setRadius(this.Radius);
        this.Trajectory.setSpeed(this.Speed);
        this.Trajectory.setStepLengthMax(this.StepLengthMax);
        this.Trajectory.setStepLengthMin(this.StepLengthMin);
        this.Trajectory.setLinearInterpolation(this.LinearInterpolation);
    }

    private void setupLight() {
        this.SphericalLight = (SFSpecialEffectSphericalLightAtom)AtomFactory.createSpecialEffectAtom(21);
        this.SphericalLight.setGUID(this.getMainAtomGuid());
        this.SphericalLight.setActive(true);
        this.SphericalLight.setDefaultValues();
        this.SphericalLight.setInnerColor(this.InnerColor);
        this.SphericalLight.setInnerIntensity(this.InnerIntensity);
        this.SphericalLight.setInnerOn(this.InnerOn);
        if (this.hasInfiniteDuration()) {
            this.SphericalLight.setInnerRadius(this.InnerRadius);
            this.SphericalLight.setOuterRadius(this.OuterRadius);
        } else {
            this.SphericalLight.setInnerRadius(0.0f);
            this.SphericalLight.setOuterRadius(0.0f);
            this.EndStartTime = this.getDuration() * (double)this.ExpandPercentTime;
            this.StartEndTime = this.getDuration() * (double)(1.0f - this.RetractPercentTime);
        }
        this.SphericalLight.setOn(true);
        this.SphericalLight.setOuterColorNumber(this.OuterColorNumber);
        this.SphericalLight.setOuterOn(this.OuterOn);
        SFVector3 sFVector3 = this.Trajectory.u(this.CurrentTime.TotalTime);
        this.SphericalLight.setPosition(sFVector3);
        this.SphericalLight.setTextureName(this.TextureName);
        this.MessageDelegator.a(this.SphericalLight);
    }

    private void updateTrajectory() {
        if (this.SetupSourceAndTargetSensors) {
            SFVector3 sFVector3;
            if (this.SourceObjectSensor != null) {
                sFVector3 = new SFVector3(this.SourceObjectSensor.getPosition());
                sFVector3.add(this.Point1);
                this.Trajectory.cM(sFVector3);
            }
            if (this.TargetObjectSensor != null) {
                sFVector3 = new SFVector3(this.TargetObjectSensor.getPosition());
                sFVector3.add(this.Point2);
                this.Trajectory.setPoint1(sFVector3);
            }
        }
    }

    private void updateLight() {
        SFVector3 sFVector3 = this.Trajectory.u(this.CurrentTime.TotalTime);
        if (this.TheRelation != null) {
            this.TheRelation.setDeltaPos(sFVector3);
        } else {
            this.SphericalLight.setPosition(sFVector3);
        }
        if (this.hasInfiniteDuration()) {
            return;
        }
        if (this.ExpandPercentTime != 0.0f && this.RetractPercentTime != 0.0f) {
            float f2 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            this.SphericalLight.setOuterRadius(f2 * this.OuterRadius);
            this.SphericalLight.setInnerRadius(f2 * this.InnerRadius);
        }
    }

    private void removeLight() {
        if (this.SphericalLight != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.SphericalLight);
            this.SphericalLight = null;
        }
    }

    public float getExpandPercentTime() {
        return this.ExpandPercentTime;
    }

    public void setExpandPercentTime(float f2) {
        this.ExpandPercentTime = f2;
    }

    public SFColorRGBA getInnerColor() {
        return this.InnerColor;
    }

    public void setInnerColor(SFColorRGBA sFColorRGBA) {
        this.InnerColor = sFColorRGBA;
    }

    public float getInnerIntensity() {
        return this.InnerIntensity;
    }

    public void setInnerIntensity(float f2) {
        this.InnerIntensity = f2;
    }

    public boolean isInnerOn() {
        return this.InnerOn;
    }

    public void setInnerOn(boolean bl2) {
        this.InnerOn = bl2;
    }

    public float getInnerRadius() {
        return this.InnerRadius;
    }

    public void setInnerRadius(float f2) {
        this.InnerRadius = f2;
    }

    public boolean isLinearInterpolation() {
        return this.LinearInterpolation;
    }

    public void setLinearInterpolation(boolean bl2) {
        this.LinearInterpolation = bl2;
    }

    public float getMaxTurnAngle() {
        return this.MaxTurnAngle;
    }

    public void setMaxTurnAngle(float f2) {
        this.MaxTurnAngle = f2;
    }

    public int getOuterColorNumber() {
        return this.OuterColorNumber;
    }

    public void setOuterColorNumber(int n2) {
        this.OuterColorNumber = n2;
    }

    public boolean isOuterOn() {
        return this.OuterOn;
    }

    public void setOuterOn(boolean bl2) {
        this.OuterOn = bl2;
    }

    public float getOuterRadius() {
        return this.OuterRadius;
    }

    public void setOuterRadius(float f2) {
        this.OuterRadius = f2;
    }

    public SFVector3 getPoint1() {
        return this.Point1;
    }

    public void setPoint1(SFVector3 sFVector3) {
        this.Point1 = sFVector3;
    }

    public SFVector3 getPoint2() {
        return this.Point2;
    }

    public void setPoint2(SFVector3 sFVector3) {
        this.Point2 = sFVector3;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    public float getRetractPercentTime() {
        return this.RetractPercentTime;
    }

    public void setRetractPercentTime(float f2) {
        this.RetractPercentTime = f2;
    }

    public boolean isSetupSourceAndTargetSensors() {
        return this.SetupSourceAndTargetSensors;
    }

    public void setSetupSourceAndTargetSensors(boolean bl2) {
        this.SetupSourceAndTargetSensors = bl2;
    }

    public float getSpeed() {
        return this.Speed;
    }

    public void setSpeed(float f2) {
        this.Speed = f2;
    }

    public float getStepLengthMax() {
        return this.StepLengthMax;
    }

    public void setStepLengthMax(float f2) {
        this.StepLengthMax = f2;
    }

    public float getStepLengthMin() {
        return this.StepLengthMin;
    }

    public void setStepLengthMin(float f2) {
        this.StepLengthMin = f2;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public boolean isUseSourceAndTargetPosition() {
        return this.UseSourceAndTargetPosition;
    }

    public void setUseSourceAndTargetPosition(boolean bl2) {
        this.UseSourceAndTargetPosition = bl2;
    }
}

