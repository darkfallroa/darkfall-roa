// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

public class cww {
    private static final int sep = 10;
    private static final int seq = 10;
    private static final int ser = 100;
    private static final int ses = 1000;
    private static final int set = 10000;
    private double[] seu = new double[8];
    private double[] sev = new double[8];
    private double[] sew = new double[8];
    private double[] sex = new double[8];
    private double[] sey = new double[8];
    private double[] sez = new double[8];
    private double[] sfa = new double[8];
    private double[] sfb = new double[8];
    private double[] sfc = new double[8];
    private double[] sfd = new double[8];
    private double[] sfe = new double[8];
    private double[] sff = new double[8];
    private int sfg;
    private int sfh;
    private int sfi;
    private int sfj = 7;
    private static double sfk = 0.85f;
    private static double sfl = 0.75;
    private static double sfm = 0.55f;
    private static Random sfn = new Random();

    public cww() {
        this.initialize();
    }

    public void initialize() {
        int n;
        this.sfc[6] = 1.0;
        this.sfc[5] = 1.25;
        this.sfc[4] = 1.5;
        this.sfc[3] = 1.75;
        this.sfc[2] = 2.0;
        this.sfc[1] = 10.0;
        this.sfc[0] = 35.0;
        this.sfd[6] = 1.0;
        this.sfd[5] = 1.25;
        this.sfd[4] = 1.5;
        this.sfd[3] = 1.75;
        this.sfd[2] = 2.0;
        this.sfd[1] = 12.5;
        this.sfd[0] = 50.0;
        this.sfe[6] = 1.0;
        this.sfe[5] = 1.25;
        this.sfe[4] = 1.5;
        this.sfe[3] = 1.75;
        this.sfe[2] = 2.0;
        this.sfe[1] = 11.0;
        this.sfe[0] = 45.0;
        this.sff[6] = 1.0;
        this.sff[5] = 1.25;
        this.sff[4] = 1.5;
        this.sff[3] = 1.75;
        this.sff[2] = 2.0;
        this.sff[1] = 10.0;
        this.sff[0] = 35.0;
        double d = sfk / (double)(this.sfc.length - 1);
        for (int i = 0; i < this.sfc.length - 1; ++i) {
            this.seu[i] = d / this.sfc[i];
        }
        double d2 = 0.0;
        for (n = 0; n < this.sfc.length - 1; ++n) {
            d2 += this.seu[n];
        }
        this.sey[0] = this.seu[0];
        for (n = 1; n < this.sfc.length - 1; ++n) {
            this.sey[n] = this.sey[n - 1] + this.seu[n];
        }
        d = sfk / (double)(this.sfd.length - 1);
        for (n = 0; n < this.sfd.length - 1; ++n) {
            this.sev[n] = d / this.sfd[n];
        }
        d2 = 0.0;
        for (n = 0; n < this.sfd.length - 1; ++n) {
            d2 += this.sev[n];
        }
        this.sez[0] = this.sev[0];
        for (n = 1; n < this.sfd.length - 1; ++n) {
            this.sez[n] = this.sez[n - 1] + this.sev[n];
        }
        d = sfl / (double)(this.sfe.length - 1);
        for (n = 0; n < this.sfe.length - 1; ++n) {
            this.sew[n] = d / this.sfe[n];
        }
        d2 = 0.0;
        for (n = 0; n < this.sfe.length - 1; ++n) {
            d2 += this.sew[n];
        }
        this.sfa[0] = this.sew[0];
        for (n = 1; n < this.sfe.length - 1; ++n) {
            this.sfa[n] = this.sfa[n - 1] + this.sew[n];
        }
        d = sfl / (double)(this.sff.length - 1);
        for (n = 0; n < this.sff.length - 1; ++n) {
            this.sex[n] = d / this.sff[n];
        }
        d2 = 0.0;
        for (n = 0; n < this.sff.length - 1; ++n) {
            d2 += this.sex[n];
        }
        this.sfb[0] = this.sex[0];
        for (n = 1; n < this.sff.length - 1; ++n) {
            this.sfb[n] = this.sfb[n - 1] + this.sex[n];
        }
        this.sfg = (int)(8.0 * sfn.nextDouble());
        this.sfh = (int)(8.0 * sfn.nextDouble());
        this.sfi = (int)(8.0 * sfn.nextDouble());
    }

