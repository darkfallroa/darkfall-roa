// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kzy
extends kzw {
    public final kvo bazh;
    private final kvo bazi;

    public kzy(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kzx kzx2, kyz kyz2) {
        super(kbr2, string, sFPoint, sFSize, kzx2, kyz2);
        this.bazh = new kvo(kbr2, string, SFPoint.ZERO, sFSize, nkh.btxu);
        this.aal(this.bazh);
        this.bazi = new kvo(kbr2, string, SFPoint.ZERO, new SFSize(sFSize.H, sFSize.H), nkh.btxu);
        this.aal(this.bazi);
    }

    public final void aaj(nkh nkh2) {
        this.bazi.aag(nkh2 == null ? nkh.btxu : nkh2);
    }

    @Override
    protected void prt() {
        this.pru();
    }

    @Override
    public void lzw() {
        this.pru();
    }

    private void pru() {
        int n = this.prs();
        this.bazh.aaj(n, 0, this.ovt() - n, this.ovu());
        int n2 = 2;
        int n3 = this.ovu() - n2 * 2;
        if (n3 < 1) {
            n3 = this.ovu();
        }
        int n4 = n - n3 - n2;
        int n5 = (this.ovu() - n3) / 2;
        this.bazi.aaj(n4, n5, n3, n3);
    }
}

