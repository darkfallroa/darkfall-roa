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
    iny axh = null;
    private int ChangeFlags = 0;

    SFSpecialEffectSphericalLightAtom() {
        this.AtomClassType = 21;
        this.axh = (iny)SpecialEffectMessageDelegator.ef(1539);
        this.ResourceResponseRecieved = false;
        this.ResourceAssembledOK = false;
    }

    public boolean isOuterOn() {
        return this.axh.isOuterOn();
    }

    public void setOuterOn(boolean bl2) {
        this.axh.setOuterOn(bl2);
        this.ChangeFlags |= iny.imR;
    }

    public boolean isInnerOn() {
        return this.axh.isInnerOn();
    }

    public void setInnerOn(boolean bl2) {
        this.axh.setInnerOn(bl2);
        this.ChangeFlags |= iny.imS;
    }

    public String getTextureName() {
        return this.axh.getTextureName();
    }

    public void setTextureName(String string) {
        this.axh.setTextureName(string);
        this.ChangeFlags |= iny.oT;
    }

    public int getOuterColorNumber() {
        return this.axh.getOuterColorNumber();
    }

    public void setOuterColorNumber(int n2) {
        this.axh.setOuterColorNumber(n2);
        this.ChangeFlags |= iny.imQ;
    }

    public SFVector3 getPosition() {
        return this.axh.getPosition();
    }

    public void setPosition(SFVector3 sFVector3) {
        this.axh.setPosition(sFVector3);
        this.ChangeFlags |= iny.ModifyPosition;
    }

    public float getInnerRadius() {
        return this.axh.getInnerRadius();
    }

    public void setInnerRadius(float f2) {
        this.axh.setInnerRadius(f2);
        this.ChangeFlags |= iny.imM;
    }

    public float getOuterRadius() {
        return this.axh.getOuterRadius();
    }

    public void setOuterRadius(float f2) {
        this.axh.setOuterRadius(f2);
        this.ChangeFlags |= iny.imN;
    }

    public SFColorRGBA getInnerColor() {
        return this.axh.getInnerColor();
    }

    public void setInnerColor(SFColorRGBA sFColorRGBA) {
        this.axh.setInnerColor(sFColorRGBA);
        this.ChangeFlags |= iny.imP;
    }

    public float getInnerIntensity() {
        return this.axh.getInnerIntensity();
    }

    public void setInnerIntensity(float f2) {
        this.axh.setInnerIntensity(f2);
        this.ChangeFlags |= iny.imO;
    }

    public boolean isOn() {
        return this.axh.isOn();
    }

    public void setOn(boolean bl2) {
        this.axh.setOn(bl2);
        this.ChangeFlags |= iny.buX;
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
        if (!this.ResourceAssembledOK) {
            return;
        }
        iny iny2 = (iny)SpecialEffectMessageDelegator.ef(1539);
        iny2.mP(false);
        iny2.ey(false);
        iny2.i(this.GUID);
        iny2.gh(this.GUID);
        iny2.DD(iny.iZQ);
        iny2.DD(iny.iZR);
        this.MessageDelegator.a(iny2);
    }

    private void sendResourceAssembleRequest() {
        assert (this.MessageDelegator != null);
        this.axh.mP(false);
        this.axh.ey(false);
        this.axh.i(this.GUID);
        this.axh.gh(this.GUID);
        this.axh.DD(iny.iZQ);
        iny iny2 = (iny)SpecialEffectMessageDelegator.ef(1539);
        iny2.a(this.axh);
        iny2.ey(true);
        this.MessageDelegator.a(iny2);
        this.ChangeFlags = 0;
    }

    private void updateObject() {
        if (this.ChangeFlags == 0) {
            return;
        }
        assert (this.MessageDelegator != null);
        this.axh.DD(this.ChangeFlags);
        this.MessageDelegator.a(this.axh);
        this.ChangeFlags = 0;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 1536) {
            this.ResourceResponseRecieved = true;
            jng jng2 = (jng)sFResponseBase;
            if (jng2.getResult() == 0) {
                this.ResourceAssembledOK = true;
            }
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }
}

