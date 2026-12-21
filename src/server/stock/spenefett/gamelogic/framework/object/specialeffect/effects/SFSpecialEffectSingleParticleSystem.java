// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.Map;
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
            kli kli2 = this.setupPositionalRelation(this.getTargetObjectGUID(), this.Particle.getGUID(), this.getMainEffectObjectType());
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
        kof kof2 = this.MessageDelegator.aKm().bkz().br(this.getTargetObjectGUID());
        if (kof2 == null) {
            return;
        }
        if (!(kof2 instanceof bdf)) {
            return;
        }
        bdf bdf2 = (bdf)kof2;
        Map map2 = ezk.iG(bdf2.getFileName());
        dqc dqc2 = (dqc)map2.get(this.MeshAttachPointName);
        if (dqc2 == null) {
            return;
        }
        this.AttachPointDeltaPos = new SFVector3(dqc2.kD());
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
        this.MessageDelegator.a(this.Particle);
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
        double d2 = this.CurrentTime.TotalTime - this.StartTime.TotalTime;
        float f2 = (float)(d2 / this.getDuration());
        if (f2 < this.FadeOffPercentTimeStart) {
            return;
        }
        if (this.EndColor.a != 0.0f) {
            this.EndColor = new SFColorRGBA(this.EndColor.r, this.EndColor.g, this.EndColor.b, 0.0f);
            this.Particle.setEndColor(this.EndColor);
        }
        float f3 = (f2 - this.FadeOffPercentTimeStart) / (1.0f - this.FadeOffPercentTimeStart);
        f3 = izc.r(f3, 0.0f, 1.0f);
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.StartColor, this.EndColor, f3);
        this.Particle.setStartColor(sFColorRGBA);
    }

    private void updateLifeTime() {
        if (!this.UpdateLifeTime) {
            return;
        }
        float f2 = (float)(this.CurrentTime.TotalTime - this.StartTime.TotalTime);
        float f3 = this.EndLifeTime - this.StartLifeTime;
        if (f2 > Math.abs(f3)) {
            this.UpdateLifeTime = false;
            f2 = Math.abs(f3);
        }
        float f4 = this.StartLifeTime;
        f4 = this.EndLifeTime < this.StartLifeTime ? (f4 -= f2) : (f4 += f2);
        this.Particle.setParticleLifeTime(f4);
    }

    private void updateAcceleration() {
        if (!this.UpdateAcceleration) {
            return;
        }
        float f2 = (float)(this.CurrentTime.TotalTime - this.StartTime.TotalTime);
        float f3 = this.StartAcceleration + f2 * this.AccelerationUpdateFrequency;
        if (f3 > this.EndAcceleration) {
            f3 = this.EndAcceleration;
            this.UpdateAcceleration = false;
        }
        this.Particle.setParticleAcceleration(f3);
    }

    public float getStartAcceleration() {
        return this.StartAcceleration;
    }

    public void setStartAcceleration(float f2) {
        this.StartAcceleration = f2;
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f2) {
        this.AnimationFrequency = f2;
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

    public float getEndLifeTime() {
        return this.EndLifeTime;
    }

    public void setEndLifeTime(float f2) {
        this.EndLifeTime = f2;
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

    public float getMotionBlurModifier() {
        return this.MotionBlurModifier;
    }

    public void setMotionBlurModifier(float f2) {
        this.MotionBlurModifier = f2;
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

    public float getStartLifeTime() {
        return this.StartLifeTime;
    }

    public void setStartLifeTime(float f2) {
        this.StartLifeTime = f2;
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

    public float getWindInfluence() {
        return this.WindInfluence;
    }

    public void setWindInfluence(float f2) {
        this.WindInfluence = f2;
    }

    public float getEndAcceleration() {
        return this.EndAcceleration;
    }

    public void setEndAcceleration(float f2) {
        this.EndAcceleration = f2;
    }

    public float getAccelerationUpdateFrequency() {
        return this.AccelerationUpdateFrequency;
    }

    public void setAccelerationUpdateFrequency(float f2) {
        this.AccelerationUpdateFrequency = f2;
    }

    public boolean isUseMeshAttachPoint() {
        return this.UseMeshAttachPoint;
    }

    public void setUseMeshAttachPoint(boolean bl2) {
        this.UseMeshAttachPoint = bl2;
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

    public void setUseTargetPositionAsDeltaPos(boolean bl2) {
        this.UseTargetPositionAsDeltaPos = bl2;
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

