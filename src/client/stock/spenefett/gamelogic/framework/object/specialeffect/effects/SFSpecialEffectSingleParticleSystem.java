// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectSingleParticleSystem
extends SFSpecialEffect {
    protected SFSpecialEffectParticleAtom Particle = null;
    private String TextureName = null;
    private int NumTextures = 1;
    private SFColorRGBA StartColor = null;
    private SFColorRGBA EndColor = null;
    private int NumParticles = 1;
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
    private SFVector3 StartDirection = null;
    private float WindInfluence = 0.0f;
    private float GravityInfluence = 0.0f;
    private SFVector3 TargetOffset = null;
    private boolean UseHDRLParticles = false;
    private float MotionBlurModifier = 0.0f;
    private float StartLifeTime = 1.0f;
    private float EndLifeTime = 2.0f;
    private float StartAcceleration = 1.0f;
    private float EndAcceleration = 2.0f;
    private float AccelerationUpdateFrequency = 1.0f;
    private float FadeOffPercentTimeStart = 0.8f;
    private boolean UpdateLifeTime = true;
    private boolean UpdateAcceleration = true;
    private boolean UseMeshAttachPoint = false;
    private String MeshAttachPointName = "";
    private boolean UseTargetPositionAsDeltaPos = false;
    private SFVector3 AttachPointDeltaPos = null;

    SFSpecialEffectSingleParticleSystem() {
        this.EffectClassType = 56;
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
        this.checkAttachPoint();
        this.createObject();
        if (this.isRelationEffect()) {
            SFVector3 sFVector3 = new SFVector3(this.TargetOffset);
            if (this.UseMeshAttachPoint) {
                sFVector3.add(this.AttachPointDeltaPos);
            }
            if (this.UseTargetPositionAsDeltaPos) {
                sFVector3.add(this.getTargetPosition());
            }
            this.setDeltaPos(sFVector3);
            dpp dpp2 = this.setupPositionalRelation(this.getTargetObjectGUID(), this.Particle.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateColor();
        this.updateLifeTime();
        this.updateAcceleration();
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectSingleParticleSystem sFSpecialEffectSingleParticleSystem = (SFSpecialEffectSingleParticleSystem)sFSpecialEffect;
        sFSpecialEffectSingleParticleSystem.TextureName = this.TextureName;
        sFSpecialEffectSingleParticleSystem.NumTextures = this.NumTextures;
        sFSpecialEffectSingleParticleSystem.StartColor = this.StartColor;
        sFSpecialEffectSingleParticleSystem.EndColor = this.EndColor;
        sFSpecialEffectSingleParticleSystem.NumParticles = this.NumParticles;
        sFSpecialEffectSingleParticleSystem.StartLifeTime = this.StartLifeTime;
        sFSpecialEffectSingleParticleSystem.EndLifeTime = this.EndLifeTime;
        sFSpecialEffectSingleParticleSystem.AnimationFrequency = this.AnimationFrequency;
        sFSpecialEffectSingleParticleSystem.StartScale = this.StartScale;
        sFSpecialEffectSingleParticleSystem.EndScale = this.EndScale;
        sFSpecialEffectSingleParticleSystem.StartRotation = this.StartRotation;
        sFSpecialEffectSingleParticleSystem.EndRotation = this.EndRotation;
        sFSpecialEffectSingleParticleSystem.RotationTurbulencePercent = this.RotationTurbulencePercent;
        sFSpecialEffectSingleParticleSystem.ScaleTurbulencePercent = this.ScaleTurbulencePercent;
        sFSpecialEffectSingleParticleSystem.ColorTurbulencePercent = this.ColorTurbulencePercent;
        sFSpecialEffectSingleParticleSystem.OffsetScale = this.OffsetScale;
        sFSpecialEffectSingleParticleSystem.StartSpeed = this.StartSpeed;
        sFSpecialEffectSingleParticleSystem.StartAcceleration = this.StartAcceleration;
        sFSpecialEffectSingleParticleSystem.EndAcceleration = this.EndAcceleration;
        sFSpecialEffectSingleParticleSystem.AccelerationUpdateFrequency = this.AccelerationUpdateFrequency;
        sFSpecialEffectSingleParticleSystem.StartDirection = this.StartDirection;
        sFSpecialEffectSingleParticleSystem.WindInfluence = this.WindInfluence;
        sFSpecialEffectSingleParticleSystem.GravityInfluence = this.GravityInfluence;
        sFSpecialEffectSingleParticleSystem.FadeOffPercentTimeStart = this.FadeOffPercentTimeStart;
        sFSpecialEffectSingleParticleSystem.TargetOffset = this.TargetOffset;
        sFSpecialEffectSingleParticleSystem.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectSingleParticleSystem.MotionBlurModifier = this.MotionBlurModifier;
        sFSpecialEffectSingleParticleSystem.UseMeshAttachPoint = this.UseMeshAttachPoint;
        sFSpecialEffectSingleParticleSystem.MeshAttachPointName = this.MeshAttachPointName;
        sFSpecialEffectSingleParticleSystem.UseTargetPositionAsDeltaPos = this.UseTargetPositionAsDeltaPos;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.TextureName = "";
        this.NumTextures = 1;
        this.StartColor = SFColorRGBA.BRIGHT_WHITE;
        this.EndColor = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
        this.NumParticles = 1;
        this.StartLifeTime = 1.0f;
        this.EndLifeTime = 1.0f;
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
        this.StartAcceleration = 1.0f;
        this.EndAcceleration = 1.0f;
        this.AccelerationUpdateFrequency = 1.0f;
        this.StartDirection = new SFVector3();
        this.WindInfluence = 0.0f;
        this.GravityInfluence = 0.0f;
        this.FadeOffPercentTimeStart = 0.8f;
        this.TargetOffset = new SFVector3();
        this.UseHDRLParticles = false;
        this.MotionBlurModifier = 0.0f;
        this.UseMeshAttachPoint = false;
        this.MeshAttachPointName = "";
        this.UseTargetPositionAsDeltaPos = false;
    }

    private void checkAttachPoint() {
        if (!this.UseMeshAttachPoint) {
            return;
        }
        this.AttachPointDeltaPos = new SFVector3();
        if (this.getTargetObjectGUID() == null) {
            return;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(this.getTargetObjectGUID());
        if (sFObject == null) {
            return;
        }
        if (!(sFObject instanceof cjc)) {
            return;
        }
        cjc cjc2 = (cjc)sFObject;
        Map map2 = afl.acb(cjc2.getFileName());
        afk afk2 = (afk)map2.get(this.MeshAttachPointName);
        if (afk2 == null) {
            return;
        }
        this.AttachPointDeltaPos = new SFVector3(afk2.amy());
    }

    protected void createObject() {
        this.Particle = (SFSpecialEffectParticleAtom)AtomFactory.createSpecialEffectAtom(14);
        this.Particle.setGUID(this.getMainAtomGuid());
        this.Particle.setActive(true);
        this.Particle.setEndRotation(this.EndRotation);
        this.Particle.setEndScale(this.EndScale);
        this.Particle.setNumParticles(this.NumParticles);
        this.Particle.setNumTextures(this.NumTextures);
        this.Particle.setParticleLifeTime(this.StartLifeTime);
        this.Particle.setAnimationFrequency(this.AnimationFrequency);
        this.Particle.setParticleOffsetScale(this.OffsetScale);
        SFVector3 sFVector3 = new SFVector3(this.TargetOffset);
        sFVector3.add(this.getTargetPosition());
        if (this.UseMeshAttachPoint) {
            sFVector3.add(this.AttachPointDeltaPos);
        }
        this.Particle.setParticlePosition(sFVector3);
        this.Particle.setPullAcceleration(0.0f);
        this.Particle.setPullPoint(new SFVector3());
        this.Particle.setRotationTurbulencePercent(this.RotationTurbulencePercent);
        this.Particle.setScaleTurbulencePercent(this.ScaleTurbulencePercent);
        this.Particle.setColorTurbulencePercent(this.ColorTurbulencePercent);
        this.Particle.setStartRotation(this.StartRotation);
        this.Particle.setStartScale(this.StartScale);
        this.Particle.setParticleStartDirection(this.StartDirection);
        this.Particle.setParticleStartSpeed(this.StartSpeed);
        this.Particle.setTextureName(this.TextureName);
        this.Particle.setWindInfluence(this.WindInfluence);
        this.Particle.setGravityInfluence(this.GravityInfluence);
        this.Particle.setParticleAcceleration(this.StartAcceleration);
        this.Particle.setStartColor(this.StartColor);
        this.Particle.setEndColor(this.EndColor);
        this.Particle.setUseHDRParticles(this.UseHDRLParticles);
        this.Particle.setMotionBlurMultiplier(this.MotionBlurModifier);
        this.sendAtomOverideToChildren(this.Particle);
        this.MessageDelegator.aaa(this.Particle);
        if (this.StartLifeTime == this.EndLifeTime) {
            this.UpdateLifeTime = false;
        }
        if (this.StartAcceleration == this.EndAcceleration) {
            this.UpdateAcceleration = false;
        }
    }

    protected void removeObject() {
        if (this.Particle == null) {
            return;
        }
        SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Particle);
        this.Particle = null;
    }

    protected void updateColor() {
        assert (this.Particle != null);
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
            this.Particle.setEndColor(this.EndColor);
        }
        float f2 = (f - this.FadeOffPercentTimeStart) / (1.0f - this.FadeOffPercentTimeStart);
        f2 = nhd.aax(f2, 0.0f, 1.0f);
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.StartColor, this.EndColor, f2);
        this.Particle.setStartColor(sFColorRGBA);
    }

    private void updateLifeTime() {
        if (!this.UpdateLifeTime) {
            return;
        }
        float f = (float)(this.CurrentTime.TotalTime - this.StartTime.TotalTime);
        float f2 = this.EndLifeTime - this.StartLifeTime;
        if (f > Math.abs(f2)) {
            this.UpdateLifeTime = false;
            f = Math.abs(f2);
        }
        float f3 = this.StartLifeTime;
        f3 = this.EndLifeTime < this.StartLifeTime ? (f3 -= f) : (f3 += f);
        this.Particle.setParticleLifeTime(f3);
    }

    private void updateAcceleration() {
        if (!this.UpdateAcceleration) {
            return;
        }
        float f = (float)(this.CurrentTime.TotalTime - this.StartTime.TotalTime);
        float f2 = this.StartAcceleration + f * this.AccelerationUpdateFrequency;
        if (f2 > this.EndAcceleration) {
            f2 = this.EndAcceleration;
            this.UpdateAcceleration = false;
        }
        this.Particle.setParticleAcceleration(f2);
    }

    public float getStartAcceleration() {
        return this.StartAcceleration;
    }

    public void setStartAcceleration(float f) {
        this.StartAcceleration = f;
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f) {
        this.AnimationFrequency = f;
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

    public float getEndLifeTime() {
        return this.EndLifeTime;
    }

    public void setEndLifeTime(float f) {
        this.EndLifeTime = f;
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

    public float getMotionBlurModifier() {
        return this.MotionBlurModifier;
    }

    public void setMotionBlurModifier(float f) {
        this.MotionBlurModifier = f;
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

    public float getStartLifeTime() {
        return this.StartLifeTime;
    }

    public void setStartLifeTime(float f) {
        this.StartLifeTime = f;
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

    public void setUseHDRLParticles(boolean bl) {
        this.UseHDRLParticles = bl;
    }

    public float getWindInfluence() {
        return this.WindInfluence;
    }

    public void setWindInfluence(float f) {
        this.WindInfluence = f;
    }

    public float getEndAcceleration() {
        return this.EndAcceleration;
    }

    public void setEndAcceleration(float f) {
        this.EndAcceleration = f;
    }

    public float getAccelerationUpdateFrequency() {
        return this.AccelerationUpdateFrequency;
    }

    public void setAccelerationUpdateFrequency(float f) {
        this.AccelerationUpdateFrequency = f;
    }

    public boolean isUseMeshAttachPoint() {
        return this.UseMeshAttachPoint;
    }

    public void setUseMeshAttachPoint(boolean bl) {
        this.UseMeshAttachPoint = bl;
    }

    public String getMeshAttachPointName() {
        return this.MeshAttachPointName;
    }

    public void setMeshAttachPointName(String string) {
        this.MeshAttachPointName = string;
    }

    public boolean isUseTargetPositionAsDeltaPos() {
        return this.UseTargetPositionAsDeltaPos;
    }

    public void setUseTargetPositionAsDeltaPos(boolean bl) {
        this.UseTargetPositionAsDeltaPos = bl;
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

