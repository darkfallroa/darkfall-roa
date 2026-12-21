// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qxc
extends kpb {
    private static final float cjsl = 999.0f;
    private static final int cjsm = 40;
    private static final int cjsn = 32;
    private static final int cjso = 40;
    private static final int cjsp = 4;
    private static final int cjsq = 128;
    private static final int cjsr = 212;
    private static final int cjss = 58;
    private static final int cjst = 86;
    private static final int cjsu = 100;
    private static final int cjsv = 44;
    private static final int cjsw = 8;
    private static final int cjsx = 300;
    private final SFGUID cjsy;
    private final lev cjsz;
    final kpb cjta;
    private final kvo cjtb;
    private final kuh cjtc;
    private final SFComponentText cjtd;
    private final SFComponentText cjte;
    private final SFComponentText cjtf;
    private final lfp cjtg;
    private final now cjth;
    private final List cjti = ner.rzj();
    private final ndk cjtj = new qxd(this);
    private final ndk cjtk = new qxe(this);
    private final ndk cjtl = new qxf(this);
    private final ndk cjtm = new qxg(this);
    private boolean Initialized;
    private boolean cjtn;
    private SFComponentText cjto;

    private static kpe aaa(SFGuiDarkfall sFGuiDarkfall) {
        return new kpe(sFGuiDarkfall.anqw, SFPoint.ZERO, SFPoint.ZERO, SFSize.btwg);
    }

    public qxc(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, qxc.aaa(sFGuiDarkfall));
        this.cjsy = sFGUID;
        int n = sFSize.W - 2;
        int n2 = sFSize.H - 40;
        this.cjsz = new lev(this.axfv, null, new SFPoint(0, 0), SFSize.btwg, sFGuiDarkfall.axaf);
        this.cjta = new kpb((kbr)sFGuiDarkfall, null, new SFPoint(0, 0), new SFSize(n - 20, n2 - 4), sFGuiDarkfall.axat);
        this.cjsz.pvk().ouf().aaa(this.cjta);
        this.aal(this.cjsz);
        this.aar(this.cjsz);
        this.cjtb = new kvo(this.axfv, null, new SFPoint(0, n2 - 4), new SFSize(n, 4), sFGuiDarkfall.annr.amrg);
        this.aal(this.cjtb);
        this.cjtc = new kuh(this.axfv, null, new SFPoint(0, n2), new SFSize(n, 40), sFGuiDarkfall.axar);
        this.aal(this.cjtc);
        this.cjte = new SFComponentText(this.axfv, null, new SFPoint(10, 10), new SFSize(148, 32), sFGuiDarkfall.awub, nfb.bqmp.fjh());
        this.cjtc.aal(this.cjte);
        this.cjtf = new SFComponentText(this.axfv, null, new SFPoint(140, 2), new SFSize(66, 32), sFGuiDarkfall.awwc, nfb.bqlm.fjh());
        this.cjtc.aal(this.cjtf);
        this.cjtd = new SFComponentText(this.axfv, null, new SFPoint(212, 12), new SFSize(120, 16), sFGuiDarkfall.awwn, "");
        this.cjtc.aal(this.cjtd);
        this.cjtg = new lfp(this.axfv, null, new SFPoint(338, 4), new SFSize(128, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqmq.fjh());
        this.cjtg.pti().aaa(true, this.cjtj);
        this.cjtg.bga(true);
        this.cjtc.aal(this.cjtg);
        this.cjth = this.vuv().aofz.auoo.btz("Currency");
    }

    @Override
    public void cnd() {
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.vuw();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.vuw();
    }

    @Override
    public void cne() {
        this.bal(false);
        this.cjti.clear();
        this.cjto = null;
        this.Initialized = false;
        super.cne();
    }

    @Override
    public boolean cww(int n) {
        this.cjsz.ddz(n);
        return true;
    }

    protected final SFGuiDarkfall vuu() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall vuv() {
        return this.vuu().mfz();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void vuw() {
        if (!this.Initialized || this.cjtn) {
            return;
        }
        this.cjtn = true;
        try {
            int n;
            int n2;
            int n3 = this.ovt();
            int n4 = this.ovu();
            int n5 = n3 - 2;
            if (n5 < 0) {
                n5 = 0;
            }
            if ((n2 = n4 - 40) < 0) {
                n2 = 0;
            }
            if ((n = n2 - 4) < 0) {
                n = 0;
            }
            this.cjsz.ahm(n3, n);
            this.cjtb.aaj(0, n, n5, 4);
            this.cjtc.aaj(0, n2, n5, 40);
            int n6 = n5 - 128 - 12;
            if (n6 < 212) {
                n6 = 212;
            }
            this.cjtg.ahl(n6, 4);
            int n7 = n6 - 8 - 212;
            if (n7 < 0) {
                n7 = 0;
            }
            this.cjtd.aaj(212, 12, n7, 16);
            this.uyq();
        }
        finally {
            this.cjtn = false;
        }
    }

    void uyq() {
        int n;
        if (!this.Initialized) {
            return;
        }
        int n2 = this.cjti.size();
        for (int i = 0; i < n2; ++i) {
            ((qxh)this.cjti.get(i)).nmf();
        }
        this.cjti.clear();
        if (this.cjto != null) {
            this.cjto.ous();
            this.cjto = null;
        }
        SFSize sFSize = this.cjsz.pvk().ouf().otl();
        n2 = sFSize.W;
        if (n2 < 300) {
            n2 = 300;
        }
        int n3 = 4;
        Collection collection = this.vuv().aofz.aumq.mmo();
        for (hrv hrv2 : collection) {
            hsc hsc2;
            if (!(hrv2 instanceof hsc) || (hsc2 = (hsc)hrv2).acz(12592) == null && hsc2.cxr(1616) == null) continue;
            afu afu2 = hsc2.adb(1232);
            afu afu3 = hsc2.adb(1234);
            if (afu2 == null || afu3 == null) continue;
            float f = afu2.aom();
            float f2 = afu3.aom();
            if (f2 <= 0.0f || f2 == 999.0f || f >= f2) continue;
            this.aaa(hsc2, f, f2, n3, n2);
            n3 += 40;
        }
        if (this.cjti.isEmpty()) {
            this.cjto = new SFComponentText(this.axfv, null, new SFPoint(0, 12), new SFSize(n2, 24), this.vuu().awwd, nfb.cjuy.fjh());
            this.cjta.aal(this.cjto);
        }
        if ((n = n3 + 4) < sFSize.H) {
            n = sFSize.H;
        }
        if (n < 40) {
            n = 40;
        }
        this.cjta.ahm(n2, n);
        this.nbc();
    }

    private void aaa(hsc hsc2, float f, float f2, int n, int n2) {
        SFGuiDarkfall sFGuiDarkfall = this.vuu();
        int n3 = n2 - 58 - 8;
        int n4 = n3 - 86 - 8;
        int n5 = n4 - 100 - 8;
        int n6 = n5 - 44 - 8;
        if (n6 < 32) {
            n6 = 32;
        }
        int n7 = hsc2.mjw().Type;
        boolean bl = qwx.abr(n7, f2);
        float f3 = qwx.aaa(n7, f, f2, hsc2.adi(12656), hsc2.adi(12624), hsc2.adi(12640), new aft[]{hsc2.cxr(1600), hsc2.cxr(1584)}, hsc2.adb(12672));
        qxh qxh2 = new qxh(this, hsc2.aobr, f3, bl);
        nkh nkh2 = hsc2.mjw().fja();
        kvo kvo2 = new kvo(this.axfv, null, new SFPoint(4, n + 4), new SFSize(32, 32), nkh2);
        if (nkh2.btxx.W > 32) {
            kvo2.abi(32.0f / (float)nkh2.btxx.W, 32.0f / (float)nkh2.btxx.H);
        }
        qxh2.abh(kvo2);
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(44, n + 8), new SFSize(n6, 24), sFGuiDarkfall.awub, hsc2.mia().fjh());
        qxh2.abh(sFComponentText);
        SFComponentText sFComponentText2 = new SFComponentText(this.axfv, null, new SFPoint(n5, n + 8), new SFSize(100, 24), sFGuiDarkfall.awub, nfb.bqej.aad(new nme(f), new nme(f2)).fjh());
        qxh2.abh(sFComponentText2);
        SFComponentText sFComponentText3 = new SFComponentText(this.axfv, null, new SFPoint(n4, n + 8), new SFSize(86, 24), sFGuiDarkfall.awwc, bl ? nfb.cjux.fjh() : new nlv(f3).fjh());
        qxh2.abh(sFComponentText3);
        if (bl) {
            SFColorRGBA sFColorRGBA = sFGuiDarkfall.awtk.awkj;
            kvo2.abw(sFColorRGBA);
            sFComponentText.abw(sFColorRGBA);
            sFComponentText2.abw(sFColorRGBA);
            sFComponentText3.abw(sFColorRGBA);
        } else {
            qxh2.cjtx = new lfp(this.axfv, null, new SFPoint(n3, n + 4), new SFSize(58, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cjuw.fjh());
            qxh2.cjtx.pti().aaa(true, qxh2);
            qxh2.abh(qxh2.cjtx);
        }
        this.cjti.add(qxh2);
    }

    void nbc() {
        float f = 0.0f;
        int n = this.cjti.size();
        for (int i = 0; i < n; ++i) {
            qxh qxh2 = (qxh)this.cjti.get(i);
            if (qxh2.cjtv) continue;
            f += qxh2.cjtu;
        }
        this.cjtf.bdx(new nlv(f).fjh());
        BigDecimal bigDecimal = this.vuv().aofz.yli();
        this.cjtd.bdx(nfb.cjuz.aad(new nly(SFMarketConstants.aab(bigDecimal))).fjh());
        this.cjtg.bga(f <= 0.0f || bigDecimal.compareTo(qxc.bei(f)) < 0);
        int n2 = this.cjti.size();
        for (n = 0; n < n2; ++n) {
            ((qxh)this.cjti.get(n)).aak(bigDecimal);
        }
    }

    static BigDecimal bei(float f) {
        return new BigDecimal(Float.toString(f));
    }

    void vuy() {
        ArrayList arrayList = ner.rzj();
        int n = this.cjti.size();
        for (int i = 0; i < n; ++i) {
            qxh qxh2 = (qxh)this.cjti.get(i);
            if (qxh2.cjtv) continue;
            arrayList.add(qxh2.cjtt);
        }
        this.abi(arrayList.toArray(new SFGUID[arrayList.size()]));
    }

    void abi(SFGUID[] sFGUIDArray) {
        if (sFGUIDArray == null || sFGUIDArray.length <= 0) {
            return;
        }
        this.vuv().aofz.aae(this.cjsy, sFGUIDArray);
    }

    private void bal(boolean bl) {
        this.vuv().aofz.aumq.mma().aaa(bl, this.cjtk);
        this.cjsz.pvk().ouf().otk().aaa(bl, this.cjtm);
        if (this.cjth != null) {
            this.cjth.sqw().aaa(bl, this.cjtl);
        }
    }
}

