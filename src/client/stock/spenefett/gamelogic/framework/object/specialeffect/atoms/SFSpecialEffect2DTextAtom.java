// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;

public class SFSpecialEffect2DTextAtom
extends SFSpecialEffectAtom {
    private mlw TextRequest = null;
    private mlo FontRequest = null;
    private SFGUID FontGUID = null;
    private SFGUID TextGUID = null;
    private int TextChangeFlags = 0;

    SFSpecialEffect2DTextAtom() {
        this.AtomClassType = 27;
        assert (SpecialEffectMessageDelegator != null);
        this.TextRequest = (mlw)SpecialEffectMessageDelegator.aae(257);
        this.FontRequest = (mlo)SpecialEffectMessageDelegator.aae(261);
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.Initialized) {
            this.updateText();
        }
    }

    private void updateText() {
        if (this.TextChangeFlags == 0) {
            return;
        }
        this.TextRequest.csy(this.TextChangeFlags);
        this.MessageDelegator.aaa(this.TextRequest);
        this.TextChangeFlags = 0;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.createFont();
            this.createText();
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        if (!this.CleanedUp) {
            super.cleanUp();
            if (this.Initialized) {
                this.removeFont();
                this.removeText();
            }
            this.CleanedUp = true;
        }
    }

    private void createFont() {
        this.FontGUID = this.MessageDelegator.kbu();
        this.FontRequest.avf(false);
        this.FontRequest.bjk(false);
        this.FontRequest.ayg(false);
        this.FontRequest.drx(1);
        this.FontRequest.ahm(this.FontGUID);
        this.FontRequest.blu(this.getGUID());
        mlo mlo2 = (mlo)this.MessageDelegator.aae(261);
        mlo2.aaa(this.FontRequest);
        this.MessageDelegator.aaa(mlo2);
    }

    private void createText() {
        this.TextGUID = this.MessageDelegator.kbu();
        this.TextRequest.avf(false);
        this.TextRequest.bjk(false);
        this.TextRequest.ayg(false);
        this.TextRequest.bas(this.FontGUID);
        this.TextRequest.ahm(this.TextGUID);
        this.TextRequest.blu(this.getGUID());
        this.TextRequest.csy(1);
        mlw mlw2 = (mlw)this.MessageDelegator.aae(257);
        mlw2.aab(this.TextRequest);
        this.MessageDelegator.aaa(mlw2);
    }

    private void removeFont() {
        if (this.FontGUID == null) {
            return;
        }
        this.remove2DObject(this.FontGUID);
        this.FontGUID = null;
    }

    private void remove2DObject(SFGUID sFGUID) {
        mlp mlp2 = (mlp)this.MessageDelegator.aae(260);
        mlp2.ahm(sFGUID);
        mlp2.blu(this.getGUID());
        mlp2.bjk(false);
        mlp2.avf(false);
        mlp2.drz(1);
        this.MessageDelegator.aaa(mlp2);
        this.MessageDelegator.bel(sFGUID);
    }

    private void removeText() {
        if (this.TextGUID == null) {
            return;
        }
        this.remove2DObject(this.TextGUID);
        this.TextGUID = null;
    }

    public String getTheFont() {
        return this.FontRequest.getTheFont();
    }

    public void setTheFont(String string) {
        this.FontRequest.setTheFont(string);
    }

    public int getFontSize() {
        return this.FontRequest.getFontSize();
    }

    public void setFontSize(int n) {
        this.FontRequest.setFontSize(n);
    }

    public int getFontWeight() {
        return this.FontRequest.getFontWeight();
    }

    public void setFontWeight(int n) {
        this.FontRequest.setFontWeight(n);
    }

    public int getFontPitch() {
        return this.FontRequest.getFontPitch();
    }

    public void setFontPitch(int n) {
        this.FontRequest.setFontPitch(n);
    }

    public boolean isItalic() {
        return this.FontRequest.isItalic();
    }

    public void setItalic(boolean bl) {
        this.FontRequest.setItalic(bl);
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.TextRequest.setColor(sFColorRGBA);
        this.TextChangeFlags |= 8;
    }

    public void setText(String string) {
        this.TextRequest.setText(string);
        this.TextChangeFlags |= 2;
    }

    public void setDisplayMethod(int n) {
        this.TextRequest.setDisplayMethod(n);
        this.TextChangeFlags |= 0x80;
    }

    public void setRectStop(SFVector2 sFVector2) {
        this.TextRequest.setRectStop(sFVector2);
        this.TextChangeFlags |= 0x100;
    }

    public void setPosition(SFVector2 sFVector2) {
        this.TextRequest.setPosition(sFVector2);
        this.TextChangeFlags |= 4;
    }

    public void setPostClippingRectangleBottom(int n) {
        this.TextRequest.setPostClippingRectangleBottom(n);
        this.TextChangeFlags |= 0x400;
    }

    public void setPostClippingRectangleLeft(int n) {
        this.TextRequest.setPostClippingRectangleLeft(n);
        this.TextChangeFlags |= 0x400;
    }

    public void setPostClippingRectangleRight(int n) {
        this.TextRequest.setPostClippingRectangleRight(n);
        this.TextChangeFlags |= 0x400;
    }

    public void setPostClippingRectangleTop(int n) {
        this.TextRequest.setPostClippingRectangleTop(n);
        this.TextChangeFlags |= 0x400;
    }

    public void setUsePostClippingRectangle(boolean bl) {
        this.TextRequest.setUsePostClippingRectangle(bl);
        this.TextChangeFlags |= 0x200;
    }

    public void setZPos(float f) {
        this.TextRequest.setZPos(f);
        this.TextChangeFlags |= 0x10;
    }
}

