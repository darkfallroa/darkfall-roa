// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class SFSpecialEffectSplatterLightAtom
extends SFSpecialEffectAtom {
    miq ykg = null;
    private int ChangeFlags = 0;
    private float MaxRadius;

    SFSpecialEffectSplatterLightAtom() {
        this.AtomClassType = 22;
        this.ykg = (miq)SpecialEffectMessageDelegator.aae(1541);
        this.ResourceResponseRecieved = false;
        this.ResourceAssembledOK = false;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.sendResourceAssembleRequest();
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        if (this.Initialized) {
            this.removeLight();
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.updateObject();
    }

    private void removeLight() {
        if (this.ResourceResponseRecieved && !this.ResourceAssembledOK) {
            return;
        }
        miq miq2 = (miq)SpecialEffectMessageDelegator.aae(1541);
        miq2.avf(false);
        miq2.bjk(false);
        miq2.ayg(false);
        miq2.blu(this.GUID);
        miq2.bhx(this.GUID);
        miq2.dqf(miq.bkxu);
        this.MessageDelegator.aaa(miq2);
    }

    private void sendResourceAssembleRequest() {
        assert (this.MessageDelegator != null);
        this.ykg.avf(false);
        this.ykg.bjk(false);
        this.ykg.ayg(false);
        this.ykg.blu(this.GUID);
        this.ykg.bhx(this.GUID);
        this.ykg.dqf(miq.bkxt);
        miq miq2 = (miq)SpecialEffectMessageDelegator.aae(1541);
        miq2.aaa(this.ykg);
        miq2.bjk(true);
        this.MessageDelegator.aaa(miq2);
        this.ChangeFlags = 0;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 1536) {
            this.ResourceResponseRecieved = true;
            mqz mqz2 = (mqz)sFResponseBase;
            if (mqz2.kph() == 0) {
                this.ResourceAssembledOK = true;
            }
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    private void updateObject() {
        if (this.ChangeFlags == 0) {
            return;
        }
        assert (this.MessageDelegator != null);
        this.ykg.dqf(this.ChangeFlags);
        this.MessageDelegator.aaa(this.ykg);
        this.ChangeFlags = 0;
    }

    public int getColorNumber() {
        return this.ykg.getColorNumber();
    }

    public void setColorNumber(int n) {
        this.ykg.setColorNumber(n);
        this.ChangeFlags |= miq.ajop;
    }

    public String getMeshName() {
        return this.ykg.getMeshName();
    }

    public void setMeshName(String string) {
        this.ykg.setMeshName(string);
    }

    public boolean isOn() {
        return this.ykg.isOn();
    }

    public void setOn(boolean bl) {
        this.ykg.setOn(bl);
        this.ChangeFlags |= miq.aiow;
    }

    public SFVector3 getPosition() {
        return this.ykg.getPosition();
    }

    public void setPosition(SFVector3 sFVector3) {
        this.ykg.setPosition(sFVector3);
        this.ChangeFlags |= miq.ModifyPosition;
    }

    public float getRadius() {
        return this.ykg.getRadius();
    }

    public void setRadius(float f) {
        this.ykg.setRadius(f);
        this.ChangeFlags |= miq.bkxv;
    }

    public nir getRotation() {
        return this.ykg.getRotation();
    }

    public void setRotation(nir nir2) {
        this.ykg.setRotation(nir2);
        this.ChangeFlags |= miq.ModifyRotation;
    }

    public SFVector3 getScale() {
        return this.ykg.getScale();
    }

    public void setScale(SFVector3 sFVector3) {
        this.ykg.setScale(sFVector3);
        this.ChangeFlags |= miq.ahpq;
    }

    public boolean isStaticGeometryOnly() {
        return this.ykg.isStaticGeometryOnly();
    }

    public void setStaticGeometryOnly(boolean bl) {
        this.ykg.setStaticGeometryOnly(bl);
        this.ChangeFlags |= miq.bkxw;
    }

    public float getMaxRadius() {
        return this.MaxRadius;
    }

    public void setMaxRadius(float f) {
        this.MaxRadius = f;
    }
}

