// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.Map;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectExplosionParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFSpecialEffectBoneAttachPointExplosionParticle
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
    private String AttachPointName = "";
    private boolean UseTargetPositionAsDeltaPos = false;
    private SFVector3 AttachPointDeltaPos = null;
    private jei AttachPointDeltaRot = null;
    private String AttachPointBoneName = null;
    private SFGUID AttachPointRelationGUID = null;

    SFSpecialEffectBoneAttachPointExplosionParticle() {
        this.EffectClassType = 85;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeParticle();
        this.removeAttachPointRelation();
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        if (!this.isRelationEffect()) {
            return;
        }
        this.checkAttachPoint();
        this.createParticle();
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
        sFVector3.add(this.AttachPointDeltaPos);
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
        this.AttachPointName = "";
        this.UseTargetPositionAsDeltaPos = false;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectBoneAttachPointExplosionParticle sFSpecialEffectBoneAttachPointExplosionParticle = (SFSpecialEffectBoneAttachPointExplosionParticle)sFSpecialEffect;
        sFSpecialEffectBoneAttachPointExplosionParticle.TextureName = this.TextureName;
        sFSpecialEffectBoneAttachPointExplosionParticle.NumTextures = this.NumTextures;
        sFSpecialEffectBoneAttachPointExplosionParticle.StartColor = this.StartColor;
        sFSpecialEffectBoneAttachPointExplosionParticle.EndColor = this.EndColor;
        sFSpecialEffectBoneAttachPointExplosionParticle.StartScale = this.StartScale;
        sFSpecialEffectBoneAttachPointExplosionParticle.EndScale = this.EndScale;
        sFSpecialEffectBoneAttachPointExplosionParticle.StartRotation = this.StartRotation;
        sFSpecialEffectBoneAttachPointExplosionParticle.EndRotation = this.EndRotation;
        sFSpecialEffectBoneAttachPointExplosionParticle.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectBoneAttachPointExplosionParticle.ParticleLifeTime = this.ParticleLifeTime;
        sFSpecialEffectBoneAttachPointExplosionParticle.DepthModifier = this.DepthModifier;
        sFSpecialEffectBoneAttachPointExplosionParticle.MotionBlurModifier = this.MotionBlurModifier;
        sFSpecialEffectBoneAttachPointExplosionParticle.TargetOffset = this.TargetOffset;
        sFSpecialEffectBoneAttachPointExplosionParticle.AttachPointName = this.AttachPointName;
        sFSpecialEffectBoneAttachPointExplosionParticle.UseTargetPositionAsDeltaPos = this.UseTargetPositionAsDeltaPos;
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

    public float getParticleLifeTime() {
        return this.ParticleLifeTime;
    }

    public void setParticleLifeTime(float f2) {
        this.ParticleLifeTime = f2;
    }

    public int getNumTextures() {
        return this.NumTextures;
    }

    public void setNumTextures(int n2) {
        this.NumTextures = n2;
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

    public float getDepthModifier() {
        return this.DepthModifier;
    }

    public void setDepthModifier(float f2) {
        this.DepthModifier = f2;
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

