// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.util.SFGUIHitTestResult;
import spenefett.hid.gui.util.SFGUIHorizontalAlignment;
import spenefett.hid.gui.util.SFGUISpriteSizeMode;
import spenefett.hid.gui.util.SFGUIVerticalAlignment;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;

public class jeb
extends ify {
    private gcp jwQ;
    private String Texture;
    private SFGUIVerticalAlignment jwR = SFGUIVerticalAlignment.VERTICAL_TOP;
    private SFGUIHorizontalAlignment jwS = SFGUIHorizontalAlignment.HORIZONTAL_LEFT;
    private SFGUISpriteSizeMode jwT = SFGUISpriteSizeMode.AUTOSIZE;
    private SFVector2 auR = new SFVector2(1.0f, 1.0f);
    private int deK;
    private float jwU = 0.0f;
    private float jwV = 0.0f;
    private float jwW = 0.0f;
    private float jwX = 0.0f;

    public jeb() {
        this.jwQ = new gcp();
    }

    public final void setTexture(String string) {
        if (string == null) {
            dkh.c(5, "SFGUIComponentSprite", "setTexture(): Can't set a null texture");
            assert (false);
            return;
        }
        if (this.Texture != null && this.Texture.equalsIgnoreCase(string)) {
            return;
        }
        this.Texture = string;
        this.jwQ.a(this.LO.hIc.et(this.Texture));
        this.bOP();
    }

    public final String getTexture() {
        return this.Texture;
    }

    @Override
    public void BX(int n2) {
        super.BX(n2);
    }

    @Override
    public void BY(int n2) {
        super.BY(n2);
    }

    @Override
    protected void UK() {
        super.UK();
        this.bOP();
    }

    @Override
    protected void UJ() {
        super.UJ();
        this.bOP();
    }

    @Override
    protected void UL() {
        super.UL();
        this.bOP();
    }

    @Override
    protected void UM() {
        super.UM();
        this.bOP();
    }

    private final void bOP() {
        if (this.jwQ.baI().getState() == 0) {
            this.LO.a(this, true);
            return;
        }
        if (!this.bDh()) {
            if (this.jwQ.isCreated()) {
                this.jwQ.remove();
            }
            return;
        }
        if (!this.jwQ.isCreated()) {
            this.jwQ.create();
        }
        boolean bl2 = false;
        this.jwU = 1.0f;
        this.jwV = 1.0f;
        float f2 = this.bCS();
        float f3 = this.bCT();
        float f4 = this.jwQ.baI().bjq() - this.jwQ.baI().bjp();
        float f5 = this.jwQ.baI().bjo() - this.jwQ.baI().bjn();
        switch (this.jwT) {
            case NONE: {
                break;
            }
            case AUTOSIZE: {
                f2 = f4;
                f3 = f5;
                break;
            }
            case FIXED_SCALE: {
                bl2 = true;
                this.jwU = this.auR.x;
                this.jwV = this.auR.y;
                break;
            }
            case STRETCH: {
                bl2 = true;
                this.jwU = f2 / f4;
                this.jwV = f3 / f5;
                break;
            }
            case STRETCH_KEEP_RATIO: {
                bl2 = true;
                this.jwU = f2 / f4;
                this.jwU = this.jwV = Math.min(f3 / f5, this.jwU);
            }
        }
        if (!koz.C(f2, this.bCS(), fmw.csL) || !koz.C(f3, this.bCT(), fmw.csL)) {
            this.setSize(f2, f3);
            return;
        }
        float f6 = -this.jwQ.baI().bjp();
        float f7 = -this.jwQ.baI().bjn();
        this.jwQ.setUseScaling(bl2);
        if (bl2) {
            this.jwQ.d(this.jwU, this.jwV);
            f4 *= this.jwU;
            f5 *= this.jwV;
            f6 *= this.jwU;
            f7 *= this.jwV;
        }
        this.jwW = 0.0f;
        this.jwX = 0.0f;
        switch (this.jwS) {
            case HORIZONTAL_LEFT: {
                this.jwW = 0.0f;
                break;
            }
            case HORIZONTAL_CENTRE: {
                this.jwW = (this.bCS() - f4) / 2.0f;
                break;
            }
            case HORIZONTAL_RIGHT: {
                this.jwW = this.bCS() - f4;
            }
        }
        switch (this.jwR) {
            case VERTICAL_TOP: {
                this.jwX = 0.0f;
                break;
            }
            case VERTICAL_CENTRE: {
                this.jwX = (this.bCT() - f5) / 2.0f;
                break;
            }
            case VERTICAL_BOTTOM: {
                this.jwX = this.bCT() - f5;
            }
        }
        this.jwW += f6;
        this.jwX += f7;
        float f8 = this.jwW + f4;
        float f9 = this.jwX + f5;
        this.jwQ.e(this.bCW() + Math.round(this.jwW), this.bCX() + Math.round(this.jwX), Math.round(f8 - this.jwW), Math.round(f9 - this.jwX));
        switch (this.bDa()) {
            case CLIP_NONE: {
                this.jwQ.setUseClipping(false);
                break;
            }
            case CLIP_PARENT_ALL: 
            case CLIP_PARENT_CLIENT: {
                int n2 = this.bDd();
                int n3 = this.bDe();
                int n4 = this.bDf();
                int n5 = this.bDg();
                this.jwQ.setUseClipping(true);
                this.jwQ.d(n2, n3, n4 - n2, n5 - n3);
            }
        }
        this.jwQ.b(this.bDl(), this.bDm(), this.bDn(), this.bDk());
        this.jwQ.setVisible(true);
    }

    @Override
    public void tick(SFGameTime sFGameTime) {
        this.bOP();
    }

    @Override
    public SFGUIHitTestResult j(float f2, float f3) {
        SFGUIHitTestResult sFGUIHitTestResult = super.j(f2, f3);
        if (sFGUIHitTestResult != SFGUIHitTestResult.HT_CLIENT) {
            return sFGUIHitTestResult;
        }
        if (this.Texture == null || !this.jwQ.isCreated()) {
            return sFGUIHitTestResult;
        }
        f2 -= this.jwW;
        f3 -= this.jwX;
        if (this.jwQ.baI().bl(Math.round(f2 /= this.jwU), Math.round(f3 /= this.jwV))) {
            return SFGUIHitTestResult.HT_CLIENT;
        }
        return SFGUIHitTestResult.HT_NONE;
    }

    public final SFGUIVerticalAlignment bOQ() {
        return this.jwR;
    }

    public final void a(SFGUIVerticalAlignment sFGUIVerticalAlignment) {
        if (this.jwR == sFGUIVerticalAlignment) {
            return;
        }
        this.jwR = sFGUIVerticalAlignment;
        this.bOP();
    }

    public final SFGUIHorizontalAlignment bOR() {
        return this.jwS;
    }

    public final void a(SFGUIHorizontalAlignment sFGUIHorizontalAlignment) {
        if (this.jwS == sFGUIHorizontalAlignment) {
            return;
        }
        this.jwS = sFGUIHorizontalAlignment;
        this.bOP();
    }

    public final float bOS() {
        return this.auR.x;
    }

    public final float bOT() {
        return this.auR.y;
    }

    public final void d(float f2, float f3) {
        if (koz.C(f2, this.auR.x, fmw.ghO) && koz.C(f3, this.auR.y, fmw.ghO)) {
            return;
        }
        this.auR.x = f2;
        this.auR.y = f3;
        this.bOP();
    }

    public final SFGUISpriteSizeMode bOU() {
        return this.jwT;
    }

    public final void a(SFGUISpriteSizeMode sFGUISpriteSizeMode) {
        if (this.jwT == sFGUISpriteSizeMode) {
            return;
        }
        this.jwT = sFGUISpriteSizeMode;
        this.bOP();
    }

    @Override
    public int iO(int n2) {
        this.deK = n2++;
        if (this.jwQ != null) {
            this.jwQ.kk(this.deK);
        }
        return n2;
    }
}

