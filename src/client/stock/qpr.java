// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFHudBarLayout;
import spenefett.gui.darkfall.SFHudBarLayout$Slot;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class qpr {
    private static final float cgzo = 0.6f;
    final SFGuiDarkfall cgzp;
    private final hus[] cgzq = new hus[SFHudBarLayout$Slot.values().length];
    private final SFComponent[] cgzr = new SFComponent[SFHudBarLayout$Slot.values().length];
    private kuh cjxk;
    private final ndk cgzs = new qps(this);
    private boolean cgzt;
    private static final int crnn = 50;
    private static final SFColorRGBA crno = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.12f);
    private static final SFColorRGBA crnp = new SFColorRGBA(1.0f, 0.85f, 0.45f, 0.45f);
    private static final nkh crnq = new nkh(32, 32, "gui/test_32x32_bright_white.dds", true, true);
    kay crnr;
    private SFComponent crns;
    private int crnt;
    final rur crnu = new rur(this, false);
    private final rur crnv = new rur(this, true);
    private static final int crnw = 40;
    private static final int crnx = 110;
    private static final int crny = 40;
    private static final int crnz = 3;
    private hus croa;
    private SFComponent crob;
    private int croc;
    private int crod;

    public qpr(SFGuiDarkfall sFGuiDarkfall) {
        this.cgzp = sFGuiDarkfall;
    }

    public boolean vfm() {
        return this.cgzp.cgyh.vfm();
    }

    public void btn(boolean bl) {
        if (bl == this.vfm()) {
            return;
        }
        this.cgzp.cgyh.btn(bl);
        if (bl) {
            this.vfn();
        } else {
            this.vfo();
        }
    }

    public void aaa(SFHudBarLayout$Slot sFHudBarLayout$Slot) {
        qpv qpv2 = this.cgzp.cgyh.aae(sFHudBarLayout$Slot);
        qpv2.chai = !qpv2.chai;
        this.vfp();
        if (this.vfm()) {
            this.aad(sFHudBarLayout$Slot);
            this.aac(sFHudBarLayout$Slot);
        }
    }

    public void aab(SFHudBarLayout$Slot sFHudBarLayout$Slot) {
        qpv qpv2 = this.cgzp.cgyh.aae(sFHudBarLayout$Slot);
        qpv qpv3 = new SFHudBarLayout().aae(sFHudBarLayout$Slot);
        qpv2.chae = qpv3.chae;
        qpv2.chaf = qpv3.chaf;
        qpv2.chag = qpv3.chag;
        qpv2.chah = qpv3.chah;
        qpv2.chai = qpv3.chai;
        qpv2.erh = qpv3.erh;
        this.vfp();
        if (this.vfm()) {
            this.aad(sFHudBarLayout$Slot);
            this.aac(sFHudBarLayout$Slot);
        }
    }

    private void vfn() {
        this.xva();
        this.vwb();
        for (SFHudBarLayout$Slot sFHudBarLayout$Slot : SFHudBarLayout$Slot.values()) {
            this.aac(sFHudBarLayout$Slot);
        }
        this.crnu.xvt();
        if (this.cgzp.cgyh.crpi) {
            this.crnv.xvt();
        }
        this.xvf();
        if (!this.cgzt) {
            this.cgzp.axkj.rym().aaa(true, this.cgzs);
            this.cgzt = true;
        }
    }

    private void vfo() {
        if (this.cgzt) {
            this.cgzp.axkj.rym().aaa(false, this.cgzs);
            this.cgzt = false;
        }
        this.vwc();
        this.xvb();
        for (SFHudBarLayout$Slot sFHudBarLayout$Slot : SFHudBarLayout$Slot.values()) {
            this.aad(sFHudBarLayout$Slot);
        }
        this.xvg();
        this.crnv.byd(true);
        this.crnu.byd(true);
        this.cgzp.aad(SFPersistentStore$Direction.OUTPUT);
    }

    private void vwb() {
        if (this.cjxk != null) {
            return;
        }
        int n = 460;
        int n2 = 124;
        int n3 = 10;
        int n4 = 22;
        this.cjxk = new kuh(this.cgzp, null, new SFPoint(this.vfq() - 230, this.vfr() - 62), new SFSize(460, 124), new lbb(this.cgzp.awtk.awre, new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.85f)));
        int n5 = 2;
        SFColorRGBA sFColorRGBA = new SFColorRGBA(new Color(120, 78, 38));
        this.aaa(0, 0, 460, 2, sFColorRGBA);
        this.aaa(0, 122, 460, 2, sFColorRGBA);
        this.aaa(0, 0, 2, 124, sFColorRGBA);
        this.aaa(458, 0, 2, 124, sFColorRGBA);
        SFComponentText sFComponentText = new SFComponentText(this.cgzp, null, new SFPoint(10, 10), new SFSize(440, 22), this.cgzp.awvu, nfb.ckhw.fjh());
        this.cjxk.aal(sFComponentText);
        SFComponentText sFComponentText2 = new SFComponentText(this.cgzp, null, new SFPoint(10, 32), new SFSize(440, 22), this.cgzp.awvu, nfb.ckhx.fjh());
        this.cjxk.aal(sFComponentText2);
        lfp lfp2 = new lfp((kbr)this.cgzp, null, new SFPoint(340, 86), new SFSize(110, 28), SFControlButton$Mode.Click, this.cgzp.awyx, nfb.ckhy.fjh());
        lfp2.pti().aaa(true, new qpt(this));
        this.cjxk.aal(lfp2);
        int n6 = 86;
        lez lez2 = new lez((kbr)this.cgzp, null, new SFPoint(10, 89), new SFSize(150, 22), this.cgzp.awys, nfb.cxlz.fjh());
        lez2.bgn(this.cgzp.cgyh.crpp);
        SFComponentText sFComponentText3 = new SFComponentText(this.cgzp, null, new SFPoint(284, 89), new SFSize(44, 22), this.cgzp.awvu, this.cgzp.cgyh.crpq + " px");
        ldp[] ldpArray = new ldp[]{null};
        ldpArray[0] = new ldp(this.cgzp, null, new SFPoint(168, 92), new SFSize(110, 16), this.cgzp.axca, 0.0, 40.0, false, this.cgzp.cgyh.crpq, 1.0, new qpu(this, ldpArray, sFComponentText3));
        lez2.pti().aaa(true, new qxq(this, lez2));
        lez lez3 = new lez((kbr)this.cgzp, null, new SFPoint(10, 61), new SFSize(150, 22), this.cgzp.awys, nfb.cxma.fjh());
        lez3.bgn(this.cgzp.cgyh.crps);
        lez3.pti().aaa(true, new rum(this, lez3));
        this.cjxk.aal(lez3);
        lfp lfp3 = new lfp((kbr)this.cgzp, null, new SFPoint(220, 57), new SFSize(230, 26), SFControlButton$Mode.Click, this.cgzp.awyx, nfb.cxmb.fjh());
        lfp3.pti().aaa(true, new run(this));
        this.cjxk.aal(lfp3);
        this.cjxk.aal(lez2);
        this.cjxk.aal(ldpArray[0]);
        this.cjxk.aal(sFComponentText3);
        this.cgzp.anux.aal(this.cjxk);
    }

    private void xva() {
        int n;
        if (this.crnr != null || this.cgzp.anux == null) {
            return;
        }
        int n2 = this.cgzp.anux.ovt();
        int n3 = this.cgzp.anux.ovu();
        this.crnr = new ruo(this, this.cgzp, null, SFPoint.ZERO, new SFSize(n2, n3));
        int n4 = n2 / 2;
        int n5 = n3 / 2;
        for (n = n4 - n4 / 50 * 50; n < n2; n += 50) {
            this.aaa(n, 0, 1, n3, n == n4);
        }
        for (n = n5 - n5 / 50 * 50; n < n3; n += 50) {
            this.aaa(0, n, n2, 1, n == n5);
        }
        this.crnr.bew(!this.cgzp.cgyh.crps);
        this.cgzp.anux.aal(this.crnr);
        this.cgzp.anux.aan(this.crnr);
    }

    private void aaa(int n, int n2, int n3, int n4, boolean bl) {
        kvo kvo2 = new kvo((kbr)this.cgzp, null, new SFPoint(n, n2), new SFSize(n3, n4), crnq);
        kvo2.abi((float)n3 / 32.0f, (float)n4 / 32.0f);
        this.crnr.aal(kvo2);
        kvo2.abw(bl ? crnp : crno);
    }

    private void xvb() {
        if (this.crnr == null) {
            return;
        }
        this.crnr.ous();
        this.crnr = null;
    }

    void xvc() {
        if (this.cgzp.anux == null) {
            return;
        }
        ArrayList<kom> arrayList = new ArrayList<kom>();
        arrayList.add(this.cgzp.anux);
        if (this.cgzp.axln != null && this.cgzp.axln != this.cgzp.anux) {
            arrayList.add(this.cgzp.axln);
        }
        for (kay kay2 : arrayList) {
            int n = kay2.ovt();
            int n2 = kay2.ovu();
            if (n <= 0 || n2 <= 0) continue;
            for (SFComponent sFComponent : new ArrayList(kay2.oxp())) {
                if (!(sFComponent instanceof lay) || sFComponent.ovr()) continue;
                int n3 = sFComponent.ovn();
                int n4 = sFComponent.ovo();
                int n5 = Math.max(0, Math.min(n3, n - sFComponent.ovt()));
                int n6 = Math.max(0, Math.min(n4, n2 - sFComponent.ovu()));
                if (n5 == n3 && n6 == n4) continue;
                sFComponent.ahl(n5, n6);
            }
        }
        this.cgzp.anux.ycg();
        this.cgzp.anux.ycc();
        if (this.cgzp.anur != null && this.cgzp.anur.anyj != null && this.cgzp.anur.anyj.yay() != null) {
            this.cgzp.anur.anyj.yay().yht();
        }
        this.cgzp.xtv();
    }

    private void xvd() {
        int n;
        SFComponent sFComponent;
        SFComponent sFComponent2 = sFComponent = this.cgzp.anuw.otu() ? this.cgzp.anuw.otn() : null;
        if (sFComponent != null) {
            this.crns = sFComponent;
            this.crnt = 3;
        } else if (this.crns != null && --this.crnt < 0) {
            this.crns = null;
        }
        SFComponent sFComponent3 = this.crns;
        int n2 = this.cgzp.cgyh.crpq;
        if (!(sFComponent3 != null && this.cgzp.cgyh.crpp && n2 > 0 && sFComponent3 instanceof lay && sFComponent3.ovj() != null && sFComponent3.ouu())) {
            return;
        }
        kay kay2 = sFComponent3.ovj();
        int n3 = kay2.ovt();
        int n4 = kay2.ovu();
        int n5 = sFComponent3.ovn();
        int n6 = sFComponent3.ovo();
        int n7 = sFComponent3.ovt();
        int n8 = sFComponent3.ovu();
        int[] nArray = new int[]{n2 + 1, 0};
        int[] nArray2 = new int[]{n2 + 1, 0};
        qpr.aam(nArray, 0 - n5);
        qpr.aam(nArray, n3 - (n5 + n7));
        qpr.aam(nArray, n3 / 2 - (n5 + n7 / 2));
        qpr.aam(nArray2, 0 - n6);
        qpr.aam(nArray2, n4 - (n6 + n8));
        for (SFComponent sFComponent4 : kay2.oxp()) {
            if (sFComponent4 == sFComponent3 || !(sFComponent4 instanceof lay) || sFComponent4.ovr() || !sFComponent4.ouu()) continue;
            int n9 = sFComponent4.ovn();
            int n10 = sFComponent4.ovo();
            int n11 = sFComponent4.ovt();
            int n12 = sFComponent4.ovu();
            if (n11 <= 0 || n12 <= 0 || n11 >= n3 * 9 / 10 && n12 >= n4 * 9 / 10) continue;
            if (n6 <= n10 + n12 + n2 && n10 <= n6 + n8 + n2) {
                qpr.aam(nArray, n9 + n11 - n5);
                qpr.aam(nArray, n9 - (n5 + n7));
                qpr.aam(nArray, n9 - n5);
                qpr.aam(nArray, n9 + n11 - (n5 + n7));
            }
            if (n5 > n9 + n11 + n2 || n9 > n5 + n7 + n2) continue;
            qpr.aam(nArray2, n10 + n12 - n6);
            qpr.aam(nArray2, n10 - (n6 + n8));
            qpr.aam(nArray2, n10 - n6);
            qpr.aam(nArray2, n10 + n12 - (n6 + n8));
        }
        int n13 = Math.abs(nArray[0]) <= n2 ? nArray[1] : 0;
        int n14 = n = Math.abs(nArray2[0]) <= n2 ? nArray2[1] : 0;
        if (n13 != 0 || n != 0) {
            sFComponent3.ahl(n5 + n13, n6 + n);
        }
    }

    private static void aam(int[] nArray, int n) {
        if (Math.abs(n) < Math.abs(nArray[0])) {
            nArray[0] = n;
            nArray[1] = n;
        }
    }

    private void aaa(int n, int n2, int n3, int n4, SFColorRGBA sFColorRGBA) {
        kvo kvo2 = new kvo((kbr)this.cgzp, null, new SFPoint(n, n2), new SFSize(n3, n4), new nkh(4, 4, "gui/border/white_border.dds", false, false));
        this.cjxk.aal(kvo2);
        kvo2.abw(sFColorRGBA);
    }

    private void vwc() {
        if (this.cjxk == null) {
            return;
        }
        this.cjxk.ous();
        this.cjxk = null;
    }

    private void aac(SFHudBarLayout$Slot sFHudBarLayout$Slot) {
        qpv qpv2 = this.cgzp.cgyh.aae(sFHudBarLayout$Slot);
        iuj iuj2 = this.aaa(sFHudBarLayout$Slot, qpv2.chai);
        iuh iuh2 = new iuh(this.cgzp, null, SFPoint.ZERO, new SFSize(qpv2.ovt(), qpv2.ovu()), iuj2, 0.0f, 1.0f, 0.6f, nly.bube, qpv2.chai ? SFDimension.VERTICAL : SFDimension.HORIZONTAL);
        hvf hvf2 = qpv2.chai ? this.cgzp.ciyh : this.cgzp.anpi;
        SFSize sFSize = hvf2.aorp.axdw.axud.piq();
        SFSize sFSize2 = new SFSize(qpv2.ovt(), qpv2.ovu()).aau(sFSize);
        kkv kkv2 = hvf2.aorp.axdw.axud;
        SFPoint sFPoint = new SFPoint(this.vfq() + qpv2.chae - qpv2.ovt() / 2 - kkv2.pim(), this.vfr() + qpv2.chaf - qpv2.ovu() / 2 - kkv2.pin());
        hus hus2 = new hus(this.cgzp, null, sFPoint, sFSize2, hvf2, new ked((qpv2.chai ? new SFSize(6, 40) : new SFSize(40, 6)).aau(sFSize), (qpv2.chai ? new SFSize(64, 1200) : new SFSize(1200, 64)).aau(sFSize)), new hvc(new nly(sFHudBarLayout$Slot.DisplayName)), new hvd(true), new huz(new rup(this, sFHudBarLayout$Slot)));
        hus2.asw(qpv2.erh);
        hus2.aaz(iuh2);
        hus2.byi(true);
        this.cgzp.anux.aal(hus2);
        this.cgzq[sFHudBarLayout$Slot.ordinal()] = hus2;
        this.cgzr[sFHudBarLayout$Slot.ordinal()] = iuh2;
    }

    private void aad(SFHudBarLayout$Slot sFHudBarLayout$Slot) {
        hus hus2 = this.cgzq[sFHudBarLayout$Slot.ordinal()];
        if (hus2 != null) {
            hus2.ous();
        }
        this.cgzq[sFHudBarLayout$Slot.ordinal()] = null;
        this.cgzr[sFHudBarLayout$Slot.ordinal()] = null;
    }

    void tick() {
        this.xvd();
        boolean bl = false;
        for (SFHudBarLayout$Slot sFHudBarLayout$Slot : SFHudBarLayout$Slot.values()) {
            SFComponent sFComponent = this.cgzr[sFHudBarLayout$Slot.ordinal()];
            if (sFComponent == null) continue;
            this.aag(sFHudBarLayout$Slot);
            qpv qpv2 = this.cgzp.cgyh.aae(sFHudBarLayout$Slot);
            SFSize sFSize = sFComponent.ovl();
            SFPoint sFPoint = sFComponent.abj(SFPoint.ZERO);
            int n = qpv2.chai ? sFSize.H : sFSize.W;
            int n2 = qpv2.chai ? sFSize.W : sFSize.H;
            float f = this.cgzq[sFHudBarLayout$Slot.ordinal()].mpf();
            int n3 = sFPoint.X + sFSize.W / 2 - this.vfq();
            int n4 = sFPoint.Y + sFSize.H / 2 - this.vfr();
            if (n == qpv2.chag && n2 == qpv2.chah && n3 == qpv2.chae && n4 == qpv2.chaf && f == qpv2.erh) continue;
            qpv2.chag = n;
            qpv2.chah = n2;
            qpv2.chae = n3;
            qpv2.chaf = n4;
            qpv2.erh = f;
            this.cgzp.cgyh.aaf(sFHudBarLayout$Slot);
            bl = true;
        }
        if (bl) {
            this.vfp();
            this.cgzp.xtv();
        }
        this.crnu.tick();
        this.crnv.tick();
        this.xvh();
    }

    public void xve() {
        this.crnu.xvu();
        if (!this.vfm()) {
            return;
        }
        if (this.cgzp.cgyh.crpi) {
            this.crnv.xvt();
        } else {
            this.crnv.byd(false);
        }
    }

    private void xvf() {
        if (this.croa != null || this.cgzp.anux == null) {
            return;
        }
        this.croc = this.cgzp.anux.yce();
        this.crod = this.cgzp.anux.ycd();
        SFSize sFSize = new SFSize(this.croc, this.crod);
        kuh kuh2 = new kuh(this.cgzp, null, SFPoint.ZERO, sFSize, this.cgzp.axar);
        hvf hvf2 = this.cgzp.anpi;
        SFSize sFSize2 = hvf2.aorp.axdw.axud.piq();
        SFSize sFSize3 = sFSize.aau(sFSize2);
        SFPoint sFPoint = this.cgzp.anux.ycb();
        SFPoint sFPoint2 = new SFPoint(sFPoint.X + this.cgzp.cgyh.crpv - sFSize3.W / 2, sFPoint.Y + this.cgzp.cgyh.crpw - hvf2.aorp.axdw.axud.pin());
        this.croa = new hus(this.cgzp, null, sFPoint2, sFSize3, hvf2, new ked(new SFSize(240, 58).aau(sFSize2), new SFSize(1600, 240).aau(sFSize2)), new hvc(nfb.cxmf));
        this.croa.aaz(kuh2);
        this.croa.byi(true);
        this.cgzp.anux.aal(this.croa);
        this.crob = kuh2;
    }

    private void xvg() {
        if (this.cgzp.anux != null) {
            this.cgzp.anux.abv(null);
        }
        if (this.croa != null) {
            this.croa.ous();
        }
        this.croa = null;
        this.crob = null;
    }

    private void xvh() {
        int n;
        if (this.crob == null || this.cgzp.anux == null) {
            return;
        }
        this.aac(this.croa);
        this.cgzp.anux.abv(this.croa);
        SFPoint sFPoint = this.cgzp.anux.ycb();
        SFPoint sFPoint2 = this.crob.abj(SFPoint.ZERO);
        int n2 = this.crob.ovt();
        int n3 = sFPoint2.X + n2 / 2 - sFPoint.X;
        int n4 = sFPoint2.Y - sFPoint.Y;
        int n5 = this.cgzp.cgyh.crpx > 0 || n2 != this.croc ? n2 : 0;
        int n6 = this.crob.ovu();
        int n7 = n = this.cgzp.cgyh.crpy > 0 || n6 != this.crod ? n6 : 0;
        if (n3 != this.cgzp.cgyh.crpv || n4 != this.cgzp.cgyh.crpw || n5 != this.cgzp.cgyh.crpx || n != this.cgzp.cgyh.crpy) {
            this.cgzp.cgyh.crpv = n3;
            this.cgzp.cgyh.crpw = n4;
            this.cgzp.cgyh.crpx = n5;
            this.cgzp.cgyh.crpy = n;
            this.cgzp.anux.ycc();
            this.cgzp.xtv();
        }
    }

    private void aag(SFHudBarLayout$Slot sFHudBarLayout$Slot) {
        this.aac(this.cgzq[sFHudBarLayout$Slot.ordinal()]);
    }

    void aac(hus hus2) {
        if (hus2 == null) {
            return;
        }
        SFSize sFSize = this.cgzp.axln.ovl();
        if (sFSize.W <= 0 || sFSize.H <= 0) {
            return;
        }
        SFPoint sFPoint = hus2.ovm();
        SFRectangle sFRectangle = hus2.xye();
        int n = -sFRectangle.X;
        int n2 = -sFRectangle.Y;
        int n3 = Math.max(n, sFSize.W - (sFRectangle.X + sFRectangle.W));
        int n4 = Math.max(n2, sFSize.H - (sFRectangle.Y + sFRectangle.H));
        int n5 = Math.max(n, Math.min(n3, sFPoint.X));
        int n6 = Math.max(n2, Math.min(n4, sFPoint.Y));
        if (n5 != sFPoint.X || n6 != sFPoint.Y) {
            hus2.ahl(n5, n6);
        }
    }

    private iuj aaa(SFHudBarLayout$Slot sFHudBarLayout$Slot, boolean bl) {
        switch (sFHudBarLayout$Slot) {
            case CASTING: {
                return bl ? this.cgzp.cgyf.asee : this.cgzp.anoj.asee;
            }
            case ACTION: {
                return bl ? this.cgzp.cgyg.asee : this.cgzp.anoo.asee;
            }
        }
        return bl ? this.cgzp.cgye : this.cgzp.anol;
    }

    private void vfp() {
        if (this.cgzp.anuz != null) {
            this.cgzp.anuz.vgi();
        }
    }

    private int vfq() {
        return this.cgzp.axln.ovl().W / 2;
    }

    private int vfr() {
        return this.cgzp.axln.ovl().H / 2;
    }
}

