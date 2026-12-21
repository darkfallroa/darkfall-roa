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
        boolean bl2 = this.setupFrameRelation();
        if (!bl2) {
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
        lkx lkx2 = (lkx)this.MessageDelegator.ef(780);
        lkx2.Lr(2);
        lkx2.b(false);
        lkx2.mP(false);
        lkx2.ey(false);
        lkx2.bh(this.getTargetObjectGUID());
        lkx2.bi(this.Particle.getGUID());
        lkx2.i(this.getGUID());
        lkx2.G(this.ParticleRelationGUID);
        this.MessageDelegator.a(lkx2);
        this.ParticleRelationGUID = null;
    }

    private boolean setupFrameRelation() {
        assert (this.getTargetObjectGUID() != null);
        bdf bdf2 = (bdf)this.MessageDelegator.aKm().bkz().br(this.getTargetObjectGUID());
        if (bdf2 == null) {
            return false;
        }
        Map map2 = ezk.iG(bdf2.getFileName());
        if (map2 == null) {
            return false;
        }
        dqc dqc2 = (dqc)map2.get(this.AttachPointName);
        if (dqc2 == null) {
            return false;
        }
        if (dqc2.ou() != 0) {
            return false;
        }
        this.ParticleRelationGUID = this.MessageDelegator.DT();
        lkx lkx2 = (lkx)this.MessageDelegator.ef(780);
        assert (lkx2 != null);
        lkx2.Lr(1);
        lkx2.b(false);
        lkx2.mP(false);
        lkx2.ey(false);
        lkx2.bd(dqc2.oo());
        SFVector3 sFVector3 = new SFVector3(dqc2.kD());
        sFVector3.add(this.TargetOffset);
        lkx2.bT(sFVector3);
        lkx2.cY(this.StartDirection);
        lkx2.setModifyDirection(this.ModifyDirection);
        lkx2.G(this.ParticleRelationGUID);
        lkx2.bh(this.getTargetObjectGUID());
        lkx2.bi(this.Particle.getGUID());
        lkx2.i(this.getGUID());
        this.MessageDelegator.a(lkx2);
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
        this.MessageDelegator.a(this.Particle);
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
        double d2 = this.CurrentTime.TotalTime - this.StartTime.TotalTime;
        float f2 = (float)(d2 / this.getDuration());
        if (f2 < this.FadeOffPercentTimeStart) {
            return;
        }
        float f3 = (f2 - this.FadeOffPercentTimeStart) / (1.0f - this.FadeOffPercentTimeStart);
        f3 = izc.r(f3, 0.0f, 1.0f);
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.StartColor, this.EndColor, f3);
        this.Particle.setStartColor(sFColorRGBA);
    }

    public float getAcceleration() {
        return this.Acceleration;
    }

    public void setAcceleration(float f2) {
        this.Acceleration = f2;
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f2) {
        this.AnimationFrequency = f2;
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

    public float getFadeOffPercentTimeStart() {
        return this.FadeOffPercentTimeStart;
    }

    public void setFadeOffPercentTimeStart(float f2) {
        this.FadeOffPercentTimeStart = f2;
    }

    public boolean isGetStartDirectionFromSourceAndTargetPosition() {
        return this.GetStartDirectionFromSourceAndTargetPosition;
    }

    public void setGetStartDirectionFromSourceAndTargetPosition(boolean bl2) {
        this.GetStartDirectionFromSourceAndTargetPosition = bl2;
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

    public boolean isModifyDirection() {
        return this.ModifyDirection;
    }

    public void setModifyDirection(boolean bl2) {
        this.ModifyDirection = bl2;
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

