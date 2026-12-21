// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class SFSpecialEffectSphericalLightAtom
extends SFSpecialEffectAtom {
    mip yke = null;
    private int ChangeFlags = 0;

    SFSpecialEffectSphericalLightAtom() {
        this.AtomClassType = 21;
        this.yke = (mip)SpecialEffectMessageDelegator.aae(1539);
        this.ResourceResponseRecieved = false;
        this.ResourceAssembledOK = false;
    }

    public boolean isOuterOn() {
        return this.yke.isOuterOn();
    }

    public void setOuterOn(boolean bl) {
        this.yke.setOuterOn(bl);
        this.ChangeFlags |= mip.aipe;
    }

    public boolean isInnerOn() {
        return this.yke.isInnerOn();
    }

    public void setInnerOn(boolean bl) {
        this.yke.setInnerOn(bl);
        this.ChangeFlags |= mip.aipf;
    }

    public String getTextureName() {
        return this.yke.getTextureName();
    }

    public void setTextureName(String string) {
        this.yke.setTextureName(string);
        this.ChangeFlags |= mip.aipc;
    }

    public int getOuterColorNumber() {
        return this.yke.getOuterColorNumber();
    }

    public void setOuterColorNumber(int n) {
        this.yke.setOuterColorNumber(n);
        this.ChangeFlags |= mip.aipd;
    }

    public SFVector3 getPosition() {
        return this.yke.getPosition();
    }

    public void setPosition(SFVector3 sFVector3) {
        this.yke.setPosition(sFVector3);
        this.ChangeFlags |= mip.ModifyPosition;
    }

    public float getInnerRadius() {
        return this.yke.getInnerRadius();
    }

    public void setInnerRadius(float f) {
        this.yke.setInnerRadius(f);
        this.ChangeFlags |= mip.aioy;
    }

    public float getOuterRadius() {
        return this.yke.getOuterRadius();
    }

    public void setOuterRadius(float f) {
        this.yke.setOuterRadius(f);
        this.ChangeFlags |= mip.aioz;
    }

    public SFColorRGBA getInnerColor() {
        return this.yke.getInnerColor();
    }

    public void setInnerColor(SFColorRGBA sFColorRGBA) {
        this.yke.setInnerColor(sFColorRGBA);
        this.ChangeFlags |= mip.aipb;
    }

    public float getInnerIntensity() {
        return this.yke.getInnerIntensity();
    }

    public void setInnerIntensity(float f) {
        this.yke.setInnerIntensity(f);
        this.ChangeFlags |= mip.aipa;
    }

    public boolean isOn() {
        return this.yke.isOn();
    }

    public void setOn(boolean bl) {
        this.yke.setOn(bl);
        this.ChangeFlags |= mip.aiow;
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
        mip mip2 = (mip)SpecialEffectMessageDelegator.aae(1539);
        mip2.avf(false);
        mip2.bjk(false);
        mip2.blu(this.GUID);
        mip2.bhx(this.GUID);
        mip2.dqe(mip.bkxq);
        mip2.dqe(mip.bkxr);
        this.MessageDelegator.aaa(mip2);
    }

    private void sendResourceAssembleRequest() {
        assert (this.MessageDelegator != null);
        this.yke.avf(false);
        this.yke.bjk(false);
        this.yke.blu(this.GUID);
        this.yke.bhx(this.GUID);
        this.yke.dqe(mip.bkxq);
        mip mip2 = (mip)SpecialEffectMessageDelegator.aae(1539);
        mip2.aaa(this.yke);
        mip2.bjk(true);
        this.MessageDelegator.aaa(mip2);
        this.ChangeFlags = 0;
    }

    private void updateObject() {
        if (this.ChangeFlags == 0) {
            return;
        }
        assert (this.MessageDelegator != null);
        this.yke.dqe(this.ChangeFlags);
        this.MessageDelegator.aaa(this.yke);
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
}

