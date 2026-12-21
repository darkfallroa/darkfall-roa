// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class imd
extends dzl {
    public int adu;
    public int adv;
    public int adw;
    public int adx;
    public int ady;
    public int adz;
    public int adA;
    public int adB;
    public int adC;
    public int adD;
    public int adE;
    public int adN;
    public hnv iWi = new hnv();

    @Override
    public Object clone() {
        imd imd2 = (imd)super.clone();
        imd2.iWi = (hnv)this.iWi.clone();
        return imd2;
    }

    public void a(abp abp2) {
        this.Dd(abp2.adu);
        this.De(abp2.adv);
        this.Df(abp2.adw);
        this.Dg(abp2.adx);
        this.Dh(abp2.ady);
        this.Di(abp2.adz);
        this.Dj(abp2.adA);
        this.Dk(abp2.adB);
        this.Dl(abp2.adC);
        this.Dm(abp2.adD);
        this.Dn(abp2.adE);
        this.Do(abp2.adN);
    }

    public void Dd(int n2) {
        this.adu = n2;
        if (this.adu > this.iWi.iss) {
            this.iWi.iss = this.adu;
        }
        if (this.adu < this.iWi.isr) {
            this.iWi.isr = this.adu;
        }
    }

    public void De(int n2) {
        this.adv = n2;
        if (this.adv > this.iWi.isu) {
            this.iWi.isu = this.adv;
        }
        if (this.adv < this.iWi.ist) {
            this.iWi.ist = this.adv;
        }
    }

    public void Df(int n2) {
        this.adw = n2;
        if (this.adw > this.iWi.isw) {
            this.iWi.isw = this.adw;
        }
        if (this.adw < this.iWi.isv) {
            this.iWi.isv = this.adw;
        }
    }

    public void Dg(int n2) {
        this.adx = n2;
        if (this.adx > this.iWi.isy) {
            this.iWi.isy = this.adx;
        }
        if (this.adx < this.iWi.isx) {
            this.iWi.isx = this.adx;
        }
    }

    public void Dh(int n2) {
        this.ady = n2;
        if (this.ady > this.iWi.isA) {
            this.iWi.isA = this.ady;
        }
        if (this.ady < this.iWi.isz) {
            this.iWi.isz = this.ady;
        }
    }

    public void Di(int n2) {
        this.adz = n2;
        if (this.adz > this.iWi.isC) {
            this.iWi.isC = this.adz;
        }
        if (this.adz < this.iWi.isB) {
            this.iWi.isB = this.adz;
        }
    }

    public void Dj(int n2) {
        this.adA = n2;
        if (this.adA > this.iWi.isE) {
            this.iWi.isE = this.adA;
        }
        if (this.adA < this.iWi.isD) {
            this.iWi.isD = this.adA;
        }
    }

    public void Dk(int n2) {
        this.adB = n2;
        if (this.adB > this.iWi.isG) {
            this.iWi.isG = this.adB;
        }
        if (this.adB < this.iWi.isF) {
            this.iWi.isF = this.adB;
        }
    }

    public void Dl(int n2) {
        this.adC = n2;
        if (this.adC > this.iWi.isI) {
            this.iWi.isI = this.adC;
        }
        if (this.adC < this.iWi.isH) {
            this.iWi.isH = this.adC;
        }
    }

    public void Dm(int n2) {
        this.adD = n2;
        if (this.adD > this.iWi.isK) {
            this.iWi.isK = this.adD;
        }
        if (this.adD < this.iWi.isJ) {
            this.iWi.isJ = this.adD;
        }
    }

    public void Dn(int n2) {
        this.adE = n2;
        if (this.adE > this.iWi.isM) {
            this.iWi.isM = this.adE;
        }
        if (this.adE < this.iWi.isL) {
            this.iWi.isL = this.adE;
        }
    }

    public void Do(int n2) {
        this.adN = n2;
        if (this.adN > this.iWi.isO) {
            this.iWi.isO = this.adN;
        }
        if (this.adN < this.iWi.isN) {
            this.iWi.isN = this.adN;
        }
    }
}

