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
        gsw gsw2 = (gsw)this.MessageDelegator.ef(259);
        gsw2.xu(1);
        gsw2.i(this.GUID);
        gsw2.c(this.GUID);
        gsw2.kL(this.isUseClipping());
        gsw2.n(this.getClipRectangle());
        gsw2.setColor(this.getColor());
        gsw2.mP(true);
        gsw2.mN(false);
        gsw2.setPosition(this.getTranslation());
        gsw2.ey(false);
        gsw2.setRotation(this.getRotation());
        gsw2.setRotationCenter(this.getRotationCenter());
        gsw2.setZPos(this.getZ());
        gsw2.setVisible(this.isVisible());
        gsw2.setScaling(this.getScaling());
        gsw2.setTextureName(this.getTextureName());
        gsw2.setUseRotation(this.isUseRotation());
        gsw2.setUseScaling(this.isUseScaling());
        this.MessageDelegator.a(gsw2);
        this.ChangeFlags = 0;
    }

    private void updateObject() {
        if (this.ChangeFlags == 0) {
            return;
        }
        assert (this.MessageDelegator != null);
        gsw gsw2 = (gsw)this.MessageDelegator.ef(259);
        gsw2.xu(this.ChangeFlags);
        gsw2.i(this.GUID);
        gsw2.c(this.GUID);
        gsw2.kL(this.isUseClipping());
        gsw2.n(this.getClipRectangle());
        gsw2.setColor(this.getColor());
        gsw2.mP(true);
        gsw2.mN(false);
        gsw2.setPosition(this.getTranslation());
        gsw2.ey(false);
        gsw2.setRotation(this.getRotation());
        gsw2.setRotationCenter(this.getRotationCenter());
        gsw2.setZPos(this.getZ());
        gsw2.setVisible(this.isVisible());
        gsw2.setScaling(this.getScaling());
        gsw2.setTextureName(this.getTextureName());
        gsw2.setUseRotation(this.isUseRotation());
        gsw2.setUseScaling(this.isUseScaling());
        this.MessageDelegator.a(gsw2);
        this.ChangeFlags = 0;
    }

    private void removeSprite() {
        gsw gsw2 = (gsw)this.MessageDelegator.ef(259);
        gsw2.xu(2);
        gsw2.i(this.GUID);
        gsw2.c(this.GUID);
        gsw2.mP(false);
        gsw2.mN(false);
        gsw2.ey(false);
        this.MessageDelegator.a(gsw2);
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

    public void setRotation(float f2) {
        this.Rotation = f2;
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

    public void setUseClipping(boolean bl2) {
        this.UseClipping = bl2;
        this.ChangeFlags |= 0x400;
    }

    public boolean isUseRotation() {
        return this.UseRotation;
    }

    public void setUseRotation(boolean bl2) {
        this.UseRotation = bl2;
        this.ChangeFlags |= 0x10;
    }

    public boolean isUseScaling() {
        return this.UseScaling;
    }

    public void setUseScaling(boolean bl2) {
        this.UseScaling = bl2;
        this.ChangeFlags |= 4;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl2) {
        this.Visible = bl2;
        this.ChangeFlags |= 0x200;
    }

    public float getZ() {
        return this.Z;
    }

    public void setZ(float f2) {
        this.Z = f2;
        this.ChangeFlags |= 0x2000;
    }
}

