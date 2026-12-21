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

public class SFSpecialEffectPointToPointParticleStream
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
    private double EndStartTime;
    private double StartEndTime;

    SFSpecialEffectPointToPointParticleStream() {
        this.EffectClassType = 29;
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
        assert (this.getSourcePosition() != null);
        assert (this.getTargetPosition() != null);
        this.createObject();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateObject();
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectPointToPointParticleStream sFSpecialEffectPointToPointParticleStream = (SFSpecialEffectPointToPointParticleStream)sFSpecialEffect;
        sFSpecialEffectPointToPointParticleStream.TextureName = this.TextureName;
        sFSpecialEffectPointToPointParticleStream.NumTextures = this.NumTextures;
        sFSpecialEffectPointToPointParticleStream.StartColor = this.StartColor;
        sFSpecialEffectPointToPointParticleStream.EndColor = this.EndColor;
        sFSpecialEffectPointToPointParticleStream.NumParticles = this.NumParticles;
        sFSpecialEffectPointToPointParticleStream.LifeTime = this.LifeTime;
        sFSpecialEffectPointToPointParticleStream.AnimationFrequency = this.AnimationFrequency;
        sFSpecialEffectPointToPointParticleStream.StartScale = this.StartScale;
        sFSpecialEffectPointToPointParticleStream.EndScale = this.EndScale;
        sFSpecialEffectPointToPointParticleStream.StartRotation = this.StartRotation;
        sFSpecialEffectPointToPointParticleStream.EndRotation = this.EndRotation;
        sFSpecialEffectPointToPointParticleStream.RotationTurbulencePercent = this.RotationTurbulencePercent;
        sFSpecialEffectPointToPointParticleStream.ScaleTurbulencePercent = this.ScaleTurbulencePercent;
        sFSpecialEffectPointToPointParticleStream.ColorTurbulencePercent = this.ColorTurbulencePercent;
        sFSpecialEffectPointToPointParticleStream.OffsetScale = this.OffsetScale;
        sFSpecialEffectPointToPointParticleStream.StartSpeed = this.StartSpeed;
        sFSpecialEffectPointToPointParticleStream.PullAcceleration = this.PullAcceleration;
        sFSpecialEffectPointToPointParticleStream.IntroPercent = this.IntroPercent;
        sFSpecialEffectPointToPointParticleStream.OuttroPercent = this.OuttroPercent;
        sFSpecialEffectPointToPointParticleStream.SourceOffset = this.SourceOffset;
        sFSpecialEffectPointToPointParticleStream.TargetOffset = this.TargetOffset;
        sFSpecialEffectPointToPointParticleStream.StartAcceleration = this.StartAcceleration;
        sFSpecialEffectPointToPointParticleStream.StartDirection = this.StartDirection;
        sFSpecialEffectPointToPointParticleStream.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectPointToPointParticleStream.MotionBlurModifier = this.MotionBlurModifier;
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
        this.SourceOffset = new SFVector3(0.0f, 1.0f, 0.0f);
        this.TargetOffset = new SFVector3(0.0f, 1.0f, 0.0f);
        this.StartAcceleration = 0.0f;
        this.StartDirection = new SFVector3();
        this.UseHDRLParticles = false;
        this.MotionBlurModifier = 0.0f;
    }

    protected void createObject() {
        this.Particle = (SFSpecialEffectParticleAtom)AtomFactory.createSpecialEffectAtom(14);
        this.Particle.setGUID(this.getMainAtomGuid());
        this.Particle.setActive(true);
        this.Particle.setEndRotation(this.EndRotation);
        this.Particle.setEndScale(this.EndScale);
        this.Particle.setNumParticles(this.NumParticles);
        this.Particle.setNumTextures(this.NumTextures);
        this.Particle.setParticleLifeTime(this.LifeTime);
        this.Particle.setAnimationFrequency(this.getAnimationFrequency());
        this.Particle.setParticleOffsetScale(this.OffsetScale);
        this.Particle.setParticlePosition(this.getSourcePosition());
        this.Particle.setPullAcceleration(this.PullAcceleration);
        this.Particle.setPullPoint(this.getTargetPosition());
        this.Particle.setRotationTurbulencePercent(this.RotationTurbulencePercent);
        this.Particle.setScaleTurbulencePercent(this.ScaleTurbulencePercent);
        this.Particle.setColorTurbulencePercent(this.ColorTurbulencePercent);
        this.Particle.setStartRotation(this.StartRotation);
        this.Particle.setStartScale(this.StartScale);
        SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
        sFVector3.subtract(this.getSourcePosition());
        sFVector3.normalize();
        this.Particle.setParticleStartSpeed(this.StartSpeed);
        this.Particle.setTextureName(this.TextureName);
        this.Particle.setWindInfluence(0.0f);
        this.Particle.setGravityInfluence(0.0f);
        this.Particle.setParticleAcceleration(this.StartAcceleration);
        this.Particle.setParticleStartDirection(this.StartDirection);
        if (!this.hasInfiniteDuration()) {
            this.Particle.setStartColor(this.StartColor);
            this.Particle.setEndColor(this.EndColor);
        } else {
            this.EndStartTime = this.getDuration() * (double)this.IntroPercent;
            this.StartEndTime = this.getDuration() * (double)(1.0f - this.OuttroPercent);
            float f2 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            SFColorRGBA sFColorRGBA = new SFColorRGBA(this.StartColor.r, this.StartColor.g, this.StartColor.b, 0.0f);
            SFColorRGBA sFColorRGBA2 = SFColorRGBA.newLerp(sFColorRGBA, this.StartColor, f2);
            this.Particle.setStartColor(sFColorRGBA2);
            SFColorRGBA sFColorRGBA3 = new SFColorRGBA(this.EndColor.r, this.EndColor.g, this.EndColor.b, 0.0f);
            SFColorRGBA sFColorRGBA4 = SFColorRGBA.newLerp(sFColorRGBA3, this.EndColor, f2);
            this.Particle.setEndColor(sFColorRGBA4);
        }
        this.Particle.setUseHDRParticles(this.UseHDRLParticles);
        this.Particle.setMotionBlurMultiplier(this.MotionBlurModifier);
        this.sendAtomOverideToChildren(this.Particle);
        this.MessageDelegator.a(this.Particle);
    }

    protected void removeObject() {
        if (this.Particle != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Particle);
            this.Particle = null;
        }
    }

    protected void updateObject() {
        assert (this.Particle != null);
        if (!this.hasInfiniteDuration()) {
            float f2 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            SFColorRGBA sFColorRGBA = new SFColorRGBA(this.StartColor.r, this.StartColor.g, this.StartColor.b, 0.0f);
            SFColorRGBA sFColorRGBA2 = SFColorRGBA.newLerp(sFColorRGBA, this.StartColor, f2);
            this.Particle.setStartColor(sFColorRGBA);
            SFColorRGBA sFColorRGBA3 = new SFColorRGBA(this.EndColor.r, this.EndColor.g, this.EndColor.b, 0.0f);
            SFColorRGBA sFColorRGBA4 = SFColorRGBA.newLerp(sFColorRGBA3, this.EndColor, f2);
            this.Particle.setEndColor(sFColorRGBA4);
        }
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

    public SFVector3 getSourceOffset() {
        return this.SourceOffset;
    }

    public void setSourceOffset(SFVector3 sFVector3) {
        this.SourceOffset = sFVector3;
    }

    public SFVector3 getTargetOffset() {
        return this.TargetOffset;
    }

    public void setTargetOffset(SFVector3 sFVector3) {
        this.TargetOffset = sFVector3;
    }

    public float getStartAcceleration() {
        return this.StartAcceleration;
    }

    public void setStartAcceleration(float f2) {
        this.StartAcceleration = f2;
    }

    public SFVector3 getStartDirection() {
        return this.StartDirection;
    }

    public void setStartDirection(SFVector3 sFVector3) {
        this.StartDirection = sFVector3;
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

