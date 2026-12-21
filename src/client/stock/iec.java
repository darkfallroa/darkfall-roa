// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;

public class iec
extends kuh {
    private SFGuiDarkfall pxr = null;
    private jms apug = null;
    private kvo aoyk = null;
    private kyv apuv = null;
    private kyv apuw = null;
    private kyv apux = null;

    public iec(SFGuiDarkfall sFGuiDarkfall, jms jms2) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, sFGuiDarkfall.annr.anab.btxx, sFGuiDarkfall.anqp);
        this.pxr = sFGuiDarkfall;
        this.apug = jms2;
        this.apuv = new kyv(this.pxr, null, this.pxr.annr.anbh.getLocation(), this.pxr.annr.anbh.getSize(), this.pxr.awxv, "", new String[]{"The current score achieved by your clan", "Damage the holding's bind-stone to improve your clan's score"}, this.pxr.axbv);
        this.apuw = new kyv(this.pxr, null, this.pxr.annr.anbi.getLocation(), this.pxr.annr.anbi.getSize(), this.pxr.awxw, "", "The current score of the clan that is currently winning the challenge", this.pxr.axbv);
        this.apux = new kyv(this.pxr, null, this.pxr.annr.anbj.getLocation(), this.pxr.annr.anbj.getSize(), this.pxr.awxx, "", "The name of the clan that is currently winning the challenge", this.pxr.axbv);
    }

    private void mxo() {
        if (this.oxp().contains(this.aoyk)) {
            this.aoyk.ous();
        }
        if (this.oxp().contains(this.apuv)) {
            this.apuv.ous();
        }
        if (this.oxp().contains(this.apuw)) {
            this.apuw.ous();
        }
        if (this.oxp().contains(this.apux)) {
            this.apux.ous();
        }
    }

    private void mxp() {
        this.mxo();
        this.aoyk = new kvo((kbr)this.pxr, null, SFPoint.ZERO, this.ovl(), this.pxr.annr.anab);
        this.aal(this.aoyk);
        this.apuv.bdx(Integer.toString(this.apug.ogt()));
        this.apuw.bdx(Integer.toString(this.apug.ogu()));
        this.apux.bdx(this.apug.ogv());
        this.aal(this.apuv);
        this.aal(this.apuw);
        if (this.apug.ogu() > 0) {
            this.aal(this.apux);
        }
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

