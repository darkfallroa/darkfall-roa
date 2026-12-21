// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class hxb {
    private String iDL;
    private String dNc;
    private int iDM;
    private float dMX;
    private float dMY;
    private float dMZ;
    private float dNa;
    private int iDN;
    private int hTP;
    private int hTQ;
    private double iDO;
    private double iDP;
    private double iDQ;
    private double iDR;
    private double iDS;
    private double iDT;
    private double iDU;
    private int iDV;
    private int[] iDW;
    private int[] iDX;
    private float[] iDY;

    public void byz() {
        if (this.iDQ > this.iDP) {
            double d2 = this.iDQ;
            this.iDQ = this.iDP;
            this.iDP = d2;
        }
    }

    public List e(int n2, double d2) {
        ArrayList arrayList = kvs.cgy();
        gms gms2 = new gms();
        gms2.fGI = this.iDV;
        gms2.fGJ = (int)((float)n2 * this.ba(d2));
        arrayList.add(gms2);
        if (this.iDW != null) {
            assert (this.iDW != null && this.iDX != null && this.iDY != null);
            assert (this.iDW.length == this.iDX.length);
            assert (this.iDW.length == this.iDY.length);
            for (int i2 = 0; i2 < this.iDW.length; ++i2) {
                float f2 = (float)Math.random();
                if (!(f2 < this.iDY[i2])) continue;
                gms gms3 = new gms();
                gms3.fGI = this.iDW[i2];
                gms3.fGJ = this.iDX[i2];
                arrayList.add(gms3);
            }
        }
        return arrayList;
    }

    private float ba(double d2) {
        if (d2 >= this.iDU) {
            return this.dMX;
        }
        if (d2 < 0.0) {
            d2 = 0.0;
        }
        if (d2 <= this.iDT) {
            return this.dMY;
        }
        float f2 = (float)((d2 - this.iDT) / (this.iDU - this.iDT));
        assert (f2 >= 0.0f);
        assert (f2 <= 1.0f);
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        f2 = 1.0f - f2;
        return koz.lerp(this.dMX, this.dMY, f2);
    }

    public boolean bb(double d2) {
        return !(d2 >= this.iDU);
    }

    public final String byA() {
        return this.iDL;
    }

    public hbe byB() {
        return new fsj(this.byA());
    }

    public final void mU(String string) {
        this.iDL = string;
    }

    public final int byC() {
        return this.iDM;
    }

    public final void Bi(int n2) {
        this.iDM = n2;
    }

    public final float ahp() {
        return this.dMX;
    }

    public final void dB(float f2) {
        this.dMX = f2;
    }

    public final float ahu() {
        return this.dMZ;
    }

    public final void dC(float f2) {
        this.dMZ = f2;
    }

    public final int byD() {
        return this.iDN;
    }

    public final void Bj(int n2) {
        this.iDN = n2;
    }

    public final int byE() {
        return this.hTP;
    }

    public final void Bk(int n2) {
        this.hTP = n2;
    }

    public final int tD() {
        return this.iDV;
    }

    public final void Bl(int n2) {
        this.iDV = n2;
    }

    public final int[] byF() {
        return this.iDW;
    }

    public final void Q(int[] nArray) {
        this.iDW = nArray;
    }

    public final int[] byG() {
        return this.iDX;
    }

    public final void R(int[] nArray) {
        this.iDX = nArray;
    }

    public final float[] byH() {
        return this.iDY;
    }

    public final void h(float[] fArray) {
        this.iDY = fArray;
    }

    public final String ahr() {
        return this.dNc;
    }

    public final void fr(String string) {
        this.dNc = string;
    }

    public final int byI() {
        return this.hTQ;
    }

    public final void Bm(int n2) {
        this.hTQ = n2;
    }

    public final double byJ() {
        return this.iDO;
    }

    public final void bc(double d2) {
        this.iDO = d2;
    }

    public final double byK() {
        return this.iDP;
    }

    public final void bd(double d2) {
        this.iDP = d2;
    }

    public final double byL() {
        return this.iDQ;
    }

    public final void be(double d2) {
        this.iDQ = d2;
    }

    public final double byM() {
        return this.iDR;
    }

    public final void bf(double d2) {
        this.iDR = d2;
    }

    public final double byN() {
        return this.iDS;
    }

    public final void bg(double d2) {
        this.iDS = d2;
    }

    public final double byO() {
        return this.iDT;
    }

    public final void bh(double d2) {
        this.iDT = d2;
    }

    public final double byP() {
        return this.iDU;
    }

    public final void bi(double d2) {
        this.iDU = d2;
    }

    public final float ahw() {
        return this.dMY;
    }

    public final void dD(float f2) {
        this.dMY = f2;
    }

    public final float ahx() {
        return this.dNa;
    }

    public final void dE(float f2) {
        this.dNa = f2;
    }
}

