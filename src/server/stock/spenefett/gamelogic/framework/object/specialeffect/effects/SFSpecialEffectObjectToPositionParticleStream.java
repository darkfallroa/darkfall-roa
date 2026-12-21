// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectObjectToPositionParticleStream
extends SFSpecialEffect {
    private SFSpecialEffectParticleAtom Particle = null;
    private String TextureName = null;
    private int NumTextures = 1;
    private SFColorRGBA StartColor = null;
    private SFColorRGBA EndColor = null;
    private int NumParticles = 20;
    private float LifeTime = 1.0f;
    private float AnimationFrequency = 1.0f;
    private float StartScale = 1.0f;
    private float EndScale = 1.0f;
    private float StartRotation = 0.0f;
    private float EndRotation = 0.0f;
    private float RotationTurbulencePercent = 0.0f;
    private float ScaleTurbulencePercent = 0.0f;
    private float ColorTurbulencePercent = 0.0f;
    private float OffsetScale = 0.5f;
    private float StartSpeed = 1.0f;
    private float PullAcceleration = 0.0f;
    private float IntroPercent = 0.1f;
    private float OuttroPercent = 0.1f;
    private SFVector3 SourceOffset = null;
    private SFVector3 TargetOffset = null;
    private float StartAcceleration = 0.0f;
    private SFVector3 StartDirection = null;
    private boolean UseHDRLParticles = false;
    private float MotionBlurModifier = 0.0f;
    private boolean MoveTowardsTargetPosition = true;
    private boolean CalculatePullAccelerationToReachTarget = true;
    private float MoveTowardsTargetPositionTimePercent = 0.2f;
    private double EndStartTime;
    private double StartEndTime;
    private kli SourceObjectEffectRelation = null;
    private bds SourceObjectSensor = null;

    SFSpecialEffectObjectToPositionParticleStream() {
        this.EffectClassType = 61;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeObject();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        assert (this.getSourceObjectGUID() != null);
        if (!this.isRelationEffect()) {
            this.createObject();
        } else {
            this.SourceObjectSensor = this.setupPositionalSensorOnSourceObject();
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (this.isRelationEffect()) {
            if (!this.SourceObjectSensor.JU()) {
                return;
            }
            if (this.Particle == null) {
                this.createObject();
                this.setDeltaPos(this.SourceOffset);
                this.SourceObjectEffectRelation = this.setupPositionalRelation(this.getSourceObjectGUID(), this.Particle.getGUID(), this.getMainEffectObjectType());
            }
        }
        this.updateObject();
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectObjectToPositionParticleStream sFSpecialEffectObjectToPositionParticleStream = (SFSpecialEffectObjectToPositionParticleStream)sFSpecialEffect;
        sFSpecialEffectObjectToPositionParticleStream.TextureName = this.TextureName;
        sFSpecialEffectObjectToPositionParticleStream.NumTextures = this.NumTextures;
        sFSpecialEffectObjectToPositionParticleStream.StartColor = this.StartColor;
        sFSpecialEffectObjectToPositionParticleStream.EndColor = this.EndColor;
        sFSpecialEffectObjectToPositionParticleStream.NumParticles = this.NumParticles;
        sFSpecialEffectObjectToPositionParticleStream.LifeTime = this.LifeTime;
        sFSpecialEffectObjectToPositionParticleStream.AnimationFrequency = this.AnimationFrequency;
        sFSpecialEffectObjectToPositionParticleStream.StartScale = this.StartScale;
        sFSpecialEffectObjectToPositionParticleStream.EndScale = this.EndScale;
        sFSpecialEffectObjectToPositionParticleStream.StartRotation = this.StartRotation;
        sFSpecialEffectObjectToPositionParticleStream.EndRotation = this.EndRotation;
        sFSpecialEffectObjectToPositionParticleStream.RotationTurbulencePercent = this.RotationTurbulencePercent;
        sFSpecialEffectObjectToPositionParticleStream.ScaleTurbulencePercent = this.ScaleTurbulencePercent;
        sFSpecialEffectObjectToPositionParticleStream.ColorTurbulencePercent = this.ColorTurbulencePercent;
        sFSpecialEffectObjectToPositionParticleStream.OffsetScale = this.OffsetScale;
        sFSpecialEffectObjectToPositionParticleStream.StartSpeed = this.StartSpeed;
        sFSpecialEffectObjectToPositionParticleStream.PullAcceleration = this.PullAcceleration;
        sFSpecialEffectObjectToPositionParticleStream.IntroPercent = this.IntroPercent;
        sFSpecialEffectObjectToPositionParticleStream.OuttroPercent = this.OuttroPercent;
        sFSpecialEffectObjectToPositionParticleStream.SourceOffset = this.SourceOffset;
        sFSpecialEffectObjectToPositionParticleStream.TargetOffset = this.TargetOffset;
        sFSpecialEffectObjectToPositionParticleStream.StartAcceleration = this.StartAcceleration;
        sFSpecialEffectObjectToPositionParticleStream.StartDirection = this.StartDirection;
        sFSpecialEffectObjectToPositionParticleStream.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectObjectToPositionParticleStream.MotionBlurModifier = this.MotionBlurModifier;
        sFSpecialEffectObjectToPositionParticleStream.MoveTowardsTargetPosition = this.MoveTowardsTargetPosition;
        sFSpecialEffectObjectToPositionParticleStream.CalculatePullAccelerationToReachTarget = this.CalculatePullAccelerationToReachTarget;
        sFSpecialEffectObjectToPositionParticleStream.MoveTowardsTargetPositionTimePercent = this.MoveTowardsTargetPositionTimePercent;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.TextureName = null;
        this.NumTextures = 1;
        this.StartColor = SFColorRGBA.BRIGHT_WHITE;
        this.EndColor = SFColorRGBA.BRIGHT_WHITE;
        this.NumParticles = 20;
        this.LifeTime = 1.0f;
        this.AnimationFrequency = 1.0f;
        this.StartScale = 1.0f;
        this.EndScale = 1.0f;
        this.StartRotation = 0.0f;
        this.EndRotation = 0.0f;
        this.RotationTurbulencePercent = 0.0f;
        this.ScaleTurbulencePercent = 0.0f;
        this.ColorTurbulencePercent = 0.0f;
        this.OffsetScale = 0.5f;
        this.StartSpeed = 1.0f;
        this.PullAcceleration = 0.0f;
        this.IntroPercent = 0.1f;
        this.OuttroPercent = 0.1f;
        this.SourceOffset = new SFVector3(0.0f, 0.0f, 0.0f);
        this.TargetOffset = new SFVector3(0.0f, 0.0f, 0.0f);
        this.StartAcceleration = 0.0f;
        this.StartDirection = new SFVector3();
        this.UseHDRLParticles = false;
        this.MotionBlurModifier = 0.0f;
        this.MoveTowardsTargetPosition = true;
        this.CalculatePullAccelerationToReachTarget = true;
        this.MoveTowardsTargetPositionTimePercent = 0.1f;
    }

    protected void createObject() {
        float f2;
        this.Particle = (SFSpecialEffectParticleAtom)AtomFactory.createSpecialEffectAtom(14);
        this.Particle.setGUID(this.getMainAtomGuid());
        this.Particle.setActive(true);
        this.Particle.setEndRotation(this.EndRotation);
        this.Particle.setEndScale(this.EndScale);
        this.Particle.setNumParticles(this.NumParticles);
        this.Particle.setNumTextures(this.NumTextures);
        this.Particle.setParticleLifeTime(this.LifeTime);
        this.Particle.setAnimationFrequency(this.AnimationFrequency);
        this.Particle.setParticleOffsetScale(this.OffsetScale);
        this.Particle.setParticlePosition(this.getSourcePosition());
        this.Particle.setParticleStartSpeed(this.StartSpeed);
        SFVector3 sFVector3 = this.getSourcePosition();
        if (this.isRelationEffect()) {
            sFVector3 = this.SourceObjectSensor.getPosition().createCopy();
            sFVector3.add(this.SourceObjectSensor.getRotation().cx(this.SourceOffset));
            this.Particle.setNumParticles(0);
        }
        SFVector3 sFVector32 = new SFVector3(this.getTargetPosition());
        sFVector32.add(this.TargetOffset);
        sFVector32.subtract(sFVector3);
        float f3 = sFVector32.length();
        sFVector32.normalize();
        SFVector3 sFVector33 = new SFVector3(sFVector3);
        sFVector33.add(sFVector32);
        sFVector33.add(this.TargetOffset);
        if (this.CalculatePullAccelerationToReachTarget) {
            f2 = this.CalculateAcceleration(f3);
            this.Particle.setPullAcceleration(f2);
        } else {
            this.Particle.setPullAcceleration(this.PullAcceleration);
        }
        this.Particle.setPullPoint(sFVector33);
        this.Particle.setRotationTurbulencePercent(this.RotationTurbulencePercent);
        this.Particle.setScaleTurbulencePercent(this.ScaleTurbulencePercent);
        this.Particle.setColorTurbulencePercent(this.ColorTurbulencePercent);
        this.Particle.setStartRotation(this.StartRotation);
        this.Particle.setStartScale(this.StartScale);
        this.Particle.setTextureName(this.TextureName);
        this.Particle.setWindInfluence(0.0f);
        this.Particle.setGravityInfluence(0.0f);
        this.Particle.setUseHDRParticles(this.UseHDRLParticles);
        this.Particle.setMotionBlurMultiplier(this.MotionBlurModifier);
        if (this.hasInfiniteDuration()) {
            this.Particle.setStartColor(this.StartColor);
            this.Particle.setEndColor(this.EndColor);
        } else {
            this.EndStartTime = this.getDuration() * (double)this.IntroPercent;
            this.StartEndTime = this.getDuration() * (double)(1.0f - this.OuttroPercent);
            f2 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            SFColorRGBA sFColorRGBA = new SFColorRGBA(this.StartColor.r, this.StartColor.g, this.StartColor.b, 0.0f);
            SFColorRGBA sFColorRGBA2 = SFColorRGBA.newLerp(sFColorRGBA, this.StartColor, f2);
            this.Particle.setStartColor(sFColorRGBA2);
            SFColorRGBA sFColorRGBA3 = new SFColorRGBA(this.EndColor.r, this.EndColor.g, this.EndColor.b, 0.0f);
            SFColorRGBA sFColorRGBA4 = SFColorRGBA.newLerp(sFColorRGBA3, this.EndColor, f2);
            this.Particle.setEndColor(sFColorRGBA4);
        }
        this.Particle.setParticleAcceleration(this.StartAcceleration);
        this.Particle.setParticleStartDirection(this.StartDirection);
        this.sendAtomOverideToChildren(this.Particle);
        this.MessageDelegator.a(this.Particle);
    }

    private float CalculateAcceleration(float f2) {
        float f3 = this.getLifeTime() * 0.5f;
        return (float)Math.pow(f2, 1.0 / (double)f3);
    }

    protected void removeObject() {
        if (this.Particle != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Particle);
            this.Particle = null;
        }
    }

    protected void updateObject() {
        assert (this.Particle != null);
        this.updateAccelerationAndSource();
        if (!this.hasInfiniteDuration()) {
            float f2 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            SFColorRGBA sFColorRGBA = new SFColorRGBA(this.StartColor.r, this.StartColor.g, this.StartColor.b, 0.0f);
            SFColorRGBA sFColorRGBA2 = SFColorRGBA.newLerp(sFColorRGBA, this.StartColor, f2);
            this.Particle.setStartColor(sFColorRGBA2);
            SFColorRGBA sFColorRGBA3 = new SFColorRGBA(this.EndColor.r, this.EndColor.g, this.EndColor.b, 0.0f);
            SFColorRGBA sFColorRGBA4 = SFColorRGBA.newLerp(sFColorRGBA3, this.EndColor, f2);
            this.Particle.setEndColor(sFColorRGBA4);
        }
    }

    private void updateAccelerationAndSource() {
        if (!this.MoveTowardsTargetPosition) {
            return;
        }
        double d2 = this.getDuration() * (double)this.MoveTowardsTargetPositionTimePercent;
        if (this.StartTime.TotalTime + d2 > this.MessageDelegator.yx().TotalTime && !this.isRelationEffect()) {
            return;
        }
        if (this.isRelationEffect()) {
            this.Particle.setNumParticles(this.NumParticles);
        }
        if (this.CalculatePullAccelerationToReachTarget) {
            Object object;
            float f2;
            double d3 = this.getDuration() * (1.0 - (double)this.MoveTowardsTargetPositionTimePercent);
            SFVector3 sFVector3 = this.getSourcePosition();
            if (this.isRelationEffect()) {
                sFVector3 = this.SourceObjectSensor.getPosition().createCopy();
                sFVector3.add(this.SourceObjectSensor.getRotation().cx(this.SourceOffset));
            }
            SFVector3 sFVector32 = new SFVector3(this.getTargetPosition());
            sFVector32.add(this.TargetOffset);
            sFVector32.subtract(sFVector3);
            float f3 = sFVector32.length();
            sFVector32.normalize();
            double d4 = this.MessageDelegator.yx().TotalTime - (this.StartTime.TotalTime + d2);
            if (d4 < 0.0) {
                d4 = 0.0;
            }
            if ((f2 = f3 * (float)(d4 / d3)) > f3) {
                f2 = f3;
            }
            sFVector32.multiply(f2);
            if (!this.isRelationEffect()) {
                object = new SFVector3(this.getSourcePosition());
                ((SFVector3)object).add(sFVector32);
                this.Particle.setParticlePosition((SFVector3)object);
            } else {
                object = new jei();
                ((jei)object).O(this.SourceObjectSensor.getRotation());
                ((jei)object).bOZ();
                SFVector3 sFVector33 = ((jei)object).cx(sFVector32);
                sFVector33.add(this.SourceOffset);
                this.SourceObjectEffectRelation.setDeltaPos(sFVector33);
            }
            float f4 = this.CalculateAcceleration(f3 - f2);
            this.Particle.setPullAcceleration(f4);
            this.Particle.setPullPoint(this.getTargetPosition());
        }
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f2) {
        this.AnimationFrequency = f2;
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

    public float getIntroPercent() {
        return this.IntroPercent;
    }

    public void setIntroPercent(float f2) {
        this.IntroPercent = f2;
    }

    public float getLifeTime() {
        return this.LifeTime;
    }

    public void setLifeTime(float f2) {
        this.LifeTime = f2;
    }

    public float getMotionBlurModifier() {
        return this.MotionBlurModifier;
    }

    public void setMotionBlurModifier(float f2) {
        this.MotionBlurModifier = f2;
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

    public float getOuttroPercent() {
        return this.OuttroPercent;
    }

    public void setOuttroPercent(float f2) {
        this.OuttroPercent = f2;
    }

    public float getPullAcceleration() {
        return this.PullAcceleration;
    }

    public void setPullAcceleration(float f2) {
        this.PullAcceleration = f2;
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

    public SFVector3 getSourceOffset() {
        return this.SourceOffset;
    }

    public void setSourceOffset(SFVector3 sFVector3) {
        this.SourceOffset = sFVector3;
    }

    public float getStartAcceleration() {
        return this.StartAcceleration;
    }

    public void setStartAcceleration(float f2) {
        this.StartAcceleration = f2;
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

    public boolean isUseHDRLParticles() {
        return this.UseHDRLParticles;
    }

    public void setUseHDRLParticles(boolean bl2) {
        this.UseHDRLParticles = bl2;
    }

    public boolean isCalculatePullAccelerationToReachTarget() {
        return this.CalculatePullAccelerationToReachTarget;
    }

    public void setCalculatePullAccelerationToReachTarget(boolean bl2) {
        this.CalculatePullAccelerationToReachTarget = bl2;
    }

    public boolean isMoveTowardsTargetPosition() {
        return this.MoveTowardsTargetPosition;
    }

    public void setMoveTowardsTargetPosition(boolean bl2) {
        this.MoveTowardsTargetPosition = bl2;
    }

    public float getMoveTowardsTargetPositionTimePercent() {
        return this.MoveTowardsTargetPositionTimePercent;
    }

    public void setMoveTowardsTargetPositionTimePercent(float f2) {
        this.MoveTowardsTargetPositionTimePercent = f2;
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

