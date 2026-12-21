// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class qbw {
    public static final int cdjw = 0;
    public static final int cdjx = 1;
    public static final int cdjy = 2;
    public static final int cdjz = 0;
    public static final int cdka = 1;
    public static final int cdkb = 2;
    public static final int cdkc = 3;
    public static final int cphs = 4;
    public static final int cpht = 0;
    public static final int cphu = 1;
    public static final int cphv = 2;
    public static final String cdkd = "damage";
    public static final String cdke = "death";
    public static final String cdkf = "moved";
    public static final String cdkg = "left-area";
    public static final String cdkh = "state-change";
    public static final float cdki = 2.0f;
    public static final double cphw = 60.0;
    private static final int[] cphx = new int[]{30, 10};
    private double cdkj = 1200.0;
    private double cdkk = 30.0;
    private double cdkl = 3600.0;
    private float cdkm = 2.0f;
    private double cphy = 1200.0;
    private int cdkn = 0;
    private double cdko;
    private double cdkp;
    private boolean cdkq;
    private String cdkr;
    private double cdks;
    private float cdkt;
    private float cdku;
    private float cdkv;
    private String cdkw;
    private double cphz = 60.0;
    private boolean cpia;
    private double cpib;
    private int cpic;
    private double cdkx = -1.0;

    public void aak(double d, double d2, double d3) {
        if (d > 0.0) {
            this.cdkj = d;
        }
        if (d2 > 0.0) {
            this.cdkk = d2;
        }
        if (d3 > 0.0) {
            this.cdkl = d3;
        }
    }

    public void bcq(float f) {
        if (f > 0.0f) {
            this.cdkm = f;
        }
    }

    public double uov() {
        return this.cdkj;
    }

    public double xjl() {
        return this.cphy;
    }

    public double uow() {
        return this.cdkk;
    }

    public double uox() {
        return this.cdkl;
    }

    public int hcv() {
        return this.cdkn;
    }

    public boolean cwg() {
        return this.cdkn == 0;
    }

    public boolean uoy() {
        return this.cdkn == 1;
    }

    public boolean uoz() {
        return this.cdkn == 2;
    }

    public String upa() {
        return this.cdkw;
    }

    public boolean ajz(double d) {
        if (this.cdkn != 0) {
            return false;
        }
        if (this.upd()) {
            return false;
        }
        this.cdkn = 1;
        this.cphy = this.cdkj;
        this.cdko = d + this.cphy;
        this.bzu(null);
        this.xjp();
        return true;
    }

    public boolean amy(double d) {
        if (this.cdkn != 1) {
            return false;
        }
        if (this.upd()) {
            return false;
        }
        this.cphy = this.cdkj;
        this.cdko = d + this.cphy;
        this.bzu(cdkh);
        this.xjp();
        return true;
    }

    public void amz(double d) {
        if (d > 0.0) {
            this.cphz = d;
        }
    }

    public double xjm() {
        return this.cphz;
    }

    public int aad(boolean bl, double d) {
        if (this.cdkn != 1) {
            return 0;
        }
        if (bl) {
            if (!this.cpia) {
                return 0;
            }
            this.xjp();
            return 2;
        }
        if (this.cpia) {
            return 0;
        }
        this.cpia = true;
        this.cpib = d + this.cphz;
        this.cpic = 0;
        while (this.cpic < cphx.length && (double)cphx[this.cpic] >= this.cphz) {
            ++this.cpic;
        }
        return 1;
    }

    public boolean xjn() {
        return this.cpia;
    }

    public double ana(double d) {
        if (!this.cpia) {
            return 0.0;
        }
        double d2 = this.cpib - d;
        return d2 > 0.0 ? d2 : 0.0;
    }

    public int anb(double d) {
        if (!this.cpia) {
            return 0;
        }
        double d2 = this.cpib - d;
        if (d2 <= 0.0) {
            return 0;
        }
        int n = 0;
        while (this.cpic < cphx.length && d2 <= (double)cphx[this.cpic]) {
            n = cphx[this.cpic];
            ++this.cpic;
        }
        return n;
    }

    public double aka(double d) {
        if (this.cdkn != 1) {
            return 0.0;
        }
        double d2 = this.cdko - d;
        return d2 > 0.0 ? d2 : 0.0;
    }

    public double akb(double d) {
        if (this.cdkn != 2) {
            return 0.0;
        }
        double d2 = this.cdkp - d;
        return d2 > 0.0 ? d2 : 0.0;
    }

    public double akc(double d) {
        if (this.cdkn == 1) {
            double d2 = this.aka(d);
            if (d2 <= 0.0 && this.cpia) {
                return this.ana(d);
            }
            return d2;
        }
        if (this.cdkn == 2) {
            return this.akb(d);
        }
        return 0.0;
    }

    public boolean aaa(String string, double d, float f, float f2, float f3) {
        if (this.cdkn != 1) {
            return false;
        }
        if (string == null) {
            return false;
        }
        if (this.cdkq) {
            return string.equals(this.cdkr);
        }
        this.cdkq = true;
        this.cdkr = string;
        this.cdks = d + this.cdkk;
        this.cdkt = f;
        this.cdku = f2;
        this.cdkv = f3;
        this.cdkw = null;
        return true;
    }

    public boolean upb() {
        return this.cdkq;
    }

    public String upc() {
        return this.cdkr;
    }

    public double akd(double d) {
        if (!this.cdkq) {
            return 0.0;
        }
        double d2 = this.cdks - d;
        return d2 > 0.0 ? d2 : 0.0;
    }

    public boolean bzt(String string) {
        if (!this.cdkq) {
            return false;
        }
        this.bzu(string);
        return true;
    }

    public boolean adw(String string, String string2) {
        if (!this.cdkq) {
            return false;
        }
        if (string == null || !string.equals(this.cdkr)) {
            return false;
        }
        this.bzu(string2);
        return true;
    }

    public boolean abh(float f, float f2, float f3) {
        if (!this.cdkq) {
            return false;
        }
        float f4 = f - this.cdkt;
        float f5 = f2 - this.cdku;
        float f6 = f3 - this.cdkv;
        if (f4 * f4 + f5 * f5 + f6 * f6 <= this.cdkm * this.cdkm) {
            return false;
        }
        this.bzu(cdkf);
        return true;
    }

    public int ake(double d) {
        if (this.cdkn == 1) {
            if (this.cdkq && d >= this.cdks) {
                this.bzu(null);
                this.xjo();
                return 2;
            }
            if (this.cpia && d >= this.cpib) {
                this.bzu(cdkh);
                this.xjo();
                return 4;
            }
            if (d >= this.cdko && !this.cpia) {
                this.bzu(cdkh);
                this.aks(d);
                return 1;
            }
            return 0;
        }
        if (this.cdkn == 2 && d >= this.cdkp) {
            this.cdkn = 0;
            this.cdkp = 0.0;
            return 3;
        }
        return 0;
    }

    public void akq(double d) {
        this.cdkx = d;
    }

    public boolean upd() {
        return this.cdkx >= 0.0;
    }

    public void akr(double d) {
        if (!this.upd()) {
            return;
        }
        double d2 = this.cdkx;
        this.cdkx = -1.0;
        this.aam(d, d2);
    }

    public void aam(double d, double d2) {
        this.cdkx = -1.0;
        this.bzu(null);
        this.xjp();
        if (d2 <= 0.0) {
            this.cdkn = 0;
            this.cdkp = 0.0;
            return;
        }
        this.cdkn = 2;
        this.cdkp = d + d2;
    }

    public void reset() {
        this.cdkn = 0;
        this.cdko = 0.0;
        this.cdkp = 0.0;
        this.cdkx = -1.0;
        this.bzu(null);
        this.xjp();
    }

    private void xjo() {
        this.cdkn = 0;
        this.cdko = 0.0;
        this.xjp();
    }

    private void aks(double d) {
        this.cdkn = 2;
        this.cdko = 0.0;
        this.cdkp = d + this.cdkl;
        this.xjp();
    }

    private void xjp() {
        this.cpia = false;
        this.cpib = 0.0;
        this.cpic = 0;
    }

    private void bzu(String string) {
        this.cdkq = false;
        this.cdkr = null;
        this.cdks = 0.0;
        this.cdkv = 0.0f;
        this.cdku = 0.0f;
        this.cdkt = 0.0f;
        if (string != null) {
            this.cdkw = string;
        }
    }

    public String toString() {
        return "SFGlyphChallengeMachine{state=" + this.cdkn + ", windowEnd=" + this.cdko + ", immunityEnd=" + this.cdkp + ", channelling=" + this.cdkr + ", leashEnd=" + (this.cpia ? Double.toString(this.cpib) : "-") + "}";
    }
}

