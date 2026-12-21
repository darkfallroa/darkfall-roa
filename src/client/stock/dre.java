// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.util.SFGamelogicInfo;

public class dre {
    private String yxq;
    private String gjt;
    private int yxr;
    private float gjo;
    private float gjp;
    private float gjq;
    private float gjr;
    private int yxs;
    private int yxt;
    private int yxu;
    private double yxv;
    private double yxw;
    private double yxx;
    private double yxy;
    private double yxz;
    private double yya;
    private double yyb;
    private int yyc;
    private Map yyd = ner.rzk();
    private List yye = ner.rzj();
    public static final int[] yyf = new int[]{3, 3, 3, 4, 4, 5, 5, 5, 6, 6, 7, 7, 7, 8, 8, 9, 9, 9, 10, 10};

    public void jmc() {
        if (this.yxx > this.yxw) {
            double d = this.yxx;
            this.yxx = this.yxw;
            this.yxw = d;
        }
    }

    int aam(int n, int n2, int n3) {
        return Math.min(Math.max(n, n2), n3);
    }

    public List aad(int n, double d, int n2) {
        ArrayList arrayList = ner.rzj();
        nhz nhz2 = new nhz();
        nhz2.bszv = this.yyc;
        nhz2.bszw = (int)((float)n * this.afm(d) / 2500.0f);
        if (this.yyd != null) {
            int n3 = this.aam(n2 - 1, 0, yyf.length - 1);
            int n4 = (int)((float)yyf[n3] * this.afl(d));
            if (n4 < 1) {
                n4 = 1;
            }
            ArrayList arrayList2 = ner.rzj();
            arrayList2.add(-1);
            int n5 = 0;
            while (arrayList2.size() < n4 + 1) {
                int n6 = -1;
                while (arrayList2.contains(n6)) {
                    n6 = niu.six().ajx(0, this.yyd.size() - 1);
                }
                ++n5;
                float f = (float)Math.random();
                if (f < ((drf)this.yyd.get((Object)Integer.valueOf((int)n6))).Probability) {
                    nhz nhz3 = new nhz();
                    nhz3.bszv = ((drf)this.yyd.get((Object)Integer.valueOf((int)n6))).ResourceType;
                    nhz3.bszw = ((drf)this.yyd.get((Object)Integer.valueOf((int)n6))).gjm;
                    arrayList.add(nhz3);
                    arrayList2.add(n6);
                }
                if (n5 <= 1000) continue;
                break;
            }
            arrayList2.clear();
        }
        return arrayList;
    }

