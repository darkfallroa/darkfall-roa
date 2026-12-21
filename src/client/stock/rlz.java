// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public final class rlz {
    public static final float cnzy = 40.0f;
    public static final int cnzz = 24;
    public static final int coaa = 144;
    public static final float coab = 12.0f;
    public static final int coac = 10;
    public static final float coad = 1.0E-4f;
    private static final float coae = 0.7f;
    private static final double coaf = 0.25;
    private static final float coag = 0.01f;
    private static final double[] coah = new double[144];
    private static int coai = 0;
    private final rly coaj;
    private final double coak;
    private final double[] coal = new double[24];
    private int coam = 0;
    private boolean cnum = false;
    private float cnun;
    private float coan;
    private float cnuo;
    private double auw;
    private Object coao = null;
    private double coap = Double.NaN;
    private String SetName = null;
    private int State = -1;
    private double coaq = 0.0;
    private final float[] coar = new float[10];
    private int coas = 0;
    private float coat = 0.0f;
    private int coau = 0;
    private float jek = 0.0f;
    private float coav = 0.0f;
    private float coaw = -1.0f;
    private double coax = Double.NaN;

    public rlz(rly rly2, double d) {
        this.coaj = rly2;
        this.coak = d;
        Arrays.fill(this.coal, Double.NEGATIVE_INFINITY);
    }

    public static void xbm() {
        Arrays.fill(coah, Double.NEGATIVE_INFINITY);
        coai = 0;
    }

    public float bfn(float f) {
        if (this.State < 0) {
            return -1.0f;
        }
        float f2 = f > 0.0f ? f : this.coaj.faf(this.State);
        return (float)(this.coaq / (double)f2);
    }

    public static float acw(nir nir2) {
        if (!(Float.isFinite(nir2.x) && Float.isFinite(nir2.y) && Float.isFinite(nir2.z) && Float.isFinite(nir2.btms))) {
            return Float.NaN;
        }
        return nir2.shr();
    }

    private static boolean aaa(rma rma2) {
        return Double.isFinite(rma2.coay) && Double.isFinite(rma2.coap) && Float.isFinite(rma2.aisz) && Float.isFinite(rma2.aita) && Float.isFinite(rma2.Z) && Float.isFinite(rma2.coaz) && Float.isFinite(rma2.afra) && Float.isFinite(rma2.cobb);
    }

    public void aaa(rma rma2, rmb rmb2) {
        boolean bl;
        if (!rlz.aaa(rma2)) {
            return;
        }
        if (!this.cnum || !(rma2.coay >= this.auw)) {
            this.aab(rma2);
            this.aac(rma2);
            return;
        }
        double d = rma2.coay - this.auw;
        float f = rma2.aisz - this.cnun;
        float f2 = rma2.aita - this.coan;
        float f3 = rma2.Z - this.cnuo;
        float f4 = (float)Math.sqrt(f * f + f3 * f3);
        boolean bl2 = bl = !(f4 <= 12.0f) || !(Math.abs(f2) <= 12.0f);
        if (bl) {
            this.coau = 11;
            this.jek = 0.0f;
            this.coax = Double.NaN;
        }
        this.aac(rma2);
        double d2 = this.aaa(rma2, d, f4, f2);
        if (this.State >= 0) {
            if (!bl) {
                this.aaa(rma2, f, f2, f3, f4);
            }
            this.aaa(rma2, d2, f, f2, f3, this.coau == 0, rmb2);
        }
        if (this.coau > 0) {
            --this.coau;
        }
        this.cnun = rma2.aisz;
        this.coan = rma2.aita;
        this.cnuo = rma2.Z;
        this.auw = rma2.coay;
    }

    private void aab(rma rma2) {
        this.cnum = true;
        this.cnun = rma2.aisz;
        this.coan = rma2.aita;
        this.cnuo = rma2.Z;
        this.auw = rma2.coay;
        this.coat = 0.0f;
        this.jek = 0.0f;
        this.coax = Double.NaN;
    }

    private void aac(rma rma2) {
        boolean bl;
        if (rma2.coao == this.coao && rma2.coap == this.coap) {
            return;
        }
        boolean bl2 = bl = this.SetName != null && this.SetName.equals(rma2.SetName) && rma2.Looping && !rma2.buhl;
        if (!bl) {
            this.coaq = 0.0;
        }
        this.coao = rma2.coao;
        this.coap = rma2.coap;
        this.SetName = rma2.SetName;
        this.State = this.coaj.clh(rma2.SetName);
    }

    private double aaa(rma rma2, double d, float f, float f2) {
        float f3;
        float f4 = f3 = rma2.afra > 0.0f ? rma2.afra : 0.0f;
        if (rma2.coba && rma2.cobb > 0.0f) {
            float f5 = rma2.cobc ? f : (float)Math.sqrt(f * f + f2 * f2);
            this.coar[this.coas] = this.coat;
            this.coas = (this.coas + 1) % 10;
            this.coat = f5;
            float f6 = 0.0f;
            for (int i = 0; i < 10; ++i) {
                f6 += this.coar[i];
            }
            float f7 = f6 / 10.0f * rma2.cobb;
            if (f7 < 1.0E-4f) {
                f7 = 1.0E-4f;
            } else if (f7 > rma2.cobb * 2.0f) {
                f7 = rma2.cobb * 2.0f;
            }
            return (double)f7 * (double)f3;
        }
        this.coat = 0.0f;
        return d * (double)f3;
    }

    private void aaa(rma rma2, float f, float f2, float f3, float f4) {
        if (f4 < 0.01f) {
            return;
        }
        float f5 = f2 / f4;
        if (f5 > 0.7f) {
            f5 = 0.7f;
        } else if (f5 < -0.7f) {
            f5 = -0.7f;
        }
        double d = Double.isNaN(this.coax) ? 1.0 : Math.min(1.0, (rma2.coay - this.coax) / 0.25);
        this.jek += (float)((double)(f5 - this.jek) * d);
        this.coav = f / f4;
        this.coaw = f3 / f4;
        this.coax = rma2.coay;
    }

    private void aaa(rma rma2, double d, float f, float f2, float f3, boolean bl, rmb rmb2) {
        boolean bl2;
        if (!(d > 0.0)) {
            return;
        }
        float f4 = rma2.coaz > 0.0f ? rma2.coaz : this.coaj.faf(this.State);
        double d2 = this.coaq;
        this.coaq += d;
        if (d >= (double)f4) {
            this.coaq %= (double)f4;
            return;
        }
        boolean bl3 = bl2 = this.coaq >= (double)f4;
        if (bl2) {
            this.coaq -= (double)f4;
        }
        if (!bl) {
            return;
        }
        float f5 = (float)(d2 / (double)f4);
        float f6 = (float)(this.coaq / (double)f4);
        float f7 = bl2 ? 1.0f - f5 + f6 : f6 - f5;
        int n = this.coaj.fag(this.State);
        for (int i = 0; i < n; ++i) {
            float f8;
            float f9 = this.coaj.anq(this.State, i);
            if (!bl2) {
                if (!(f9 > f5) || !(f9 <= f6)) continue;
                f8 = f9 - f5;
            } else if (f9 > f5) {
                f8 = f9 - f5;
            } else {
                if (!(f9 <= f6)) continue;
                f8 = 1.0f - f5 + f9;
            }
            float f10 = f7 > 0.0f ? f8 / f7 : 1.0f;
            this.aaa(rma2, this.cnun + f * f10, this.coan + f2 * f10, this.cnuo + f3 * f10, this.coaj.anr(this.State, i), this.coaj.ans(this.State, i), rmb2);
        }
    }

    private void aaa(rma rma2, float f, float f2, float f3, float f4, float f5, rmb rmb2) {
        double d;
        float f6 = (float)Math.sin(rma2.ckzz);
        float f7 = (float)Math.cos(rma2.ckzz);
        float f8 = -f5 * f6 - f4 * f7;
        float f9 = -f5 * f7 + f4 * f6;
        float f10 = f + f8;
        float f11 = f3 + f9;
        float f12 = f2 + this.jek * (f8 * this.coav + f9 * this.coaw);
        if (!(rma2.cobd && Float.isFinite(f10) && Float.isFinite(f12) && Float.isFinite(f11) && Float.isFinite(rma2.cobe) && Float.isFinite(rma2.cobf) && Float.isFinite(rma2.cobg))) {
            return;
        }
        float f13 = f10 - rma2.cobe;
        float f14 = f12 - rma2.cobf;
        float f15 = f11 - rma2.cobg;
        if (f13 * f13 + f14 * f14 + f15 * f15 > 1600.0f) {
            return;
        }
        if (this.coal[this.coam] > rma2.coay || coah[coai] > rma2.coay) {
            return;
        }
        this.coal[this.coam] = d = rma2.coay + this.coak;
        this.coam = (this.coam + 1) % 24;
        rlz.coah[rlz.coai] = d;
        coai = (coai + 1) % 144;
        rmb2.abo(f10, f12, f11);
    }

    static {
        Arrays.fill(coah, Double.NEGATIVE_INFINITY);
    }
}