    public void hmz() {
        int n;
        this.initialize();
        int n2 = 10000000;
        int n3 = SFResourceConstants.vdv;
        int n4 = 0;
        for (n = 0; n < n2; ++n) {
            n4 += this.ble(n3);
        }
        n = n2 * this.blf(n3);
        int n5 = n4 - n;
    }

    private double[] blc(int n) {
        double[] dArray = this.sey;
        if (n == SFResourceConstants.vdu) {
            dArray = this.sey;
        } else if (n == SFResourceConstants.vdv) {
            dArray = this.sez;
        }
        if (n == SFResourceConstants.vdw) {
            dArray = this.sfa;
        }
        if (n == SFResourceConstants.vdx) {
            dArray = this.sfb;
        } else assert (false);
        return dArray;
    }

    private double[] bld(int n) {
        double[] dArray = this.sfc;
        if (n == SFResourceConstants.vdu) {
            dArray = this.sfc;
        } else if (n == SFResourceConstants.vdv) {
            dArray = this.sfd;
        }
        if (n == SFResourceConstants.vdw) {
            dArray = this.sfe;
        }
        if (n == SFResourceConstants.vdx) {
            dArray = this.sff;
        } else assert (false);
        return dArray;
    }

    public int ble(int n) {
        int n2;
        double d = sfn.nextDouble();
        double d2 = 0.0;
        for (n2 = 0; n2 < 7; ++n2) {
            double d3 = this.blc(n)[n2] - d2;
            assert (d3 > 0.0);
            if (d >= d2 && d < this.blc(n)[n2]) {
                this.sfh = this.sfi = n2;
                this.sfg = this.sfi;
                int n3 = (int)(this.bld(n)[this.sfg] * (double)this.blf(n));
                return n3;
            }
            d2 = this.blc(n)[n2];
        }
        if (sfn.nextDouble() <= sfm) {
            this.sfg = this.sfh = (n2 = (int)(sfn.nextDouble() * 8.0));
            this.sfi = (int)(8.0 * sfn.nextDouble());
            while (this.sfi == this.sfg) {
                this.sfi = (int)(8.0 * sfn.nextDouble());
            }
        } else {
            this.sfg = (int)(8.0 * sfn.nextDouble());
            this.sfh = (int)(8.0 * sfn.nextDouble());
            this.sfi = (int)(8.0 * sfn.nextDouble());
        }
        while (this.sfg == this.sfh && this.sfg == this.sfi) {
            this.sfg = (int)(8.0 * sfn.nextDouble());
            this.sfh = (int)(8.0 * sfn.nextDouble());
            this.sfi = (int)(8.0 * sfn.nextDouble());
        }
        return 0;
    }

    public int hna() {
        return SFResourceConstants.ukv;
    }

    public int blf(int n) {
        if (n == SFResourceConstants.vdu) {
            return 10;
        }
        if (n == SFResourceConstants.vdv) {
            return 100;
        }
        if (n == SFResourceConstants.vdw) {
            return 1000;
        }
        if (n == SFResourceConstants.vdx) {
            return 10000;
        }
        return 10;
    }

    public int hnb() {
        return SFResourceConstants.ukv;
    }

    public void hnc() {
        this.sfh = this.sfi = this.sfj;
        this.sfg = this.sfi;
    }

    public int hnd() {
        return this.sfg;
    }

    public int hne() {
        return this.sfh;
    }

    public int hnf() {
        return this.sfi;
    }
}

