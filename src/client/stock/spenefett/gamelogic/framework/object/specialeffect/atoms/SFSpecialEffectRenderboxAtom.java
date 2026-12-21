// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SFSpecialEffectRenderboxAtom
extends SFSpecialEffectAtom {
    mjd ykc = null;
    private boolean AttachToCamera = true;
    private int ChangeFlags = 0;
    private SFGUID CameraRelationGUID;
    private SFGUID RenderBoxGUID;

    public SFSpecialEffectRenderboxAtom() {
        this.AtomClassType = 23;
        assert (SpecialEffectMessageDelegator != null);
        this.ykc = (mjd)SpecialEffectMessageDelegator.aae(1038);
        this.setDefaultValues();
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.RenderBoxGUID = this.MessageDelegator.kbu();
            this.createRenderBox();
            if (this.AttachToCamera) {
                this.setupCameraToObjectRelation();
            }
        }
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ChangeFlags == 0) {
            return;
        }
        this.updateObject();
    }

    private void updateObject() {
        if (this.ChangeFlags == 0) {
            return;
        }
        this.sendRenderboxModifyRequest(this.ChangeFlags);
        this.ChangeFlags = 0;
    }

    private void sendRenderboxModifyRequest(int n) {
        if (this.RenderBoxGUID == null || !this.Initialized) {
            return;
        }
        mjd mjd2 = (mjd)SpecialEffectMessageDelegator.aae(1038);
        mjd2.dqn(n);
        mjd2.dqo(this.ykc.rfd());
        mjd2.setNumberOfRays(this.ykc.getNumberOfRays());
        mjd2.setUseImpact(this.ykc.isUseImpact());
        mjd2.setMainTexture(this.ykc.getMainTexture());
        mjd2.setImpactTexture(this.ykc.getImpactTexture());
        mjd2.setMainColor(this.ykc.getMainColor());
        mjd2.setStartingDirection(this.ykc.getStartingDirection());
        mjd2.setUseWindInfluence(this.ykc.isUseWindInfluence());
        mjd2.setMaxWindLerp(this.ykc.getMaxWindLerp());
        mjd2.setOffsetValues(this.ykc.getOffsetValues());
        mjd2.setTextureRepeat(this.ykc.getTextureRepeat());
        mjd2.setTextureScale(this.ykc.getTextureScale());
        mjd2.setTextureScrollSpeed(this.ykc.getTextureScrollSpeed());
        mjd2.setImpactTextureStartScale(this.ykc.getImpactTextureStartScale());
        mjd2.setImpactTextureEndScale(this.ykc.getImpactTextureEndScale());
        mjd2.setImpactLifeTime(this.ykc.getImpactLifeTime());
        mjd2.setImpactStartColor(this.ykc.getImpactStartColor());
        mjd2.setImpactEndColor(this.ykc.getImpactEndColor());
        mjd2.setUpdateAllLinesEveryFrame(this.ykc.isUpdateAllLinesEveryFrame());
        mjd2.setPosition(this.ykc.getPosition());
        mjd2.setUseCollisionTest(this.ykc.isUseCollisionTest());
        mjd2.setMaxParticleSwingRadius(this.ykc.getMaxParticleSwingRadius());
        mjd2.setMaxParticleSwingFrequency(this.ykc.getMaxParticleSwingFrequency());
        mjd2.setNumParticlesPerLine(this.ykc.getNumParticlesPerLine());
        mjd2.ayg(false);
        mjd2.bjk(false);
        mjd2.avf(false);
        mjd2.ahm(this.RenderBoxGUID);
        mjd2.blu(this.GUID);
        this.MessageDelegator.aaa(mjd2);
    }

    @Override
    public String toString() {
        return "Renderbox Atom";
    }

    private void createRenderBox() {
        this.ykc.ayg(false);
        this.ykc.bjk(false);
        this.ykc.avf(false);
        this.ykc.ahm(this.RenderBoxGUID);
        this.ykc.blu(this.GUID);
        this.ykc.dqn(1);
        this.MessageDelegator.aaa(this.ykc);
        this.ChangeFlags = 0;
    }

    private void setupCameraToObjectRelation() {
        if (this.CameraRelationGUID != null) {
            return;
        }
        this.CameraRelationGUID = this.MessageDelegator.kbu();
        mle mle2 = (mle)this.MessageDelegator.aae(781);
        mle2.drq(1);
        mle2.avf(false);
        mle2.bjk(false);
        mle2.axs(this.CameraRelationGUID);
        mle2.bin(this.RenderBoxGUID);
        mle2.bim(net.bbr);
        mle2.abu(new SFVector3(0.0f, 0.0f, 0.0f));
        mle2.aac(new nir(0.0f, 0.0f, 0.0f, 1.0f));
        mle2.blu(this.GUID);
        this.MessageDelegator.aaa(mle2);
    }

    private void removeCameraToObjectRelation() {
        if (this.CameraRelationGUID == null) {
            return;
        }
        mle mle2 = (mle)this.MessageDelegator.aae(781);
        mle2.drq(2);
        mle2.avf(false);
        mle2.bjk(false);
        mle2.axs(this.CameraRelationGUID);
        mle2.bin(this.RenderBoxGUID);
        mle2.bim(net.bbr);
        mle2.abu(new SFVector3(0.0f, 0.0f, 0.0f));
        mle2.aac(new nir(0.0f, 0.0f, 0.0f, 1.0f));
        mle2.blu(this.GUID);
        this.MessageDelegator.aaa(mle2);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.Initialized && this.RenderBoxGUID != null) {
            this.removeCameraToObjectRelation();
            this.sendObjectRemoveRequest();
            if (this.CameraRelationGUID != null) {
                this.MessageDelegator.bel(this.CameraRelationGUID);
                this.CameraRelationGUID = null;
            }
            this.MessageDelegator.bel(this.RenderBoxGUID);
            this.RenderBoxGUID = null;
        }
    }

    protected void sendObjectRemoveRequest() {
        mjc mjc2 = (mjc)this.MessageDelegator.aae(1026);
        mjc2.blu(this.GUID);
        mjc2.cqn(mjc.aiuy);
        mjc2.ahm(this.RenderBoxGUID);
        this.MessageDelegator.aaa(mjc2);
    }

    public SFColorRGBA getImpactEndColor() {
        return this.ykc.getImpactEndColor();
    }

    public void setImpactEndColor(SFColorRGBA sFColorRGBA) {
        this.ykc.setImpactEndColor(sFColorRGBA);
        this.ChangeFlags |= 8;
    }

    public float getImpactLifeTime() {
        return this.ykc.getImpactLifeTime();
    }

    public void setImpactLifeTime(float f) {
        this.ykc.setImpactLifeTime(f);
        this.ChangeFlags |= 0x4000;
    }

    public SFColorRGBA getImpactStartColor() {
        return this.ykc.getImpactStartColor();
    }

    public void setImpactStartColor(SFColorRGBA sFColorRGBA) {
        this.ykc.setImpactStartColor(sFColorRGBA);
        this.ChangeFlags |= 4;
    }

    public String getImpactTexture() {
        return this.ykc.getImpactTexture();
    }

    public void setImpactTexture(String string) {
        this.ykc.setImpactTexture(string);
    }

    public SFVector2 getImpactTextureEndScale() {
        return this.ykc.getImpactTextureEndScale();
    }

    public void setImpactTextureEndScale(SFVector2 sFVector2) {
        this.ykc.setImpactTextureEndScale(sFVector2);
        this.ChangeFlags |= 0x400;
    }

    public SFVector2 getImpactTextureStartScale() {
        return this.ykc.getImpactTextureStartScale();
    }

    public void setImpactTextureStartScale(SFVector2 sFVector2) {
        this.ykc.setImpactTextureStartScale(sFVector2);
        this.ChangeFlags |= 0x200;
    }

    public SFColorRGBA getMainColor() {
        return this.ykc.getMainColor();
    }

    public void setMainColor(SFColorRGBA sFColorRGBA) {
        this.ykc.setMainColor(sFColorRGBA);
        this.ChangeFlags |= 2;
    }

    public String getMainTexture() {
        return this.ykc.getMainTexture();
    }

    public void setMainTexture(String string) {
        this.ykc.setMainTexture(string);
    }

    public float getMaxParticleSwingFrequency() {
        return this.ykc.getMaxParticleSwingFrequency();
    }

    public void setMaxParticleSwingFrequency(float f) {
        this.ykc.setMaxParticleSwingFrequency(f);
        this.ChangeFlags |= 0x10000;
    }

    public float getMaxParticleSwingRadius() {
        return this.ykc.getMaxParticleSwingRadius();
    }

    public void setMaxParticleSwingRadius(float f) {
        this.ykc.setMaxParticleSwingRadius(f);
        this.ChangeFlags |= 0x8000;
    }

    public float getMaxWindLerp() {
        return this.ykc.getMaxWindLerp();
    }

    public void setMaxWindLerp(float f) {
        this.ykc.setMaxWindLerp(f);
        this.ChangeFlags |= 0x2000;
    }

    public int getNumberOfRays() {
        return this.ykc.getNumberOfRays();
    }

    public void setNumberOfRays(int n) {
        this.ykc.setNumberOfRays(n);
        this.ChangeFlags |= 0x10;
    }

    public int getNumParticlesPerLine() {
        return this.ykc.getNumParticlesPerLine();
    }

    public void setNumParticlesPerLine(int n) {
        this.ykc.setNumParticlesPerLine(n);
        this.ChangeFlags |= 0x20;
    }

    public SFVector3 getOffsetValues() {
        return this.ykc.getOffsetValues();
    }

    public void setOffsetValues(SFVector3 sFVector3) {
        this.ykc.setOffsetValues(sFVector3);
        this.ChangeFlags |= 0x800;
    }

    public SFVector3 getPosition() {
        return this.ykc.getPosition();
    }

    public void setPosition(SFVector3 sFVector3) {
        this.ykc.setPosition(sFVector3);
    }

    public int getRenderBoxUsageType() {
        return this.ykc.rfd();
    }

    public void setRenderBoxUsageType(int n) {
        this.ykc.dqo(n);
    }

    public SFVector3 getStartingDirection() {
        return this.ykc.getStartingDirection();
    }

    public void setStartingDirection(SFVector3 sFVector3) {
        this.ykc.setStartingDirection(sFVector3);
        this.ChangeFlags |= 0x1000;
    }

    public SFVector2 getTextureRepeat() {
        return this.ykc.getTextureRepeat();
    }

    public void setTextureRepeat(SFVector2 sFVector2) {
        this.ykc.setTextureRepeat(sFVector2);
        this.ChangeFlags |= 0x40;
    }

    public SFVector2 getTextureScale() {
        return this.ykc.getTextureScale();
    }

    public void setTextureScale(SFVector2 sFVector2) {
        this.ykc.setTextureScale(sFVector2);
        this.ChangeFlags |= 0x80;
    }

    public SFVector2 getTextureScrollSpeed() {
        return this.ykc.getTextureScrollSpeed();
    }

    public void setTextureScrollSpeed(SFVector2 sFVector2) {
        this.ykc.setTextureScrollSpeed(sFVector2);
        this.ChangeFlags |= 0x100;
    }

    public boolean isUpdateAllLinesEveryFrame() {
        return this.ykc.isUpdateAllLinesEveryFrame();
    }

    public void setUpdateAllLinesEveryFrame(boolean bl) {
        this.ykc.setUpdateAllLinesEveryFrame(bl);
        this.ChangeFlags |= 0x80000;
    }

    public boolean isUseCollisionTest() {
        return this.ykc.isUseCollisionTest();
    }

    public void setUseCollisionTest(boolean bl) {
        this.ykc.setUseCollisionTest(bl);
        this.ChangeFlags |= 0x100000;
    }

    public boolean isUseImpact() {
        return this.ykc.isUseImpact();
    }

    public void setUseImpact(boolean bl) {
        this.ykc.setUseImpact(bl);
        this.ChangeFlags |= 0x20000;
    }

    public boolean isUseWindInfluence() {
        return this.ykc.isUseWindInfluence();
    }

    public void setUseWindInfluence(boolean bl) {
        this.ykc.setUseWindInfluence(bl);
        this.ChangeFlags |= 0x40000;
    }

    public boolean isAttachToCamera() {
        return this.AttachToCamera;
    }

    public void setAttachToCamera(boolean bl) {
        this.AttachToCamera = bl;
    }
}

