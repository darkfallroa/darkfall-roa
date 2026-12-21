// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectExplosionParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectExplosionOffsetParticleSystem
extends SFSpecialEffect {
    private SFSpecialEffectExplosionParticleAtom Particle = null;
    private String TextureName;
    private float ParticleLifeTime;
    private int NumTextures = 1;
    private float StartScale;
    private float EndScale;
    private float StartRotation;
    private float EndRotation;
    private SFColorRGBA StartColor;
    private SFColorRGBA EndColor;
    private float DepthModifier = 1.0f;
    private SFVector3 TargetOffset = null;
    private boolean UseHDRLParticles;
    private float MotionBlurModifier = 0.0f;

    SFSpecialEffectExplosionOffsetParticleSystem() {
        this.EffectClassType = 60;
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
            this.setDeltaPos(this.TargetOffset);
            this.setupPositionalRelation(this.getTargetObjectGUID(), this.Particle.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    protected void createParticle() {
        this.Particle = (SFSpecialEffectExplosionParticleAtom)AtomFactory.createSpecialEffectAtom(25);
        this.Particle.setGUID(this.getMainAtomGuid());
        this.Particle.setActive(true);
        this.Particle.setEndColor(this.EndColor);
        this.Particle.setEndRotation(this.EndRotation);
        this.Particle.setEndScale(this.EndScale);
        this.Particle.setNumTextures(this.NumTextures);
        this.Particle.setParticleLifeTime(this.ParticleLifeTime);
        SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
        sFVector3.add(this.TargetOffset);
        this.Particle.setParticlePosition(sFVector3);
        this.Particle.setStartColor(this.StartColor);
        this.Particle.setStartRotation(this.StartRotation);
        this.Particle.setStartScale(this.StartScale);
        this.Particle.setTextureName(this.TextureName);
        this.Particle.setUseHDRParticles(this.UseHDRLParticles);
        this.Particle.setExplosionStartTime((float)this.getStartTime().TotalTime);
        this.Particle.setDepthModifier(this.DepthModifier);
        this.Particle.setMotionBlurMultiplier(this.MotionBlurModifier);
        this.MessageDelegator.a(this.Particle);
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
        this.TextureName = "";
        this.NumTextures = 1;
        this.StartColor = SFColorRGBA.BRIGHT_WHITE;
        this.EndColor = SFColorRGBA.BRIGHT_WHITE;
        this.StartScale = 1.0f;
        this.EndScale = 1.0f;
        this.StartRotation = 0.0f;
        this.EndRotation = 0.0f;
        this.UseHDRLParticles = false;
        this.ParticleLifeTime = 1.0f;
        this.DepthModifier = 1.0f;
        this.MotionBlurModifier = 0.0f;
        this.TargetOffset = new SFVector3();
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectExplosionOffsetParticleSystem sFSpecialEffectExplosionOffsetParticleSystem = (SFSpecialEffectExplosionOffsetParticleSystem)sFSpecialEffect;
        sFSpecialEffectExplosionOffsetParticleSystem.TextureName = this.TextureName;
        sFSpecialEffectExplosionOffsetParticleSystem.NumTextures = this.NumTextures;
        sFSpecialEffectExplosionOffsetParticleSystem.StartColor = this.StartColor;
        sFSpecialEffectExplosionOffsetParticleSystem.EndColor = this.EndColor;
        sFSpecialEffectExplosionOffsetParticleSystem.StartScale = this.StartScale;
        sFSpecialEffectExplosionOffsetParticleSystem.EndScale = this.EndScale;
        sFSpecialEffectExplosionOffsetParticleSystem.StartRotation = this.StartRotation;
        sFSpecialEffectExplosionOffsetParticleSystem.EndRotation = this.EndRotation;
        sFSpecialEffectExplosionOffsetParticleSystem.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectExplosionOffsetParticleSystem.ParticleLifeTime = this.ParticleLifeTime;
        sFSpecialEffectExplosionOffsetParticleSystem.DepthModifier = this.DepthModifier;
        sFSpecialEffectExplosionOffsetParticleSystem.MotionBlurModifier = this.MotionBlurModifier;
        sFSpecialEffectExplosionOffsetParticleSystem.TargetOffset = this.TargetOffset;
    }

    public float getDepthModifier() {
        return this.DepthModifier;
    }

    public void setDepthModifier(float f2) {
        this.DepthModifier = f2;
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

    public float getMotionBlurModifier() {
        return this.MotionBlurModifier;
    }

    public void setMotionBlurModifier(float f2) {
        this.MotionBlurModifier = f2;
    }

    public int getNumTextures() {
        return this.NumTextures;
    }

    public void setNumTextures(int n2) {
        this.NumTextures = n2;
    }

    public float getParticleLifeTime() {
        return this.ParticleLifeTime;
    }

    public void setParticleLifeTime(float f2) {
        this.ParticleLifeTime = f2;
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

    @Override
    public SFSpecialEffectAtom getAtom(int n2) {
        return this.Particle;
    }

    @Override
    public int getAtomCount() {
        return 1;
    }
}

