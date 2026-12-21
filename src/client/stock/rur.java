// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.IPersistable;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class rur {
    private final boolean croo;
    private hus avxt;
    private SFComponent crop;
    SFComponent croq;
    private SFComponentText cror;
    ldp cros;
    SFComponentText crot;
    private lez crou;
    private int crov = -1;
    final /* synthetic */ qpr crow;

    rur(qpr qpr2, boolean bl) {
        this.crow = qpr2;
        this.croo = bl;
    }

    private nlg xvi() {
        return this.croo ? nfb.cxmd : nfb.cxmc;
    }

    private SFSize xvj() {
        return this.croo ? this.crow.cgzp.anux.yci() : this.crow.cgzp.anux.ycf();
    }

    private SFPoint xvk() {
        return this.croo ? this.crow.cgzp.anux.ych() : this.crow.cgzp.anux.yca();
    }

    int xvl() {
        return this.croo ? this.crow.cgzp.cgyh.crpo : this.crow.cgzp.cgyh.crph;
    }

    private int xvm() {
        return this.croo ? this.crow.cgzp.cgyh.crpj : this.crow.cgzp.cgyh.croz;
    }

    private int xvn() {
        return this.croo ? this.crow.cgzp.cgyh.crpk : this.crow.cgzp.cgyh.crpa;
    }

    private int xvo() {
        return this.croo ? this.crow.cgzp.cgyh.crpl : this.crow.cgzp.cgyh.crpb;
    }

    private int xvp() {
        return this.croo ? this.crow.cgzp.cgyh.crpm : this.crow.cgzp.cgyh.crpc;
    }

    private int xvq() {
        if (this.croo) {
            return 0;
        }
        return lez.aaa((kbr)this.crow.cgzp, (lfa)this.crow.cgzp.awys, (String)nfb.cxme.fjh()).H + 6;
    }

    void eqi(int n) {
        if (this.croo) {
            this.crow.cgzp.cgyh.crpo = n;
        } else {
            this.crow.cgzp.cgyh.crph = n;
        }
    }

    private void aac(int n, int n2, SFSize sFSize) {
        if (this.croo) {
            this.crow.cgzp.cgyh.crpj = n;
            this.crow.cgzp.cgyh.crpk = n2;
            this.crow.cgzp.cgyh.crpl = sFSize.W;
            this.crow.cgzp.cgyh.crpm = sFSize.H;
        } else {
            this.crow.cgzp.cgyh.croz = n;
            this.crow.cgzp.cgyh.crpa = n2;
            this.crow.cgzp.cgyh.crpb = sFSize.W;
            this.crow.cgzp.cgyh.crpc = sFSize.H;
        }
    }

    void xvr() {
        if (this.croo) {
            this.crow.cgzp.anux.ycj();
        } else {
            this.crow.cgzp.anux.ycg();
        }
    }

    private void xvs() {
        if (this.croo) {
            this.crow.cgzp.anux.abu(this.avxt != null ? this.avxt : this.crow.crnu.avxt);
        } else {
            this.crow.cgzp.anux.abt(this.avxt);
        }
    }

    void xvt() {
        if (this.avxt != null || this.crow.cgzp.anux == null) {
            return;
        }
        SFSize sFSize = this.xvj();
        kuh kuh2 = new kuh(this.crow.cgzp, null, SFPoint.ZERO, sFSize, this.crow.cgzp.axar);
        this.cror = new SFComponentText(this.crow.cgzp, null, SFPoint.ZERO, sFSize, new kxa(this.crow.cgzp.awtk.awin, sjj.cwce, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.BOTTOM), "");
        kuh2.aal(this.cror);
        this.abi(sFSize);
        int n = this.xvq();
        kuh kuh3 = kuh2;
        kuh kuh4 = null;
        if (n > 0) {
            kuh4 = new kuh(this.crow.cgzp, null, SFPoint.ZERO, sFSize.aau(new SFSize(0, n)), this.crow.cgzp.axar);
            kuh2.ahl(0, n);
            kuh4.aal(kuh2);
            kuh3 = kuh4;
        }
        hvf hvf2 = this.crow.cgzp.anpi;
        SFSize sFSize2 = hvf2.aorp.axdw.axud.piq();
        SFSize sFSize3 = kuh3.ovl().aau(sFSize2);
        SFPoint sFPoint = this.xvk();
        SFPoint sFPoint2 = new SFPoint(sFPoint.X + this.xvm() - sFSize3.W / 2, sFPoint.Y + this.xvn() - hvf2.aorp.axdw.axud.pin() - n);
        this.avxt = new hus(this.crow.cgzp, null, sFPoint2, sFSize3, hvf2, new ked(new SFSize(54, 54 + n).aau(sFSize2), new SFSize(1600, 1000 + n).aau(sFSize2)), new hvc(this.xvi()));
        this.avxt.aaz(kuh3);
        this.avxt.byi(true);
        this.crow.cgzp.anux.aal(this.avxt);
        this.crop = kuh3;
        this.croq = kuh2;
        this.crot = new SFComponentText(this.crow.cgzp, null, SFPoint.ZERO, new SFSize(40, 16), new kxa(this.crow.cgzp.awtk.awin, sjj.cwce, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE), this.xvl() + "%");
        this.cros = new ldp(this.crow.cgzp, null, SFPoint.ZERO, new SFSize(110, 16), this.crow.cgzp.axca, 70.0, 150.0, false, this.xvl(), 5.0, new rus(this));
        this.avxt.aal(this.cros);
        this.avxt.aal(this.crot);
        if (kuh4 != null) {
            String string = nfb.cxme.fjh();
            SFSize sFSize4 = lez.aaa(this.crow.cgzp, this.crow.cgzp.awys, string);
            this.crou = new lez((kbr)this.crow.cgzp, null, new SFPoint(3, (n - sFSize4.H) / 2), sFSize4, this.crow.cgzp.awys, string);
            this.crou.pti().aaa(true, new rut(this));
            kuh4.aal(this.crou);
            this.crov = -1;
            this.xvu();
            this.xvv();
        }
        this.xvw();
    }

    void xvu() {
        if (this.crou != null) {
            this.crou.bgn(this.crow.cgzp.cgyh.crpi);
        }
    }

    private void xvv() {
        String string;
        if (this.crou == null || this.crop == null || this.crop.ovt() == this.crov) {
            return;
        }
        this.crov = this.crop.ovt();
        int n = this.crov - 6;
        String string2 = string = nfb.cxme.fjh();
        SFSize sFSize = lez.aaa(this.crow.cgzp, this.crow.cgzp.awys, string2);
        for (int i = string.length() - 1; sFSize.W > n && i >= 0; --i) {
            string2 = i > 0 ? string.substring(0, i).trim() + "..." : "";
            sFSize = lez.aaa(this.crow.cgzp, this.crow.cgzp.awys, string2);
        }
        this.crou.setText(string2);
        this.crou.aak(new SFSize(Math.min(sFSize.W, Math.max(this.crow.cgzp.awys.bbse.btyc.W, n)), this.crou.ovu()));
    }

    private void xvw() {
        if (this.cros == null || this.avxt == null || this.crop == null) {
            return;
        }
        this.xvv();
        int n = this.crop.ovo();
        int n2 = Math.max(0, (n - 16) / 2);
        int n3 = this.crop.ovn() + this.crop.ovt() - 2;
        int n4 = n3 - 40;
        int n5 = this.avxt.xyd() + 10;
        int n6 = 110;
        boolean bl = n4 - 6 - n5 >= n6;
        this.cros.bew(!bl);
        this.crot.bew(!bl);
        if (!bl) {
            return;
        }
        this.cros.ahl(n4 - 6 - n6, n2);
        this.crot.ahl(n4, n2);
        this.cros.ovx();
        this.crot.ovx();
    }

    void byd(boolean bl) {
        if (bl && this.crow.cgzp.anux != null) {
            if (this.croo) {
                this.crow.cgzp.anux.abu(null);
            } else {
                this.crow.cgzp.anux.abt(null);
            }
        }
        if (this.avxt != null) {
            this.avxt.ous();
        }
        this.avxt = null;
        this.crop = null;
        this.croq = null;
        this.cror = null;
        this.cros = null;
        this.crot = null;
        this.crou = null;
        this.crov = -1;
    }

    void abi(SFSize sFSize) {
        if (this.cror == null) {
            return;
        }
        this.cror.aak(sFSize);
        this.cror.bdx(this.xvi().fjh() + "  " + iuv.aad(this.crow.cgzp, sFSize.W, this.xvl()) + " x " + iuv.aae(this.crow.cgzp, sFSize.H, this.xvl()));
    }

    void tick() {
        IPersistable iPersistable;
        if (this.crow.cgzp.anux == null) {
            return;
        }
        if (this.croq == null) {
            if (this.croo && this.crow.crnu.avxt != null) {
                this.xvs();
            }
            return;
        }
        this.crow.aac(this.avxt);
        this.xvs();
        if (this.crop != this.croq && !((SFSize)(iPersistable = new SFSize(this.crop.ovt(), this.crop.ovu() - this.croq.ovo()))).aaw(this.croq.ovl())) {
            this.croq.aak((SFSize)iPersistable);
        }
        this.xvw();
        iPersistable = this.xvk();
        SFPoint sFPoint = this.croq.abj(SFPoint.ZERO);
        SFSize sFSize = this.croq.ovl();
        int n = sFPoint.X + sFSize.W / 2 - ((SFPoint)iPersistable).X;
        int n2 = sFPoint.Y - ((SFPoint)iPersistable).Y;
        if (n != this.xvm() || n2 != this.xvn() || sFSize.W != this.xvo() || sFSize.H != this.xvp()) {
            this.aac(n, n2, sFSize);
            this.abi(sFSize);
            this.xvr();
            this.crow.cgzp.xtv();
        }
    }
}

