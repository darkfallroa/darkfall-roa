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

public class SFSpecialEffectAnimatedMissileParticle
extends SFSpecialEffect {
    private SFSpecialEffectParticleAtom Particle = null;
    private String TextureName = null;
    private int NumTextures = 1;
    private SFColorRGBA ParticleColor_1 = SFColorRGBA.BRIGHT_WHITE;
    private SFColorRGBA ParticleColor_2 = SFColorRGBA.BRIGHT_WHITE;
    private float Scale_1 = 1.0f;
    private float Scale_2 = 1.0f;
    private float StartRotation_1 = 0.0f;
    private float StartRotation_2 = 0.0f;
    private float EndRotation_1 = 0.0f;
    private float EndRotation_2 = 0.0f;
    private float ParticleLifeTime = 0.5f;
    private SFVector3 TargetOffset_1 = null;
    private SFVector3 TargetOffset_2 = null;
    private float TimeSeed = 0.0f;
    private int LerpType = 0;
    private float LerpFrequency;
    private float AnimationFrequency = 0.5f;
    private boolean UseHDRLParticles = false;
    private float MotionBlurModifier = 0.0f;
    private kli Relation = null;

    SFSpecialEffectAnimatedMissileParticle() {
        this.EffectClassType = 75;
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
        this.updateMissile();
        if (this.isRelationEffect()) {
            this.Relation = this.setupPositionalRelation(this.getTargetObjectGUID(), this.Particle.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateMissile();
    }

    private void updateMissile() {
        if (this.Particle == null) {
            return;
        }
        float f2 = ((float)(this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime) + this.TimeSeed) * this.LerpFrequency;
        float f3 = gas.q(this.LerpType, f2);
        f3 = izc.r(f3, 0.0f, 1.0f);
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.ParticleColor_1, this.ParticleColor_2, f3);
        this.Particle.setStartColor(sFColorRGBA);
        this.Particle.setEndColor(sFColorRGBA);
        float f4 = koz.lerp(this.Scale_1, this.Scale_2, f3);
        this.Particle.setStartScale(f4);
        this.Particle.setEndScale(f4);
        float f5 = koz.lerp(this.StartRotation_1, this.StartRotation_2, f3);
        this.Particle.setStartRotation(f5);
        float f6 = koz.lerp(this.EndRotation_1, this.EndRotation_2, f3);
        this.Particle.setEndRotation(f6);
        if (this.isRelationEffect() && this.Relation != null) {
            SFVector3 sFVector3 = SFVector3.lerp(this.TargetOffset_1, this.TargetOffset_2, f3);
            this.Relation.setDeltaPos(sFVector3);
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectAnimatedMissileParticle sFSpecialEffectAnimatedMissileParticle = (SFSpecialEffectAnimatedMissileParticle)sFSpecialEffect;
        sFSpecialEffectAnimatedMissileParticle.TextureName = this.TextureName;
        sFSpecialEffectAnimatedMissileParticle.NumTextures = this.NumTextures;
        sFSpecialEffectAnimatedMissileParticle.ParticleColor_1 = this.ParticleColor_1;
        sFSpecialEffectAnimatedMissileParticle.ParticleColor_2 = this.ParticleColor_2;
        sFSpecialEffectAnimatedMissileParticle.Scale_1 = this.Scale_1;
        sFSpecialEffectAnimatedMissileParticle.Scale_2 = this.Scale_2;
        sFSpecialEffectAnimatedMissileParticle.StartRotation_1 = this.StartRotation_1;
        sFSpecialEffectAnimatedMissileParticle.StartRotation_2 = this.StartRotation_2;
        sFSpecialEffectAnimatedMissileParticle.EndRotation_1 = this.EndRotation_1;
        sFSpecialEffectAnimatedMissileParticle.EndRotation_2 = this.EndRotation_2;
        sFSpecialEffectAnimatedMissileParticle.ParticleLifeTime = this.ParticleLifeTime;
        sFSpecialEffectAnimatedMissileParticle.TargetOffset_1 = this.TargetOffset_1;
        sFSpecialEffectAnimatedMissileParticle.TargetOffset_2 = this.TargetOffset_2;
        sFSpecialEffectAnimatedMissileParticle.TimeSeed = this.TimeSeed;
        sFSpecialEffectAnimatedMissileParticle.LerpFrequency = this.LerpFrequency;
        sFSpecialEffectAnimatedMissileParticle.LerpType = this.LerpType;
        sFSpecialEffectAnimatedMissileParticle.AnimationFrequency = this.AnimationFrequency;
        sFSpecialEffectAnimatedMissileParticle.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectAnimatedMissileParticle.MotionBlurModifier = this.MotionBlurModifier;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.TextureName = null;
        this.NumTextures = 1;
        this.ParticleColor_1 = SFColorRGBA.BRIGHT_WHITE;
        this.ParticleColor_2 = SFColorRGBA.BRIGHT_WHITE;
        this.Scale_1 = 1.0f;
        this.Scale_2 = 1.0f;
        this.StartRotation_1 = 0.0f;
        this.StartRotation_2 = 0.0f;
        this.EndRotation_1 = 0.0f;
        this.EndRotation_2 = 0.0f;
        this.ParticleLifeTime = 0.5f;
        this.TargetOffset_1 = new SFVector3();
        this.TargetOffset_2 = new SFVector3();
        this.TimeSeed = 0.0f;
        this.LerpFrequency = 1.0f;
        this.LerpType = 0;
        this.AnimationFrequency = 0.5f;
        this.UseHDRLParticles = false;
        this.MotionBlurModifier = 0.0f;
    }

    protected void createMissile() {
        this.Particle = (SFSpecialEffectParticleAtom)AtomFactory.createSpecialEffectAtom(14);
        this.Particle.setGUID(this.getMainAtomGuid());
        this.Particle.setActive(true);
        this.Particle.setEndColor(this.ParticleColor_1);
        this.Particle.setEndRotation(this.EndRotation_1);
        this.Particle.setEndScale(this.Scale_1);
        this.Particle.setGravityInfluence(0.0f);
        this.Particle.setNumParticles(1);
        this.Particle.setNumTextures(this.NumTextures);
        this.Particle.setParticleAcceleration(0.0f);
        this.Particle.setParticleLifeTime(this.ParticleLifeTime);
        this.Particle.setAnimationFrequency(this.AnimationFrequency);
        this.Particle.setParticleOffsetScale(0.0f);
        this.Particle.setParticlePosition(this.getTargetPosition());
        this.Particle.setParticleStartDirection(new SFVector3());
        this.Particle.setParticleStartSpeed(0.0f);
        this.Particle.setPullAcceleration(0.0f);
        this.Particle.setPullPoint(new SFVector3());
        this.Particle.setRotationTurbulencePercent(0.0f);
        this.Particle.setScaleTurbulencePercent(0.0f);
        this.Particle.setColorTurbulencePercent(0.0f);
        this.Particle.setStartColor(this.ParticleColor_1);
        this.Particle.setStartRotation(this.StartRotation_1);
        this.Particle.setStartScale(this.Scale_1);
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

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public int getNumTextures() {
        return this.NumTextures;
    }

    public void setNumTextures(int n2) {
        this.NumTextures = n2;
    }

    public SFColorRGBA getParticleColor_1() {
        return this.ParticleColor_1;
    }

    public void setParticleColor_1(SFColorRGBA sFColorRGBA) {
        this.ParticleColor_1 = sFColorRGBA;
    }

    public SFColorRGBA getParticleColor_2() {
        return this.ParticleColor_2;
    }

    public void setParticleColor_2(SFColorRGBA sFColorRGBA) {
        this.ParticleColor_2 = sFColorRGBA;
    }

    public float getScale_1() {
        return this.Scale_1;
    }

    public void setScale_1(float f2) {
        this.Scale_1 = f2;
    }

    public float getScale_2() {
        return this.Scale_2;
    }

    public void setScale_2(float f2) {
        this.Scale_2 = f2;
    }

    public float getStartRotation_1() {
        return this.StartRotation_1;
    }

    public void setStartRotation_1(float f2) {
        this.StartRotation_1 = f2;
    }

    public float getStartRotation_2() {
        return this.StartRotation_2;
    }

    public void setStartRotation_2(float f2) {
        this.StartRotation_2 = f2;
    }

    public float getEndRotation_1() {
        return this.EndRotation_1;
    }

    public void setEndRotation_1(float f2) {
        this.EndRotation_1 = f2;
    }

    public float getEndRotation_2() {
        return this.EndRotation_2;
    }

    public void setEndRotation_2(float f2) {
        this.EndRotation_2 = f2;
    }

    public float getParticleLifeTime() {
        return this.ParticleLifeTime;
    }

    public void setParticleLifeTime(float f2) {
        this.ParticleLifeTime = f2;
    }

    public SFVector3 getTargetOffset_1() {
        return this.TargetOffset_1;
    }

    public void setTargetOffset_1(SFVector3 sFVector3) {
        this.TargetOffset_1 = sFVector3;
    }

    public SFVector3 getTargetOffset_2() {
        return this.TargetOffset_2;
    }

    public void setTargetOffset_2(SFVector3 sFVector3) {
        this.TargetOffset_2 = sFVector3;
    }

    public float getTimeSeed() {
        return this.TimeSeed;
    }

    public void setTimeSeed(float f2) {
        this.TimeSeed = f2;
    }

    public int getLerpType() {
        return this.LerpType;
    }

    public void setLerpType(int n2) {
        this.LerpType = n2;
    }

    public float getLerpFrequency() {
        return this.LerpFrequency;
    }

    public void setLerpFrequency(float f2) {
        this.LerpFrequency = f2;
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

