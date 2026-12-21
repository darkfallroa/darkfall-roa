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

public class SFSpecialEffectParticleExplosion
extends SFSpecialEffect {
    protected SFSpecialEffectParticleAtom Particle = null;
    protected String TextureName = null;
    protected int NumTextures = 1;
    protected SFColorRGBA StartColor = null;
    protected SFColorRGBA EndColor = null;
    protected int NumParticles = 1;
    protected float WindInfluence = 0.0f;
    protected float StartScale = 1.0f;
    protected float EndScale = 1.0f;
    protected float StartRotation = 0.0f;
    protected float EndRotation = 0.0f;
    protected float RotationTurbulencePercent = 0.0f;
    protected float ScaleTurbulencePercent = 0.0f;
    protected float ColorTurbulencePercent = 0.0f;
    protected float OffsetScale = 0.5f;
    protected float StartSpeed = 1.0f;
    protected float Acceleration = 1.0f;
    protected SFVector3 StartDirection = null;
    protected float FadeOffPercentTimeStart = 0.8f;
    protected boolean UsePower = false;
    private boolean UseHDRLParticles = false;
    private float MotionBlurModifier = 0.0f;

    SFSpecialEffectParticleExplosion() {
        this.EffectClassType = 9;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeParticle();
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createParticle();
        if (this.isRelationEffect()) {
            this.setupPositionalRelation(this.getTargetObjectGUID(), this.Particle.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateFadeOut();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    protected void createParticle() {
        this.Particle = (SFSpecialEffectParticleAtom)AtomFactory.createSpecialEffectAtom(14);
        this.Particle.setGUID(this.getMainAtomGuid());
        this.Particle.setActive(true);
        this.Particle.setEndColor(this.EndColor);
        this.Particle.setEndRotation(this.EndRotation);
        if (this.UsePower) {
            this.Particle.setEndScale(this.EndScale * this.getPower());
        } else {
            this.Particle.setEndScale(this.EndScale);
        }
        this.Particle.setGravityInfluence(0.0f);
        this.Particle.setNumParticles(this.NumParticles);
        this.Particle.setNumTextures(this.NumTextures);
        this.Particle.setParticleAcceleration(this.Acceleration);
        float f = (float)this.getDuration();
        this.Particle.setParticleLifeTime(f /= 1.67f);
        this.Particle.setAnimationFrequency(f);
        this.Particle.setParticleOffsetScale(this.OffsetScale);
        if (!this.isRelationEffect()) {
            SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
            this.Particle.setParticlePosition(sFVector3);
        } else {
            this.Particle.setParticlePosition(this.getTargetPosition());
        }
        this.Particle.setParticleStartDirection(this.StartDirection);
        this.Particle.setParticleStartSpeed(this.StartSpeed);
        this.Particle.setPullAcceleration(0.0f);
        this.Particle.setPullPoint(new SFVector3());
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
        this.MessageDelegator.aaa(this.Particle);
    }

    protected void removeParticle() {
        if (this.Particle == null) {
            return;
        }
        SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Particle);
        this.Particle = null;
    }

    protected void updateFadeOut() {
        if (this.hasInfiniteDuration()) {
            return;
        }
        double d = this.CurrentTime.TotalTime - this.StartTime.TotalTime;
        float f = (float)(d / this.getDuration());
        if (f < this.FadeOffPercentTimeStart) {
            return;
        }
        float f2 = (f - this.FadeOffPercentTimeStart) / (1.0f - this.FadeOffPercentTimeStart);
        f2 = nhd.aax(f2, 0.0f, 1.0f);
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.StartColor, this.EndColor, f2);
        this.Particle.setStartColor(sFColorRGBA);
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

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public float getWindInfluence() {
        return this.WindInfluence;
    }

    public void setWindInfluence(float f) {
        this.WindInfluence = f;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.TextureName = "";
        this.NumTextures = 1;
        this.StartColor = SFColorRGBA.BRIGHT_WHITE;
        this.EndColor = SFColorRGBA.BRIGHT_WHITE;
        this.NumParticles = 1;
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
        this.Acceleration = 1.0f;
        this.StartDirection = new SFVector3(0.0f, 1.0f, 0.0f);
        this.UsePower = false;
        this.FadeOffPercentTimeStart = 0.8f;
        this.UseHDRLParticles = false;
        this.MotionBlurModifier = 0.0f;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectParticleExplosion sFSpecialEffectParticleExplosion = (SFSpecialEffectParticleExplosion)sFSpecialEffect;
        sFSpecialEffectParticleExplosion.TextureName = this.TextureName;
        sFSpecialEffectParticleExplosion.NumTextures = this.NumTextures;
        sFSpecialEffectParticleExplosion.StartColor = this.StartColor;
        sFSpecialEffectParticleExplosion.EndColor = this.EndColor;
        sFSpecialEffectParticleExplosion.NumParticles = this.NumParticles;
        sFSpecialEffectParticleExplosion.WindInfluence = this.WindInfluence;
        sFSpecialEffectParticleExplosion.StartScale = this.StartScale;
        sFSpecialEffectParticleExplosion.EndScale = this.EndScale;
        sFSpecialEffectParticleExplosion.StartRotation = this.StartRotation;
        sFSpecialEffectParticleExplosion.EndRotation = this.EndRotation;
        sFSpecialEffectParticleExplosion.RotationTurbulencePercent = this.RotationTurbulencePercent;
        sFSpecialEffectParticleExplosion.ScaleTurbulencePercent = this.ScaleTurbulencePercent;
        sFSpecialEffectParticleExplosion.ColorTurbulencePercent = this.ColorTurbulencePercent;
        sFSpecialEffectParticleExplosion.OffsetScale = this.OffsetScale;
        sFSpecialEffectParticleExplosion.StartSpeed = this.StartSpeed;
        sFSpecialEffectParticleExplosion.Acceleration = this.Acceleration;
        sFSpecialEffectParticleExplosion.StartDirection = this.StartDirection;
        sFSpecialEffectParticleExplosion.UsePower = this.UsePower;
        sFSpecialEffectParticleExplosion.FadeOffPercentTimeStart = this.FadeOffPercentTimeStart;
        sFSpecialEffectParticleExplosion.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectParticleExplosion.MotionBlurModifier = this.MotionBlurModifier;
    }

    public boolean isUsePower() {
        return this.UsePower;
    }

    public void setUsePower(boolean bl) {
        this.UsePower = bl;
    }

    public float getFadeOffPercentTimeStart() {
        return this.FadeOffPercentTimeStart;
    }

    public void setFadeOffPercentTimeStart(float f) {
        this.FadeOffPercentTimeStart = f;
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

