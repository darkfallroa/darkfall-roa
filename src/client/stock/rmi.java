// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class rmi {
    public static final int cocw = 0;
    public static final int cocx = 1;
    public static final int cocy = 2;
    public static final int cocz = 24;
    public static final int coda = 24;
    public static final double codb = 30.0;
    public static final double codc = 10.0;
    public static final double codd = 1.0;
    public static final float code = 0.55f;
    public static final int codf = 6;
    public static final float codg = 0.15f;
    public static final float codh = 0.3f;
    public static final float codi = 1.5f;
    public static final float codj = 1.5f;
    public static final String codk = "sfx_pulse_64x64_grey_01.dds";
    public static final float codl = 0.01f;
    public static final float codm = 5.0E-4f;
    public static final float codn = 2.0f;
    public static final float codo = 0.02f;
    public static final double codp = 0.3;
    private static final SFColorRGBA[] codq = new SFColorRGBA[]{new SFColorRGBA(1.0f, 0.71f, 0.28f, 0.9f), new SFColorRGBA(0.49f, 1.0f, 0.54f, 0.9f), new SFColorRGBA(1.0f, 0.35f, 0.31f, 0.9f)};
    private final rmp codr;
    private final SFGUID cods;
    private final SFGUID[] codt;
    private final rmn codu;
    private final rmj codv = new rmj(10.0);
    private rmg codw = null;
    private rmg codx = null;
    private int cody = -1;
    private float codz = Float.NaN;
    private double coea = Double.NEGATIVE_INFINITY;
    private rmg coeb = null;
    private double evv = Double.NEGATIVE_INFINITY;
    private rmg coec = null;
    private rmg coed = null;
    private float coee = Float.NaN;
    private double coef = Double.NEGATIVE_INFINITY;
    private double coay = 0.0;

    public rmi(rmp rmp2, SFGUID sFGUID, SFGUID[] sFGUIDArray) {
        this.codr = rmp2;
        this.cods = sFGUID;
        this.codt = sFGUIDArray != null ? sFGUIDArray : new SFGUID[]{};
        this.codu = new rmn(rmp2, sFGUID, 48, codk);
    }

    public void aaa(double d, rmg rmg2, int n) {
        boolean bl;
        boolean bl2;
        if (rmg2 == null) {
            return;
        }
        this.codw = rmg2;
        this.coay = d;
        if (this.coed != null && d - this.coef > 0.3 && rmi.aaa(this.coed, rmg2, 2.0f, 0.02f)) {
            this.coed = null;
            this.coee = Float.NaN;
        }
        boolean bl3 = bl2 = this.coeb == null || rmi.aaa(this.coeb, rmg2, 0.01f, 5.0E-4f);
        if ((bl2 || d - this.evv >= 0.999999999) && this.codv.amr(d)) {
            this.aaa(d, rmg2);
        }
        float f = this.xci();
        boolean bl4 = bl = this.codx == null || rmi.aaa(this.codx, rmg2, 0.01f, 5.0E-4f) || n != this.cody || !rmi.acr(f, this.codz);
        if (bl && d - this.coea >= 0.03333333233333333) {
            this.aaa(rmg2, n, f);
            this.codx = rmg2;
            this.cody = n;
            this.codz = f;
            this.coea = d;
        }
    }

    public boolean aaf(SFResponseBase sFResponseBase) {
        if (sFResponseBase == null || sFResponseBase.roa() != 4870 || this.coec == null) {
            return false;
        }
        if (!this.codv.bwi(sFResponseBase.agm)) {
            return false;
        }
        rmh rmh2 = this.coec.aab(((mro)sFResponseBase).roh());
        this.coed = this.coec;
        this.coee = rmh2 != null ? rmh2.ckxr : Float.NaN;
        this.coef = this.coay;
        this.coec = null;
        return true;
    }

    public rmh xcg() {
        float f = this.xci();
        if (Float.isNaN(f)) {
            return null;
        }
        return new rmh(this.codw.bfo(f), f);
    }

    public void xch() {
        this.codu.xcj();
        this.codv.reset();
        this.codw = null;
        this.codx = null;
        this.cody = -1;
        this.codz = Float.NaN;
        this.coea = Double.NEGATIVE_INFINITY;
        this.coeb = null;
        this.evv = Double.NEGATIVE_INFINITY;
        this.coec = null;
        this.coed = null;
        this.coee = Float.NaN;
        this.coef = Double.NEGATIVE_INFINITY;
    }

    private float xci() {
        if (this.codw == null || this.coed == null || Float.isNaN(this.coee)) {
            return Float.NaN;
        }
        return Math.min(this.coee, this.codw.yol);
    }

    private void aaa(double d, rmg rmg2) {
        mfr mfr2 = this.codr.fai(2823);
        if (!(mfr2 instanceof mhq)) {
            return;
        }
        mhq mhq2 = (mhq)mfr2;
        mhq2.aaa(rmg2.xcf());
        mhq2.dpp(5);
        mhq2.blu(this.cods);
        mhq2.dpl(0);
        mhq2.aay(this.codt);
        this.codr.aag(mhq2);
        this.codv.aaj(mhq2.getGUID(), d);
        this.coeb = rmg2;
        this.evv = d;
        this.coec = rmg2;
    }

    private void aaa(rmg rmg2, int n, float f) {
        int n2;
        float f2;
        int n3;
        SFColorRGBA sFColorRGBA = codq[Math.max(0, Math.min(codq.length - 1, n))];
        boolean bl = !Float.isNaN(f);
        float f3 = bl ? f : rmg2.yol;
        boolean bl2 = rmg2.cocr.coff == 1 && f3 > 0.0f;
        float f4 = f3 / 24.0f;
        for (n3 = 0; n3 < 24; ++n3) {
            if (!bl2) {
                this.codu.aaa(n3, null, 1.5f, sFColorRGBA, false);
                continue;
            }
            f2 = (float)n3 * f4;
            float f5 = f2 + 0.55f * f4;
            SFColorRGBA sFColorRGBA2 = sFColorRGBA;
            int n4 = 23 - n3;
            if (!bl && rmg2.cocu && n4 < 6) {
                float f6 = 0.15f + 0.85f * (float)n4 / 6.0f;
                sFColorRGBA2 = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a * f6);
            }
            this.codu.aaa(n3, new SFVector3[]{rmg2.bfo(f2), rmg2.bfo(f5)}, 1.5f, sFColorRGBA2, true);
        }
        if (!bl) {
            for (n3 = 0; n3 < 24; ++n3) {
                this.codu.aaa(24 + n3, null, 1.5f, sFColorRGBA, false);
            }
            return;
        }
        SFVector3 sFVector3 = rmg2.bfo(f);
        f2 = rmg2.cocr.cofj;
        SFVector3[] sFVector3Array = new SFVector3[25];
        for (n2 = 0; n2 <= 24; ++n2) {
            double d = Math.PI * 2 * (double)n2 / 24.0;
            sFVector3Array[n2] = new SFVector3(sFVector3.x + f2 * (float)Math.cos(d), sFVector3.y + 0.3f, sFVector3.z + f2 * (float)Math.sin(d));
        }
        for (n2 = 0; n2 < 24; ++n2) {
            this.codu.aaa(24 + n2, new SFVector3[]{sFVector3Array[n2], sFVector3Array[n2 + 1]}, 1.5f, sFColorRGBA, true);
        }
    }

    private static boolean aaa(rmg rmg2, rmg rmg3, float f, float f2) {
        if (rmg2.cocr != rmg3.cocr && (rmg2.cocr.coff != rmg3.cocr.coff || rmg2.cocr.cofg != rmg3.cocr.cofg || rmg2.cocr.cofh != rmg3.cocr.cofh || rmg2.cocr.cofi != rmg3.cocr.cofi || rmg2.cocr.cofj != rmg3.cocr.cofj)) {
            return true;
        }
        float f3 = rmg2.cocs.x - rmg3.cocs.x;
        float f4 = rmg2.cocs.y - rmg3.cocs.y;
        float f5 = rmg2.cocs.z - rmg3.cocs.z;
        if (f3 * f3 + f4 * f4 + f5 * f5 > f * f) {
            return true;
        }
        float f6 = rmg2.coct.length();
        float f7 = rmg3.coct.length();
        if (f6 < 1.0E-6f || f7 < 1.0E-6f) {
            return f6 != f7;
        }
        float f8 = (rmg2.coct.x * rmg3.coct.x + rmg2.coct.y * rmg3.coct.y + rmg2.coct.z * rmg3.coct.z) / (f6 * f7);
        return Math.acos(Math.max(-1.0f, Math.min(1.0f, f8))) > (double)f2;
    }

    private static boolean acr(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return Float.isNaN(f) && Float.isNaN(f2);
        }
        return Math.abs(f - f2) < 1.0E-4f;
    }
}

