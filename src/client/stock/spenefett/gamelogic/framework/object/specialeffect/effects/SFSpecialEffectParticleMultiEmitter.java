// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.ArrayList;
import java.util.Iterator;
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
    private double LastPullRefresh = -1.0;
    private List EmitterOffsets = null;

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
            Iterator iterator = this.ParticleList.iterator();
            int n = 0;
            while (iterator.hasNext()) {
                SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)iterator.next();
                if (this.getShipAnchor() != null && this.EmitterOffsets != null && n < this.EmitterOffsets.size()) {
                    this.setDeltaPos((SFVector3)this.EmitterOffsets.get(n));
                }
                ++n;
                this.setupPositionalRelation(this.getTargetObjectGUID(), sFSpecialEffectParticleAtom.getGUID(), this.getMainEffectObjectType());
            }
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        this.updateFadeOut();
        this.refreshAnchoredPullPoints();
    }

    private void refreshAnchoredPullPoints() {
        if (this.getShipAnchor() == null || this.ParticleList == null || this.EmitterOffsets == null || this.CurrentTime == null) {
            return;
        }
        if (this.LastPullRefresh >= 0.0 && this.CurrentTime.TotalTime - this.LastPullRefresh < 0.2) {
            return;
        }
        this.LastPullRefresh = this.CurrentTime.TotalTime;
        int n = Math.min(this.ParticleList.size(), this.EmitterOffsets.size());
        for (int i = 0; i < n; ++i) {
            SFVector3 sFVector3;
            SFVector3 sFVector32 = sFVector3 = this.CommonPullPoint ? this.getShipAnchor().xje() : this.getShipAnchor().ang((SFVector3)this.EmitterOffsets.get(i));
            if (sFVector3 == null) {
                return;
            }
            if (this.PullPointTargetOffset != null) {
                sFVector3.add(this.PullPointTargetOffset);
            }
            ((SFSpecialEffectParticleAtom)this.ParticleList.get(i)).setPullPoint(sFVector3);
        }
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    private void createParticles() {
        this.ParticleList = ner.dwb(this.NumberOfEmitters);
        this.EmitterOffsets = new ArrayList(this.NumberOfEmitters);
        for (int i = 0; i < this.NumberOfEmitters; ++i) {
            SFVector3 sFVector3 = new SFVector3(this.EmitterRadius.x * nhd.sgo(), this.EmitterRadius.y, this.EmitterRadius.z * nhd.sgo());
            this.EmitterOffsets.add(this.getShipAnchor() != null ? this.getShipAnchor().anh(sFVector3) : new SFVector3(sFVector3));
            sFVector3.add(this.getTargetPosition());
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = this.createParticle(sFVector3);
            this.ParticleList.add(sFSpecialEffectParticleAtom);
            this.sendAtomOverideToChildren(sFSpecialEffectParticleAtom);
            this.MessageDelegator.aaa(sFSpecialEffectParticleAtom);
        }
    }

    private void updateFadeOut() {
        Object object;
        if (this.hasInfiniteDuration()) {
            return;
        }
        double d = this.CurrentTime.TotalTime - this.StartTime.TotalTime;
        float f = (float)(d / this.getDuration());
        if (f < this.FadeOffPercentTimeStart) {
            return;
        }
        if (this.EndColor.a != 0.0f) {
            this.EndColor = new SFColorRGBA(this.EndColor.r, this.EndColor.g, this.EndColor.b, 0.0f);
            for (int i = 0; i < this.ParticleList.size(); ++i) {
                object = (SFSpecialEffectParticleAtom)this.ParticleList.get(i);
                ((SFSpecialEffectParticleAtom)object).setEndColor(this.EndColor);
            }
        }
        float f2 = (f - this.FadeOffPercentTimeStart) / (1.0f - this.FadeOffPercentTimeStart);
        f2 = nhd.aax(f2, 0.0f, 1.0f);
        object = SFColorRGBA.newLerp(this.StartColor, this.EndColor, f2);
        for (int i = 0; i < this.ParticleList.size(); ++i) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)this.ParticleList.get(i);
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
        for (int i = 0; i < this.ParticleList.size(); ++i) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)this.ParticleList.get(i);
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

    public void setAcceleration(float f) {
        this.Acceleration = f;
    }

    public float getColorTurbulencePercent() {
        return this.ColorTurbulencePercent;
    }

    public void setColorTurbulencePercent(float f) {
        this.ColorTurbulencePercent = f;
    }

    public boolean isCommonPullPoint() {
        return this.CommonPullPoint;
    }

    public void setCommonPullPoint(boolean bl) {
        this.CommonPullPoint = bl;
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

    public void setEndRotation(float f) {
        this.EndRotation = f;
    }

    public float getEndScale() {
        return this.EndScale;
    }

    public void setEndScale(float f) {
        this.EndScale = f;
    }

    public float getFadeOffPercentTimeStart() {
        return this.FadeOffPercentTimeStart;
    }

    public void setFadeOffPercentTimeStart(float f) {
        this.FadeOffPercentTimeStart = f;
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

    public int getNumberOfEmitters() {
        return this.NumberOfEmitters;
    }

    public void setNumberOfEmitters(int n) {
        this.NumberOfEmitters = n;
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

    public float getPullAcceleration() {
        return this.PullAcceleration;
    }

    public void setPullAcceleration(float f) {
        this.PullAcceleration = f;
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
        if (this.ParticleList == null) {
            return null;
        }
        return (SFSpecialEffectAtom)this.ParticleList.get(n);
    }

    @Override
    public int getAtomCount() {
        if (this.ParticleList == null) {
            return 0;
        }
        return this.ParticleList.size();
    }
}

