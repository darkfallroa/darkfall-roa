// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class beu {
    private static final int cnQ = 10;
    private static final int cnR = 10;
    private static final int cnS = 100;
    private double[] cnT = new double[8];
    private double[] cnU = new double[8];
    private double[] cnV = new double[8];
    private double[] cnW = new double[8];
    private double[] cnX = new double[8];
    private double[] cnY = new double[8];
    private int cnZ;
    private int coa;
    private int cob;
    private int coc = 7;
    private static double cod = 0.85f;
    private static double coe = 0.55f;
    private static Random aHG = new Random();

    public beu() {
        this.initialize();
    }

    public void initialize() {
        int n2;
        this.cnX[6] = 1.0;
        this.cnX[5] = 1.25;
        this.cnX[4] = 1.5;
        this.cnX[3] = 1.75;
        this.cnX[2] = 2.0;
        this.cnX[1] = 10.0;
        this.cnX[0] = 35.0;
        this.cnY[6] = 1.0;
        this.cnY[5] = 1.25;
        this.cnY[4] = 1.5;
        this.cnY[3] = 1.75;
        this.cnY[2] = 2.0;
        this.cnY[1] = 12.5;
        this.cnY[0] = 50.0;
        double d2 = cod / (double)(this.cnX.length - 1);
        for (int i2 = 0; i2 < this.cnX.length - 1; ++i2) {
            this.cnT[i2] = d2 / this.cnX[i2];
        }
        double d3 = 0.0;
        for (n2 = 0; n2 < this.cnX.length - 1; ++n2) {
            d3 += this.cnT[n2];
        }
        this.cnV[0] = this.cnT[0];
        for (n2 = 1; n2 < this.cnX.length - 1; ++n2) {
            this.cnV[n2] = this.cnV[n2 - 1] + this.cnT[n2];
        }
        d2 = cod / (double)(this.cnY.length - 1);
        for (n2 = 0; n2 < this.cnY.length - 1; ++n2) {
            this.cnU[n2] = d2 / this.cnY[n2];
        }
        d3 = 0.0;
        for (n2 = 0; n2 < this.cnY.length - 1; ++n2) {
            d3 += this.cnU[n2];
        }
        this.cnW[0] = this.cnU[0];
        for (n2 = 1; n2 < this.cnY.length - 1; ++n2) {
            this.cnW[n2] = this.cnW[n2 - 1] + this.cnU[n2];
        }
        this.cnZ = (int)(8.0 * aHG.nextDouble());
        this.coa = (int)(8.0 * aHG.nextDouble());
        this.cob = (int)(8.0 * aHG.nextDouble());
    }

    public void KS() {
        int n2;
        this.initialize();
        int n3 = 10000000;
        int n4 = lft.lfP;
        int n5 = 0;
        for (n2 = 0; n2 < n3; ++n2) {
            n5 += this.ho(n4);
        }
        n2 = n3 * this.hp(n4);
        int n6 = n5 - n2;
    }

    private double[] hm(int n2) {
        double[] dArray = this.cnV;
        if (n2 == lft.lfO) {
            dArray = this.cnV;
        } else if (n2 == lft.lfP) {
            dArray = this.cnW;
        } else assert (false);
        return dArray;
    }

    private double[] hn(int n2) {
        double[] dArray = this.cnX;
        if (n2 == lft.lfO) {
            dArray = this.cnX;
        } else if (n2 == lft.lfP) {
            dArray = this.cnY;
        } else assert (false);
        return dArray;
    }

    public int ho(int n2) {
        int n3;
        double d2 = aHG.nextDouble();
        double d3 = 0.0;
        for (n3 = 0; n3 < 7; ++n3) {
            double d4 = this.hm(n2)[n3] - d3;
            assert (d4 > 0.0);
            if (d2 >= d3 && d2 < this.hm(n2)[n3]) {
                this.coa = this.cob = n3;
                this.cnZ = this.cob;
                int n4 = (int)(this.hn(n2)[this.cnZ] * (double)this.hp(n2));
                return n4;
            }
            d3 = this.hm(n2)[n3];
        }
        if (aHG.nextDouble() <= coe) {
            this.cnZ = this.coa = (n3 = (int)(aHG.nextDouble() * 8.0));
            this.cob = (int)(8.0 * aHG.nextDouble());
            while (this.cob == this.cnZ) {
                this.cob = (int)(8.0 * aHG.nextDouble());
            }
        } else {
            this.cnZ = (int)(8.0 * aHG.nextDouble());
            this.coa = (int)(8.0 * aHG.nextDouble());
            this.cob = (int)(8.0 * aHG.nextDouble());
        }
        while (this.cnZ == this.coa && this.cnZ == this.cob) {
            this.cnZ = (int)(8.0 * aHG.nextDouble());
            this.coa = (int)(8.0 * aHG.nextDouble());
            this.cob = (int)(8.0 * aHG.nextDouble());
        }
        return 0;
    }

    public int KT() {
        return lft.las;
    }

    public int hp(int n2) {
        if (n2 == lft.lfO) {
            return 10;
        }
        if (n2 == lft.lfP) {
            return 100;
        }
        return 10;
    }

    public int KU() {
        return lft.las;
    }

    public void KV() {
        this.coa = this.cob = this.coc;
        this.cnZ = this.cob;
    }

    public int KW() {
        return this.cnZ;
    }

    public int KX() {
        return this.coa;
    }

    public int KY() {
        return this.cob;
    }
}

