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
    private nsv Trajectory = null;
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
    private dpp TheRelation = null;
    private dpq TargetObjectSensor = null;
    private dpq SourceObjectSensor = null;
    private final SFVector3 PreviousSamplePos = new SFVector3();
    private boolean UseHDRLParticles = false;
    private float MotionBlurModifier = 0.0f;
    final SFVector3 ylt = new SFVector3();
    final SFVector3 ylu = new SFVector3();
    final SFVector3 ylv = new SFVector3();
    final SFVector3 ylw = new SFVector3();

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
            float f;
            if (this.CheckRangeTimeBased) {
                if (this.LastRangeCheckTime + this.RecheckTime > this.CurrentTime.TotalTime) {
                    if (this.InsideLastCheck) {
                        this.updateObject();
                    }
                    return;
                }
                this.updateRangeCheckTime();
            }
            if ((f = nsj.aad(this.getCameraReadOnlyPosition(), this.Trajectory.swg(), this.Trajectory.swh())) < this.getMaxCamDistUpdateSpecialEffect()) {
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
                sFVector3 = this.Trajectory.swf();
                sFVector3.set(this.SourceObjectSensor.getPosition());
                sFVector3.add(this.Point1);
                this.Trajectory.aks(sFVector3);
            }
            if (this.TargetObjectSensor != null) {
                sFVector3 = this.Trajectory.getPoint1();
                sFVector3.set(this.TargetObjectSensor.getPosition());
                sFVector3.add(this.Point2);
                this.Trajectory.setPoint1(sFVector3);
            }
        }
    }

    private void setupTrajectory() {
        this.Trajectory = new nsv();
        if (this.UseSourceAndTargetPosition) {
            SFVector3 sFVector3 = new SFVector3(this.Point1);
            if (this.getSourcePosition() != null) {
                sFVector3.add(this.getSourcePosition());
            } else {
                sFVector3.add(this.getTargetPosition());
            }
            SFVector3 sFVector32 = new SFVector3(this.Point2);
            sFVector32.add(this.getTargetPosition());
            this.Trajectory.aar(sFVector3, sFVector32);
        } else if (this.isRelationEffect()) {
            this.Trajectory.aar(this.Point1, this.Point2);
        } else {
            SFVector3 sFVector3 = new SFVector3(this.Point1);
            sFVector3.add(this.getTargetPosition());
            SFVector3 sFVector33 = new SFVector3(this.Point2);
            sFVector33.add(this.getTargetPosition());
            this.Trajectory.aar(sFVector3, sFVector33);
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
        this.MessageDelegator.aaa(this.Tracer);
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
        SFVector3 sFVector3 = this.Trajectory.ajr(this.MessageDelegator.fcs().TotalTime);
        this.Particle.setParticlePosition(sFVector3);
        this.PreviousSamplePos.set(sFVector3);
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
        this.MessageDelegator.aaa(this.Particle);
    }

    protected void updateFade() {
        if (!this.hasInfiniteDuration()) {
            float f = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            if (SFColorRGBA.isAGreaterThanB(this.StartColor, this.EndColor)) {
                ncy ncy2 = this.Particle.getStartColor();
                ncy2.aaa(this.EndColor, this.StartColor, f);
                this.Particle.setStartColor(ncy2);
            } else {
                ncy ncy3 = this.Particle.getEndColor();
                ncy3.aaa(this.StartColor, this.EndColor, f);
                this.Particle.setEndColor(ncy3);
            }
        }
    }

    protected void updateObject() {
        this.updateFade();
        this.Trajectory.aab(this.MessageDelegator.fcs().TotalTime, this.ylt);
        if (this.TheRelation != null) {
            this.TheRelation.abu(this.ylt);
        } else {
            this.Particle.setParticlePosition(this.ylt);
        }
        if (this.UseTrail) {
            if (this.isRelationEffect()) {
                this.ylu.set(this.TargetObjectSensor.getPosition());
                this.ylu.add(this.ylt);
                this.ylv.set(this.TargetObjectSensor.jfx());
                this.ylv.add(this.PreviousSamplePos);
                this.ylw.set(this.ylu);
                this.ylw.subtract(this.ylv);
                this.ylw.normalize();
                this.ylw.multiply(this.TrailLength);
                this.ylw.add(this.ylu);
                this.Particle.setParticlePosition(this.ylw);
            } else {
                this.Particle.setPullPoint(this.PreviousSamplePos);
            }
        }
        this.PreviousSamplePos.set(this.ylt);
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

    public void setAcceleration(float f) {
        this.Acceleration = f;
    }

    public float getColorTurbulencePercent() {
        return this.ColorTurbulencePercent;
    }

    public void setColorTurbulencePercent(float f) {
        this.ColorTurbulencePercent = f;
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

    public void setEndRotation(float f) {
        this.EndRotation = f;
    }

    public float getEndScale() {
        return this.EndScale;
    }

    public void setEndScale(float f) {
        this.EndScale = f;
    }

    public float getGravityInfluence() {
        return this.GravityInfluence;
    }

    public void setGravityInfluence(float f) {
        this.GravityInfluence = f;
    }

    public boolean isLinearInterpolation() {
        return this.LinearInterpolation;
    }

    public void setLinearInterpolation(boolean bl) {
        this.LinearInterpolation = bl;
    }

    public float getMaxTurnAngle() {
        return this.MaxTurnAngle;
    }

    public void setMaxTurnAngle(float f) {
        this.MaxTurnAngle = f;
    }

    public int getNumberOfTracerPoints() {
        return this.NumberOfTracerPoints;
    }

    public void setNumberOfTracerPoints(int n) {
        this.NumberOfTracerPoints = n;
    }

    public int getNumParticles() {
        return this.NumParticles;
    }

    public void setNumParticles(int n) {
        this.NumParticles = n;
    }

    public int getNumTextures() {
        return this.NumTextures;
    }

    public void setNumTextures(int n) {
        this.NumTextures = n;
    }

    public float getOffsetScale() {
        return this.OffsetScale;
    }

    public void setOffsetScale(float f) {
        this.OffsetScale = f;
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

    public void setParticleLifeTime(float f) {
        this.ParticleLifeTime = f;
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

    public void setRadius(float f) {
        this.Radius = f;
    }

    public float getRotationTurbulencePercent() {
        return this.RotationTurbulencePercent;
    }

    public void setRotationTurbulencePercent(float f) {
        this.RotationTurbulencePercent = f;
    }

    public float getScaleTurbulencePercent() {
        return this.ScaleTurbulencePercent;
    }

    public void setScaleTurbulencePercent(float f) {
        this.ScaleTurbulencePercent = f;
    }

    public boolean isSetupSourceAndTargetSensors() {
        return this.SetupSourceAndTargetSensors;
    }

    public void setSetupSourceAndTargetSensors(boolean bl) {
        this.SetupSourceAndTargetSensors = bl;
    }

    public float getSpeed() {
        return this.Speed;
    }

    public void setSpeed(float f) {
        this.Speed = f;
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

    public void setStartRotation(float f) {
        this.StartRotation = f;
    }

    public float getStartScale() {
        return this.StartScale;
    }

    public void setStartScale(float f) {
        this.StartScale = f;
    }

    public float getStartSpeed() {
        return this.StartSpeed;
    }

    public void setStartSpeed(float f) {
        this.StartSpeed = f;
    }

    public float getStepLengthMax() {
        return this.StepLengthMax;
    }

    public void setStepLengthMax(float f) {
        this.StepLengthMax = f;
    }

    public float getStepLengthMin() {
        return this.StepLengthMin;
    }

    public void setStepLengthMin(float f) {
        this.StepLengthMin = f;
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

    public void setTracerFaceCamera(boolean bl) {
        this.TracerFaceCamera = bl;
    }

    public float getTracerScale() {
        return this.TracerScale;
    }

    public void setTracerScale(float f) {
        this.TracerScale = f;
    }

    public float getTrailAcceleration() {
        return this.TrailAcceleration;
    }

    public void setTrailAcceleration(float f) {
        this.TrailAcceleration = f;
    }

    public float getTrailLength() {
        return this.TrailLength;
    }

    public void setTrailLength(float f) {
        this.TrailLength = f;
    }

    public nsv getTrajectory() {
        return this.Trajectory;
    }

    public void setTrajectory(nsv nsv2) {
        this.Trajectory = nsv2;
    }

    public boolean isUsePower() {
        return this.UsePower;
    }

    public void setUsePower(boolean bl) {
        this.UsePower = bl;
    }

    public boolean isUseSourceAndTargetPosition() {
        return this.UseSourceAndTargetPosition;
    }

    public void setUseSourceAndTargetPosition(boolean bl) {
        this.UseSourceAndTargetPosition = bl;
    }

    public boolean isUseTracer() {
        return this.UseTracer;
    }

    public void setUseTracer(boolean bl) {
        this.UseTracer = bl;
    }

    public boolean isUseTrail() {
        return this.UseTrail;
    }

    public void setUseTrail(boolean bl) {
        this.UseTrail = bl;
    }

    public float getWindInfluence() {
        return this.WindInfluence;
    }

    public void setWindInfluence(float f) {
        this.WindInfluence = f;
    }

    public float getExpandPercentTime() {
        return this.ExpandPercentTime;
    }

    public void setExpandPercentTime(float f) {
        this.ExpandPercentTime = f;
    }

    public float getRetractPercentTime() {
        return this.RetractPercentTime;
    }

    public void setRetractPercentTime(float f) {
        this.RetractPercentTime = f;
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f) {
        this.AnimationFrequency = f;
    }

    public float getMaxRadiusDelta() {
        return this.MaxRadiusDelta;
    }

    public void setMaxRadiusDelta(float f) {
        this.MaxRadiusDelta = f;
    }

    public boolean isUseHDRLParticles() {
        return this.UseHDRLParticles;
    }

    public void setUseHDRLParticles(boolean bl) {
        this.UseHDRLParticles = bl;
    }

    public float getMotionBlurModifier() {
        return this.MotionBlurModifier;
    }

    public void setMotionBlurModifier(float f) {
        this.MotionBlurModifier = f;
    }

    @Override
    public SFSpecialEffectAtom getAtom(int n) {
        return this.Particle;
    }

    @Override
    public int getAtomCount() {
        return 1;
    }
}

