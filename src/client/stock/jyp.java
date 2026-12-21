// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

abstract class jyp
extends hpd
implements jru {
    protected SFGuiDarkfall anzq;
    protected hus awfn;
    protected lev awfo;
    protected laz awfp;
    protected SFSize asmi;
    protected SFPoint asmr;
    protected String awfq;
    protected boolean awfr;
    private final ndk awfs = new jyq(this);
    private ndk awft = new jyr(this);
    private ndk awfu = new jys(this);

    public jyp(SFGuiDarkfall sFGuiDarkfall, String string, String string2, int n, lml lml2, SFSize sFSize, SFPoint sFPoint) {
        this(sFGuiDarkfall, string, string2, n, lml2, sFSize, sFPoint, true);
    }

    public jyp(SFGuiDarkfall sFGuiDarkfall, String string, String string2, int n, lml lml2, SFSize sFSize, SFPoint sFPoint, boolean bl) {
        super(sFGuiDarkfall, string, string2, n, lml2);
        this.anzq = sFGuiDarkfall;
        this.asmi = sFSize;
        this.asmr = sFPoint;
        this.awfq = string;
        this.awfr = bl;
    }

    @Override
    protected hus mfr() {
        this.awfn = new hus(this.anzq, null, this.asmr, this.asmi, this.awfr ? this.anzq.anpi : this.anzq.anoz, new hvc(new nmc("Bindstone Management")), new kec(this.awfs), new hvd(false), new hva(this.cxe(256)));
        SFSize sFSize = this.asmi.aav(this.anzq.anoz.aorp.axdw.axud.piq());
        this.awfo = new lev((kbr)this.anzq, this.awfq, SFPoint.ZERO, new SFSize(sFSize.W - 10, sFSize.H), this.anzq.axad);
        this.awfp = new laz(this.anzq, this.awfq, new SFPoint(1, 1), this.awfo.ovl().dye(10), this.anzq.axac);
        this.awfo.pvk().ouf().aaa(this.awfp);
        this.awfn.aaz(this.awfo);
        return this.awfn;
    }

    @Override
    protected void bax(boolean bl) {
        if (bl) {
            super.bax(true);
            this.ora();
            this.beu(true);
        } else {
            this.beu(false);
            super.bax(false);
        }
    }

    void lzw() {
        if (this.cxe(1024)) {
            int n = this.awfo.pvk().aad(SFDimension.VERTICAL) ? 30 : 10;
            this.awfp.ddw(this.awfn.pcu().ovt() - n);
        }
    }

    public void aag(SFComponent sFComponent) {
        this.awfo.aal(sFComponent);
    }

    public void aah(SFComponent sFComponent) {
        this.awfp.aal(sFComponent);
        sFComponent.ouz().aaa(true, this.awfu);
        this.oss();
    }

    void oss() {
        int n = 0;
        int n2 = 0;
        for (SFComponent sFComponent : this.awfp.oxp()) {
            if (sFComponent == this.awfp.psi()) continue;
            int n3 = sFComponent.ovo() + sFComponent.ovu();
            int n4 = sFComponent.ovn() + sFComponent.ovt();
            if (n < n3) {
                n = n3;
            }
            if (n2 >= n4) continue;
            n2 = n4;
        }
        this.awfp.ddx(n);
        if (!this.cxe(1024)) {
            this.awfp.ddw(n2);
        }
    }

    public laz ost() {
        return this.awfp;
    }

    protected void beu(boolean bl) {
        if (this.awfr) {
            this.awfn.ouz().aaa(bl, this.awft);
        }
        if (!bl) {
            for (SFComponent sFComponent : this.awfp.oxp()) {
                sFComponent.ouz().aaa(false, this.awfu);
            }
        }
    }
}

