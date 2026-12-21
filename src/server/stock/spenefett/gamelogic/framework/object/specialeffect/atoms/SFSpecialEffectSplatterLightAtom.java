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
    iob hTG = null;
    private int ChangeFlags = 0;
    private float MaxRadius;

    SFSpecialEffectSplatterLightAtom() {
        this.AtomClassType = 22;
        this.hTG = (iob)SpecialEffectMessageDelegator.ef(1541);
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
        if (!this.ResourceAssembledOK) {
            return;
        }
        iob iob2 = (iob)SpecialEffectMessageDelegator.ef(1541);
        iob2.mP(false);
        iob2.ey(false);
        iob2.b(false);
        iob2.i(this.GUID);
        iob2.gh(this.GUID);
        iob2.DE(iob.iZW);
        this.MessageDelegator.a(iob2);
    }

    private void sendResourceAssembleRequest() {
        assert (this.MessageDelegator != null);
        this.hTG.mP(false);
        this.hTG.ey(false);
        this.hTG.b(false);
        this.hTG.i(this.GUID);
        this.hTG.gh(this.GUID);
        this.hTG.DE(iob.iZV);
        iob iob2 = (iob)SpecialEffectMessageDelegator.ef(1541);
        iob2.a(this.hTG);
        iob2.ey(true);
        this.MessageDelegator.a(iob2);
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

    private void updateObject() {
        if (this.ChangeFlags == 0) {
            return;
        }
        assert (this.MessageDelegator != null);
        this.hTG.DE(this.ChangeFlags);
        this.MessageDelegator.a(this.hTG);
        this.ChangeFlags = 0;
    }

    public int getColorNumber() {
        return this.hTG.getColorNumber();
    }

    public void setColorNumber(int n2) {
        this.hTG.setColorNumber(n2);
        this.ChangeFlags |= iob.bst;
    }

    public String getMeshName() {
        return this.hTG.getMeshName();
    }

    public void setMeshName(String string) {
        this.hTG.setMeshName(string);
    }

    public boolean isOn() {
        return this.hTG.isOn();
    }

    public void setOn(boolean bl2) {
        this.hTG.setOn(bl2);
        this.ChangeFlags |= iob.buX;
    }

    public SFVector3 getPosition() {
        return this.hTG.getPosition();
    }

    public void setPosition(SFVector3 sFVector3) {
        this.hTG.setPosition(sFVector3);
        this.ChangeFlags |= iob.ModifyPosition;
    }

    public float getRadius() {
        return this.hTG.getRadius();
    }

    public void setRadius(float f2) {
        this.hTG.setRadius(f2);
        this.ChangeFlags |= iob.iZX;
    }

    public jei getRotation() {
        return this.hTG.getRotation();
    }

    public void setRotation(jei jei2) {
        this.hTG.setRotation(jei2);
        this.ChangeFlags |= iob.ModifyRotation;
    }

    public SFVector3 getScale() {
        return this.hTG.getScale();
    }

    public void setScale(SFVector3 sFVector3) {
        this.hTG.setScale(sFVector3);
        this.ChangeFlags |= iob.He;
    }

    public float getMaxRadius() {
        return this.MaxRadius;
    }

    public void setMaxRadius(float f2) {
        this.MaxRadius = f2;
    }
}

