// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cup
extends dzl {
    public int adQ;
    public int adR;
    public int adS;
    public int adT;
    public int adU;
    public luv eah = new luv();

    @Override
    public Object clone() {
        cup cup2 = (cup)super.clone();
        cup2.eah = (luv)this.eah.clone();
        return cup2;
    }

    public void a(abp abp2) {
        this.mq(abp2.adQ);
        this.mr(abp2.adR);
        this.ms(abp2.adS);
        this.mt(abp2.adT);
        this.mu(abp2.adU);
    }

    public void mq(int n2) {
        this.adQ = n2;
        if (this.adQ > this.eah.lyW) {
            this.eah.lyW = this.adQ;
        }
    }

    public void mr(int n2) {
        this.adR = n2;
        if (this.adR > this.eah.lyX) {
            this.eah.lyX = this.adR;
        }
    }

    public void ms(int n2) {
        this.adS = n2;
        if (this.adS > this.eah.lyY) {
            this.eah.lyY = this.adS;
        }
    }

    public void mt(int n2) {
        this.adT = n2;
        if (this.adT > this.eah.lyZ) {
            this.eah.lyZ = this.adT;
        }
    }

    public void mu(int n2) {
        this.adU = n2;
        if (this.adU > this.eah.lza) {
            this.eah.lza = this.adU;
        }
    }
}

