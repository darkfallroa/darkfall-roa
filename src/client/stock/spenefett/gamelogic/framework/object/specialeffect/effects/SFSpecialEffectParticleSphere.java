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
    protected dpq TargetObjectSensor = null;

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
            if (this.PullAcceleration > 0.0f && !this.ridesShipWorldPlaced()) {
                this.TargetObjectSensor = this.setupPositionalSensorOnTargetObject();
            }
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (!this.UpdateOutsideCameraRange && this.isCameraReady() && !this.isRelationEffect()) {
            float f = SFVector3.distance(this.getTargetPosition(), this.getCameraReadOnlyPosition());
            if (f < this.getMaxCamDistUpdateSpecialEffect()) {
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
        this.MessageDelegator.aaa(this.Particle);
    }

    protected void updateObject() {
        SFVector3 sFVector3;
        if (!this.hasInfiniteDuration()) {
            float f = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            this.Particle.setParticleOffsetScale(this.MaxRadius * f);
            if (SFColorRGBA.isAGreaterThanB(this.getStartColor(), this.getEndColor())) {
                SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.EndColor, this.StartColor, f);
                this.Particle.setStartColor(sFColorRGBA);
            } else {
                SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.StartColor, this.EndColor, f);
                this.Particle.setEndColor(sFColorRGBA);
            }
        }
        if (this.TargetObjectSensor != null) {
            this.Particle.setPullPoint(this.TargetObjectSensor.getPosition());
        } else if (this.ridesShipWorldPlaced() && this.PullAcceleration > 0.0f && (sFVector3 = this.getTargetPosition()) != null) {
            this.Particle.setPullPoint(sFVector3);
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

    public float getExpandPercentTime() {
        return this.ExpandPercentTime;
    }

    public void setExpandPercentTime(float f) {
        this.ExpandPercentTime = f;
    }

    public float getLifeTime() {
        return this.LifeTime;
    }

    public void setLifeTime(float f) {
        this.LifeTime = f;
    }

    public float getMaxRadius() {
        return this.MaxRadius;
    }

    public void setMaxRadius(float f) {
        this.MaxRadius = f;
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

    public float getPullAcceleration() {
        return this.PullAcceleration;
    }

    public void setPullAcceleration(float f) {
        this.PullAcceleration = f;
    }

    public float getRetractPercentTime() {
        return this.RetractPercentTime;
    }

    public void setRetractPercentTime(float f) {
        this.RetractPercentTime = f;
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

    public SFColorRGBA getStartColor() {
        return this.StartColor;
    }

    public void setStartColor(SFColorRGBA sFColorRGBA) {
        this.StartColor = sFColorRGBA;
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

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public boolean isUsePower() {
        return this.UsePower;
    }

    public void setUsePower(boolean bl) {
        this.UsePower = bl;
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f) {
        this.AnimationFrequency = f;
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

