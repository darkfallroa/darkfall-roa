// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.List;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectParticleMultiEmitter
extends SFSpecialEffect {
    private List ParticleList = null;
    private int NumberOfEmitters = 2;
    private SFVector3 EmitterRadius = null;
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
    private float OffsetScale = 0.5f;
    private float StartSpeed = 1.0f;
    private float Acceleration = 1.0f;
    private SFVector3 StartDirection = null;
    private float WindInfluence = 0.0f;
    private float GravityInfluence = 0.0f;
    private float PullAcceleration = 0.0f;
    private SFVector3 PullPointTargetOffset = null;
    private boolean CommonPullPoint = false;
    private float FadeOffPercentTimeStart = 0.8f;
    private boolean UsePower = false;
    private boolean UseHDRLParticles = false;
    private float MotionBlurModifier = 0.0f;

    SFSpecialEffectParticleMultiEmitter() {
        this.EffectClassType = 26;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeParticles();
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createParticles();
        if (this.isRelationEffect()) {
            assert (this.ParticleList != null);
            for (SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom : this.ParticleList) {
                this.setupPositionalRelation(this.getTargetObjectGUID(), sFSpecialEffectParticleAtom.getGUID(), this.getMainEffectObjectType());
            }
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        this.updateFadeOut();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    private void createParticles() {
        this.ParticleList = kvs.Il(this.NumberOfEmitters);
        for (int i2 = 0; i2 < this.NumberOfEmitters; ++i2) {
            SFVector3 sFVector3 = new SFVector3(this.EmitterRadius.x * izc.bLP(), this.EmitterRadius.y, this.EmitterRadius.z * izc.bLP());
            sFVector3.add(this.getTargetPosition());
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = this.createParticle(sFVector3);
            this.ParticleList.add(sFSpecialEffectParticleAtom);
            this.sendAtomOverideToChildren(sFSpecialEffectParticleAtom);
            this.MessageDelegator.a(sFSpecialEffectParticleAtom);
        }
    }

    private void updateFadeOut() {
        Object object;
        if (this.hasInfiniteDuration()) {
            return;
        }
        double d2 = this.CurrentTime.TotalTime - this.StartTime.TotalTime;
        float f2 = (float)(d2 / this.getDuration());
        if (f2 < this.FadeOffPercentTimeStart) {
            return;
        }
        if (this.EndColor.a != 0.0f) {
            this.EndColor = new SFColorRGBA(this.EndColor.r, this.EndColor.g, this.EndColor.b, 0.0f);
            for (int i2 = 0; i2 < this.ParticleList.size(); ++i2) {
                object = (SFSpecialEffectParticleAtom)this.ParticleList.get(i2);
                ((SFSpecialEffectParticleAtom)object).setEndColor(this.EndColor);
            }
        }
        float f3 = (f2 - this.FadeOffPercentTimeStart) / (1.0f - this.FadeOffPercentTimeStart);
        f3 = izc.r(f3, 0.0f, 1.0f);
        object = SFColorRGBA.newLerp(this.StartColor, this.EndColor, f3);
        for (int i3 = 0; i3 < this.ParticleList.size(); ++i3) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)this.ParticleList.get(i3);
            sFSpecialEffectParticleAtom.setStartColor((SFColorRGBA)object);
        }
    }

    private SFSpecialEffectParticleAtom createParticle(SFVector3 sFVector3) {
        SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)AtomFactory.createSpecialEffectAtom(14);
        sFSpecialEffectParticleAtom.setGUID(this.getNewEffectGuid());
        sFSpecialEffectParticleAtom.setActive(true);
        sFSpecialEffectParticleAtom.setEndColor(this.EndColor);
        sFSpecialEffectParticleAtom.setEndRotation(this.EndRotation);
        sFSpecialEffectParticleAtom.setEndScale(this.EndScale);
        sFSpecialEffectParticleAtom.setGravityInfluence(this.GravityInfluence);
        sFSpecialEffectParticleAtom.setNumParticles(this.NumParticles);
        sFSpecialEffectParticleAtom.setNumTextures(this.NumTextures);
        sFSpecialEffectParticleAtom.setParticleAcceleration(this.Acceleration);
        sFSpecialEffectParticleAtom.setParticleLifeTime(this.LifeTime);
        sFSpecialEffectParticleAtom.setAnimationFrequency(this.getAnimationFrequency());
        sFSpecialEffectParticleAtom.setParticleOffsetScale(this.OffsetScale);
        sFSpecialEffectParticleAtom.setParticlePosition(sFVector3);
        sFSpecialEffectParticleAtom.setParticleStartDirection(this.StartDirection);
        sFSpecialEffectParticleAtom.setParticleStartSpeed(this.StartSpeed);
        sFSpecialEffectParticleAtom.setPullAcceleration(this.PullAcceleration);
        if (this.CommonPullPoint) {
            SFVector3 sFVector32 = new SFVector3(this.getTargetPosition());
            sFVector32.add(this.PullPointTargetOffset);
            sFSpecialEffectParticleAtom.setPullPoint(sFVector32);
        } else {
            SFVector3 sFVector33 = new SFVector3(sFVector3);
            sFVector33.add(this.PullPointTargetOffset);
            sFSpecialEffectParticleAtom.setPullPoint(sFVector33);
        }
        sFSpecialEffectParticleAtom.setRotationTurbulencePercent(this.RotationTurbulencePercent);
        sFSpecialEffectParticleAtom.setScaleTurbulencePercent(this.ScaleTurbulencePercent);
        sFSpecialEffectParticleAtom.setColorTurbulencePercent(this.ColorTurbulencePercent);
        sFSpecialEffectParticleAtom.setStartColor(this.StartColor);
        sFSpecialEffectParticleAtom.setStartRotation(this.StartRotation);
        sFSpecialEffectParticleAtom.setStartScale(this.StartScale);
        sFSpecialEffectParticleAtom.setTextureName(this.TextureName);
        sFSpecialEffectParticleAtom.setWindInfluence(this.WindInfluence);
        sFSpecialEffectParticleAtom.setUseHDRParticles(this.UseHDRLParticles);
        sFSpecialEffectParticleAtom.setMotionBlurMultiplier(this.MotionBlurModifier);
        return sFSpecialEffectParticleAtom;
    }

    private void removeParticles() {
        if (this.ParticleList == null) {
            return;
        }
        for (int i2 = 0; i2 < this.ParticleList.size(); ++i2) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)this.ParticleList.get(i2);
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectParticleAtom);
        }
        this.ParticleList = null;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.NumberOfEmitters = 2;
        this.EmitterRadius = new SFVector3(1.0f, 1.0f, 1.0f);
        this.TextureName = null;
        this.NumTextures = 1;
        this.StartColor = SFColorRGBA.BRIGHT_WHITE;
        this.EndColor = SFColorRGBA.BRIGHT_WHITE;
        this.NumParticles = 1;
        this.LifeTime = 1.0f;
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
        this.StartDirection = new SFVector3();
        this.WindInfluence = 0.0f;
        this.GravityInfluence = 0.0f;
        this.PullAcceleration = 0.0f;
        this.PullPointTargetOffset = new SFVector3();
        this.CommonPullPoint = true;
        this.FadeOffPercentTimeStart = 0.8f;
        this.AnimationFrequency = 1.0f;
        this.UsePower = false;
        this.UseHDRLParticles = false;
        this.MotionBlurModifier = 0.0f;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectParticleMultiEmitter sFSpecialEffectParticleMultiEmitter = (SFSpecialEffectParticleMultiEmitter)sFSpecialEffect;
        sFSpecialEffectParticleMultiEmitter.NumberOfEmitters = this.NumberOfEmitters;
        sFSpecialEffectParticleMultiEmitter.EmitterRadius = this.EmitterRadius;
        sFSpecialEffectParticleMultiEmitter.TextureName = this.TextureName;
        sFSpecialEffectParticleMultiEmitter.NumTextures = this.NumTextures;
        sFSpecialEffectParticleMultiEmitter.StartColor = this.StartColor;
        sFSpecialEffectParticleMultiEmitter.EndColor = this.EndColor;
        sFSpecialEffectParticleMultiEmitter.NumParticles = this.NumParticles;
        sFSpecialEffectParticleMultiEmitter.LifeTime = this.LifeTime;
        sFSpecialEffectParticleMultiEmitter.AnimationFrequency = this.AnimationFrequency;
        sFSpecialEffectParticleMultiEmitter.StartScale = this.StartScale;
        sFSpecialEffectParticleMultiEmitter.EndScale = this.EndScale;
        sFSpecialEffectParticleMultiEmitter.StartRotation = this.StartRotation;
        sFSpecialEffectParticleMultiEmitter.EndRotation = this.EndRotation;
        sFSpecialEffectParticleMultiEmitter.RotationTurbulencePercent = this.RotationTurbulencePercent;
        sFSpecialEffectParticleMultiEmitter.ScaleTurbulencePercent = this.ScaleTurbulencePercent;
        sFSpecialEffectParticleMultiEmitter.ColorTurbulencePercent = this.ColorTurbulencePercent;
        sFSpecialEffectParticleMultiEmitter.OffsetScale = this.OffsetScale;
        sFSpecialEffectParticleMultiEmitter.StartSpeed = this.StartSpeed;
        sFSpecialEffectParticleMultiEmitter.Acceleration = this.Acceleration;
        sFSpecialEffectParticleMultiEmitter.StartDirection = this.StartDirection;
        sFSpecialEffectParticleMultiEmitter.WindInfluence = this.WindInfluence;
        sFSpecialEffectParticleMultiEmitter.GravityInfluence = this.GravityInfluence;
        sFSpecialEffectParticleMultiEmitter.PullAcceleration = this.PullAcceleration;
        sFSpecialEffectParticleMultiEmitter.PullPointTargetOffset = this.PullPointTargetOffset;
        sFSpecialEffectParticleMultiEmitter.CommonPullPoint = this.CommonPullPoint;
        sFSpecialEffectParticleMultiEmitter.FadeOffPercentTimeStart = this.FadeOffPercentTimeStart;
        sFSpecialEffectParticleMultiEmitter.UsePower = this.UsePower;
        sFSpecialEffectParticleMultiEmitter.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectParticleMultiEmitter.MotionBlurModifier = this.MotionBlurModifier;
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

    public boolean isCommonPullPoint() {
        return this.CommonPullPoint;
    }

    public void setCommonPullPoint(boolean bl2) {
        this.CommonPullPoint = bl2;
    }

    public SFVector3 getEmitterRadius() {
        return this.EmitterRadius;
    }

    public void setEmitterRadius(SFVector3 sFVector3) {
        this.EmitterRadius = sFVector3;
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

    public float getFadeOffPercentTimeStart() {
        return this.FadeOffPercentTimeStart;
    }

    public void setFadeOffPercentTimeStart(float f2) {
        this.FadeOffPercentTimeStart = f2;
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

    public int getNumberOfEmitters() {
        return this.NumberOfEmitters;
    }

    public void setNumberOfEmitters(int n2) {
        this.NumberOfEmitters = n2;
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

    public float getPullAcceleration() {
        return this.PullAcceleration;
    }

    public void setPullAcceleration(float f2) {
        this.PullAcceleration = f2;
    }

    public SFVector3 getPullPointTargetOffset() {
        return this.PullPointTargetOffset;
    }

    public void setPullPointTargetOffset(SFVector3 sFVector3) {
        this.PullPointTargetOffset = sFVector3;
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

    public SFVector3 getStartDirection() {
        return this.StartDirection;
    }

    public void setStartDirection(SFVector3 sFVector3) {
        this.StartDirection = sFVector3;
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

    public float getWindInfluence() {
        return this.WindInfluence;
    }

    public void setWindInfluence(float f2) {
        this.WindInfluence = f2;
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
        if (this.ParticleList == null) {
            return null;
        }
        return (SFSpecialEffectAtom)this.ParticleList.get(n2);
    }

    @Override
    public int getAtomCount() {
        if (this.ParticleList == null) {
            return 0;
        }
        return this.ParticleList.size();
    }
}

