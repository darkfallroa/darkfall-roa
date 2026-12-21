// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderEffectAtom;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFRectangle;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SFSpecialEffectRenderEffect2DAtom
extends SFSpecialEffectRenderEffectAtom {
    protected String TextureName = null;
    protected SFVector2 Scaling = new SFVector2(1.0f, 1.0f);
    protected SFVector3 RotationCenter = new SFVector3(0.0f, 0.0f, 0.0f);
    protected SFVector2 Translation = new SFVector2(0.0f, 0.0f);
    protected float Rotation = 0.0f;
    protected boolean UseScaling = false;
    protected boolean UseRotation = false;
    protected boolean UseClipping = false;
    protected SFRectangle ClipRectangle = new SFRectangle();
    protected SFColorRGBA Color = SFColorRGBA.BRIGHT_WHITE;
    protected float Z = 0.0f;
    protected boolean Visible = true;
    private int ChangeFlags = 0;

    SFSpecialEffectRenderEffect2DAtom() {
        this.AtomClassType = 15;
    }

    @Override
    protected void copyValues(SFSpecialEffectAtom sFSpecialEffectAtom) {
        super.copyValues(sFSpecialEffectAtom);
        SFSpecialEffectRenderEffect2DAtom sFSpecialEffectRenderEffect2DAtom = (SFSpecialEffectRenderEffect2DAtom)sFSpecialEffectAtom;
        sFSpecialEffectRenderEffect2DAtom.setScaling(this.getScaling());
        sFSpecialEffectRenderEffect2DAtom.setClipRectangle(this.getClipRectangle());
        sFSpecialEffectRenderEffect2DAtom.setColor(this.getColor());
        sFSpecialEffectRenderEffect2DAtom.setRotation(this.getRotation());
        sFSpecialEffectRenderEffect2DAtom.setRotationCenter(this.getRotationCenter());
        sFSpecialEffectRenderEffect2DAtom.setScaling(this.getScaling());
        sFSpecialEffectRenderEffect2DAtom.setTextureName(this.getTextureName());
        sFSpecialEffectRenderEffect2DAtom.setTranslation(this.getTranslation());
        sFSpecialEffectRenderEffect2DAtom.setUseClipping(this.isUseClipping());
        sFSpecialEffectRenderEffect2DAtom.setUseRotation(this.isUseRotation());
        sFSpecialEffectRenderEffect2DAtom.setUseScaling(this.isUseScaling());
        sFSpecialEffectRenderEffect2DAtom.setVisible(this.isVisible());
        sFSpecialEffectRenderEffect2DAtom.setZ(this.getZ());
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.Scaling = new SFVector2(1.0f, 1.0f);
        this.RotationCenter = new SFVector3(0.0f, 0.0f, 0.0f);
        this.Translation = new SFVector2(0.0f, 0.0f);
        this.Rotation = 0.0f;
        this.UseScaling = false;
        this.UseRotation = false;
        this.UseClipping = false;
        this.ClipRectangle = new SFRectangle();
        this.Color = SFColorRGBA.BRIGHT_WHITE;
        this.Z = 0.0f;
        this.Visible = true;
    }

    @Override
    public void cleanUp() {
        if (!this.CleanedUp) {
            super.cleanUp();
            if (this.Initialized) {
                this.removeSprite();
            }
            this.CleanedUp = true;
        }
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.sendResourceAssembleRequest();
            this.Initialized = true;
        }
    }

    private void sendResourceAssembleRequest() {
        assert (this.MessageDelegator != null);
        mlv mlv2 = (mlv)this.MessageDelegator.aae(259);
        mlv2.dsn(1);
        mlv2.blu(this.GUID);
        mlv2.ahm(this.GUID);
        mlv2.bng(this.isUseClipping());
        mlv2.aar(this.getClipRectangle());
        mlv2.acn(this.getColor());
        mlv2.avf(true);
        mlv2.bls(false);
        mlv2.aao(this.getTranslation());
        mlv2.bjk(false);
        mlv2.axa(this.getRotation());
        mlv2.ain(this.getRotationCenter());
        mlv2.setZPos(this.getZ());
        mlv2.setVisible(this.isVisible());
        mlv2.aan(this.getScaling());
        mlv2.bly(this.getTextureName());
        mlv2.bnf(this.isUseRotation());
        mlv2.bne(this.isUseScaling());
        this.MessageDelegator.aaa(mlv2);
        this.ChangeFlags = 0;
    }

    private void updateObject() {
        if (this.ChangeFlags == 0) {
            return;
        }
        assert (this.MessageDelegator != null);
        mlv mlv2 = (mlv)this.MessageDelegator.aae(259);
        mlv2.dsn(this.ChangeFlags);
        mlv2.blu(this.GUID);
        mlv2.ahm(this.GUID);
        mlv2.bng(this.isUseClipping());
        mlv2.aar(this.getClipRectangle());
        mlv2.acn(this.getColor());
        mlv2.avf(true);
        mlv2.bls(false);
        mlv2.aao(this.getTranslation());
        mlv2.bjk(false);
        mlv2.axa(this.getRotation());
        mlv2.ain(this.getRotationCenter());
        mlv2.setZPos(this.getZ());
        mlv2.setVisible(this.isVisible());
        mlv2.aan(this.getScaling());
        mlv2.bly(this.getTextureName());
        mlv2.bnf(this.isUseRotation());
        mlv2.bne(this.isUseScaling());
        this.MessageDelegator.aaa(mlv2);
        this.ChangeFlags = 0;
    }

    private void removeSprite() {
        mlv mlv2 = (mlv)this.MessageDelegator.aae(259);
        mlv2.dsn(2);
        mlv2.blu(this.GUID);
        mlv2.ahm(this.GUID);
        mlv2.avf(false);
        mlv2.bls(false);
        mlv2.bjk(false);
        this.MessageDelegator.aaa(mlv2);
        this.ChangeFlags = 0;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.updateObject();
    }

    public SFRectangle getClipRectangle() {
        return this.ClipRectangle;
    }

    public void setClipRectangle(SFRectangle sFRectangle) {
        this.ClipRectangle = sFRectangle;
        this.ChangeFlags |= 0x800;
    }

    public SFColorRGBA getColor() {
        return this.Color;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
        this.ChangeFlags |= 0x1000;
    }

    public float getRotation() {
        return this.Rotation;
    }

    public void setRotation(float f) {
        this.Rotation = f;
        this.ChangeFlags |= 0x20;
    }

    public SFVector3 getRotationCenter() {
        return this.RotationCenter;
    }

    public void setRotationCenter(SFVector3 sFVector3) {
        this.RotationCenter = sFVector3;
        this.ChangeFlags |= 0x40;
    }

    public SFVector2 getScaling() {
        return this.Scaling;
    }

    public void setScaling(SFVector2 sFVector2) {
        this.Scaling = sFVector2;
        this.ChangeFlags |= 8;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
        this.ChangeFlags |= 0x100;
    }

    public SFVector2 getTranslation() {
        return this.Translation;
    }

    public void setTranslation(SFVector2 sFVector2) {
        this.Translation = sFVector2;
        this.ChangeFlags |= 0x80;
    }

    public boolean isUseClipping() {
        return this.UseClipping;
    }

    public void setUseClipping(boolean bl) {
        this.UseClipping = bl;
        this.ChangeFlags |= 0x400;
    }

    public boolean isUseRotation() {
        return this.UseRotation;
    }

    public void setUseRotation(boolean bl) {
        this.UseRotation = bl;
        this.ChangeFlags |= 0x10;
    }

    public boolean isUseScaling() {
        return this.UseScaling;
    }

    public void setUseScaling(boolean bl) {
        this.UseScaling = bl;
        this.ChangeFlags |= 4;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl) {
        this.Visible = bl;
        this.ChangeFlags |= 0x200;
    }

    public float getZ() {
        return this.Z;
    }

    public void setZ(float f) {
        this.Z = f;
        this.ChangeFlags |= 0x2000;
    }
}

