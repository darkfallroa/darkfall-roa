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

public class SFSpecialEffectParticleSphere
extends SFSpecialEffect {
    private SFSpecialEffectParticleAtom Particle = null;
    private String TextureName = null;
    private int NumTextures = 1;
    private SFColorRGBA StartColor = null;
    private SFColorRGBA EndColor = null;
    private int NumParticles = 1;
    private float LifeTime = 1.0f;
    private float AnimationFrequency = 1.0f;
    private float StartScale = 1.0f;
    private float EndScale = 1.0f;
    private float StartRotation = 0.0f;
    private float EndRotation = 0.0f;
    private float RotationTurbulencePercent = 0.0f;
    private float ScaleTurbulencePercent = 0.0f;
    private float ColorTurbulencePercent = 0.0f;
    private float MaxRadius = 1.0f;
    private float StartSpeed = 1.0f;
    private float PullAcceleration = 0.0f;
    private float ExpandPercentTime = 0.0f;
    private float RetractPercentTime = 0.0f;
    boolean UsePower = false;
    private boolean UseHDRLParticles = false;
    private float MotionBlurModifier = 0.0f;
    private double EndStartTime;
    private double StartEndTime;
    protected bds TargetObjectSensor = null;

    SFSpecialEffectParticleSphere() {
        this.EffectClassType = 14;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeObject();
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createObject();
        if (this.isRelationEffect()) {
            this.setupPositionalRelation(this.getTargetObjectGUID(), this.Particle.getGUID(), this.getMainEffectObjectType());
            if (this.PullAcceleration > 0.0f) {
                this.TargetObjectSensor = this.setupPositionalSensorOnTargetObject();
            }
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
    }

    protected void createObject() {
        this.Particle = (SFSpecialEffectParticleAtom)AtomFactory.createSpecialEffectAtom(14);
        this.Particle.setGUID(this.getMainAtomGuid());
        this.Particle.setActive(true);
        this.Particle.setEndColor(this.EndColor);
        this.Particle.setEndRotation(this.EndRotation);
        this.Particle.setEndScale(this.EndScale);
        this.Particle.setGravityInfluence(0.0f);
        this.Particle.setNumParticles(this.NumParticles);
        this.Particle.setNumTextures(this.NumTextures);
        this.Particle.setParticleAcceleration(0.0f);
        this.Particle.setParticleLifeTime(this.LifeTime);
        if (this.hasInfiniteDuration()) {
            this.Particle.setParticleOffsetScale(this.MaxRadius);
        } else {
            this.EndStartTime = this.getDuration() * (double)this.ExpandPercentTime;
            this.StartEndTime = this.getDuration() * (double)(1.0f - this.RetractPercentTime);
            this.Particle.setParticleOffsetScale(0.0f);
        }
        this.Particle.setParticlePosition(this.getTargetPosition());
        this.Particle.setParticleStartDirection(new SFVector3(0.0f, 0.0f, 0.0f));
        this.Particle.setParticleStartSpeed(this.StartSpeed);
        this.Particle.setPullAcceleration(this.PullAcceleration);
        this.Particle.setPullPoint(this.getTargetPosition());
        this.Particle.setRotationTurbulencePercent(this.RotationTurbulencePercent);
        this.Particle.setScaleTurbulencePercent(this.ScaleTurbulencePercent);
        this.Particle.setColorTurbulencePercent(this.ColorTurbulencePercent);
        this.Particle.setStartColor(this.StartColor);
        this.Particle.setStartRotation(this.StartRotation);
        this.Particle.setStartScale(this.StartScale);
        this.Particle.setTextureName(this.TextureName);
        this.Particle.setWindInfluence(0.0f);
        this.Particle.setAnimationFrequency(this.AnimationFrequency);
        this.Particle.setUseHDRParticles(this.UseHDRLParticles);
        this.Particle.setMotionBlurMultiplier(this.MotionBlurModifier);
        this.sendAtomOverideToChildren(this.Particle);
        this.MessageDelegator.a(this.Particle);
    }

    protected void updateObject() {
        if (!this.hasInfiniteDuration()) {
            float f2 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            this.Particle.setParticleOffsetScale(this.MaxRadius * f2);
            if (SFColorRGBA.isAGreaterThanB(this.getStartColor(), this.getEndColor())) {
                SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.EndColor, this.StartColor, f2);
                this.Particle.setStartColor(sFColorRGBA);
            } else {
                SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.StartColor, this.EndColor, f2);
                this.Particle.setEndColor(sFColorRGBA);
            }
        }
        if (this.TargetObjectSensor != null) {
            this.Particle.setPullPoint(this.TargetObjectSensor.getPosition());
        }
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.TextureName = null;
        this.NumTextures = 1;
        this.StartColor = SFColorRGBA.BRIGHT_WHITE;
        this.EndColor = SFColorRGBA.BRIGHT_WHITE;
        this.NumParticles = 1;
        this.LifeTime = 1.0f;
        this.AnimationFrequency = 1.0f;
        this.StartScale = 1.0f;
        this.EndScale = 1.0f;
        this.StartRotation = 0.0f;
        this.EndRotation = 0.0f;
        this.RotationTurbulencePercent = 0.0f;
        this.ScaleTurbulencePercent = 0.0f;
        this.ColorTurbulencePercent = 0.0f;
        this.MaxRadius = 1.0f;
        this.StartSpeed = 1.0f;
        this.PullAcceleration = 0.0f;
        this.ExpandPercentTime = 0.4f;
        this.RetractPercentTime = 0.4f;
        this.UsePower = false;
        this.UseHDRLParticles = false;
        this.MotionBlurModifier = 0.0f;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectParticleSphere sFSpecialEffectParticleSphere = (SFSpecialEffectParticleSphere)sFSpecialEffect;
        sFSpecialEffectParticleSphere.TextureName = this.TextureName;
        sFSpecialEffectParticleSphere.NumTextures = this.NumTextures;
        sFSpecialEffectParticleSphere.StartColor = this.StartColor;
        sFSpecialEffectParticleSphere.EndColor = this.EndColor;
        sFSpecialEffectParticleSphere.NumParticles = this.NumParticles;
        sFSpecialEffectParticleSphere.LifeTime = this.LifeTime;
        sFSpecialEffectParticleSphere.AnimationFrequency = this.AnimationFrequency;
        sFSpecialEffectParticleSphere.StartScale = this.StartScale;
        sFSpecialEffectParticleSphere.EndScale = this.EndScale;
        sFSpecialEffectParticleSphere.StartRotation = this.StartRotation;
        sFSpecialEffectParticleSphere.EndRotation = this.EndRotation;
        sFSpecialEffectParticleSphere.RotationTurbulencePercent = this.RotationTurbulencePercent;
        sFSpecialEffectParticleSphere.ScaleTurbulencePercent = this.ScaleTurbulencePercent;
        sFSpecialEffectParticleSphere.ColorTurbulencePercent = this.ColorTurbulencePercent;
        sFSpecialEffectParticleSphere.MaxRadius = this.MaxRadius;
        sFSpecialEffectParticleSphere.StartSpeed = this.StartSpeed;
        sFSpecialEffectParticleSphere.PullAcceleration = this.PullAcceleration;
        sFSpecialEffectParticleSphere.ExpandPercentTime = this.ExpandPercentTime;
        sFSpecialEffectParticleSphere.RetractPercentTime = this.RetractPercentTime;
        sFSpecialEffectParticleSphere.UsePower = this.UsePower;
        sFSpecialEffectParticleSphere.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectParticleSphere.MotionBlurModifier = this.MotionBlurModifier;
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

    public float getExpandPercentTime() {
        return this.ExpandPercentTime;
    }

    public void setExpandPercentTime(float f2) {
        this.ExpandPercentTime = f2;
    }

    public float getLifeTime() {
        return this.LifeTime;
    }

    public void setLifeTime(float f2) {
        this.LifeTime = f2;
    }

    public float getMaxRadius() {
        return this.MaxRadius;
    }

    public void setMaxRadius(float f2) {
        this.MaxRadius = f2;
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

    public float getPullAcceleration() {
        return this.PullAcceleration;
    }

    public void setPullAcceleration(float f2) {
        this.PullAcceleration = f2;
    }

    public float getRetractPercentTime() {
        return this.RetractPercentTime;
    }

    public void setRetractPercentTime(float f2) {
        this.RetractPercentTime = f2;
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

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public boolean isUsePower() {
        return this.UsePower;
    }

    public void setUsePower(boolean bl2) {
        this.UsePower = bl2;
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

    @Override
    public SFSpecialEffectAtom getAtom(int n2) {
        return this.Particle;
    }

    @Override
    public int getAtomCount() {
        return 1;
    }
}

