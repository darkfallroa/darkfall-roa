// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class seo {
    private final SFGuiDarkfall cvbc;
    private final kay cvbd;
    private final seq cvbe;
    private final boolean cvbf;
    private final String[] cvbg;
    private static final int cvbh = 2;
    private final ndk cvbi = new sep(this);
    private kvo aoyh;
    private kvo[] cvbj;
    private int[] cvbk;
    private double gnu;
    private double ogo;

    public seo(SFGuiDarkfall sFGuiDarkfall, kay kay2, seq seq2) {
        this(sFGuiDarkfall, kay2, seq2, false);
    }

    public seo(SFGuiDarkfall sFGuiDarkfall, kay kay2, seq seq2, boolean bl) {
        this.cvbc = sFGuiDarkfall;
        this.cvbd = kay2;
        this.cvbe = seq2;
        this.cvbf = bl;
        this.cvbg = null;
    }

    public seo(SFGuiDarkfall sFGuiDarkfall, kay kay2, seq seq2, String[] stringArray) {
        this.cvbc = sFGuiDarkfall;
        this.cvbd = kay2;
        this.cvbe = seq2;
        this.cvbf = true;
        this.cvbg = stringArray;
    }

    public void aat(double d, double d2) {
        this.gnu = d;
        this.ogo = d2;
        this.imx();
    }

    public boolean isRunning() {
        return this.aoyh != null || this.cvbj != null;
    }

    public void abg() {
        if (!this.isRunning()) {
            return;
        }
        this.ykc();
        this.cvbc.axkj.rym().aaa(false, (ndm)this.cvbi);
    }

    void imx() {
        boolean bl;
        double d = this.cvbc.axkj.ryj();
        boolean bl2 = bl = this.gnu < this.ogo && d <= this.ogo;
        if (bl != this.isRunning()) {
            if (bl) {
                this.ykb();
            } else {
                this.ykc();
            }
            this.cvbc.axkj.rym().aaa(bl, (ndm)this.cvbi);
            if (this.cvbe != null) {
                this.cvbe.byp(bl);
            }
        }
        if (!this.isRunning()) {
            return;
        }
        double d2 = this.cvbd.ovu();
        double d3 = Math.max(0.0, d2 * (d - this.gnu) / (this.ogo - this.gnu));
        if (this.aoyh != null) {
            this.aoyh.ahl(0, (int)d3);
        }
        if (this.cvbj != null) {
            for (int i = 0; i < this.cvbj.length; ++i) {
                this.cvbj[i].bew(this.cvbk[i] < (int)d3);
            }
        }
    }

    private void ykb() {
        int n;
        if (!this.cvbf) {
            this.aoyh = new kvo((kbr)((Object)this.cvbc), null, SFPoint.ZERO, this.cvbd.ovl(), this.cvbc.annr.ammu);
            this.cvbd.aal((SFComponent)this.aoyh);
            this.aoyh.abw(this.cvbc.annr.ammv);
            return;
        }
        int n2 = this.cvbd.ovu();
        int n3 = this.cvbd.ovt();
        if (n2 <= 0 || n3 <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.cvbg != null && this.cvbg.length == n2) {
            for (n = 0; n < n2; ++n) {
                String string = this.cvbg[n];
                int n4 = Math.min(n3, string == null ? 0 : string.length());
                int n5 = 0;
                while (n5 < n4) {
                    if (string.charAt(n5) != '1') {
                        ++n5;
                        continue;
                    }
                    int n6 = n5;
                    while (n5 < n4 && string.charAt(n5) == '1') {
                        ++n5;
                    }
                    this.aaa(arrayList, arrayList2, n, n6, n5 - n6);
                }
            }
        } else {
            double d = (double)Math.min(n3, n2) / 2.0 - 2.0;
            double d2 = (double)n3 / 2.0;
            double d3 = (double)n2 / 2.0;
            if (d <= 0.0) {
                return;
            }
            for (int i = 0; i < n2; ++i) {
                int n7;
                double d4 = (double)i + 0.5 - d3;
                double d5 = d * d - d4 * d4;
                if (d5 <= 0.0 || (n7 = (int)Math.round(Math.sqrt(d5))) <= 0) continue;
                this.aaa(arrayList, arrayList2, i, (int)Math.round(d2 - (double)n7), n7 * 2);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.cvbj = arrayList.toArray(new kvo[arrayList.size()]);
        this.cvbk = new int[arrayList2.size()];
        for (n = 0; n < this.cvbk.length; ++n) {
            this.cvbk[n] = (Integer)arrayList2.get(n);
        }
    }

    private void aaa(List list, List list2, int n, int n2, int n3) {
        kvo kvo2 = new kvo((kbr)((Object)this.cvbc), null, new SFPoint(n2, n), new SFSize(n3, 1), this.cvbc.annr.ammu);
        this.cvbd.aal((SFComponent)kvo2);
        kvo2.abw(this.cvbc.annr.ammv);
        list.add(kvo2);
        list2.add(n);
    }

    private void ykc() {
        if (this.aoyh != null) {
            this.aoyh.ous();
            this.aoyh = null;
        }
        if (this.cvbj != null) {
            for (int i = 0; i < this.cvbj.length; ++i) {
                this.cvbj[i].ous();
            }
            this.cvbj = null;
            this.cvbk = null;
        }
    }
}

