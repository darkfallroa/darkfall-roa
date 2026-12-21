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
    private fci Request = null;

    public SFSpecialEffectGlobalSkyObjectAtom() {
        this.AtomClassType = 24;
        this.Request = (fci)SpecialEffectMessageDelegator.ef(1806);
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
        assert ((this.ChangeFlags & fci.aMk) == 0);
        this.Request.sx(this.ChangeFlags);
        this.MessageDelegator.a(this.Request);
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
        this.Request.i(this.GUID);
        this.Request.b(false);
        this.Request.ey(false);
        this.Request.mP(false);
        this.Request.nf(this.GUID);
        this.Request.sx(fci.fVW);
        this.MessageDelegator.a(this.Request);
    }

    public void removeEnvironmentGlobalSkyObject() {
        this.Request.sx(fci.aMk);
        this.MessageDelegator.a(this.Request);
        this.ChangeFlags = 0;
    }

    public float getLogicalDistance() {
        return this.Request.getLogicalDistance();
    }

    public void setLogicalDistance(float f2) {
        this.Request.setLogicalDistance(f2);
        this.ChangeFlags |= fci.fVX;
    }

    public SFVector3 getPosition() {
        return this.Request.getPosition();
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Request.setPosition(sFVector3);
        this.ChangeFlags |= fci.ModifyPosition;
    }

    public boolean isRenderAfterPlanets() {
        return this.Request.isRenderAfterPlanets();
    }

    public void setRenderAfterPlanets(boolean bl2) {
        this.Request.setRenderAfterPlanets(bl2);
        this.ChangeFlags |= fci.fVZ;
    }

    public jei getRotation() {
        return this.Request.getRotation();
    }

    public void setRotation(jei jei2) {
        this.Request.setRotation(jei2);
        this.ChangeFlags |= fci.ModifyRotation;
    }

    public SFVector3 getScale() {
        return this.Request.getScale();
    }

    public void setScale(SFVector3 sFVector3) {
        this.Request.setScale(sFVector3);
        this.ChangeFlags |= fci.He;
    }

    public SFColorRGBA getSkyObjectColor() {
        return this.Request.getSkyObjectColor();
    }

    public void setSkyObjectColor(SFColorRGBA sFColorRGBA) {
        this.Request.setSkyObjectColor(sFColorRGBA);
        this.ChangeFlags |= fci.fVY;
    }

    public String getXMLName() {
        return this.Request.getXMLName();
    }

    public void setXMLName(String string) {
        this.Request.setXMLName(string);
    }
}

