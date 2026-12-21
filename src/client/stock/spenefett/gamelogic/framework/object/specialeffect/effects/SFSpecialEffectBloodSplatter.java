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

public class SFSpecialEffectBloodSplatter
extends SFSpecialEffect {
    protected SFSpecialEffectParticleAtom Particle = null;
    protected String TextureName = null;
    protected int NumTextures = 1;
    protected SFColorRGBA StartColor = null;
    protected SFColorRGBA EndColor = null;
    protected int MaxNumParticles = 10;
    protected float WindInfluence = 0.0f;
    protected float GravityInfluence = 0.0f;
    protected float StartScale = 1.0f;
    protected float EndScale = 1.0f;
    protected float StartRotation = 0.0f;
    protected float EndRotation = 0.0f;
    protected float RotationTurbulencePercent = 0.0f;
    protected float ScaleTurbulencePercent = 0.0f;
    protected float ColorTurbulencePercent = 0.0f;
    protected float OffsetScale = 0.5f;
    protected float DirectionSpeed = 1.0f;
    protected float DirectionAcceleration = 1.0f;
    protected float LifeTime = 1.0f;
    protected SFVector3 TargetPositionOffset = null;
    protected float DirectionOffset = 0.0f;
    protected boolean UsePower = false;
    private SFVector3 Direction = null;
    private SFVector3 TotalPosOffset = null;
    private float FadeOffPercentTimeStart = 0.9f;
    private float AnimationFrequency = 1.0f;
    private boolean UseHDRLParticles = false;
    private static double LastHitSoundPlayTime = 0.0;
    private static final double HIT_SOUND_DELAY = 1.0;

    SFSpecialEffectBloodSplatter() {
        this.EffectClassType = 15;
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
            this.setDeltaPos(this.TotalPosOffset);
            this.setupPositionalRelation(this.getTargetObjectGUID(), this.Particle.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateBlood();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    protected void createParticle() {
        int n;
        if (this.getSourcePosition() != null && this.getTargetPosition() != null) {
            this.Direction = new SFVector3(this.getTargetPosition());
            this.Direction.subtract(this.getSourcePosition());
            this.Direction.normalize();
        } else {
            this.SourcePosition = new SFVector3();
            this.Direction = new SFVector3(0.0f, 0.0f, 1.0f);
        }
        this.Particle = (SFSpecialEffectParticleAtom)AtomFactory.createSpecialEffectAtom(14);
        this.Particle.setGUID(this.getMainAtomGuid());
        this.Particle.setActive(true);
        this.Particle.setEndColor(this.EndColor);
        this.Particle.setEndRotation(this.EndRotation);
        this.Particle.setEndScale(this.EndScale);
        this.Particle.setGravityInfluence(this.GravityInfluence);
        if (this.UsePower) {
            n = (int)((float)this.MaxNumParticles * this.getPower());
            if (n < 1) {
                n = 1;
            }
        } else {
            n = this.MaxNumParticles;
        }
        this.Particle.setNumParticles(n);
        this.Particle.setNumTextures(this.NumTextures);
        this.Particle.setParticleLifeTime(this.LifeTime);
        this.Particle.setAnimationFrequency(this.AnimationFrequency);
        this.Particle.setParticleOffsetScale(this.OffsetScale);
        this.TotalPosOffset = new SFVector3(this.Direction);
        this.TotalPosOffset.multiply(this.DirectionOffset);
        this.TotalPosOffset.add(this.TargetPositionOffset);
        SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
        sFVector3.add(this.TotalPosOffset);
        this.Particle.setParticlePosition(sFVector3);
        this.Particle.setParticleStartDirection(this.Direction);
        this.Particle.setParticleStartSpeed(this.DirectionSpeed);
        this.Particle.setParticleAcceleration(this.DirectionAcceleration);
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
        this.sendAtomOverideToChildren(this.Particle);
        this.MessageDelegator.aaa(this.Particle);
        if (!this.isServerObject()) {
            SpecialEffectSplatterManager.afk(sFVector3);
            SpecialEffectDynamicHitManager.aaa(this.getTargetObjectGUID(), this.getTargetPosition(), this.getSourcePosition(), 1.0f);
            if (this.MessageDelegator.fcs().TotalTime > LastHitSoundPlayTime + 1.0) {
                SpecialEffectHitSoundManager.aab(this.getTargetObjectGUID(), this.getTargetPosition(), true);
                LastHitSoundPlayTime = this.MessageDelegator.fcs().TotalTime;
            }
        }
    }

    protected void removeParticle() {
        if (this.Particle == null) {
            return;
        }
        SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Particle);
        this.Particle = null;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.TextureName = null;
        this.NumTextures = 1;
        this.StartColor = SFColorRGBA.BRIGHT_WHITE;
        this.EndColor = SFColorRGBA.BRIGHT_WHITE;
        this.MaxNumParticles = 10;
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
        this.DirectionSpeed = 1.0f;
        this.DirectionAcceleration = 1.0f;
        this.LifeTime = 1.0f;
        this.TargetPositionOffset = new SFVector3();
        this.DirectionOffset = 0.0f;
        this.UsePower = false;
        this.UseHDRLParticles = false;
        this.AnimationFrequency = 1.0f;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectBloodSplatter sFSpecialEffectBloodSplatter = (SFSpecialEffectBloodSplatter)sFSpecialEffect;
        sFSpecialEffectBloodSplatter.TextureName = this.TextureName;
        sFSpecialEffectBloodSplatter.NumTextures = this.NumTextures;
        sFSpecialEffectBloodSplatter.StartColor = this.StartColor;
        sFSpecialEffectBloodSplatter.EndColor = this.EndColor;
        sFSpecialEffectBloodSplatter.MaxNumParticles = this.MaxNumParticles;
        sFSpecialEffectBloodSplatter.WindInfluence = this.WindInfluence;
        sFSpecialEffectBloodSplatter.GravityInfluence = this.GravityInfluence;
        sFSpecialEffectBloodSplatter.StartScale = this.StartScale;
        sFSpecialEffectBloodSplatter.EndScale = this.EndScale;
        sFSpecialEffectBloodSplatter.StartRotation = this.StartRotation;
        sFSpecialEffectBloodSplatter.EndRotation = this.EndRotation;
        sFSpecialEffectBloodSplatter.RotationTurbulencePercent = this.RotationTurbulencePercent;
        sFSpecialEffectBloodSplatter.ScaleTurbulencePercent = this.ScaleTurbulencePercent;
        sFSpecialEffectBloodSplatter.ColorTurbulencePercent = this.ColorTurbulencePercent;
        sFSpecialEffectBloodSplatter.OffsetScale = this.OffsetScale;
        sFSpecialEffectBloodSplatter.DirectionSpeed = this.DirectionSpeed;
        sFSpecialEffectBloodSplatter.DirectionAcceleration = this.DirectionAcceleration;
        sFSpecialEffectBloodSplatter.LifeTime = this.LifeTime;
        sFSpecialEffectBloodSplatter.TargetPositionOffset = this.TargetPositionOffset;
        sFSpecialEffectBloodSplatter.DirectionOffset = this.DirectionOffset;
        sFSpecialEffectBloodSplatter.UsePower = this.UsePower;
        sFSpecialEffectBloodSplatter.AnimationFrequency = this.AnimationFrequency;
        sFSpecialEffectBloodSplatter.UseHDRLParticles = this.UseHDRLParticles;
    }

    public float getColorTurbulencePercent() {
        return this.ColorTurbulencePercent;
    }

    public void setColorTurbulencePercent(float f) {
        this.ColorTurbulencePercent = f;
    }

    public float getDirectionAcceleration() {
        return this.DirectionAcceleration;
    }

    public void setDirectionAcceleration(float f) {
        this.DirectionAcceleration = f;
    }

    public float getDirectionOffset() {
        return this.DirectionOffset;
    }

    public void setDirectionOffset(float f) {
        this.DirectionOffset = f;
    }

    public float getDirectionSpeed() {
        return this.DirectionSpeed;
    }

    public void setDirectionSpeed(float f) {
        this.DirectionSpeed = f;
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

    public float getLifeTime() {
        return this.LifeTime;
    }

    public void setLifeTime(float f) {
        this.LifeTime = f;
    }

    public int getMaxNumParticles() {
        return this.MaxNumParticles;
    }

    public void setMaxNumParticles(int n) {
        this.MaxNumParticles = n;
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

    public SFVector3 getTargetPositionOffset() {
        return this.TargetPositionOffset;
    }

    public void setTargetPositionOffset(SFVector3 sFVector3) {
        this.TargetPositionOffset = sFVector3;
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

    public float getWindInfluence() {
        return this.WindInfluence;
    }

    public void setWindInfluence(float f) {
        this.WindInfluence = f;
    }

    public void updateBlood() {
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

    @Override
    public SFSpecialEffectAtom getAtom(int n) {
        return this.Particle;
    }

    @Override
    public int getAtomCount() {
        return 1;
    }
}

