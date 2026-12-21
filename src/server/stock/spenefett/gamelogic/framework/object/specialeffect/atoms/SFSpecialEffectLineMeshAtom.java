// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import java.util.List;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SFSpecialEffectLineMeshAtom
extends SFSpecialEffectAtom {
    hnc abZ = null;
    private int ChangeFlags = 0;

    SFSpecialEffectLineMeshAtom() {
        this.AtomClassType = 9;
        this.abZ = (hnc)SpecialEffectMessageDelegator.ef(1031);
        this.ResourceResponseRecieved = false;
        this.ResourceAssembledOK = false;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.createLineMesh();
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        if (this.Initialized) {
            this.removeLineMesh();
        }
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
        this.abZ.zQ(this.ChangeFlags);
        this.MessageDelegator.a(this.abZ);
        this.ChangeFlags = 0;
    }

    private void createLineMesh() {
        this.abZ.mP(false);
        this.abZ.ey(false);
        this.abZ.b(false);
        this.abZ.i(this.GUID);
        this.abZ.c(this.GUID);
        this.abZ.zQ(1);
        hnc hnc2 = (hnc)SpecialEffectMessageDelegator.ef(1031);
        hnc2.a(this.abZ);
        hnc2.ey(true);
        this.MessageDelegator.a(hnc2);
        this.ChangeFlags = 0;
    }

    private void removeLineMesh() {
        if (!this.ResourceAssembledOK) {
            return;
        }
        hnc hnc2 = (hnc)SpecialEffectMessageDelegator.ef(1031);
        hnc2.zQ(256);
        hnc2.mP(false);
        hnc2.ey(false);
        hnc2.b(false);
        hnc2.i(this.GUID);
        hnc2.c(this.GUID);
        this.MessageDelegator.a(hnc2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 1024) {
            this.ResourceResponseRecieved = true;
            agy agy2 = (agy)sFResponseBase;
            if (agy2.getResult() == 0) {
                this.ResourceAssembledOK = true;
            }
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    public boolean isConstantSize() {
        return this.abZ.isConstantSize();
    }

    public void setConstantSize(boolean bl2) {
        this.abZ.setConstantSize(bl2);
        this.ChangeFlags |= 4;
    }

    public SFColorRGBA getGlobalColor() {
        return this.abZ.getGlobalColor();
    }

    public void setGlobalColor(SFColorRGBA sFColorRGBA) {
        this.abZ.setGlobalColor(sFColorRGBA);
        this.ChangeFlags |= 0x10;
    }

    public boolean isHasTexture() {
        return this.abZ.isHasTexture();
    }

    public void setHasTexture(boolean bl2) {
        this.abZ.setHasTexture(bl2);
    }

    public float getLineWidth() {
        return this.abZ.getLineWidth();
    }

    public void setLineWidth(float f2) {
        this.abZ.setLineWidth(f2);
        this.ChangeFlags |= 2;
    }

    public SFVector3[] getPoints() {
        return this.abZ.bsF();
    }

    public void setPoints(List list) {
        this.abZ.g(list.toArray(new SFVector3[list.size()]));
        this.ChangeFlags |= 8;
    }

    public void setPoints(SFVector3[] sFVector3Array) {
        this.abZ.g(sFVector3Array);
        this.ChangeFlags |= 8;
    }

    public SFVector3 getPosition() {
        return this.abZ.getPosition();
    }

    public void setPosition(SFVector3 sFVector3) {
        this.abZ.setPosition(sFVector3);
        this.ChangeFlags |= 0x40;
    }

    public jei getRotation() {
        return this.abZ.getRotation();
    }

    public void setRotation(jei jei2) {
        this.abZ.setRotation(jei2);
        this.ChangeFlags |= 0x80;
    }

    public String getTextureName() {
        return this.abZ.getTextureName();
    }

    public void setTextureName(String string) {
        this.abZ.setTextureName(string);
        this.ChangeFlags |= 0x20;
    }

    public boolean isTransformPoints() {
        return this.abZ.isTransformPoints();
    }

    public void setTransformPoints(boolean bl2) {
        this.abZ.setTransformPoints(bl2);
    }

    public void setShaderName(String string) {
        this.abZ.setShaderName(string);
    }

    public void setUVScale(SFVector2 sFVector2) {
        this.abZ.setUVScale(sFVector2);
    }

    public void setAmbientColor(lkp lkp2) {
        this.abZ.setAmbientColor(lkp2);
    }
}

