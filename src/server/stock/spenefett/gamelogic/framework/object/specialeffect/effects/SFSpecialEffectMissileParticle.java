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

public class SFSpecialEffectMissileParticle
extends SFSpecialEffect {
    protected SFSpecialEffectParticleAtom Particle = null;
    protected String TextureName = null;
    protected int NumTextures = 1;
    protected SFColorRGBA ParticleColor = SFColorRGBA.BRIGHT_WHITE;
    protected float Scale = 1.0f;
    protected float StartRotation = 0.0f;
    protected float EndRotation = 0.0f;
    protected float LifeTime = 1.0f;
    protected boolean UseHDRLParticles = false;
    private float MotionBlurModifier = 0.0f;

    SFSpecialEffectMissileParticle() {
        this.EffectClassType = 8;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeMissile();
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createMissile();
        if (this.isRelationEffect()) {
            this.setupPositionalRelation(this.getTargetObjectGUID(), this.Particle.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectMissileParticle sFSpecialEffectMissileParticle = (SFSpecialEffectMissileParticle)sFSpecialEffect;
        sFSpecialEffectMissileParticle.setTextureName(this.getTextureName());
        sFSpecialEffectMissileParticle.setNumTextures(this.getNumTextures());
        sFSpecialEffectMissileParticle.setParticleColor(new SFColorRGBA(this.getParticleColor()));
        sFSpecialEffectMissileParticle.setScale(this.getScale());
        sFSpecialEffectMissileParticle.setLifeTime(this.getLifeTime());
        sFSpecialEffectMissileParticle.setStartRotation(this.getStartRotation());
        sFSpecialEffectMissileParticle.setEndRotation(this.getEndRotation());
        sFSpecialEffectMissileParticle.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectMissileParticle.MotionBlurModifier = this.MotionBlurModifier;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.TextureName = null;
        this.NumTextures = 1;
        this.ParticleColor = SFColorRGBA.BRIGHT_WHITE;
        this.Scale = 1.0f;
        this.StartRotation = 0.0f;
        this.EndRotation = 0.0f;
        this.LifeTime = 1.0f;
        this.UseHDRLParticles = false;
        this.MotionBlurModifier = 0.0f;
    }

    protected void createMissile() {
        this.Particle = (SFSpecialEffectParticleAtom)AtomFactory.createSpecialEffectAtom(14);
        this.Particle.setGUID(this.getMainAtomGuid());
        this.Particle.setActive(true);
        this.Particle.setEndColor(this.ParticleColor);
        this.Particle.setEndRotation(this.EndRotation);
        this.Particle.setEndScale(this.Scale);
        this.Particle.setGravityInfluence(0.0f);
        this.Particle.setNumParticles(1);
        this.Particle.setNumTextures(this.NumTextures);
        this.Particle.setParticleAcceleration(0.0f);
        this.Particle.setParticleLifeTime(this.LifeTime);
        this.Particle.setAnimationFrequency(this.LifeTime);
        this.Particle.setParticleOffsetScale(0.0f);
        this.Particle.setParticlePosition(this.getTargetPosition());
        this.Particle.setParticleStartDirection(new SFVector3());
        this.Particle.setParticleStartSpeed(0.0f);
        this.Particle.setPullAcceleration(0.0f);
        this.Particle.setPullPoint(new SFVector3());
        this.Particle.setRotationTurbulencePercent(0.0f);
        this.Particle.setScaleTurbulencePercent(0.0f);
        this.Particle.setColorTurbulencePercent(0.0f);
        this.Particle.setStartColor(this.ParticleColor);
        this.Particle.setStartRotation(this.StartRotation);
        this.Particle.setStartScale(this.Scale);
        this.Particle.setTextureName(this.TextureName);
        this.Particle.setWindInfluence(0.0f);
        this.Particle.setUseHDRParticles(this.UseHDRLParticles);
        this.Particle.setMotionBlurMultiplier(this.MotionBlurModifier);
        this.sendAtomOverideToChildren(this.Particle);
        this.MessageDelegator.a(this.Particle);
    }

    protected void removeMissile() {
        if (this.Particle != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Particle);
            this.Particle = null;
        }
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    public int getNumTextures() {
        return this.NumTextures;
    }

    public void setNumTextures(int n2) {
        this.NumTextures = n2;
    }

    public SFColorRGBA getParticleColor() {
        return this.ParticleColor;
    }

    public void setParticleColor(SFColorRGBA sFColorRGBA) {
        this.ParticleColor = sFColorRGBA;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f2) {
        this.Scale = f2;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public float getEndRotation() {
        return this.EndRotation;
    }

    public void setEndRotation(float f2) {
        this.EndRotation = f2;
    }

    public float getLifeTime() {
        return this.LifeTime;
    }

    public void setLifeTime(float f2) {
        this.LifeTime = f2;
    }

    public float getStartRotation() {
        return this.StartRotation;
    }

    public void setStartRotation(float f2) {
        this.StartRotation = f2;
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

