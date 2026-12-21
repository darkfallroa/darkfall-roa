// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ryg
extends kay {
    public static final SFSize ctee = new SFSize(192, 192);
    private static final nkh ctef = new nkh(32, 32, "gui/test_32x32_bright_white.dds");
    private static final int cteg = 4;
    private static final int cteh = 4;
    private static final int ctei = 5;
    private static final int ctej = 4;
    private final kvo ctek;
    private final kvo[] ctel = new kvo[5];
    private final kvo[] ctem = new kvo[5];
    private rte crcg = new rte();
    private int cten;
    private int cteo;
    private float ctep;
    private int cteq;
    private int cter;

    public ryg(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        int n;
        nkh nkh2 = sFGuiDarkfall.annr.amse;
        this.ctek = new kvo((kbr)sFGuiDarkfall, null, new SFPoint((sFSize.W - nkh2.btxx.W) / 2, (sFSize.H - nkh2.btxx.H) / 2), null, nkh2);
        this.aal(this.ctek);
        for (n = 0; n < 5; ++n) {
            this.ctel[n] = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(1, 1), ctef);
            this.ctel[n].bew(true);
            this.aal(this.ctel[n]);
        }
        for (n = 0; n < 5; ++n) {
            this.ctem[n] = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(1, 1), ctef);
            this.ctem[n].bew(true);
            this.aal(this.ctem[n]);
        }
    }

    public final void aac(rte rte2) {
        this.crcg = new rte(rte2);
        this.moy();
    }

    public final void ybv() {
        if (!this.ouu() || this.crcg.xry()) {
            return;
        }
        if (ryg.ybw() != this.ctep || SFDarkfallConfig.bpja != this.cteq || SFDarkfallConfig.bpjb != this.cter || this.aaf(SFDimension.HORIZONTAL, 0) != this.cten || this.aaf(SFDimension.VERTICAL, 0) != this.cteo) {
            this.moy();
        }
    }

    public final void byy(boolean bl) {
        this.bew(bl);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.moy();
    }

    @Override
    public boolean agi(int n, int n2) {
        return false;
    }

    private static float ybw() {
        float f = SFDarkfallConfig.bpjc;
        return f > 0.0f ? f : 1.0f;
    }

    private void moy() {
        rte rte2 = this.crcg;
        boolean bl = rte2.xry();
        this.ctek.bew(!bl);
        if (bl) {
            for (int i = 0; i < 5; ++i) {
                this.ctel[i].bew(true);
                this.ctem[i].bew(true);
            }
            return;
        }
        if (!this.ouu()) {
            return;
        }
        float f = ryg.ybw();
        SFPoint sFPoint = this.abj(SFPoint.ZERO);
        this.cten = sFPoint.X;
        this.cteo = sFPoint.Y;
        this.ctep = f;
        this.cteq = SFDarkfallConfig.bpja;
        this.cter = SFDarkfallConfig.bpjb;
        int n = Math.max(1, Math.round((float)rte2.chah * f));
        int n2 = Math.round((float)Math.max(rte2.crbl, -rte2.Size) * f);
        int n3 = Math.round((float)rte2.Size * f);
        int n4 = rte2.crbo ? Math.max(1, Math.round((float)rte2.crbp * f)) : 0;
        double d = (double)n / 2.0;
        double d2 = d + (double)n2;
        double d3 = d2 + (double)n3;
        ryh ryh2 = new ryh(this.cteq, f, sFPoint.X, d, d2, d3, n4);
        ryh ryh3 = new ryh(this.cter, f, sFPoint.Y, d, d2, d3, n4);
        int[] nArray = rte2.xrz();
        float f2 = rte2.bih();
        SFColorRGBA sFColorRGBA = new SFColorRGBA((float)nArray[0] / 255.0f, (float)nArray[1] / 255.0f, (float)nArray[2] / 255.0f, f2);
        SFColorRGBA sFColorRGBA2 = new SFColorRGBA(0.0f, 0.0f, 0.0f, f2);
        boolean bl2 = n3 > 0;
        this.aaa(0, bl2, ryh2.ctfa, 1, 2, ryh3, n4, sFColorRGBA, sFColorRGBA2);
        this.aaa(1, bl2, ryh2.ctez, 2, 1, ryh3, n4, sFColorRGBA, sFColorRGBA2);
        this.aaa(2, bl2 && !rte2.crbn, ryh2, ryh3.ctez, 2, 1, n4, sFColorRGBA, sFColorRGBA2);
        this.aaa(3, bl2, ryh2, ryh3.ctfa, 1, 2, n4, sFColorRGBA, sFColorRGBA2);
        this.aaa(4, rte2.crbm, ryh2.ctez[0], ryh2.ctfa[0], ryh3.ctez[0], ryh3.ctfa[0], ryh2.ctez[3], ryh2.ctfa[3], ryh3.ctez[3], ryh3.ctfa[3], n4, sFColorRGBA, sFColorRGBA2);
    }

    private void aaa(int n, boolean bl, int[] nArray, int n2, int n3, ryh ryh2, int n4, SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2) {
        int n5 = n2 == 1 ? 4 : 5;
        int n6 = n3 == 1 ? 4 : 5;
        this.aaa(n, bl, nArray[n2], nArray[n3], ryh2.ctez[0], ryh2.ctfa[0], nArray[n5], nArray[n6], ryh2.ctez[3], ryh2.ctfa[3], n4, sFColorRGBA, sFColorRGBA2);
    }

    private void aaa(int n, boolean bl, ryh ryh2, int[] nArray, int n2, int n3, int n4, SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2) {
        int n5 = n2 == 1 ? 4 : 5;
        int n6 = n3 == 1 ? 4 : 5;
        this.aaa(n, bl, ryh2.ctez[0], ryh2.ctfa[0], nArray[n2], nArray[n3], ryh2.ctez[3], ryh2.ctfa[3], nArray[n5], nArray[n6], n4, sFColorRGBA, sFColorRGBA2);
    }

    private void aaa(int n, boolean bl, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2) {
        kvo kvo2 = this.ctem[n];
        kvo kvo3 = this.ctel[n];
        if (!bl || n3 <= n2 || n5 <= n4 || sFColorRGBA.a <= 0.0f) {
            kvo2.bew(true);
            kvo3.bew(true);
            return;
        }
        kvo2.aaj(n2, n4, n3 - n2, n5 - n4);
        kvo2.abw(sFColorRGBA);
        kvo2.bew(false);
        if (n10 > 0 && n7 > n6 && n9 > n8) {
            kvo3.aaj(n6, n8, n7 - n6, n9 - n8);
            kvo3.abw(sFColorRGBA2);
            kvo3.bew(false);
        } else {
            kvo3.bew(true);
        }
    }
}

