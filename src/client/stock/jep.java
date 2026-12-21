// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jep
extends jgg {
    protected hry atnp;
    protected lft atnq;
    private kvo atnr;
    private jeu atns;
    protected boolean atnt = false;
    private boolean atnu = false;

    public jep(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hry hry2, jeu jeu2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.atnp = hry2;
        this.atns = jeu2;
        jeq jeq2 = new jeq(this);
        this.atnq = new lft((kbr)sFGuiDarkfall, null, new SFPoint(0, 8), new SFSize(16, 16), SFControlButton$Mode.Click, this.nvk().awyr, this.nvk().awtk.awsf);
        this.aal(this.atnq);
        this.atnq.pti().aaa(true, jeq2);
        this.atnr = new kvo((kbr)this.amkp, null, new SFPoint(20, 0), new SFSize(280, 32), new nkh(64, 32, "gui/button/row/middle.dds", true, true));
        this.aal(this.atnr);
        SFComponentText sFComponentText = new SFComponentText(this.amkp, null, new SFPoint(this.atnr.ovn() + 10, 8), new SFSize(270, 20), sFGuiDarkfall.awtt, hry2.miq().fjh());
        this.aal(sFComponentText);
    }

    public void mxr() {
        boolean bl = this.atnu = !this.atnu;
        if (this.atnu) {
            this.atnq.aaa(this.nvk().awtk.awsg);
        } else {
            this.atnq.aaa(this.nvk().awtk.awsf);
        }
        this.atns.aaa(this, this.atnu);
    }

    @Override
    public void lzu() {
        super.lzu();
    }

    @Override
    public void mug() {
        super.mug();
        if (!this.atnt) {
            this.atnr.abw(sjj.cwcm);
        }
    }

    @Override
    public void muh() {
        super.muh();
        if (!this.atnt) {
            this.atnr.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
        }
    }

    @Override
    public void lyq() {
        super.lyq();
        if (!this.atnq.own()) {
            this.mxr();
        }
    }

    public boolean bdm(boolean bl) {
        if (bl) {
            if (!this.atnt) {
                this.atnt = true;
                this.atnr.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
                return true;
            }
        } else if (this.atnt) {
            this.atnt = false;
            this.atnr.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
            return true;
        }
        return false;
    }

    protected void bdn(boolean bl) {
        this.atnq.bga(bl);
        if (bl) {
            this.atnq.aaa(this.nvk().awtk.awsg);
        } else if (this.atnu) {
            this.atnq.aaa(this.nvk().awtk.awsg);
        } else {
            this.atnq.aaa(this.nvk().awtk.awsf);
        }
    }

    public String fsk() {
        return this.atnp.miq().fjh();
    }

    public String nue() {
        return this.atnp.mip();
    }
}

