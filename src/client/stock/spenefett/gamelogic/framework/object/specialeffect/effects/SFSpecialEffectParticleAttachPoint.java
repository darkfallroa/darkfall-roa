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

public class SFSpecialEffectParticleAttachPoint
extends SFSpecialEffect {
    protected SFSpecialEffectParticleAtom Particle = null;
    private SFGUID ParticleRelationGUID = null;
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
    private boolean UseHDRLParticles = false;
    private float MotionBlurModifier = 0.0f;
    private float FadeOffPercentTimeStart = 0.8f;
    private boolean GetStartDirectionFromSourceAndTargetPosition = false;
    private String AttachPointName = null;
    private SFVector3 TargetOffset = null;
    private boolean ModifyDirection = true;

    SFSpecialEffectParticleAttachPoint() {
        this.EffectClassType = 38;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeFrameRelation();
        this.removeObject();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void initializeSpecialEffect() {
        if (!this.isRelationEffect()) {
            return;
        }
        super.initializeSpecialEffect();
        this.createObject();
        boolean bl = this.setupFrameRelation();
        if (!bl) {
            this.removeObject();
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateObject();
    }

    private void removeFrameRelation() {
        if (this.ParticleRelationGUID == null) {
            return;
        }
        mli mli2 = (mli)this.MessageDelegator.aae(780);
        mli2.drs(2);
        mli2.ayg(false);
        mli2.avf(false);
        mli2.bjk(false);
        mli2.bim(this.getTargetObjectGUID());
        mli2.bin(this.Particle.getGUID());
        mli2.blu(this.getGUID());
        mli2.axs(this.ParticleRelationGUID);
        this.MessageDelegator.aaa(mli2);
        this.MessageDelegator.bel(this.ParticleRelationGUID);
        this.ParticleRelationGUID = null;
    }

    private boolean setupFrameRelation() {
        assert (this.getTargetObjectGUID() != null);
        cjc cjc2 = (cjc)this.MessageDelegator.kbw().kbs().aad(this.getTargetObjectGUID());
        if (cjc2 == null) {
            return false;
        }
        Map map2 = afl.acb(cjc2.getFileName());
        if (map2 == null) {
            return false;
        }
        afk afk2 = (afk)map2.get(this.AttachPointName);
        if (afk2 == null) {
            return false;
        }
        if (afk2.amw() != 0) {
            return false;
        }
        this.ParticleRelationGUID = this.MessageDelegator.kbu();
        mli mli2 = (mli)this.MessageDelegator.aae(780);
        assert (mli2 != null);
        mli2.drs(1);
        mli2.ayg(false);
        mli2.avf(false);
        mli2.bjk(false);
        mli2.aby(afk2.amx());
        SFVector3 sFVector3 = new SFVector3(afk2.amy());
        sFVector3.add(this.TargetOffset);
        mli2.abq(sFVector3);
        mli2.ail(this.StartDirection);
        mli2.setModifyDirection(this.ModifyDirection);
        mli2.axs(this.ParticleRelationGUID);
        mli2.bim(this.getTargetObjectGUID());
        mli2.bin(this.Particle.getGUID());
        mli2.blu(this.getGUID());
        this.MessageDelegator.aaa(mli2);
        return true;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectParticleAttachPoint sFSpecialEffectParticleAttachPoint = (SFSpecialEffectParticleAttachPoint)sFSpecialEffect;
        sFSpecialEffectParticleAttachPoint.TextureName = this.TextureName;
        sFSpecialEffectParticleAttachPoint.NumTextures = this.NumTextures;
        sFSpecialEffectParticleAttachPoint.StartColor = this.StartColor;
        sFSpecialEffectParticleAttachPoint.EndColor = this.EndColor;
        sFSpecialEffectParticleAttachPoint.NumParticles = this.NumParticles;
        sFSpecialEffectParticleAttachPoint.LifeTime = this.LifeTime;
        sFSpecialEffectParticleAttachPoint.AnimationFrequency = this.AnimationFrequency;
        sFSpecialEffectParticleAttachPoint.StartScale = this.StartScale;
        sFSpecialEffectParticleAttachPoint.EndScale = this.EndScale;
        sFSpecialEffectParticleAttachPoint.StartRotation = this.StartRotation;
        sFSpecialEffectParticleAttachPoint.EndRotation = this.EndRotation;
        sFSpecialEffectParticleAttachPoint.RotationTurbulencePercent = this.RotationTurbulencePercent;
        sFSpecialEffectParticleAttachPoint.ScaleTurbulencePercent = this.ScaleTurbulencePercent;
        sFSpecialEffectParticleAttachPoint.ColorTurbulencePercent = this.ColorTurbulencePercent;
        sFSpecialEffectParticleAttachPoint.OffsetScale = this.OffsetScale;
        sFSpecialEffectParticleAttachPoint.StartSpeed = this.StartSpeed;
        sFSpecialEffectParticleAttachPoint.Acceleration = this.Acceleration;
        sFSpecialEffectParticleAttachPoint.StartDirection = this.StartDirection;
        sFSpecialEffectParticleAttachPoint.WindInfluence = this.WindInfluence;
        sFSpecialEffectParticleAttachPoint.GravityInfluence = this.GravityInfluence;
        sFSpecialEffectParticleAttachPoint.FadeOffPercentTimeStart = this.FadeOffPercentTimeStart;
        sFSpecialEffectParticleAttachPoint.GetStartDirectionFromSourceAndTargetPosition = this.GetStartDirectionFromSourceAndTargetPosition;
        sFSpecialEffectParticleAttachPoint.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectParticleAttachPoint.AttachPointName = this.AttachPointName;
        sFSpecialEffectParticleAttachPoint.TargetOffset = this.TargetOffset;
        sFSpecialEffectParticleAttachPoint.ModifyDirection = this.ModifyDirection;
        sFSpecialEffectParticleAttachPoint.MotionBlurModifier = this.MotionBlurModifier;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.TextureName = "";
        this.NumTextures = 1;
        this.StartColor = SFColorRGBA.BRIGHT_WHITE;
        this.EndColor = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
        this.NumParticles = 1;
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
        this.Acceleration = 1.0f;
        this.StartDirection = new SFVector3();
        this.WindInfluence = 0.0f;
        this.GravityInfluence = 0.0f;
        this.FadeOffPercentTimeStart = 0.8f;
        this.GetStartDirectionFromSourceAndTargetPosition = false;
        this.UseHDRLParticles = false;
        this.AttachPointName = "";
        this.TargetOffset = new SFVector3();
        this.ModifyDirection = false;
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
        this.Particle.setAnimationFrequency(this.AnimationFrequency);
        this.Particle.setParticleOffsetScale(this.OffsetScale);
        SFVector3 sFVector3 = new SFVector3(this.TargetOffset);
        sFVector3.add(this.getTargetPosition());
        this.Particle.setParticlePosition(sFVector3);
        this.Particle.setPullAcceleration(0.0f);
        this.Particle.setPullPoint(new SFVector3());
        this.Particle.setRotationTurbulencePercent(this.RotationTurbulencePercent);
        this.Particle.setScaleTurbulencePercent(this.ScaleTurbulencePercent);
        this.Particle.setColorTurbulencePercent(this.ColorTurbulencePercent);
        this.Particle.setStartRotation(this.StartRotation);
        this.Particle.setStartScale(this.StartScale);
        if (this.GetStartDirectionFromSourceAndTargetPosition) {
            assert (this.getTargetPosition() != null && this.getSourcePosition() != null);
            SFVector3 sFVector32 = new SFVector3(this.getSourcePosition());
            SFVector3 sFVector33 = new SFVector3(this.getTargetPosition());
            sFVector33.add(this.TargetOffset);
            sFVector32.subtract(sFVector33);
            sFVector32.normalize();
            this.Particle.setParticleStartDirection(sFVector32);
        } else {
            this.Particle.setParticleStartDirection(this.StartDirection);
        }
        this.Particle.setParticleStartSpeed(this.StartSpeed);
        this.Particle.setTextureName(this.TextureName);
        this.Particle.setWindInfluence(this.WindInfluence);
        this.Particle.setGravityInfluence(this.GravityInfluence);
        this.Particle.setParticleAcceleration(this.Acceleration);
        this.Particle.setStartColor(this.StartColor);
        this.Particle.setEndColor(this.EndColor);
        this.Particle.setUseHDRParticles(this.UseHDRLParticles);
        this.Particle.setMotionBlurMultiplier(this.MotionBlurModifier);
        this.sendAtomOverideToChildren(this.Particle);
        this.MessageDelegator.aaa(this.Particle);
    }

    protected void removeObject() {
        if (this.Particle != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Particle);
            this.Particle = null;
        }
    }

    protected void updateObject() {
        if (this.Particle == null) {
            return;
        }
        if (this.hasInfiniteDuration()) {
            return;
        }
        double d = this.CurrentTime.TotalTime - this.StartTime.TotalTime;
        float f = (float)(d / this.getDuration());
        if (f < this.FadeOffPercentTimeStart) {
            return;
        }
        float f2 = (f - this.FadeOffPercentTimeStart) / (1.0f - this.FadeOffPercentTimeStart);
        f2 = nhd.aax(f2, 0.0f, 1.0f);
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.StartColor, this.EndColor, f2);
        this.Particle.setStartColor(sFColorRGBA);
    }

    public float getAcceleration() {
        return this.Acceleration;
    }

    public void setAcceleration(float f) {
        this.Acceleration = f;
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f) {
        this.AnimationFrequency = f;
    }

    public String getAttachPointName() {
        return this.AttachPointName;
    }

    public void setAttachPointName(String string) {
        this.AttachPointName = string;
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

    public boolean isGetStartDirectionFromSourceAndTargetPosition() {
        return this.GetStartDirectionFromSourceAndTargetPosition;
    }

    public void setGetStartDirectionFromSourceAndTargetPosition(boolean bl) {
        this.GetStartDirectionFromSourceAndTargetPosition = bl;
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

    public boolean isModifyDirection() {
        return this.ModifyDirection;
    }

    public void setModifyDirection(boolean bl) {
        this.ModifyDirection = bl;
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

    public float getMotionBlurModifier() {
        return this.MotionBlurModifier;
    }

    public void setMotionBlurModifier(float f) {
        this.MotionBlurModifier = f;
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

