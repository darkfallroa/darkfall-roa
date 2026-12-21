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
    aqo egC = null;
    private boolean AttachToCamera = true;
    private int ChangeFlags = 0;
    private SFGUID CameraRelationGUID;
    private SFGUID RenderBoxGUID;

    public SFSpecialEffectRenderboxAtom() {
        this.AtomClassType = 23;
        assert (SpecialEffectMessageDelegator != null);
        this.egC = (aqo)SpecialEffectMessageDelegator.ef(1038);
        this.setDefaultValues();
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.RenderBoxGUID = this.MessageDelegator.DT();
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
        this.egC.eU(this.ChangeFlags);
        this.ChangeFlags = 0;
    }

    @Override
    public String toString() {
        return "Renderbox Atom";
    }

    private void createRenderBox() {
        this.egC.b(false);
        this.egC.ey(false);
        this.egC.mP(false);
        this.egC.c(this.RenderBoxGUID);
        this.egC.i(this.GUID);
        this.egC.eU(1);
        this.MessageDelegator.a(this.egC);
        this.ChangeFlags = 0;
    }

    private void setupCameraToObjectRelation() {
        if (this.CameraRelationGUID != null) {
            return;
        }
        this.CameraRelationGUID = this.MessageDelegator.DT();
        kun kun2 = (kun)this.MessageDelegator.ef(781);
        kun2.Ij(1);
        kun2.mP(false);
        kun2.ey(false);
        kun2.G(this.CameraRelationGUID);
        kun2.bi(this.RenderBoxGUID);
        kun2.bh(bvd.cyr);
        kun2.setDeltaPos(new SFVector3(0.0f, 0.0f, 0.0f));
        kun2.setDeltaRot(new jei(0.0f, 0.0f, 0.0f, 1.0f));
        kun2.i(this.GUID);
        this.MessageDelegator.a(kun2);
    }

    private void removeCameraToObjectRelation() {
        if (this.CameraRelationGUID == null) {
            return;
        }
        kun kun2 = (kun)this.MessageDelegator.ef(781);
        kun2.Ij(2);
        kun2.mP(false);
        kun2.ey(false);
        kun2.G(this.CameraRelationGUID);
        kun2.bi(this.RenderBoxGUID);
        kun2.bh(bvd.cyr);
        kun2.setDeltaPos(new SFVector3(0.0f, 0.0f, 0.0f));
        kun2.setDeltaRot(new jei(0.0f, 0.0f, 0.0f, 1.0f));
        kun2.i(this.GUID);
        this.MessageDelegator.a(kun2);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.Initialized) {
            this.removeCameraToObjectRelation();
            this.sendObjectRemoveRequest();
        }
    }

    protected void sendObjectRemoveRequest() {
        dyu dyu2 = (dyu)this.MessageDelegator.ef(1026);
        dyu2.i(this.GUID);
        dyu2.eE(dyu.aMk);
        dyu2.c(this.RenderBoxGUID);
        this.MessageDelegator.a(dyu2);
    }

    public SFColorRGBA getImpactEndColor() {
        return this.egC.getImpactEndColor();
    }

    public void setImpactEndColor(SFColorRGBA sFColorRGBA) {
        this.egC.setImpactEndColor(sFColorRGBA);
        this.ChangeFlags |= 8;
    }

    public float getImpactLifeTime() {
        return this.egC.getImpactLifeTime();
    }

    public void setImpactLifeTime(float f2) {
        this.egC.setImpactLifeTime(f2);
        this.ChangeFlags |= 0x4000;
    }

    public SFColorRGBA getImpactStartColor() {
        return this.egC.getImpactStartColor();
    }

    public void setImpactStartColor(SFColorRGBA sFColorRGBA) {
        this.egC.setImpactStartColor(sFColorRGBA);
        this.ChangeFlags |= 4;
    }

    public String getImpactTexture() {
        return this.egC.getImpactTexture();
    }

    public void setImpactTexture(String string) {
        this.egC.setImpactTexture(string);
    }

    public SFVector2 getImpactTextureEndScale() {
        return this.egC.getImpactTextureEndScale();
    }

    public void setImpactTextureEndScale(SFVector2 sFVector2) {
        this.egC.setImpactTextureEndScale(sFVector2);
        this.ChangeFlags |= 0x400;
    }

    public SFVector2 getImpactTextureStartScale() {
        return this.egC.getImpactTextureStartScale();
    }

    public void setImpactTextureStartScale(SFVector2 sFVector2) {
        this.egC.setImpactTextureStartScale(sFVector2);
        this.ChangeFlags |= 0x200;
    }

    public SFColorRGBA getMainColor() {
        return this.egC.getMainColor();
    }

    public void setMainColor(SFColorRGBA sFColorRGBA) {
        this.egC.setMainColor(sFColorRGBA);
        this.ChangeFlags |= 2;
    }

    public String getMainTexture() {
        return this.egC.getMainTexture();
    }

    public void setMainTexture(String string) {
        this.egC.setMainTexture(string);
    }

    public float getMaxParticleSwingFrequency() {
        return this.egC.getMaxParticleSwingFrequency();
    }

    public void setMaxParticleSwingFrequency(float f2) {
        this.egC.setMaxParticleSwingFrequency(f2);
        this.ChangeFlags |= 0x10000;
    }

    public float getMaxParticleSwingRadius() {
        return this.egC.getMaxParticleSwingRadius();
    }

    public void setMaxParticleSwingRadius(float f2) {
        this.egC.setMaxParticleSwingRadius(f2);
        this.ChangeFlags |= 0x8000;
    }

    public float getMaxWindLerp() {
        return this.egC.getMaxWindLerp();
    }

    public void setMaxWindLerp(float f2) {
        this.egC.setMaxWindLerp(f2);
        this.ChangeFlags |= 0x2000;
    }

    public int getNumberOfRays() {
        return this.egC.getNumberOfRays();
    }

    public void setNumberOfRays(int n2) {
        this.egC.setNumberOfRays(n2);
        this.ChangeFlags |= 0x10;
    }

    public int getNumParticlesPerLine() {
        return this.egC.getNumParticlesPerLine();
    }

    public void setNumParticlesPerLine(int n2) {
        this.egC.setNumParticlesPerLine(n2);
        this.ChangeFlags |= 0x20;
    }

    public SFVector3 getOffsetValues() {
        return this.egC.getOffsetValues();
    }

    public void setOffsetValues(SFVector3 sFVector3) {
        this.egC.setOffsetValues(sFVector3);
        this.ChangeFlags |= 0x800;
    }

    public SFVector3 getPosition() {
        return this.egC.getPosition();
    }

    public void setPosition(SFVector3 sFVector3) {
        this.egC.setPosition(sFVector3);
    }

    public int getRenderBoxUsageType() {
        return this.egC.BK();
    }

    public void setRenderBoxUsageType(int n2) {
        this.egC.eV(n2);
    }

    public SFVector3 getStartingDirection() {
        return this.egC.getStartingDirection();
    }

    public void setStartingDirection(SFVector3 sFVector3) {
        this.egC.setStartingDirection(sFVector3);
        this.ChangeFlags |= 0x1000;
    }

    public SFVector2 getTextureRepeat() {
        return this.egC.getTextureRepeat();
    }

    public void setTextureRepeat(SFVector2 sFVector2) {
        this.egC.setTextureRepeat(sFVector2);
        this.ChangeFlags |= 0x40;
    }

    public SFVector2 getTextureScale() {
        return this.egC.getTextureScale();
    }

    public void setTextureScale(SFVector2 sFVector2) {
        this.egC.setTextureScale(sFVector2);
        this.ChangeFlags |= 0x80;
    }

    public SFVector2 getTextureScrollSpeed() {
        return this.egC.getTextureScrollSpeed();
    }

    public void setTextureScrollSpeed(SFVector2 sFVector2) {
        this.egC.setTextureScrollSpeed(sFVector2);
        this.ChangeFlags |= 0x100;
    }

    public boolean isUpdateAllLinesEveryFrame() {
        return this.egC.isUpdateAllLinesEveryFrame();
    }

    public void setUpdateAllLinesEveryFrame(boolean bl2) {
        this.egC.setUpdateAllLinesEveryFrame(bl2);
        this.ChangeFlags |= 0x80000;
    }

    public boolean isUseCollisionTest() {
        return this.egC.isUseCollisionTest();
    }

    public void setUseCollisionTest(boolean bl2) {
        this.egC.setUseCollisionTest(bl2);
        this.ChangeFlags |= 0x100000;
    }

    public boolean isUseImpact() {
        return this.egC.isUseImpact();
    }

    public void setUseImpact(boolean bl2) {
        this.egC.setUseImpact(bl2);
        this.ChangeFlags |= 0x20000;
    }

    public boolean isUseWindInfluence() {
        return this.egC.isUseWindInfluence();
    }

    public void setUseWindInfluence(boolean bl2) {
        this.egC.setUseWindInfluence(bl2);
        this.ChangeFlags |= 0x40000;
    }

    public boolean isAttachToCamera() {
        return this.AttachToCamera;
    }

    public void setAttachToCamera(boolean bl2) {
        this.AttachToCamera = bl2;
    }
}

