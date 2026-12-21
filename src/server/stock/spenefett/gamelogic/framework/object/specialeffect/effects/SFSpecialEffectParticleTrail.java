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

public class SFSpecialEffectParticleTrail
extends SFSpecialEffect {
    private SFSpecialEffectParticleAtom Particle = null;
    private String TextureName = null;
    private int NumTextures = 1;
    private SFColorRGBA StartColor = null;
    private SFColorRGBA EndColor = null;
    private int NumParticles = 20;
    private float LifeTime = 1.0f;
    private float AnimationFrequency = 1.0f;
    private float WindInfluence = 0.0f;
    private float StartScale = 1.0f;
    private float EndScale = 1.0f;
    private float StartRotation = 0.0f;
    private float EndRotation = 0.0f;
    private float RotationTurbulencePercent = 0.0f;
    private float ScaleTurbulencePercent = 0.0f;
    private float ColorTurbulencePercent = 0.0f;
    private float OffsetScale = 0.5f;
    private float StartSpeed = 1.0f;
    private float Acceleration = 0.0f;
    private float TrailLength = 1.0f;
    private boolean UseHDRLParticles = false;
    private float MotionBlurModifier = 0.0f;
    protected bds TargetObjectSensor = null;

    SFSpecialEffectParticleTrail() {
        this.EffectClassType = 11;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeTrail();
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createTrail();
        if (this.isRelationEffect()) {
            this.setupPositionalRelation(this.getTargetObjectGUID(), this.Particle.getGUID(), this.getMainEffectObjectType());
        }
        this.TargetObjectSensor = this.setupPositionalSensorOnTargetObject();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateTrail();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    protected void removeTrail() {
        if (this.Particle != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Particle);
            this.Particle = null;
        }
    }

    protected void createTrail() {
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
        this.Particle.setAnimationFrequency(this.getAnimationFrequency());
        this.Particle.setParticleOffsetScale(this.OffsetScale);
        this.Particle.setParticlePosition(this.getTargetPosition());
        this.Particle.setParticleStartDirection(new SFVector3(0.0f, 0.0f, 0.0f));
        this.Particle.setParticleStartSpeed(this.StartSpeed);
        this.Particle.setPullAcceleration(this.Acceleration);
        this.Particle.setPullPoint(this.getTargetPosition());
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

    protected void updateTrail() {
        if (this.TargetObjectSensor == null) {
            return;
        }
        assert (this.Particle != null);
        SFVector3 sFVector3 = this.TargetObjectSensor.JR();
        SFVector3 sFVector32 = this.TargetObjectSensor.getPosition();
        SFVector3 sFVector33 = new SFVector3(sFVector3);
        sFVector33.subtract(sFVector32);
        sFVector33.normalize();
        SFVector3 sFVector34 = new SFVector3(sFVector33);
        sFVector34.multiply(this.getTrailLength());
        sFVector34.add(sFVector32);
        this.Particle.setPullPoint(sFVector34);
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

    public float getLifeTime() {
        return this.LifeTime;
    }

    public void setLifeTime(float f2) {
        this.LifeTime = f2;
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

    public float getWindInfluence() {
        return this.WindInfluence;
    }

    public void setWindInfluence(float f2) {
        this.WindInfluence = f2;
    }

    public float getTrailLength() {
        return this.TrailLength;
    }

    public void setTrailLength(float f2) {
        this.TrailLength = f2;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.TextureName = "";
        this.NumTextures = 1;
        this.StartColor = SFColorRGBA.BRIGHT_WHITE;
        this.EndColor = SFColorRGBA.BRIGHT_WHITE;
        this.NumParticles = 20;
        this.LifeTime = 1.0f;
        this.WindInfluence = 0.0f;
        this.StartScale = 1.0f;
        this.EndScale = 1.0f;
        this.StartRotation = 0.0f;
        this.EndRotation = 0.0f;
        this.RotationTurbulencePercent = 0.0f;
        this.ScaleTurbulencePercent = 0.0f;
        this.ColorTurbulencePercent = 0.0f;
        this.OffsetScale = 0.5f;
        this.StartSpeed = 1.0f;
        this.Acceleration = 0.0f;
        this.TrailLength = 1.0f;
        this.AnimationFrequency = 1.0f;
        this.UseHDRLParticles = false;
        this.MotionBlurModifier = 0.0f;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectParticleTrail sFSpecialEffectParticleTrail = (SFSpecialEffectParticleTrail)sFSpecialEffect;
        sFSpecialEffectParticleTrail.TextureName = this.TextureName;
        sFSpecialEffectParticleTrail.NumTextures = this.NumTextures;
        sFSpecialEffectParticleTrail.StartColor = this.StartColor;
        sFSpecialEffectParticleTrail.EndColor = this.EndColor;
        sFSpecialEffectParticleTrail.NumParticles = this.NumParticles;
        sFSpecialEffectParticleTrail.LifeTime = this.LifeTime;
        sFSpecialEffectParticleTrail.WindInfluence = this.WindInfluence;
        sFSpecialEffectParticleTrail.StartScale = this.StartScale;
        sFSpecialEffectParticleTrail.EndScale = this.EndScale;
        sFSpecialEffectParticleTrail.StartRotation = this.StartRotation;
        sFSpecialEffectParticleTrail.EndRotation = this.EndRotation;
        sFSpecialEffectParticleTrail.RotationTurbulencePercent = this.RotationTurbulencePercent;
        sFSpecialEffectParticleTrail.ScaleTurbulencePercent = this.ScaleTurbulencePercent;
        sFSpecialEffectParticleTrail.ColorTurbulencePercent = this.ColorTurbulencePercent;
        sFSpecialEffectParticleTrail.OffsetScale = this.OffsetScale;
        sFSpecialEffectParticleTrail.StartSpeed = this.StartSpeed;
        sFSpecialEffectParticleTrail.Acceleration = this.Acceleration;
        sFSpecialEffectParticleTrail.TrailLength = this.TrailLength;
        sFSpecialEffectParticleTrail.AnimationFrequency = this.AnimationFrequency;
        sFSpecialEffectParticleTrail.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectParticleTrail.MotionBlurModifier = this.MotionBlurModifier;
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