    public List aaa(double d, int n, int n2) {
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        nhz nhz2 = new nhz();
        nhz2.bszv = this.yyc;
        nhz2.bszw = (int)((float)n * 1.5f * this.afm(d));
        float f = this.afn(d);
        try {
            for (Object object : this.yye) {
                float f2 = ((Float)((nlc)object).bszw).floatValue();
                f2 *= f;
                List list = (List)((nlc)object).bszv;
                niu niu2 = niu.six();
                float f3 = niu2.dxw(1);
                if (!(f3 <= f2)) continue;
                dre.aaa(list, arrayList);
            }
            for (Object object : arrayList) {
                int n3 = ((dea)object).gjm;
                if (((dea)object).ngp > 0 && ((dea)object).ngo > 0) {
                    n3 = Math.round(niu.six().siy() * (float)(((dea)object).ngp - ((dea)object).ngo)) + ((dea)object).ngo;
                }
                arrayList2.add(new nhz(((dea)object).ResourceType, n3));
            }
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getSimpleName(), "getTradeRouteRandomRewards() : Error occurred while collating item rewards!!! Exception = " + String.valueOf(exception));
            arrayList2.clear();
        }
        return arrayList2;
    }

    private static void aaa(List list, List list2) {
        assert (list != null);
        assert (list2 != null);
        float f = niu.six().siy();
        float f2 = 0.0f;
        for (dea dea2 : list) {
            if (!((f2 += dea2.Probability) > f)) continue;
            list2.add(dea2);
            return;
        }
    }

    private float afl(double d) {
        float f = (float)((d - this.yya) / (this.yyb - this.yya));
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        if ((f = 1.0f - f) < this.gjo) {
            f = this.gjo;
        }
        if (f > this.gjp) {
            f = this.gjp;
        }
        return f;
    }

    private float afm(double d) {
        if (d >= this.yyb) {
            return this.gjo;
        }
        if (d < 0.0) {
            d = 0.0;
        }
        if (d <= this.yya) {
            return this.gjp;
        }
        float f = (float)((d - this.yya) / (this.yyb - this.yya));
        assert (f >= 0.0f);
        assert (f <= 1.0f);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        f = 1.0f - f;
        return nfu.lerp(this.gjo, this.gjp, f);
    }

    private float afn(double d) {
        if (d >= this.yyb) {
            return 0.5f;
        }
        if (d < 0.0) {
            d = 0.0;
        }
        if (d <= this.yya) {
            return 1.0f;
        }
        float f = (float)((d - this.yya) / (this.yyb - this.yya));
        assert (f >= 0.0f);
        assert (f <= 1.0f);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        f = 1.0f - f;
        return nfu.lerp(0.5f, 1.0f, f);
    }

    public boolean afo(double d) {
        return !(d >= this.yyb);
    }

    public final String jmd() {
        return this.yxq;
    }

    public nlg jme() {
        return new nmc(this.jmd());
    }

    public final void art(String string) {
        this.yxq = string;
    }

    public final int jmf() {
        return this.yxr;
    }

    public final void cdk(int n) {
        this.yxr = n;
    }

    public final float jmg() {
        return this.gjo;
    }

    public final void aon(float f) {
        this.gjo = f;
    }

    public final float jmh() {
        return this.gjq;
    }

    public final void aoo(float f) {
        this.gjq = f;
    }

    public final int jmi() {
        return this.yxs;
    }

    public final void cdl(int n) {
        this.yxs = n;
    }

    public final int jmj() {
        return this.yxt;
    }

    public final void cdm(int n) {
        this.yxt = n;
    }

    public final int jmk() {
        return this.yyc;
    }

    public final void cdn(int n) {
        this.yyc = n;
    }

    public final String jml() {
        return this.gjt;
    }

    public final void aru(String string) {
        this.gjt = string;
    }

    public final int jmm() {
        return this.yxu;
    }

    public final void cdo(int n) {
        this.yxu = n;
    }

    public final double jmn() {
        return this.yxv;
    }

    public final void afp(double d) {
        this.yxv = d;
    }

    public final double jmo() {
        return this.yxw;
    }

    public final void afq(double d) {
        this.yxw = d;
    }

    public final double jmp() {
        return this.yxx;
    }

    public final void afr(double d) {
        this.yxx = d;
    }

    public final double jmq() {
        return this.yxy;
    }

    public final void afs(double d) {
        this.yxy = d;
    }

    public final double jmr() {
        return this.yxz;
    }

    public final void aft(double d) {
        this.yxz = d;
    }

    public final double jms() {
        return this.yya;
    }

    public final void afu(double d) {
        this.yya = d;
    }

    public final double jmt() {
        return this.yyb;
    }

    public final void afv(double d) {
        this.yyb = d;
    }

    public final float jmu() {
        return this.gjp;
    }

    public final void aop(float f) {
        this.gjp = f;
    }

    public final float jmv() {
        return this.gjr;
    }

    public final void aoq(float f) {
        this.gjr = f;
    }

    public void aaa(String string, float f, int n, int n2, int n3, int n4) {
        if (string == null || f <= 0.0f || f > 1.0f || n <= 0) {
            return;
        }
        if (!SFGamelogicInfo.sby().aje(string)) {
            return;
        }
        Integer n5 = SFGamelogicInfo.sby().arm(string);
        drf drf2 = new drf();
        drf2.ResourceType = n5;
        drf2.Probability = f;
        drf2.gjm = n;
        drf2.ngp = n2;
        drf2.uar = n3;
        drf2.uas = n4;
        this.yyd.put(n5, drf2);
    }

    public void aaa(List list, float f, int n, int n2) {
        if (list.isEmpty()) {
            return;
        }
        this.yye.add(new nlc(list, Float.valueOf(f), new nhz(n, n2)));
    }
}

