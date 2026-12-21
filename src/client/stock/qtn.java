// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class qtn
extends koc {
    int aamw;
    final kvo cijz;
    final kvo cika;
    iqg ctzt;
    int ctzu;
    boolean ctzv;
    int ctzw;
    final /* synthetic */ qti cikb;

    qtn(qti qti2, SFGuiDarkfall sFGuiDarkfall, int n, SFPoint sFPoint, int n2) {
        this.cikb = qti2;
        super(sFGuiDarkfall, null, sFPoint, new SFSize(n2, n2), sFGuiDarkfall.awym);
        this.aamw = n;
        this.ctzw = n2;
        this.cijz = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n2, n2), sFGuiDarkfall.annr.awhl);
        this.aal(this.cijz);
        this.cijz.abw(qto.cimd);
        this.cika = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(3, 3), new SFSize(n2 - 6, n2 - 6), sFGuiDarkfall.annr.awhl);
        this.aal(this.cika);
    }

    void abc(int n, int n2, int n3, int n4) {
        this.aamw = n;
        this.bew(n <= 0);
        if (n <= 0) {
            return;
        }
        this.ctzw = n4;
        this.ahm(n4, n4);
        this.ahl(n2 + (88 - n4) / 2, n3 + (52 - n4) / 2);
        this.cijz.ahm(n4, n4);
        this.cika.ahm(n4 - 6, n4 - 6);
    }

    void abr(String string, boolean bl) {
        int n;
        int n2 = n = string == null || SFGamelogicInfo.sbz() == null ? 0 : SFGamelogicInfo.sbz().arm(string);
        if (n <= 0) {
            this.ygw();
            return;
        }
        hsa hsa2 = hsa.cxo(n);
        if (hsa2 == null) {
            this.ygw();
            return;
        }
        hsf hsf2 = this.cikb.lyu().aofz.aag(hsa2);
        if (this.ctzt != null && this.ctzu == n && this.ctzv == bl) {
            this.ygv();
            return;
        }
        this.ygw();
        this.ctzt = new sbm(this, (SFGuiDarkfall)this.axfv, null, new SFPoint(3, 3), hsa2, hsf2, true, true, bl);
        this.ctzu = n;
        this.ctzv = bl;
        this.aal(this.ctzt);
        this.ygv();
    }

    void ygu() {
        if (this.ctzt == null || this.cika == null || this.cika.pph() == null) {
            return;
        }
        this.ctzt.arik.aag(this.cika.pph());
    }

    private void ygv() {
        if (this.ctzt == null || this.ctzw <= 0) {
            return;
        }
        int n = this.ctzw - 6;
        this.ctzt.ahm(n, n);
        this.ctzt.ahl(3, 3);
        this.ctzt.arik.ahl(0, 0);
        if (this.cika != null && this.cika.pph() != null) {
            this.ctzt.arik.aag(this.cika.pph());
        }
        this.ctzt.arik.ahm(n, n);
    }

    private void ygw() {
        if (this.ctzt == null) {
            return;
        }
        if (this.ctzt.ouu()) {
            this.ctzt.ous();
        }
        this.ctzt = null;
        this.ctzu = 0;
        this.ctzv = false;
    }

    @Override
    public void mug() {
        super.mug();
        this.cikb.cijm = this.aamw;
        this.cikb.nco();
    }

    @Override
    public void muh() {
        super.muh();
        if (this.cikb.cijm == this.aamw) {
            this.cikb.cijm = 0;
            this.cikb.nco();
        }
    }
}

