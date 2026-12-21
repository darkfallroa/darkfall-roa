// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class SFSpecialEffectGlobalSkyObjectAtom
extends SFSpecialEffectAtom {
    private int ChangeFlags = 0;
    private mib Request = null;

    public SFSpecialEffectGlobalSkyObjectAtom() {
        this.AtomClassType = 24;
        this.Request = (mib)SpecialEffectMessageDelegator.aae(1806);
        this.ResourceResponseRecieved = true;
        this.ResourceAssembledOK = true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.updateObject();
    }

    private void updateObject() {
        if (this.ChangeFlags == 0) {
            return;
        }
        assert ((this.ChangeFlags & mib.aiuy) == 0);
        this.Request.dpw(this.ChangeFlags);
        this.MessageDelegator.aaa(this.Request);
        this.ChangeFlags = 0;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (!this.CleanedUp && this.Initialized) {
            this.removeEnvironmentGlobalSkyObject();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.createEnvironmentGlobalSkyObject();
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
    }

    public void createEnvironmentGlobalSkyObject() {
        this.Request.blu(this.GUID);
        this.Request.ayg(false);
        this.Request.bjk(false);
        this.Request.avf(false);
        this.Request.bmg(this.GUID);
        this.Request.dpw(mib.bkuw);
        this.MessageDelegator.aaa(this.Request);
    }

    public void removeEnvironmentGlobalSkyObject() {
        this.Request.dpw(mib.aiuy);
        this.MessageDelegator.aaa(this.Request);
        this.ChangeFlags = 0;
    }

    public float getLogicalDistance() {
        return this.Request.getLogicalDistance();
    }

    public void setLogicalDistance(float f) {
        this.Request.setLogicalDistance(f);
        this.ChangeFlags |= mib.bkux;
    }

    public SFVector3 getPosition() {
        return this.Request.getPosition();
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Request.setPosition(sFVector3);
        this.ChangeFlags |= mib.ModifyPosition;
    }

    public boolean isRenderAfterPlanets() {
        return this.Request.isRenderAfterPlanets();
    }

    public void setRenderAfterPlanets(boolean bl) {
        this.Request.setRenderAfterPlanets(bl);
        this.ChangeFlags |= mib.bkuz;
    }

    public nir getRotation() {
        return this.Request.getRotation();
    }

    public void setRotation(nir nir2) {
        this.Request.setRotation(nir2);
        this.ChangeFlags |= mib.ModifyRotation;
    }

    public SFVector3 getScale() {
        return this.Request.getScale();
    }

    public void setScale(SFVector3 sFVector3) {
        this.Request.setScale(sFVector3);
        this.ChangeFlags |= mib.ahpq;
    }

    public SFColorRGBA getSkyObjectColor() {
        return this.Request.getSkyObjectColor();
    }

    public void setSkyObjectColor(SFColorRGBA sFColorRGBA) {
        this.Request.setSkyObjectColor(sFColorRGBA);
        this.ChangeFlags |= mib.bkuy;
    }

    public String getXMLName() {
        return this.Request.getXMLName();
    }

    public void setXMLName(String string) {
        this.Request.setXMLName(string);
    }
}

