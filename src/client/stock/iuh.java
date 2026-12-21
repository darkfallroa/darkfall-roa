// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class iuh
extends kun {
    private iuj chbp;
    private SFDimension chbq;
    private kub asco;
    private kvo ascp;
    private kvo ascq;
    private kvo ascr;
    private kay ascs;
    private kvo asct;
    private final ndk ascu = new iui(this);
    private nlg ahxs;
    private boolean Initialized;

    public iuh(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, iuj iuj2, float f, float f2, float f3, nlg nlg2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, iuj2, f, f2, f3, nlg2, SFDimension.HORIZONTAL);
    }

    public iuh(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, iuj iuj2, float f, float f2, float f3, nlg nlg2, SFDimension sFDimension) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, f, f2, f3);
        this.ahxs = nlg2;
        this.chbp = iuj2;
        this.chbq = sFDimension;
        this.vgj();
    }

    public void aaa(SFDimension sFDimension, iuj iuj2) {
        if (sFDimension == this.chbq && iuj2 == this.chbp) {
            return;
        }
        if (this.Initialized) {
            this.bal(false);
        }
        this.asco.ous();
        this.ascs.ous();
        this.chbq = sFDimension;
        this.chbp = iuj2;
        this.vgj();
        if (this.Initialized) {
            this.bal(true);
            this.dhg(this.vgl());
            this.lzv();
        }
    }

    private void vgj() {
        boolean bl = this.chbq == SFDimension.HORIZONTAL;
        this.asco = new kub(this.axfv, null, SFPoint.ZERO, new SFSize(this.ovt(), this.ovu()), bl ? new SFSize(3, 1) : new SFSize(1, 3), bl ? new SFPoint(1, 0) : new SFPoint(0, 1));
        this.aal(this.asco);
        this.ascp = new kvo(this.axfv, null, SFPoint.ZERO, null, this.chbp.ascw);
        this.ascp.abw(this.chbp.ascz);
        this.asco.aac(0, 0, this.ascp);
        this.ascq = new kvo(this.axfv, null, SFPoint.ZERO, new SFSize(0, this.ovu()), this.chbp.ascx);
        this.ascq.abw(this.chbp.ascz);
        this.asco.aac(bl ? 0 : 1, bl ? 1 : 0, this.ascq);
        this.ascr = new kvo(this.axfv, null, SFPoint.ZERO, null, this.chbp.ascy);
        this.ascr.abw(this.chbp.ascz);
        this.asco.aac(bl ? 0 : 2, bl ? 2 : 0, this.ascr);
        this.ascs = new kay(this.axfv, null, SFPoint.ZERO, new SFSize(0, this.ovu()));
        this.aal(this.ascs);
        this.asct = new kvo(this.axfv, null, SFPoint.ZERO, null, this.chbp.asda);
        this.asct.abw(this.chbp.asdb);
        this.ascs.aal(this.asct);
        this.vgm();
        this.lzv();
    }

    public SFDimension vgk() {
        return this.chbq;
    }

    int vgl() {
        return this.chbq == SFDimension.HORIZONTAL ? this.ascq.ovl().W : this.ascq.ovl().H;
    }

    private int aao(nkh nkh2) {
        return this.chbq == SFDimension.HORIZONTAL ? nkh2.btxx.W : nkh2.btxx.H;
    }

    private void vgm() {
        int n = this.aao(this.chbp.ascw);
        int n2 = this.aao(this.chbp.ascy);
        int n3 = this.ovt();
        int n4 = this.ovu();
        this.asco.aai(new SFRectangle(0, 0, n3, n4));
        if (this.chbq == SFDimension.HORIZONTAL) {
            this.asco.aac(SFDimension.HORIZONTAL, 0, n);
            this.asco.aac(SFDimension.HORIZONTAL, 1, Math.max(0, n3 - (n + n2)));
            this.asco.aac(SFDimension.HORIZONTAL, 2, n2);
            this.asco.aac(SFDimension.VERTICAL, 0, n4);
        } else {
            this.asco.aac(SFDimension.VERTICAL, 0, n);
            this.asco.aac(SFDimension.VERTICAL, 1, Math.max(0, n4 - (n + n2)));
            this.asco.aac(SFDimension.VERTICAL, 2, n2);
            this.asco.aac(SFDimension.HORIZONTAL, 0, n3);
        }
        this.dhg(this.vgl());
    }

    public void aaf(nlg nlg2) {
        this.ahxs = nlg2;
    }

    @Override
    public void cnd() {
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.vgm();
        this.lzv();
    }

    @Override
    public void cne() {
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.vgm();
        this.lzv();
    }

    @Override
    public void lzu() {
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        nlg nlg2 = nfb.brca.aad(new nme((float)this.pnu()), new nme((float)this.pnt()), this.ahxs);
        linkedList.add(new kdu(this.lyt().axba, nlg2.fjh()));
        this.axfv.aaa(null, linkedList);
    }

    @Override
    protected void lzv() {
        if (this.ascs == null) {
            return;
        }
        int n = this.pod();
        if (this.chbq == SFDimension.HORIZONTAL) {
            this.ascs.aai(new SFRectangle(this.ascp.ovt(), 0, n, this.ovu()));
            this.asct.aai(new SFRectangle(0, 0, this.ascq.ovl().W, this.ovu()));
        } else {
            int n2 = this.vgl();
            int n3 = Math.max(0, n2 - n);
            int n4 = this.aao(this.chbp.ascw);
            this.ascs.aai(new SFRectangle(0, n4 + n3, this.ovt(), n));
            this.asct.aai(new SFRectangle(0, -n3, this.ovt(), n2));
        }
    }

    public SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    public SFGuiManagerDarkfall lyu() {
        return this.lyt().mfz();
    }

    private void bal(boolean bl) {
        this.ascq.ouz().aaa(bl, this.ascu);
    }

    static /* synthetic */ boolean aaa(iuh iuh2, int n) {
        return iuh2.dhg(n);
    }
}

