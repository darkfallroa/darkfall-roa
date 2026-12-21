// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatTextModifier$Motion;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class sdu
extends kay {
    private static final int cuvn = 320;
    private static final int cuvo = 8;
    private static final int cuvp = 210;
    private static final int cuvq = 32;
    private static final int cuvr = 8;
    private static final int cuvs = -10000;
    private static final double cuvt = 0.22;
    private static final double cuvu = 0.7;
    private SFChatTextModifier$Motion cira = SFChatTextModifier$Motion.NONE;
    private double csxc = 5.5;
    private double cuvv = 6.42;
    private static final int cuvw = 26;
    private static final int cuvx = 18;
    private final SFGuiDarkfall cuvy;
    private final kvo cuvz;
    private icc cuwa;
    private kvo asjh;
    private long cuwb = 0L;
    private int cuwc = -10000;
    private int cuwd = -10000;
    private boolean cuwe = false;
    private int cuwf = 0;
    private float Scale = 1.0f;

    public sdu(SFGuiDarkfall sFGuiDarkfall, String string) {
        super(sFGuiDarkfall, string, new SFPoint(-10000, -10000), new SFSize(320, 40));
        this.cuvy = sFGuiDarkfall;
        this.cuvz = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(320, 40), sFGuiDarkfall.annr.awhl);
        this.aal(this.cuvz);
    }

    private kbp aaa(rxg rxg2) {
        kbp kbp2 = this.cuvy.awtk.awim;
        float f = rxg2.csxd * this.Scale;
        if (f == 1.0f) {
            return kbp2;
        }
        int n = Math.max(8, Math.round((float)kbp2.axkb * f));
        return new kbp(kbp2.axka, n, kbp2.axkc, kbp2.axkd);
    }

    public void setScale(float f) {
        this.Scale = f > 0.0f ? f : 1.0f;
    }

    private int fnv(int n) {
        return Math.round((float)n * this.Scale);
    }

    public boolean yjg() {
        return this.cuwb != 0L;
    }

    public boolean aaa(sdu sdu2) {
        if (sdu2 == null || sdu2.cuwb == 0L) {
            return false;
        }
        if (this.cuwb == 0L) {
            return false;
        }
        return this.cuwb < sdu2.cuwb;
    }

    public void fpk(int n) {
        this.cuwf = n;
    }

    public void aaa(String string, rxg rxg2, int n, int n2, int n3, int n4) {
        this.aaa(null, string, rxg2, n, n2, n3, n4);
    }

    public void aaa(nkh nkh2, String string, rxg rxg2, int n, int n2, int n3, int n4) {
        if (string == null || string.length() == 0) {
            return;
        }
        rxg rxg3 = rxg2 != null ? rxg2 : rxg.cswz;
        this.csxc = rxg3.csxc;
        this.cira = rxg3.csxb;
        this.cuvv = 0.22 + this.csxc + 0.7;
        boolean bl = nkh2 != null;
        int n5 = this.fnv(8);
        int n6 = this.fnv(32);
        int n7 = this.fnv(8);
        int n8 = bl ? this.fnv(210) : this.fnv(320);
        int n9 = bl ? n5 + n6 + n7 : n5;
        int n10 = n8 - n9 - n5;
        hkc hkc2 = new hkc(this.cuvy.anur.anyk, "", this.aaa(rxg3), SFColorRGBA.BRIGHT_WHITE, false, 0L);
        hkc2.aah(string, n10, n10 / 2);
        int n11 = hkc2.lzt();
        int n12 = bl ? Math.max(n11, n6) : n11;
        int n13 = n12 + n5 * 2;
        if (this.cuwa != null) {
            this.cuwa.ous();
            this.cuwa = null;
        }
        this.aak(new SFSize(n8, n13));
        this.cuvz.aaj(0, 0, n8, n13);
        if (bl) {
            if (this.asjh == null) {
                this.asjh = new kvo((kbr)this.cuvy, null, SFPoint.ZERO, new SFSize(n6, n6), nkh2);
                this.aal(this.asjh);
            } else {
                this.asjh.aag(nkh2);
            }
            this.asjh.aaj(n5, (n13 - n6) / 2, n6, n6);
            this.asjh.bew(false);
        } else if (this.asjh != null) {
            this.asjh.bew(true);
        }
        this.cuwa = new icc(this.cuvy, null, new SFPoint(n9, n5), SFSize.btwg, hkc2, true);
        this.aal(this.cuwa);
        this.cuwa.aaj(n9, (n13 - n11) / 2, n10, n11);
        this.cuwe = n + n3 / 2 > n4 / 2;
        this.cuwc = this.cuwe ? n - n8 - 6 : n + n3 + 6;
        this.cuwd = n2 + n3 - n13;
        if (this.cuwd < 0) {
            this.cuwd = n2;
        }
        this.cuwb = System.currentTimeMillis();
        this.aoq(0.0);
        this.bew(false);
        this.ovx();
    }

    public boolean yjh() {
        if (this.cuwb == 0L) {
            return false;
        }
        double d = (double)(System.currentTimeMillis() - this.cuwb) / 1000.0;
        if (d >= this.cuvv) {
            this.xbf();
            return false;
        }
        this.aoq(d);
        return true;
    }

    public void xbf() {
        this.cuwb = 0L;
        this.bew(true);
        this.abk(new SFPoint(-10000, -10000));
    }

    private void aoq(double d) {
        double d2;
        double d3 = d >= 0.22 ? 1.0 : d / 0.22;
        double d4 = 1.0 - Math.pow(1.0 - d3, 3.0);
        int n = (int)Math.round((1.0 - d4) * 26.0);
        int n2 = this.cuwe ? this.cuwc + n : this.cuwc - n;
        int n3 = this.cuwd - this.cuwf;
        if (d > 0.22 + this.csxc) {
            d2 = (d - 0.22 - this.csxc) / 0.7;
            n3 -= (int)Math.round(d2 * 18.0);
        }
        if (d3 >= 1.0) {
            d2 = d - 0.22;
            switch (this.cira) {
                case WAVE: {
                    n3 += (int)Math.round(Math.sin(d2 * 3.0) * 3.0);
                    break;
                }
                case SHAKE: {
                    n2 += (int)Math.round(Math.sin(d2 * 37.0) * 2.0);
                    n3 += (int)Math.round(Math.cos(d2 * 41.0) * 2.0);
                    break;
                }
            }
        }
        this.abk(new SFPoint(n2, n3));
        float f = 1.0f;
        if (d < 0.22) {
            f = (float)d4;
        } else if (d > 0.22 + this.csxc) {
            f = (float)(1.0 - (d - 0.22 - this.csxc) / 0.7);
        }
        if (this.cira == SFChatTextModifier$Motion.FLASH && d >= 0.22 && d <= 0.22 + this.csxc) {
            double d5 = (d - 0.22) * 4.0;
            f *= (float)(0.62 + 0.38 * (0.5 - 0.5 * Math.cos(d5)));
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        this.cuvz.abw(new SFColorRGBA(0.06f, 0.05f, 0.04f, 0.88f * f));
        if (this.asjh != null) {
            this.asjh.abw(new SFColorRGBA(1.0f, 1.0f, 1.0f, f));
        }
        if (this.cuwa != null) {
            this.cuwa.abd(new SFColorRGBA(1.0f, 1.0f, 1.0f, f));
        }
    }
}

