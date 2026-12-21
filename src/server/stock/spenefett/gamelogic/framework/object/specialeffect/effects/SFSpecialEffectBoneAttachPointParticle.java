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
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFSpecialEffectBoneAttachPointParticle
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
    private float ParticleLifeTime = 1.0f;
    private float ParticleAcceleration = 1.0f;
    private float FadeOffPercentTimeStart = 0.8f;
    private String AttachPointName = "";
    private boolean UseTargetPositionAsDeltaPos = false;
    private SFVector3 AttachPointDeltaPos = null;
    private jei AttachPointDeltaRot = null;
    private String AttachPointBoneName = null;
    private SFGUID AttachPointRelationGUID = null;

    SFSpecialEffectBoneAttachPointParticle() {
        this.EffectClassType = 84;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeObject();
        this.removeAttachPointRelation();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        if (!this.isRelationEffect()) {
            return;
        }
        this.checkAttachPoint();
        this.createObject();
        SFVector3 sFVector3 = new SFVector3(this.TargetOffset);
        sFVector3.add(this.AttachPointDeltaPos);
        if (this.UseTargetPositionAsDeltaPos) {
            sFVector3.add(this.getTargetPosition());
        }
        this.setDeltaPos(sFVector3);
        this.setDeltaRot(this.AttachPointDeltaRot);
        this.createAttachPointRelation();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateColor();
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectBoneAttachPointParticle sFSpecialEffectBoneAttachPointParticle = (SFSpecialEffectBoneAttachPointParticle)sFSpecialEffect;
        sFSpecialEffectBoneAttachPointParticle.TextureName = this.TextureName;
        sFSpecialEffectBoneAttachPointParticle.NumTextures = this.NumTextures;
        sFSpecialEffectBoneAttachPointParticle.StartColor = this.StartColor;
        sFSpecialEffectBoneAttachPointParticle.EndColor = this.EndColor;
        sFSpecialEffectBoneAttachPointParticle.NumParticles = this.NumParticles;
        sFSpecialEffectBoneAttachPointParticle.ParticleLifeTime = this.ParticleLifeTime;
        sFSpecialEffectBoneAttachPointParticle.AnimationFrequency = this.AnimationFrequency;
        sFSpecialEffectBoneAttachPointParticle.StartScale = this.StartScale;
        sFSpecialEffectBoneAttachPointParticle.EndScale = this.EndScale;
        sFSpecialEffectBoneAttachPointParticle.StartRotation = this.StartRotation;
        sFSpecialEffectBoneAttachPointParticle.EndRotation = this.EndRotation;
        sFSpecialEffectBoneAttachPointParticle.RotationTurbulencePercent = this.RotationTurbulencePercent;
        sFSpecialEffectBoneAttachPointParticle.ScaleTurbulencePercent = this.ScaleTurbulencePercent;
        sFSpecialEffectBoneAttachPointParticle.ColorTurbulencePercent = this.ColorTurbulencePercent;
        sFSpecialEffectBoneAttachPointParticle.OffsetScale = this.OffsetScale;
        sFSpecialEffectBoneAttachPointParticle.StartSpeed = this.StartSpeed;
        sFSpecialEffectBoneAttachPointParticle.ParticleAcceleration = this.ParticleAcceleration;
        sFSpecialEffectBoneAttachPointParticle.StartDirection = this.StartDirection;
        sFSpecialEffectBoneAttachPointParticle.WindInfluence = this.WindInfluence;
        sFSpecialEffectBoneAttachPointParticle.GravityInfluence = this.GravityInfluence;
        sFSpecialEffectBoneAttachPointParticle.FadeOffPercentTimeStart = this.FadeOffPercentTimeStart;
        sFSpecialEffectBoneAttachPointParticle.TargetOffset = this.TargetOffset;
        sFSpecialEffectBoneAttachPointParticle.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectBoneAttachPointParticle.MotionBlurModifier = this.MotionBlurModifier;
        sFSpecialEffectBoneAttachPointParticle.AttachPointName = this.AttachPointName;
        sFSpecialEffectBoneAttachPointParticle.UseTargetPositionAsDeltaPos = this.UseTargetPositionAsDeltaPos;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.TextureName = "";
        this.NumTextures = 1;
        this.StartColor = SFColorRGBA.BRIGHT_WHITE;
        this.EndColor = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
        this.NumParticles = 1;
        this.ParticleLifeTime = 1.0f;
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
        this.ParticleAcceleration = 1.0f;
        this.StartDirection = new SFVector3();
        this.WindInfluence = 0.0f;
        this.GravityInfluence = 0.0f;
        this.FadeOffPercentTimeStart = 0.8f;
        this.TargetOffset = new SFVector3();
        this.UseHDRLParticles = false;
        this.MotionBlurModifier = 0.0f;
        this.AttachPointName = "";
        this.UseTargetPositionAsDeltaPos = false;
    }

    private void checkAttachPoint() {
        this.AttachPointDeltaPos = new SFVector3();
        this.AttachPointDeltaRot = new jei();
        this.AttachPointBoneName = "";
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
        dqc dqc2 = (dqc)map2.get(this.AttachPointName);
        if (dqc2 == null) {
            return;
        }
        this.AttachPointDeltaPos = new SFVector3(dqc2.kD());
        this.AttachPointDeltaRot = new jei(dqc2.getRotation());
        this.AttachPointBoneName = dqc2.oo();
    }

    protected void createObject() {
        this.Particle = (SFSpecialEffectParticleAtom)AtomFactory.createSpecialEffectAtom(14);
        this.Particle.setGUID(this.getMainAtomGuid());
        this.Particle.setActive(true);
        this.Particle.setEndRotation(this.EndRotation);
        this.Particle.setEndScale(this.EndScale);
        this.Particle.setNumParticles(this.NumParticles);
        this.Particle.setNumTextures(this.NumTextures);
        this.Particle.setParticleLifeTime(this.ParticleLifeTime);
        this.Particle.setAnimationFrequency(this.AnimationFrequency);
        this.Particle.setParticleOffsetScale(this.OffsetScale);
        SFVector3 sFVector3 = new SFVector3(this.TargetOffset);
        sFVector3.add(this.getTargetPosition());
        sFVector3.add(this.AttachPointDeltaPos);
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
        this.Particle.setParticleAcceleration(this.ParticleAcceleration);
        this.Particle.setStartColor(this.StartColor);
        this.Particle.setEndColor(this.EndColor);
        this.Particle.setUseHDRParticles(this.UseHDRLParticles);
        this.Particle.setMotionBlurMultiplier(this.MotionBlurModifier);
        this.sendAtomOverideToChildren(this.Particle);
        this.MessageDelegator.a(this.Particle);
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
        if ((double)this.FadeOffPercentTimeStart >= 1.0) {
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

    private void createAttachPointRelation() {
        this.AttachPointRelationGUID = this.MessageDelegator.DT();
        hgf hgf2 = (hgf)this.MessageDelegator.ef(775);
        hgf2.ey(false);
        hgf2.mP(true);
        hgf2.ac(false);
        hgf2.b(false);
        hgf2.i(this.getGUID());
        hgf2.bh(this.getTargetObjectGUID());
        hgf2.bi(this.Particle.getGUID());
        hgf2.G(this.AttachPointRelationGUID);
        hgf2.bU(this.getDeltaRot().bPb());
        hgf2.bT(this.getDeltaPos());
        hgf2.bd(this.AttachPointBoneName);
        hgf2.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
        hgf2.ze(1);
        this.MessageDelegator.a(hgf2);
    }

    private void removeAttachPointRelation() {
        if (this.AttachPointRelationGUID == null) {
            return;
        }
        hgf hgf2 = (hgf)this.MessageDelegator.ef(775);
        hgf2.ey(false);
        hgf2.mP(true);
        hgf2.ac(false);
        hgf2.i(this.getGUID());
        hgf2.G(this.AttachPointRelationGUID);
        hgf2.ze(2);
        this.MessageDelegator.a(hgf2);
        this.AttachPointRelationGUID = null;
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

    public SFColorRGBA getStartColor() {
        return this.StartColor;
    }

    public void setStartColor(SFColorRGBA sFColorRGBA) {
        this.StartColor = sFColorRGBA;
    }

    public SFColorRGBA getEndColor() {
        return this.EndColor;
    }

    public void setEndColor(SFColorRGBA sFColorRGBA) {
        this.EndColor = sFColorRGBA;
    }

    public int getNumParticles() {
        return this.NumParticles;
    }

    public void setNumParticles(int n2) {
        this.NumParticles = n2;
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f2) {
        this.AnimationFrequency = f2;
    }

    public float getStartScale() {
        return this.StartScale;
    }

    public void setStartScale(float f2) {
        this.StartScale = f2;
    }

    public float getEndScale() {
        return this.EndScale;
    }

    public void setEndScale(float f2) {
        this.EndScale = f2;
    }

    public float getStartRotation() {
        return this.StartRotation;
    }

    public void setStartRotation(float f2) {
        this.StartRotation = f2;
    }

    public float getEndRotation() {
        return this.EndRotation;
    }

    public void setEndRotation(float f2) {
        this.EndRotation = f2;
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

    public float getColorTurbulencePercent() {
        return this.ColorTurbulencePercent;
    }

    public void setColorTurbulencePercent(float f2) {
        this.ColorTurbulencePercent = f2;
    }

    public float getOffsetScale() {
        return this.OffsetScale;
    }

    public void setOffsetScale(float f2) {
        this.OffsetScale = f2;
    }

    public float getStartSpeed() {
        return this.StartSpeed;
    }

    public void setStartSpeed(float f2) {
        this.StartSpeed = f2;
    }

    public SFVector3 getStartDirection() {
        return this.StartDirection;
    }

    public void setStartDirection(SFVector3 sFVector3) {
        this.StartDirection = sFVector3;
    }

    public float getWindInfluence() {
        return this.WindInfluence;
    }

    public void setWindInfluence(float f2) {
        this.WindInfluence = f2;
    }

    public float getGravityInfluence() {
        return this.GravityInfluence;
    }

    public void setGravityInfluence(float f2) {
        this.GravityInfluence = f2;
    }

    public SFVector3 getTargetOffset() {
        return this.TargetOffset;
    }

    public void setTargetOffset(SFVector3 sFVector3) {
        this.TargetOffset = sFVector3;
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

    public float getParticleLifeTime() {
        return this.ParticleLifeTime;
    }

    public void setParticleLifeTime(float f2) {
        this.ParticleLifeTime = f2;
    }

    public float getParticleAcceleration() {
        return this.ParticleAcceleration;
    }

    public void setParticleAcceleration(float f2) {
        this.ParticleAcceleration = f2;
    }

    public float getFadeOffPercentTimeStart() {
        return this.FadeOffPercentTimeStart;
    }

    public void setFadeOffPercentTimeStart(float f2) {
        this.FadeOffPercentTimeStart = f2;
    }

    public boolean isUseTargetPositionAsDeltaPos() {
        return this.UseTargetPositionAsDeltaPos;
    }

    public void setUseTargetPositionAsDeltaPos(boolean bl2) {
        this.UseTargetPositionAsDeltaPos = bl2;
    }

    public String getAttachPointName() {
        return this.AttachPointName;
    }

    public void setAttachPointName(String string) {
        this.AttachPointName = string;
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

