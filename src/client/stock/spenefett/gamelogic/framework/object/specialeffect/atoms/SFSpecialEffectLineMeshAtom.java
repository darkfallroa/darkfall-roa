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
    miw yjt = null;
    private int ChangeFlags = 0;

    SFSpecialEffectLineMeshAtom() {
        this.AtomClassType = 9;
        this.yjt = (miw)SpecialEffectMessageDelegator.aae(1031);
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
        this.yjt.dqi(this.ChangeFlags);
        this.MessageDelegator.aaa(this.yjt);
        this.ChangeFlags = 0;
    }

    private void createLineMesh() {
        this.yjt.avf(false);
        this.yjt.bjk(false);
        this.yjt.ayg(false);
        this.yjt.blu(this.GUID);
        this.yjt.ahm(this.GUID);
        this.yjt.dqi(1);
        miw miw2 = (miw)SpecialEffectMessageDelegator.aae(1031);
        miw2.aaa(this.yjt);
        miw2.bjk(true);
        this.MessageDelegator.aaa(miw2);
        this.ChangeFlags = 0;
    }

    private void removeLineMesh() {
        if (!this.ResourceAssembledOK) {
            return;
        }
        miw miw2 = (miw)SpecialEffectMessageDelegator.aae(1031);
        miw2.dqi(256);
        miw2.avf(false);
        miw2.bjk(false);
        miw2.ayg(false);
        miw2.blu(this.GUID);
        miw2.ahm(this.GUID);
        this.MessageDelegator.aaa(miw2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 1024) {
            this.ResourceResponseRecieved = true;
            mry mry2 = (mry)sFResponseBase;
            if (mry2.kph() == 0) {
                this.ResourceAssembledOK = true;
            }
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    public boolean isConstantSize() {
        return this.yjt.isConstantSize();
    }

    public void setConstantSize(boolean bl) {
        this.yjt.setConstantSize(bl);
        this.ChangeFlags |= 4;
    }

    public SFColorRGBA getGlobalColor() {
        return this.yjt.getGlobalColor();
    }

    public void setGlobalColor(SFColorRGBA sFColorRGBA) {
        this.yjt.setGlobalColor(sFColorRGBA);
        this.ChangeFlags |= 0x10;
    }

    public boolean isHasTexture() {
        return this.yjt.isHasTexture();
    }

    public void setHasTexture(boolean bl) {
        this.yjt.setHasTexture(bl);
    }

    public float getLineWidth() {
        return this.yjt.getLineWidth();
    }

    public void setLineWidth(float f) {
        this.yjt.setLineWidth(f);
        this.ChangeFlags |= 2;
    }

    public SFVector3[] getPoints() {
        return this.yjt.rev();
    }

    public void setPoints(List list) {
        this.yjt.aak(list.toArray(new SFVector3[list.size()]));
        this.ChangeFlags |= 8;
    }

    public void setPoints(SFVector3[] sFVector3Array) {
        this.yjt.aak(sFVector3Array);
        this.ChangeFlags |= 8;
    }

    public SFVector3 getPosition() {
        return this.yjt.getPosition();
    }

    public void setPosition(SFVector3 sFVector3) {
        this.yjt.setPosition(sFVector3);
        this.ChangeFlags |= 0x40;
    }

    public nir getRotation() {
        return this.yjt.getRotation();
    }

    public void setRotation(nir nir2) {
        this.yjt.setRotation(nir2);
        this.ChangeFlags |= 0x80;
    }

    public String getTextureName() {
        return this.yjt.getTextureName();
    }

    public void setTextureName(String string) {
        this.yjt.setTextureName(string);
        this.ChangeFlags |= 0x20;
    }

    public boolean isTransformPoints() {
        return this.yjt.isTransformPoints();
    }

    public void setTransformPoints(boolean bl) {
        this.yjt.setTransformPoints(bl);
    }

    public void setShaderName(String string) {
        this.yjt.setShaderName(string);
    }

    public void setUVScale(SFVector2 sFVector2) {
        this.yjt.setUVScale(sFVector2);
    }

    public void setAmbientColor(nmh nmh2) {
        this.yjt.setAmbientColor(nmh2);
    }
}

