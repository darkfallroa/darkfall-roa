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
    private nir AttachPointDeltaRot = null;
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
        this.AttachPointDeltaRot = new nir();
        this.AttachPointBoneName = "";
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
        afk afk2 = (afk)map2.get(this.AttachPointName);
        if (afk2 == null) {
            return;
        }
        this.AttachPointDeltaPos = new SFVector3(afk2.amy());
        this.AttachPointDeltaRot = new nir(afk2.getRotation());
        this.AttachPointBoneName = afk2.amx();
    }

    protected void createObject() {
        this.Particle = (SFSpecialEffectParticleAtom)AtomFactory.createSpecialEffectAtom(14);
        this.Particle.setGUID(this.getMainAtomGuid());
        float f = this.getWearerScale();
        this.Particle.setActive(true);
        this.Particle.setEndRotation(this.EndRotation);
        this.Particle.setEndScale(this.EndScale * f);
        this.Particle.setNumParticles(this.NumParticles);
        this.Particle.setNumTextures(this.NumTextures);
        this.Particle.setParticleLifeTime(this.ParticleLifeTime);
        this.Particle.setAnimationFrequency(this.AnimationFrequency);
        this.Particle.setParticleOffsetScale(this.OffsetScale * f);
        SFVector3 sFVector3 = new SFVector3(this.TargetOffset);
        sFVector3.scale(f);
        sFVector3.add(this.getTargetPosition());
        sFVector3.add(this.AttachPointDeltaPos);
        this.Particle.setParticlePosition(sFVector3);
        this.Particle.setPullAcceleration(0.0f);
        this.Particle.setPullPoint(new SFVector3());
        this.Particle.setRotationTurbulencePercent(this.RotationTurbulencePercent);
        this.Particle.setScaleTurbulencePercent(this.ScaleTurbulencePercent);
        this.Particle.setColorTurbulencePercent(this.ColorTurbulencePercent);
        this.Particle.setStartRotation(this.StartRotation);
        this.Particle.setStartScale(this.StartScale * f);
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
        this.MessageDelegator.aaa(this.Particle);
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

    private void createAttachPointRelation() {
        this.AttachPointRelationGUID = this.MessageDelegator.kbu();
        mlc mlc2 = (mlc)this.MessageDelegator.aae(775);
        mlc2.bjk(false);
        mlc2.avf(true);
        mlc2.aev(false);
        mlc2.ayg(false);
        mlc2.blu(this.getGUID());
        mlc2.bim(this.getTargetObjectGUID());
        mlc2.bin(this.Particle.getGUID());
        mlc2.axs(this.AttachPointRelationGUID);
        mlc2.abr(this.getDeltaRot().shq());
        mlc2.abq(this.getDeltaPos());
        mlc2.aby(this.AttachPointBoneName);
        mlc2.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
        mlc2.csq(1);
        this.MessageDelegator.aaa(mlc2);
    }

    private void removeAttachPointRelation() {
        if (this.AttachPointRelationGUID == null) {
            return;
        }
        mlc mlc2 = (mlc)this.MessageDelegator.aae(775);
        mlc2.bjk(false);
        mlc2.avf(true);
        mlc2.aev(false);
        mlc2.blu(this.getGUID());
        mlc2.axs(this.AttachPointRelationGUID);
        mlc2.csq(2);
        this.MessageDelegator.aaa(mlc2);
        this.MessageDelegator.bel(this.AttachPointRelationGUID);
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

    public void setNumTextures(int n) {
        this.NumTextures = n;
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

    public void setNumParticles(int n) {
        this.NumParticles = n;
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f) {
        this.AnimationFrequency = f;
    }

    public float getStartScale() {
        return this.StartScale;
    }

    public void setStartScale(float f) {
        this.StartScale = f;
    }

    public float getEndScale() {
        return this.EndScale;
    }

    public void setEndScale(float f) {
        this.EndScale = f;
    }

    public float getStartRotation() {
        return this.StartRotation;
    }

    public void setStartRotation(float f) {
        this.StartRotation = f;
    }

    public float getEndRotation() {
        return this.EndRotation;
    }

    public void setEndRotation(float f) {
        this.EndRotation = f;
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

    public float getColorTurbulencePercent() {
        return this.ColorTurbulencePercent;
    }

    public void setColorTurbulencePercent(float f) {
        this.ColorTurbulencePercent = f;
    }

    public float getOffsetScale() {
        return this.OffsetScale;
    }

    public void setOffsetScale(float f) {
        this.OffsetScale = f;
    }

    public float getStartSpeed() {
        return this.StartSpeed;
    }

    public void setStartSpeed(float f) {
        this.StartSpeed = f;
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

    public void setWindInfluence(float f) {
        this.WindInfluence = f;
    }

    public float getGravityInfluence() {
        return this.GravityInfluence;
    }

    public void setGravityInfluence(float f) {
        this.GravityInfluence = f;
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

    public void setUseHDRLParticles(boolean bl) {
        this.UseHDRLParticles = bl;
    }

    public float getMotionBlurModifier() {
        return this.MotionBlurModifier;
    }

    public void setMotionBlurModifier(float f) {
        this.MotionBlurModifier = f;
    }

    public float getParticleLifeTime() {
        return this.ParticleLifeTime;
    }

    public void setParticleLifeTime(float f) {
        this.ParticleLifeTime = f;
    }

    public float getParticleAcceleration() {
        return this.ParticleAcceleration;
    }

    public void setParticleAcceleration(float f) {
        this.ParticleAcceleration = f;
    }

    public float getFadeOffPercentTimeStart() {
        return this.FadeOffPercentTimeStart;
    }

    public void setFadeOffPercentTimeStart(float f) {
        this.FadeOffPercentTimeStart = f;
    }

    public boolean isUseTargetPositionAsDeltaPos() {
        return this.UseTargetPositionAsDeltaPos;
    }

    public void setUseTargetPositionAsDeltaPos(boolean bl) {
        this.UseTargetPositionAsDeltaPos = bl;
    }

    public String getAttachPointName() {
        return this.AttachPointName;
    }

    public void setAttachPointName(String string) {
        this.AttachPointName = string;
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

