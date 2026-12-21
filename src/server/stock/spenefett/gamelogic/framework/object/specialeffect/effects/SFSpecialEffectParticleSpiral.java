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

public class SFSpecialEffectParticleSpiral
extends SFSpecialEffect {
    private SFSpecialEffectParticleAtom Particle = null;
    private kup TrajectorySpiral = null;
    private SFSpecialEffectTracerAtom Tracer = null;
    private float Radius_1;
    private float Radius_2;
    private float TimeOfOneRevolution;
    private float SpiralFrequency_1;
    private float SpiralFrequency_2;
    private int TrajectoryPlane = 0;
    private SFVector3 TargetOffset = null;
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
    private boolean UseHDRLParticles = false;
    private float MotionBlurModifier = 0.0f;
    private boolean UseTracer = false;
    private float TracerScale = 0.2f;
    private SFColorRGBA TracerColorStart = null;
    private SFColorRGBA TracerColorEnd = null;
    private int NumberOfTracerPoints = 10;
    private boolean TracerFaceCamera = false;
    private float ExpandPercentTime = 0.0f;
    private float RetractPercentTime = 0.0f;
    private double EndStartTime;
    private double StartEndTime;
    SFVector3 PreviousSamplePos = null;
    private kli TheRelation = null;
    private bds TargetObjectSensor = null;

    public SFSpecialEffectParticleSpiral() {
        this.EffectClassType = 73;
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
            if (this.UseTrail) {
                this.TargetObjectSensor = this.setupPositionalSensorOnTargetObject();
            }
        }
        if (this.UseTracer) {
            this.setupTracer();
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (!this.UpdateOutsideCameraRange && this.isCameraReady() && !this.isRelationEffect()) {
            float f2 = SFVector3.distance(this.getTargetPosition(), this.getCameraReadOnlyPosition());
            if (f2 < this.getMaxCamDistUpdateSpecialEffect()) {
                this.updateObject();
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

    private void setupTrajectory() {
        this.TrajectorySpiral = new kup();
        this.TrajectorySpiral.setRadius_1(this.Radius_1);
        this.TrajectorySpiral.setRadius_2(this.Radius_2);
        this.TrajectorySpiral.setTimeOfOneRevolution(this.TimeOfOneRevolution);
        this.TrajectorySpiral.setSpiralFrequency_1(this.SpiralFrequency_1);
        this.TrajectorySpiral.setSpiralFrequency_2(this.SpiralFrequency_2);
        this.TrajectorySpiral.setTrajectoryPlane(this.TrajectoryPlane);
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
        this.Tracer.setMinDistanceBetweenTracePoints(1.0f);
        this.Tracer.setMaxTracerPointLifeTime(0.0f);
        this.Tracer.setEnabled(true);
        this.MessageDelegator.a(this.Tracer);
    }

    protected void createObject() {
        this.EndStartTime = this.getDuration() * (double)this.ExpandPercentTime;
        this.StartEndTime = this.getDuration() * (double)(1.0f - this.RetractPercentTime);
        this.Particle = (SFSpecialEffectParticleAtom)AtomFactory.createSpecialEffectAtom(14);
        this.Particle.setGUID(this.getMainAtomGuid());
        this.Particle.setActive(true);
        this.Particle.setEndColor(this.EndColor);
        this.Particle.setEndRotation(this.EndRotation);
        this.Particle.setEndScale(this.EndScale);
        this.Particle.setGravityInfluence(this.GravityInfluence);
        this.Particle.setNumParticles(this.NumParticles);
        this.Particle.setNumTextures(this.NumTextures);
        this.Particle.setParticleAcceleration(this.Acceleration);
        this.Particle.setParticleLifeTime(this.ParticleLifeTime);
        this.Particle.setParticleOffsetScale(this.OffsetScale);
        this.Particle.setStartColor(this.StartColor);
        this.Particle.setEndColor(this.EndColor);
        this.Particle.setAnimationFrequency(this.AnimationFrequency);
        this.updateFade();
        SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
        sFVector3.add(this.TargetOffset);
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
        this.Particle.setUseHDRParticles(this.UseHDRLParticles);
        this.Particle.setMotionBlurMultiplier(this.MotionBlurModifier);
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
        SFVector3 sFVector3 = this.TrajectorySpiral.u(this.CurrentTime.TotalTime);
        sFVector3.add(this.TargetOffset);
        if (this.TheRelation != null) {
            this.TheRelation.setDeltaPos(sFVector3);
        } else {
            sFVector3.add(this.getTargetPosition());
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
        this.Radius_1 = 1.0f;
        this.Radius_2 = 1.0f;
        this.TimeOfOneRevolution = 0.1f;
        this.SpiralFrequency_1 = 1.0f;
        this.SpiralFrequency_2 = 1.0f;
        this.TrajectoryPlane = 0;
        this.TargetOffset = new SFVector3(0.0f, 0.0f, 0.0f);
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
        this.StartDirection = new SFVector3(0.0f, 0.0f, 0.0f);
        this.UseTrail = false;
        this.TrailAcceleration = 1.0f;
        this.TrailLength = 10.0f;
        this.ExpandPercentTime = 0.0f;
        this.RetractPercentTime = 0.0f;
        this.UseTracer = false;
        this.TracerScale = 0.2f;
        this.TracerColorStart = SFColorRGBA.BRIGHT_WHITE;
        this.TracerColorEnd = SFColorRGBA.BRIGHT_WHITE;
        this.NumberOfTracerPoints = 10;
        this.TracerFaceCamera = true;
        this.UseHDRLParticles = false;
        this.MotionBlurModifier = 0.0f;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectParticleSpiral sFSpecialEffectParticleSpiral = (SFSpecialEffectParticleSpiral)sFSpecialEffect;
        sFSpecialEffectParticleSpiral.Radius_1 = this.Radius_1;
        sFSpecialEffectParticleSpiral.Radius_2 = this.Radius_2;
        sFSpecialEffectParticleSpiral.TimeOfOneRevolution = this.TimeOfOneRevolution;
        sFSpecialEffectParticleSpiral.SpiralFrequency_1 = this.SpiralFrequency_1;
        sFSpecialEffectParticleSpiral.SpiralFrequency_2 = this.SpiralFrequency_2;
        sFSpecialEffectParticleSpiral.TrajectoryPlane = this.TrajectoryPlane;
        sFSpecialEffectParticleSpiral.TargetOffset = this.TargetOffset;
        sFSpecialEffectParticleSpiral.AnimationFrequency = this.AnimationFrequency;
        sFSpecialEffectParticleSpiral.TextureName = this.TextureName;
        sFSpecialEffectParticleSpiral.NumTextures = this.NumTextures;
        sFSpecialEffectParticleSpiral.StartColor = this.StartColor;
        sFSpecialEffectParticleSpiral.EndColor = this.EndColor;
        sFSpecialEffectParticleSpiral.NumParticles = this.NumParticles;
        sFSpecialEffectParticleSpiral.WindInfluence = this.WindInfluence;
        sFSpecialEffectParticleSpiral.GravityInfluence = this.GravityInfluence;
        sFSpecialEffectParticleSpiral.StartScale = this.StartScale;
        sFSpecialEffectParticleSpiral.EndScale = this.EndScale;
        sFSpecialEffectParticleSpiral.StartRotation = this.StartRotation;
        sFSpecialEffectParticleSpiral.EndRotation = this.EndRotation;
        sFSpecialEffectParticleSpiral.RotationTurbulencePercent = this.RotationTurbulencePercent;
        sFSpecialEffectParticleSpiral.ScaleTurbulencePercent = this.ScaleTurbulencePercent;
        sFSpecialEffectParticleSpiral.ColorTurbulencePercent = this.ColorTurbulencePercent;
        sFSpecialEffectParticleSpiral.OffsetScale = this.OffsetScale;
        sFSpecialEffectParticleSpiral.StartSpeed = this.StartSpeed;
        sFSpecialEffectParticleSpiral.Acceleration = this.Acceleration;
        sFSpecialEffectParticleSpiral.ParticleLifeTime = this.ParticleLifeTime;
        sFSpecialEffectParticleSpiral.StartDirection = this.StartDirection;
        sFSpecialEffectParticleSpiral.UseTrail = this.UseTrail;
        sFSpecialEffectParticleSpiral.TrailAcceleration = this.TrailAcceleration;
        sFSpecialEffectParticleSpiral.TrailLength = this.TrailLength;
        sFSpecialEffectParticleSpiral.ExpandPercentTime = this.ExpandPercentTime;
        sFSpecialEffectParticleSpiral.RetractPercentTime = this.RetractPercentTime;
        sFSpecialEffectParticleSpiral.UseTracer = this.UseTracer;
        sFSpecialEffectParticleSpiral.TracerScale = this.TracerScale;
        sFSpecialEffectParticleSpiral.TracerColorStart = this.TracerColorStart;
        sFSpecialEffectParticleSpiral.TracerColorEnd = this.TracerColorEnd;
        sFSpecialEffectParticleSpiral.NumberOfTracerPoints = this.NumberOfTracerPoints;
        sFSpecialEffectParticleSpiral.TracerFaceCamera = this.TracerFaceCamera;
        sFSpecialEffectParticleSpiral.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectParticleSpiral.MotionBlurModifier = this.MotionBlurModifier;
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

    public float getParticleLifeTime() {
        return this.ParticleLifeTime;
    }

    public void setParticleLifeTime(float f2) {
        this.ParticleLifeTime = f2;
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

    public SFVector3 getTargetOffset() {
        return this.TargetOffset;
    }

    public void setTargetOffset(SFVector3 sFVector3) {
        this.TargetOffset = sFVector3;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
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

    public int getNumberOfTracerPoints() {
        return this.NumberOfTracerPoints;
    }

    public void setNumberOfTracerPoints(int n2) {
        this.NumberOfTracerPoints = n2;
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

    public boolean isUseTracer() {
        return this.UseTracer;
    }

    public void setUseTracer(boolean bl2) {
        this.UseTracer = bl2;
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f2) {
        this.AnimationFrequency = f2;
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

    public float getRadius_1() {
        return this.Radius_1;
    }

    public void setRadius_1(float f2) {
        this.Radius_1 = f2;
    }

    public float getRadius_2() {
        return this.Radius_2;
    }

    public void setRadius_2(float f2) {
        this.Radius_2 = f2;
    }

    public float getTimeOfOneRevolution() {
        return this.TimeOfOneRevolution;
    }

    public void setTimeOfOneRevolution(float f2) {
        this.TimeOfOneRevolution = f2;
    }

    public float getSpiralFrequency_1() {
        return this.SpiralFrequency_1;
    }

    public void setSpiralFrequency_1(float f2) {
        this.SpiralFrequency_1 = f2;
    }

    public float getSpiralFrequency_2() {
        return this.SpiralFrequency_2;
    }

    public void setSpiralFrequency_2(float f2) {
        this.SpiralFrequency_2 = f2;
    }

    public int getTrajectoryPlane() {
        return this.TrajectoryPlane;
    }

    public void setTrajectoryPlane(int n2) {
        this.TrajectoryPlane = n2;
    }

    @Override
    public SFSpecialEffectAtom getAtom(int n2) {
        if (n2 == 0) {
            return this.Particle;
        }
        if (n2 == 1) {
            return this.Tracer;
        }
        return null;
    }

    @Override
    public int getAtomCount() {
        return 2;
    }
}

