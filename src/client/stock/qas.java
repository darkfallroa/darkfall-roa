// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class qas {
    final SFGuiManagerDarkfall cctt;
    private final njj cctu;
    final nfr cctv = new nfr();
    qac cctw = null;
    private final ndf cctx = new qat(this);

    public qas(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2) {
        this.cctt = sFGuiManagerDarkfall;
        this.cctu = njj2;
        this.cctu.btpz.aab(true, qac.class, this.cctx);
    }

    public void dispose() {
        this.cctu.btpz.aab(false, qac.class, this.cctx);
    }

    public qac umi() {
        return this.cctw;
    }

    public nfr umj() {
        return this.cctv;
    }

    public void efh(int n) {
        if (this.cctw == null) {
            return;
        }
        pzq pzq2 = (pzq)this.cctu.btqa.atl(18760);
        pzq2.aal(this.cctt.bcan);
        pzq2.bfa(this.cctw.ccqs);
        pzq2.dbz = this.cctw.dbz;
        pzq2.ccqh = n;
        this.cctu.btqb.aah(pzq2);
    }
}

