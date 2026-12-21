// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kba
extends kuh {
    private static final int cwfk = 18;
    private static final int cfuq = 16;
    private static final int cfur = 4;
    private static final int cfus = 2;
    private static final int cfut = 14;
    private final kbb axhn;
    private boolean Initialized;

    public static SFSize aaa(kbr kbr2, kbb kbb2, nkh nkh2, kdu[] kduArray, kdu kdu2) {
        int n;
        int n2;
        int n3;
        for (n3 = 0; n3 < kduArray.length; ++n3) {
            if (!kduArray[n3].cfuv) continue;
            kduArray[n3].toh = 16;
        }
        n3 = nkh2 == null ? 0 : nkh2.btxx.W;
        int n4 = 0;
        int n5 = 0;
        for (n2 = 0; n2 < kduArray.length; ++n2) {
            if (kduArray[n2].cfuv) continue;
            if (kduArray[n2].cfva) {
                kduArray[n2].toh = 14;
                continue;
            }
            if (kduArray[n2].axtf.axth instanceof kwz) {
                if (n3 >= kbb2.axhq) continue;
                n3 = kbb2.axhq;
                continue;
            }
            SFSize sFSize = kbr2.aaa(kduArray[n2].axtf.axth.bapz, kduArray[n2].axtg);
            kduArray[n2].toh = sFSize.H;
            n = sFSize.W;
            if (kduArray[n2].cfuw != null) {
                n += 20;
            }
            if (kduArray[n2].cfux != null) {
                SFSize sFSize2 = kbr2.aaa(kduArray[n2].cfuy.axth.bapz, kduArray[n2].cfux);
                if (kduArray[n2].toh < sFSize2.H) {
                    kduArray[n2].toh = sFSize2.H;
                }
                n += sFSize2.W;
                if (kduArray[n2].cfuz) {
                    int n6 = sFSize.W + (kduArray[n2].cfuw != null ? 20 : 0);
                    if (n6 > n4) {
                        n4 = n6;
                    }
                    if (sFSize2.W > n5) {
                        n5 = sFSize2.W;
                    }
                }
            }
            if (n3 >= n) continue;
            n3 = n;
        }
        if (n4 + 4 + n5 > n3) {
            n3 = n4 + 4 + n5;
        }
        if (kdu2 != null) {
            if (kdu2.axtf.axth instanceof kwz) {
                if (n3 < kbb2.axhq) {
                    n3 = kbb2.axhq;
                }
            } else {
                SFSize sFSize = kbr2.aaa(kdu2.axtf.axth.bapz, kdu2.axtg);
                kdu2.toh = sFSize.H;
                if (n3 < sFSize.W) {
                    n3 = sFSize.W;
                }
            }
        }
        n2 = nkh2 == null ? 0 : nkh2.btxx.H;
        for (int i = 0; i < kduArray.length; ++i) {
            if (kduArray[i].cfuv) continue;
            kduArray[i].toh = kduArray[i].axtf.axth instanceof kwz ? kbr2.aaa(kduArray[i].axtf.axth.bapz, kduArray[i].axtg, true, n3, true) : kbr2.aaa((kbp)kduArray[i].axtf.axth.bapz, (String)kduArray[i].axtg).H;
            if (kduArray[i].cfux != null && kduArray[i].toh < (n = kbr2.aaa((kbp)kduArray[i].cfuy.axth.bapz, (String)kduArray[i].cfux).H)) {
                kduArray[i].toh = n;
            }
            if (kduArray[i].cfuw != null && kduArray[i].toh < 16) {
                kduArray[i].toh = 16;
            }
            if (kduArray[i].cfva) {
                kduArray[i].toh = 14;
            }
            if (kduArray[i].cwfq) {
                kduArray[i].toh = 18;
            }
            if (kduArray[i].cfuu) continue;
            n2 += kduArray[i].toh;
        }
        if (kdu2 != null) {
            kdu2.toh = kdu2.axtf.axth instanceof kwz ? kbr2.aaa(kdu2.axtf.axth.bapz, kdu2.axtg, true, n3, true) : kbr2.aaa((kbp)kdu2.axtf.axth.bapz, (String)kdu2.axtg).H;
            n2 += kdu2.toh;
        }
        return new SFSize(kbb2.axhs.W + n3 + kbb2.axhs.W, kbb2.axhs.H + n2 + kbb2.axhs.H);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        super.cne();
        this.Initialized = false;
    }

    public kba(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kbb kbb2, nkh nkh2, kdu[] kduArray, kdu kdu2) {
        super(kbr2, string, sFPoint, sFSize, kbb2.axhp);
        int n;
        int n2;
        int n3;
        this.axhn = kbb2;
        int n4 = this.axhn.axhs.H;
        int n5 = this.ovt() - this.axhn.axhs.W * 2;
        int n6 = this.axhn.axhs.W;
        for (n3 = 0; n3 < kduArray.length; ++n3) {
            int n7;
            if (kduArray[n3].cfux == null || !kduArray[n3].cfuz) continue;
            int n8 = this.axfv.aaa((kbp)kduArray[n3].axtf.axth.bapz, (String)kduArray[n3].axtg).W;
            if (kduArray[n3].cfuw != null) {
                n8 += 20;
            }
            if ((n7 = this.axhn.axhs.W + n8 + 4) <= n6) continue;
            n6 = n7;
        }
        if (kdu2 != null) {
            SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(this.axhn.axhs.W, n4), new SFSize(n5, kdu2.toh), kdu2.axtf.axth, kdu2.axtg);
            this.aal(sFComponentText);
            n4 += kdu2.toh;
        }
        if (nkh2 != null) {
            n3 = this.axhn.axhs.W + (n5 - nkh2.btxx.W) / 2;
            kvo kvo2 = new kvo(this.axfv, null, new SFPoint(n3, n4), null, nkh2);
            this.aal(kvo2);
            n4 += nkh2.btxx.H;
        }
        n3 = this.axhn.axhs.H;
        for (n2 = 0; n2 < kduArray.length; ++n2) {
            if (!kduArray[n2].cfuv) continue;
            if (kduArray[n2].cfuw != null) {
                var14_19 = new kvo(this.axfv, null, new SFPoint(this.axhn.axhs.W, n3), new SFSize(16, 16), kduArray[n2].cfuw);
                this.aal(var14_19);
                if (kduArray[n2].axtg != null && kduArray[n2].axtg.length() > 0) {
                    SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(this.axhn.axhs.W + 16 + 4, n3), new SFSize(n5, 16), kduArray[n2].axtf.axth, kduArray[n2].axtg);
                    this.aal(sFComponentText);
                }
            } else {
                var14_19 = new SFComponentText(this.axfv, null, new SFPoint(this.axhn.axhs.W, n3), new SFSize(16, 16), kduArray[n2].axtf.axth, kduArray[n2].axtg);
                this.aal(var14_19);
            }
            n3 += 18;
        }
        n3 = this.axhn.axhs.H;
        n2 = this.axhn.axhs.H;
        for (n = 0; n < kduArray.length; ++n) {
            if (!kduArray[n].cfuu) continue;
            if (kduArray[n].cfux != null) {
                int n9 = this.axfv.aaa((kbp)kduArray[n].axtf.axth.bapz, (String)kduArray[n].axtg).W;
                SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(this.axhn.axhs.W, n3), new SFSize(n9, kduArray[n].toh), kduArray[n].axtf.axth, kduArray[n].axtg);
                this.aal(sFComponentText);
                SFComponentText sFComponentText2 = new SFComponentText(this.axfv, null, new SFPoint(this.axhn.axhs.W + n9, n3), new SFSize(n5 - n9, kduArray[n].toh), kduArray[n].cfuy.axth, kduArray[n].cfux);
                this.aal(sFComponentText2);
                n3 += kduArray[n].toh;
                continue;
            }
            SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(this.axhn.axhs.W, n2), new SFSize(n5, kduArray[n].toh), kduArray[n].axtf.axth, kduArray[n].axtg);
            this.aal(sFComponentText);
            n2 += kduArray[n].toh;
        }
        for (n = 0; n < kduArray.length; ++n) {
            kuo kuo2;
            if (kduArray[n].cfuu || kduArray[n].cfuv) continue;
            if (kduArray[n].cwfq) {
                this.aal(new slr(this.axfv, null, new SFPoint(this.axhn.axhs.W, n4 + (kduArray[n].toh - 12) / 2), n5));
                n4 += kduArray[n].toh;
                continue;
            }
            if (kduArray[n].cfva) {
                iuk iuk2 = new iuk((SFGuiDarkfall)this.axfv, null, new SFPoint(this.axhn.axhs.W, n4), new SFSize(n5, kduArray[n].toh), kduArray[n].cfvb, kduArray[n].cfvc, kduArray[n].cfve, kduArray[n].cfvd, null);
                if (kduArray[n].cfvf != null) {
                    iuk2.nmx().abw(kduArray[n].cfvf);
                }
                this.aal(iuk2);
                if (kduArray[n].axtg != null && kduArray[n].axtg.length() > 0) {
                    SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(this.axhn.axhs.W, n4), new SFSize(n5, kduArray[n].toh), kduArray[n].axtf.axth, kduArray[n].axtg);
                    this.aal(sFComponentText);
                }
                n4 += kduArray[n].toh;
                continue;
            }
            int n10 = this.axhn.axhs.W;
            int n11 = n5;
            if (kduArray[n].cfuw != null) {
                int n12 = n4 + (kduArray[n].toh - 16) / 2;
                kuo2 = new kvo(this.axfv, null, new SFPoint(this.axhn.axhs.W, n12), new SFSize(16, 16), kduArray[n].cfuw);
                this.aal(kuo2);
                n10 += 20;
                n11 -= 20;
            }
            if (kduArray[n].cfux != null) {
                int n13;
                int n14;
                int n15 = this.axfv.aaa((kbp)kduArray[n].axtf.axth.bapz, (String)kduArray[n].axtg).W;
                kuo2 = new SFComponentText(this.axfv, null, new SFPoint(n10, n4), new SFSize(n15, kduArray[n].toh), kduArray[n].axtf.axth, kduArray[n].axtg);
                this.aal(kuo2);
                if (kduArray[n].cfuz) {
                    n14 = n6;
                    n13 = this.axhn.axhs.W + n5 - n6;
                } else {
                    n14 = n10 + n15;
                    n13 = n11 - n15;
                }
                SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n14, n4), new SFSize(n13, kduArray[n].toh), kduArray[n].cfuy.axth, kduArray[n].cfux);
                this.aal(sFComponentText);
            } else {
                SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n10, n4), new SFSize(n11, kduArray[n].toh), kduArray[n].axtf.axth, kduArray[n].axtg);
                this.aal(sFComponentText);
            }
            n4 += kduArray[n].toh;
        }
        if (this.axhn.cwfl != null && this.axhn.cwfm > 0) {
            n = this.axhn.cwfm;
            SFPoint[] sFPointArray = new SFPoint[]{new SFPoint(0, 0), new SFPoint(0, sFSize.H - n), new SFPoint(0, 0), new SFPoint(sFSize.W - n, 0)};
            SFSize[] sFSizeArray = new SFSize[]{new SFSize(sFSize.W, n), new SFSize(sFSize.W, n), new SFSize(n, sFSize.H), new SFSize(n, sFSize.H)};
            for (int i = 0; i < 4; ++i) {
                this.aal(new kvo(this.axfv, null, sFPointArray[i], sFSizeArray[i], this.axhn.cwfl));
            }
        }
    }
}

