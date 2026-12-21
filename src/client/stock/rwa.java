// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class rwa
implements seq {
    private final lft asin;
    private final int cshd;
    private final seo cshe;
    private hsf azkm;
    private final kyo cshf;
    private boolean cshg;
    private final ndk cshh = new rwb(this);
    private final ndk cshi = new rwc(this);
    final /* synthetic */ hwh cshj;

    rwa(hwh hwh2, lft lft2, int n, String[] stringArray) {
        this.cshj = hwh2;
        this.asin = lft2;
        this.cshd = n;
        this.cshe = stringArray != null ? new seo(hwh2.amkp, (kay)lft2, (seq)this, stringArray) : new seo(hwh2.amkp, (kay)lft2, (seq)this, true);
        this.cshf = new kyo(hwh2.amkp, null, SFPoint.ZERO, new SFSize(48, 14), hwh2.mqf().cwep, "");
        hwh2.aal(this.cshf);
        this.cshf.bew(true);
    }

    void xyy() {
        SFPoint sFPoint = this.asin.ovm();
        this.cshf.ahl(sFPoint.X + (this.asin.ovt() - 48) / 2, sFPoint.Y + this.asin.ovu() - 7 - 1);
    }

    void xyz() {
        double d = this.azkm == null ? 0.0 : this.azkm.mkt() - this.cshj.amkp.axkj.ryj();
        boolean bl = this.cshg && d > 0.0 && !this.asin.ovr();
        this.cshf.bew(!bl);
        if (!bl) {
            return;
        }
        int n = (int)Math.ceil(d);
        this.cshf.bdy(n >= 3600 ? String.format("%d:%02d:%02d", n / 3600, n / 60 % 60, n % 60) : String.format("%d:%02d", n / 60, n % 60));
    }

    private void byo(boolean bl) {
        if (bl == this.cshg) {
            return;
        }
        this.cshg = bl;
        this.cshj.amkp.axkj.rym().aaa(bl, this.cshi);
        this.xyz();
    }

    void xza() {
        hsf hsf2 = this.cshj.amkp.mfz().aofz.aag(hsa.cxo(this.cshd));
        if (hsf2 == this.azkm) {
            return;
        }
        if (this.azkm != null) {
            this.azkm.mih().aaa(false, this.cshh);
        }
        this.azkm = hsf2;
        if (this.azkm != null) {
            this.azkm.mih().aaa(true, this.cshh);
        }
        this.xzb();
    }

    void xzb() {
        if (this.azkm == null) {
            this.cshe.aat(-1.0, -1.0);
        } else {
            this.cshe.aat(this.azkm.mks(), this.azkm.mkt());
        }
    }

    void abg() {
        if (this.azkm != null) {
            this.azkm.mih().aaa(false, this.cshh);
            this.azkm = null;
        }
        this.cshe.abg();
        this.byo(false);
        this.asin.acd(SFColorRGBA.BRIGHT_WHITE);
    }

    @Override
    public void byp(boolean bl) {
        this.asin.acd(bl ? this.cshj.mqf().annr.ammw : SFColorRGBA.BRIGHT_WHITE);
        this.byo(bl);
    }
}

