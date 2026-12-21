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
    private eep TextRequest = null;
    private ieg FontRequest = null;
    private SFGUID FontGUID = null;
    private SFGUID TextGUID = null;
    private int TextChangeFlags = 0;

    SFSpecialEffect2DTextAtom() {
        this.AtomClassType = 27;
        assert (SpecialEffectMessageDelegator != null);
        this.TextRequest = (eep)SpecialEffectMessageDelegator.ef(257);
        this.FontRequest = (ieg)SpecialEffectMessageDelegator.ef(261);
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
        this.TextRequest.gG(this.TextChangeFlags);
        this.MessageDelegator.a(this.TextRequest);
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
        this.FontGUID = this.MessageDelegator.DT();
        this.FontRequest.mP(false);
        this.FontRequest.ey(false);
        this.FontRequest.b(false);
        this.FontRequest.BM(1);
        this.FontRequest.c(this.FontGUID);
        this.FontRequest.i(this.getGUID());
        ieg ieg2 = (ieg)this.MessageDelegator.ef(261);
        ieg2.a(this.FontRequest);
        this.MessageDelegator.a(ieg2);
    }

    private void createText() {
        this.TextGUID = this.MessageDelegator.DT();
        this.TextRequest.mP(false);
        this.TextRequest.ey(false);
        this.TextRequest.b(false);
        this.TextRequest.cw(this.FontGUID);
        this.TextRequest.c(this.TextGUID);
        this.TextRequest.i(this.getGUID());
        this.TextRequest.gG(1);
        eep eep2 = (eep)this.MessageDelegator.ef(257);
        eep2.a(this.TextRequest);
        this.MessageDelegator.a(eep2);
    }

    private void removeFont() {
        if (this.FontGUID == null) {
            return;
        }
        this.remove2DObject(this.FontGUID);
        this.FontGUID = null;
    }

    private void remove2DObject(SFGUID sFGUID) {
        aba aba2 = (aba)this.MessageDelegator.ef(260);
        aba2.c(sFGUID);
        aba2.i(this.getGUID());
        aba2.ey(false);
        aba2.mP(false);
        aba2.cQ(1);
        this.MessageDelegator.a(aba2);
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

    public void setFontSize(int n2) {
        this.FontRequest.setFontSize(n2);
    }

    public int getFontWeight() {
        return this.FontRequest.getFontWeight();
    }

    public void setFontWeight(int n2) {
        this.FontRequest.setFontWeight(n2);
    }

    public int getFontPitch() {
        return this.FontRequest.getFontPitch();
    }

    public void setFontPitch(int n2) {
        this.FontRequest.setFontPitch(n2);
    }

    public boolean isItalic() {
        return this.FontRequest.isItalic();
    }

    public void setItalic(boolean bl2) {
        this.FontRequest.setItalic(bl2);
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.TextRequest.setColor(sFColorRGBA);
        this.TextChangeFlags |= 8;
    }

    public void setText(String string) {
        this.TextRequest.setText(string);
        this.TextChangeFlags |= 2;
    }

    public void setDisplayMethod(int n2) {
        this.TextRequest.setDisplayMethod(n2);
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

    public void setPostClippingRectangleBottom(int n2) {
        this.TextRequest.setPostClippingRectangleBottom(n2);
        this.TextChangeFlags |= 0x200;
    }

    public void setPostClippingRectangleLeft(int n2) {
        this.TextRequest.setPostClippingRectangleLeft(n2);
        this.TextChangeFlags |= 0x200;
    }

    public void setPostClippingRectangleRight(int n2) {
        this.TextRequest.setPostClippingRectangleRight(n2);
        this.TextChangeFlags |= 0x200;
    }

    public void setPostClippingRectangleTop(int n2) {
        this.TextRequest.setPostClippingRectangleTop(n2);
        this.TextChangeFlags |= 0x200;
    }

    public void setUsePostClippingRectangle(boolean bl2) {
        this.TextRequest.setUsePostClippingRectangle(bl2);
        this.TextChangeFlags |= 0x200;
    }

    public void setZPos(float f2) {
        this.TextRequest.setZPos(f2);
    }
}

