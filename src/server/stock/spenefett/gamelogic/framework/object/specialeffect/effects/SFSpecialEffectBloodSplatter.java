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
        int n2;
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
            n2 = (int)((float)this.MaxNumParticles * this.getPower());
            if (n2 < 1) {
                n2 = 1;
            }
        } else {
            n2 = this.MaxNumParticles;
        }
        this.Particle.setNumParticles(n2);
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
        this.MessageDelegator.a(this.Particle);
        if (!this.isServerObject()) {
            SpecialEffectSplatterManager.cN(sFVector3);
            SpecialEffectHitSoundManager.b(this.getTargetObjectGUID(), this.getTargetPosition(), true);
            SpecialEffectDynamicHitManager.a(this.getTargetObjectGUID(), this.getTargetPosition(), this.getSourcePosition(), 1.0f);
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

    public void setColorTurbulencePercent(float f2) {
        this.ColorTurbulencePercent = f2;
    }

    public float getDirectionAcceleration() {
        return this.DirectionAcceleration;
    }

    public void setDirectionAcceleration(float f2) {
        this.DirectionAcceleration = f2;
    }

    public float getDirectionOffset() {
        return this.DirectionOffset;
    }

    public void setDirectionOffset(float f2) {
        this.DirectionOffset = f2;
    }

    public float getDirectionSpeed() {
        return this.DirectionSpeed;
    }

    public void setDirectionSpeed(float f2) {
        this.DirectionSpeed = f2;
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

    public float getLifeTime() {
        return this.LifeTime;
    }

    public void setLifeTime(float f2) {
        this.LifeTime = f2;
    }

    public int getMaxNumParticles() {
        return this.MaxNumParticles;
    }

    public void setMaxNumParticles(int n2) {
        this.MaxNumParticles = n2;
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

    public void setUsePower(boolean bl2) {
        this.UsePower = bl2;
    }

    public float getWindInfluence() {
        return this.WindInfluence;
    }

    public void setWindInfluence(float f2) {
        this.WindInfluence = f2;
    }

    public void updateBlood() {
        if (this.hasInfiniteDuration()) {
            return;
        }
        double d2 = this.CurrentTime.TotalTime - this.StartTime.TotalTime;
        float f2 = (float)(d2 / this.getDuration());
        if (f2 < this.FadeOffPercentTimeStart) {
            return;
        }
        float f3 = (f2 - this.FadeOffPercentTimeStart) / (1.0f - this.FadeOffPercentTimeStart);
        f3 = izc.r(f3, 0.0f, 1.0f);
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.StartColor, this.EndColor, f3);
        this.Particle.setStartColor(sFColorRGBA);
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

    @Override
    public SFSpecialEffectAtom getAtom(int n2) {
        return this.Particle;
    }

    @Override
    public int getAtomCount() {
        return 1;
    }
}

