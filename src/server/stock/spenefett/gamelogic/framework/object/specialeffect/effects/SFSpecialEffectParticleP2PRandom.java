// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectTracerAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectParticleP2PRandom
extends SFSpecialEffect {
    private SFSpecialEffectParticleAtom Particle = null;
    private kaj Trajectory = null;
    private SFSpecialEffectTracerAtom Tracer = null;
    private SFVector3 Point1 = null;
    private SFVector3 Point2 = null;
    private float Speed = 0.2f;
    private float StepLengthMin = 1.0f;
    private float StepLengthMax = 2.0f;
    private float Radius = 2.0f;
    private float MaxTurnAngle = 1.0f;
    private float MaxRadiusDelta = 1.0f;
    private boolean LinearInterpolation = false;
    private String TextureName = null;
    private int NumTextures = 1;
    private SFColorRGBA StartColor = null;
    private SFColorRGBA EndColor = null;
    private int NumParticles = 1;
    private float WindInfluence = 0.0f;
    private float GravityInfluence = 0.0f;
    private float StartScale = 1.0f;
    private float EndScale = 1.0f;
    private float StartRotation = 0.0f;
    private float EndRotation = 0.0f;
    private float RotationTurbulencePercent = 0.0f;
    private float ScaleTurbulencePercent = 0.0f;
    private float ColorTurbulencePercent = 0.0f;
    private float OffsetScale = 0.5f;
    private float StartSpeed = 1.0f;
    private float Acceleration = 1.0f;
    private float ParticleLifeTime = 1.0f;
    private float AnimationFrequency = 1.0f;
    private SFVector3 StartDirection = null;
    private boolean UseTrail = false;
    private float TrailAcceleration = 1.0f;
    private float TrailLength = 10.0f;
    protected float ExpandPercentTime = 0.0f;
    protected float RetractPercentTime = 0.0f;
    private boolean UseSourceAndTargetPosition = false;
    private boolean SetupSourceAndTargetSensors = false;
    private boolean UsePower = false;
    private boolean UseTracer = false;
    private float TracerScale = 0.2f;
    private SFColorRGBA TracerColorStart = null;
    private SFColorRGBA TracerColorEnd = null;
    private int NumberOfTracerPoints = 10;
    private boolean TracerFaceCamera = false;
    private double EndStartTime;
    private double StartEndTime;
    private kli TheRelation = null;
    private bds TargetObjectSensor = null;
    private bds SourceObjectSensor = null;
    private SFVector3 PreviousSamplePos = null;
    private boolean UseHDRLParticles = false;
    private float MotionBlurModifier = 0.0f;

    SFSpecialEffectParticleP2PRandom() {
        this.EffectClassType = 25;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeObject();
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.setupTrajectory();
        this.createObject();
        if (this.isRelationEffect()) {
            this.TheRelation = this.setupPositionalRelation(this.getTargetObjectGUID(), this.Particle.getGUID(), this.getMainEffectObjectType());
        }
        if (this.SetupSourceAndTargetSensors) {
            assert (this.getTargetObjectGUID() != null);
            assert (this.getSourceObjectGUID() != null);
            this.TargetObjectSensor = this.setupPositionalSensorOnTargetObject();
            this.SourceObjectSensor = this.setupPositionalSensorOnSourceObject();
        }
        if (this.UseTracer) {
            this.setupTracer();
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateTrajectory();
        if (!this.UpdateOutsideCameraRange && this.isCameraReady() && this.TheRelation == null) {
            float f2;
            if (this.CheckRangeTimeBased) {
                if (this.LastRangeCheckTime + this.RecheckTime > this.CurrentTime.TotalTime) {
                    if (this.InsideLastCheck) {
                        this.updateObject();
                    }
                    return;
                }
                this.updateRangeCheckTime();
            }
            if ((f2 = kno.d(this.getCameraReadOnlyPosition(), this.Trajectory.bWp(), this.Trajectory.bWq())) < this.getMaxCamDistUpdateSpecialEffect()) {
                this.InsideLastCheck = true;
                this.updateObject();
            } else {
                this.InsideLastCheck = false;
            }
        } else {
            this.updateObject();
        }
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    protected void removeObject() {
        if (this.Particle != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Particle);
            this.Particle = null;
        }
        if (this.Tracer != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Tracer);
            this.Tracer = null;
        }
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
        this.Trajectory.setMaxRadiusDelta(this.getMaxRadiusDelta());
    }

    private void setupTracer() {
        this.Tracer = (SFSpecialEffectTracerAtom)AtomFactory.createSpecialEffectAtom(19);
        assert (this.Tracer != null);
        this.Tracer.setGUID(this.getNewEffectGuid());
        this.Tracer.setTracerTargetObjectGUID(this.Particle.getGUID());
        this.Tracer.setActive(true);
        this.Tracer.setTracerCreationType(0);
        SFVector3 sFVector3 = new SFVector3(0.5f, 0.0f, 0.0f);
        SFVector3 sFVector32 = new SFVector3(-0.5f, 0.0f, 0.0f);
        sFVector3.multiply(this.TracerScale);
        sFVector32.multiply(this.TracerScale);
        this.Tracer.setFirstPoint(sFVector3);
        this.Tracer.setSecondPoint(sFVector32);
        this.Tracer.setOffset(new SFVector3());
        this.Tracer.setFallOff(true);
        this.Tracer.setTracerColorStart(this.TracerColorStart);
        this.Tracer.setTracerColorEnd(this.TracerColorEnd);
        this.Tracer.setMaxNumberOfTracePoints(this.NumberOfTracerPoints);
        this.Tracer.setUpperTransparencyEnd(this.TracerColorEnd.a);
        this.Tracer.setUpperTransparencyStart(this.TracerColorStart.a);
        this.Tracer.setLowerTransparencyEnd(this.TracerColorEnd.a);
        this.Tracer.setLowerTransparencyStart(this.TracerColorStart.a);
        this.Tracer.setScale(1.0f);
        this.Tracer.setFaceCamera(this.TracerFaceCamera);
        this.Tracer.setEnabled(true);
        this.MessageDelegator.a(this.Tracer);
    }

    protected void createObject() {
        this.EndStartTime = this.getDuration() * (double)this.ExpandPercentTime;
        this.StartEndTime = this.getDuration() * (double)(1.0f - this.RetractPercentTime);
        this.Particle = (SFSpecialEffectParticleAtom)AtomFactory.createSpecialEffectAtom(14);
        this.Particle.setGUID(this.getMainAtomGuid());
        this.Particle.setParticleOffsetScale(this.OffsetScale);
        this.Particle.setActive(true);
        this.Particle.setEndColor(this.EndColor);
        this.Particle.setEndRotation(this.EndRotation);
        this.Particle.setEndScale(this.EndScale);
        this.Particle.setGravityInfluence(this.GravityInfluence);
        this.Particle.setNumParticles(this.NumParticles);
        this.Particle.setNumTextures(this.NumTextures);
        this.Particle.setParticleAcceleration(this.Acceleration);
        this.Particle.setParticleLifeTime(this.ParticleLifeTime);
        this.Particle.setAnimationFrequency(this.getAnimationFrequency());
        this.Particle.setStartColor(this.StartColor);
        this.Particle.setEndColor(this.EndColor);
        this.Particle.setUseHDRParticles(this.UseHDRLParticles);
        this.Particle.setMotionBlurMultiplier(this.MotionBlurModifier);
        this.updateFade();
        SFVector3 sFVector3 = this.Trajectory.u(this.MessageDelegator.yx().TotalTime);
        this.Particle.setParticlePosition(sFVector3);
        this.PreviousSamplePos = sFVector3;
        this.Particle.setParticleStartDirection(this.StartDirection);
        this.Particle.setParticleStartSpeed(this.StartSpeed);
        if (this.UseTrail) {
            this.Particle.setPullAcceleration(this.TrailAcceleration);
            this.Particle.setPullPoint(sFVector3);
        } else {
            this.Particle.setPullAcceleration(0.0f);
            this.Particle.setPullPoint(new SFVector3());
        }
        this.Particle.setRotationTurbulencePercent(this.RotationTurbulencePercent);
        this.Particle.setScaleTurbulencePercent(this.ScaleTurbulencePercent);
        this.Particle.setColorTurbulencePercent(this.ColorTurbulencePercent);
        this.Particle.setStartColor(this.StartColor);
        this.Particle.setStartRotation(this.StartRotation);
        this.Particle.setStartScale(this.StartScale);
        this.Particle.setTextureName(this.TextureName);
        this.Particle.setWindInfluence(this.WindInfluence);
        this.sendAtomOverideToChildren(this.Particle);
        this.MessageDelegator.a(this.Particle);
    }

    protected void updateFade() {
        if (!this.hasInfiniteDuration()) {
            float f2 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            if (SFColorRGBA.isAGreaterThanB(this.StartColor, this.EndColor)) {
                SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.EndColor, this.StartColor, f2);
                this.Particle.setStartColor(sFColorRGBA);
            } else {
                SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.StartColor, this.EndColor, f2);
                this.Particle.setEndColor(sFColorRGBA);
            }
        }
    }

    protected void updateObject() {
        this.updateFade();
        SFVector3 sFVector3 = this.Trajectory.u(this.MessageDelegator.yx().TotalTime);
        if (this.TheRelation != null) {
            this.TheRelation.setDeltaPos(sFVector3);
        } else {
            this.Particle.setParticlePosition(sFVector3);
        }
        if (this.UseTrail) {
            if (this.isRelationEffect()) {
                SFVector3 sFVector32 = new SFVector3(this.TargetObjectSensor.getPosition());
                sFVector32.add(sFVector3);
                SFVector3 sFVector33 = new SFVector3(this.TargetObjectSensor.JR());
                sFVector33.add(this.PreviousSamplePos);
                SFVector3 sFVector34 = new SFVector3(sFVector32);
                sFVector34.subtract(sFVector33);
                sFVector34.normalize();
                sFVector34.multiply(this.TrailLength);
                sFVector34.add(sFVector32);
                this.Particle.setParticlePosition(sFVector34);
            } else {
                this.Particle.setPullPoint(this.PreviousSamplePos);
            }
        }
        this.PreviousSamplePos = sFVector3;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.Point1 = new SFVector3(1.0f, 0.0f, 0.0f);
        this.Point2 = new SFVector3(-1.0f, 0.0f, 0.0f);
        this.Speed = 1.0f;
        this.StepLengthMin = 1.0f;
        this.StepLengthMax = 2.0f;
        this.Radius = 2.0f;
        this.MaxTurnAngle = 1.0f;
        this.LinearInterpolation = false;
        this.MaxRadiusDelta = 0.1f;
        this.TextureName = null;
        this.NumTextures = 1;
        this.StartColor = SFColorRGBA.BRIGHT_WHITE;
        this.EndColor = SFColorRGBA.BRIGHT_WHITE;
        this.NumParticles = 1;
        this.WindInfluence = 0.0f;
        this.GravityInfluence = 0.0f;
        this.StartScale = 1.0f;
        this.EndScale = 1.0f;
        this.StartRotation = 0.0f;
        this.EndRotation = 0.0f;
        this.RotationTurbulencePercent = 0.0f;
        this.ScaleTurbulencePercent = 0.0f;
        this.ColorTurbulencePercent = 0.0f;
        this.OffsetScale = 0.5f;
        this.StartSpeed = 1.0f;
        this.Acceleration = 1.0f;
        this.ParticleLifeTime = 1.0f;
        this.AnimationFrequency = 1.0f;
        this.StartDirection = new SFVector3();
        this.UseTrail = false;
        this.TrailAcceleration = 1.0f;
        this.TrailLength = 10.0f;
        this.ExpandPercentTime = 0.0f;
        this.RetractPercentTime = 0.0f;
        this.UseSourceAndTargetPosition = false;
        this.SetupSourceAndTargetSensors = false;
        this.UsePower = false;
        this.UseTracer = false;
        this.TracerScale = 0.2f;
        this.TracerColorStart = SFColorRGBA.BRIGHT_WHITE;
        this.TracerColorEnd = SFColorRGBA.BRIGHT_WHITE;
        this.NumberOfTracerPoints = 10;
        this.TracerFaceCamera = false;
        this.UseHDRLParticles = false;
        this.MotionBlurModifier = 0.0f;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectParticleP2PRandom sFSpecialEffectParticleP2PRandom = (SFSpecialEffectParticleP2PRandom)sFSpecialEffect;
        sFSpecialEffectParticleP2PRandom.Point1 = this.Point1;
        sFSpecialEffectParticleP2PRandom.Point2 = this.Point2;
        sFSpecialEffectParticleP2PRandom.Speed = this.Speed;
        sFSpecialEffectParticleP2PRandom.StepLengthMin = this.StepLengthMin;
        sFSpecialEffectParticleP2PRandom.StepLengthMax = this.StepLengthMax;
        sFSpecialEffectParticleP2PRandom.Radius = this.Radius;
        sFSpecialEffectParticleP2PRandom.MaxTurnAngle = this.MaxTurnAngle;
        sFSpecialEffectParticleP2PRandom.LinearInterpolation = this.LinearInterpolation;
        sFSpecialEffectParticleP2PRandom.MaxRadiusDelta = this.MaxRadiusDelta;
        sFSpecialEffectParticleP2PRandom.TextureName = this.TextureName;
        sFSpecialEffectParticleP2PRandom.NumTextures = this.NumTextures;
        sFSpecialEffectParticleP2PRandom.StartColor = this.StartColor;
        sFSpecialEffectParticleP2PRandom.EndColor = this.EndColor;
        sFSpecialEffectParticleP2PRandom.NumParticles = this.NumParticles;
        sFSpecialEffectParticleP2PRandom.WindInfluence = this.WindInfluence;
        sFSpecialEffectParticleP2PRandom.GravityInfluence = this.GravityInfluence;
        sFSpecialEffectParticleP2PRandom.StartScale = this.StartScale;
        sFSpecialEffectParticleP2PRandom.EndScale = this.EndScale;
        sFSpecialEffectParticleP2PRandom.StartRotation = this.StartRotation;
        sFSpecialEffectParticleP2PRandom.EndRotation = this.EndRotation;
        sFSpecialEffectParticleP2PRandom.RotationTurbulencePercent = this.RotationTurbulencePercent;
        sFSpecialEffectParticleP2PRandom.ScaleTurbulencePercent = this.ScaleTurbulencePercent;
        sFSpecialEffectParticleP2PRandom.ColorTurbulencePercent = this.ColorTurbulencePercent;
        sFSpecialEffectParticleP2PRandom.OffsetScale = this.OffsetScale;
        sFSpecialEffectParticleP2PRandom.StartSpeed = this.StartSpeed;
        sFSpecialEffectParticleP2PRandom.Acceleration = this.Acceleration;
        sFSpecialEffectParticleP2PRandom.ParticleLifeTime = this.ParticleLifeTime;
        sFSpecialEffectParticleP2PRandom.StartDirection = this.StartDirection;
        sFSpecialEffectParticleP2PRandom.UseTrail = this.UseTrail;
        sFSpecialEffectParticleP2PRandom.TrailAcceleration = this.TrailAcceleration;
        sFSpecialEffectParticleP2PRandom.TrailLength = this.TrailLength;
        sFSpecialEffectParticleP2PRandom.ExpandPercentTime = this.ExpandPercentTime;
        sFSpecialEffectParticleP2PRandom.RetractPercentTime = this.RetractPercentTime;
        sFSpecialEffectParticleP2PRandom.UseSourceAndTargetPosition = this.UseSourceAndTargetPosition;
        sFSpecialEffectParticleP2PRandom.SetupSourceAndTargetSensors = this.SetupSourceAndTargetSensors;
        sFSpecialEffectParticleP2PRandom.UsePower = this.UsePower;
        sFSpecialEffectParticleP2PRandom.UseTracer = this.UseTracer;
        sFSpecialEffectParticleP2PRandom.TracerScale = this.TracerScale;
        sFSpecialEffectParticleP2PRandom.TracerColorStart = this.TracerColorStart;
        sFSpecialEffectParticleP2PRandom.TracerColorEnd = this.TracerColorEnd;
        sFSpecialEffectParticleP2PRandom.NumberOfTracerPoints = this.NumberOfTracerPoints;
        sFSpecialEffectParticleP2PRandom.TracerFaceCamera = this.TracerFaceCamera;
        sFSpecialEffectParticleP2PRandom.AnimationFrequency = this.AnimationFrequency;
        sFSpecialEffectParticleP2PRandom.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectParticleP2PRandom.MotionBlurModifier = this.MotionBlurModifier;
    }

    public float getAcceleration() {
        return this.Acceleration;
    }

    public void setAcceleration(float f2) {
        this.Acceleration = f2;
    }

    public float getColorTurbulencePercent() {
        return this.ColorTurbulencePercent;
    }

    public void setColorTurbulencePercent(float f2) {
        this.ColorTurbulencePercent = f2;
    }

    public SFColorRGBA getEndColor() {
        return this.EndColor;
    }

    public void setEndColor(SFColorRGBA sFColorRGBA) {
        this.EndColor = sFColorRGBA;
    }

    public float getEndRotation() {
        return this.EndRotation;
    }

    public void setEndRotation(float f2) {
        this.EndRotation = f2;
    }

    public float getEndScale() {
        return this.EndScale;
    }

    public void setEndScale(float f2) {
        this.EndScale = f2;
    }

    public float getGravityInfluence() {
        return this.GravityInfluence;
    }

    public void setGravityInfluence(float f2) {
        this.GravityInfluence = f2;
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

    public int getNumberOfTracerPoints() {
        return this.NumberOfTracerPoints;
    }

    public void setNumberOfTracerPoints(int n2) {
        this.NumberOfTracerPoints = n2;
    }

    public int getNumParticles() {
        return this.NumParticles;
    }

    public void setNumParticles(int n2) {
        this.NumParticles = n2;
    }

    public int getNumTextures() {
        return this.NumTextures;
    }

    public void setNumTextures(int n2) {
        this.NumTextures = n2;
    }

    public float getOffsetScale() {
        return this.OffsetScale;
    }

    public void setOffsetScale(float f2) {
        this.OffsetScale = f2;
    }

    public SFSpecialEffectParticleAtom getParticle() {
        return this.Particle;
    }

    public void setParticle(SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom) {
        this.Particle = sFSpecialEffectParticleAtom;
    }

    public float getParticleLifeTime() {
        return this.ParticleLifeTime;
    }

    public void setParticleLifeTime(float f2) {
        this.ParticleLifeTime = f2;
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

    public float getRotationTurbulencePercent() {
        return this.RotationTurbulencePercent;
    }

    public void setRotationTurbulencePercent(float f2) {
        this.RotationTurbulencePercent = f2;
    }

    public float getScaleTurbulencePercent() {
        return this.ScaleTurbulencePercent;
    }

    public void setScaleTurbulencePercent(float f2) {
        this.ScaleTurbulencePercent = f2;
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

    public SFColorRGBA getStartColor() {
        return this.StartColor;
    }

    public void setStartColor(SFColorRGBA sFColorRGBA) {
        this.StartColor = sFColorRGBA;
    }

    public SFVector3 getStartDirection() {
        return this.StartDirection;
    }

    public void setStartDirection(SFVector3 sFVector3) {
        this.StartDirection = sFVector3;
    }

    public float getStartRotation() {
        return this.StartRotation;
    }

    public void setStartRotation(float f2) {
        this.StartRotation = f2;
    }

    public float getStartScale() {
        return this.StartScale;
    }

    public void setStartScale(float f2) {
        this.StartScale = f2;
    }

    public float getStartSpeed() {
        return this.StartSpeed;
    }

    public void setStartSpeed(float f2) {
        this.StartSpeed = f2;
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

    public SFColorRGBA getTracerColorEnd() {
        return this.TracerColorEnd;
    }

    public void setTracerColorEnd(SFColorRGBA sFColorRGBA) {
        this.TracerColorEnd = sFColorRGBA;
    }

    public SFColorRGBA getTracerColorStart() {
        return this.TracerColorStart;
    }

    public void setTracerColorStart(SFColorRGBA sFColorRGBA) {
        this.TracerColorStart = sFColorRGBA;
    }

    public boolean isTracerFaceCamera() {
        return this.TracerFaceCamera;
    }

    public void setTracerFaceCamera(boolean bl2) {
        this.TracerFaceCamera = bl2;
    }

    public float getTracerScale() {
        return this.TracerScale;
    }

    public void setTracerScale(float f2) {
        this.TracerScale = f2;
    }

    public float getTrailAcceleration() {
        return this.TrailAcceleration;
    }

    public void setTrailAcceleration(float f2) {
        this.TrailAcceleration = f2;
    }

    public float getTrailLength() {
        return this.TrailLength;
    }

    public void setTrailLength(float f2) {
        this.TrailLength = f2;
    }

    public kaj getTrajectory() {
        return this.Trajectory;
    }

    public void setTrajectory(kaj kaj2) {
        this.Trajectory = kaj2;
    }

    public boolean isUsePower() {
        return this.UsePower;
    }

    public void setUsePower(boolean bl2) {
        this.UsePower = bl2;
    }

    public boolean isUseSourceAndTargetPosition() {
        return this.UseSourceAndTargetPosition;
    }

    public void setUseSourceAndTargetPosition(boolean bl2) {
        this.UseSourceAndTargetPosition = bl2;
    }

    public boolean isUseTracer() {
        return this.UseTracer;
    }

    public void setUseTracer(boolean bl2) {
        this.UseTracer = bl2;
    }

    public boolean isUseTrail() {
        return this.UseTrail;
    }

    public void setUseTrail(boolean bl2) {
        this.UseTrail = bl2;
    }

    public float getWindInfluence() {
        return this.WindInfluence;
    }

    public void setWindInfluence(float f2) {
        this.WindInfluence = f2;
    }

    public float getExpandPercentTime() {
        return this.ExpandPercentTime;
    }

    public void setExpandPercentTime(float f2) {
        this.ExpandPercentTime = f2;
    }

    public float getRetractPercentTime() {
        return this.RetractPercentTime;
    }

    public void setRetractPercentTime(float f2) {
        this.RetractPercentTime = f2;
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f2) {
        this.AnimationFrequency = f2;
    }

    public float getMaxRadiusDelta() {
        return this.MaxRadiusDelta;
    }

    public void setMaxRadiusDelta(float f2) {
        this.MaxRadiusDelta = f2;
    }

    public boolean isUseHDRLParticles() {
        return this.UseHDRLParticles;
    }

    public void setUseHDRLParticles(boolean bl2) {
        this.UseHDRLParticles = bl2;
    }

    public float getMotionBlurModifier() {
        return this.MotionBlurModifier;
    }

    public void setMotionBlurModifier(float f2) {
        this.MotionBlurModifier = f2;
    }

    @Override
    public SFSpecialEffectAtom getAtom(int n2) {
        return this.Particle;
    }

    @Override
    public int getAtomCount() {
        return 1;
    }
}

