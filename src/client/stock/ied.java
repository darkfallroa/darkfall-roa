// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;

public class ied
extends kuh {
    private SFGuiDarkfall pxr = null;
    private jms apug = null;
    private kvo aoyk = null;
    private iug apuy = null;

    public ied(SFGuiDarkfall sFGuiDarkfall, jms jms2) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, sFGuiDarkfall.annr.anah.btxx, sFGuiDarkfall.anqp);
        this.pxr = sFGuiDarkfall;
        this.apug = jms2;
        this.apuy = new iug(this.pxr, null, this.pxr.annr.anbk.getLocation(), this.pxr.annr.anbk.getSize(), this.apug.ogz(), this.apug.oha() > 0.0f ? this.apug.oha() : 0.0f, this.pxr.axbv);
    }

    private void mxo() {
        if (this.oxp().contains(this.aoyk)) {
            this.aoyk.ous();
        }
        if (this.oxp().contains(this.apuy)) {
            this.apuy.ous();
        }
    }

    private void mxp() {
        this.mxo();
        this.aoyk = new kvo((kbr)this.pxr, null, SFPoint.ZERO, this.ovl(), this.pxr.annr.anah);
        this.aal(this.aoyk);
        this.apuy.ahn(this.apug.oha() > 0.0f ? this.apug.oha() : 0.0f);
        this.aal(this.apuy);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.mxp();
    }

    @Override
    public void cne() {
        this.mxo();
        super.cne();
    }
}

