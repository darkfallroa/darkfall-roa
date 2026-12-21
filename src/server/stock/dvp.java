// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dvp {
    private double eHQ;
    private double eHR;
    private double eHS;
    private long eHT;

    public dvp(double d2, double d3, boolean bl2) {
        this.eHR = d2;
        this.eHS = d3;
        this.eHQ = bl2 ? this.eHR : 0.0;
        this.eHT = System.currentTimeMillis();
    }

    public double awo() {
        this.awt();
        return this.eHQ;
    }

    public double awp() {
        return this.eHR;
    }

    public double awq() {
        return this.eHS;
    }

    public void ae(double d2) {
        assert (d2 >= 0.01);
        this.eHR = d2;
        if (this.eHQ > this.eHR) {
            this.eHQ = this.eHR;
        }
    }

    public void af(double d2) {
        assert (d2 > 0.0);
        this.eHS = d2;
    }

    public boolean ag(double d2) {
        return this.awo() >= this.eHQ;
    }

    public boolean ah(double d2) {
        this.awt();
        if (d2 > this.eHQ) {
            return false;
        }
        this.eHQ -= d2;
        return true;
    }

    public double awr() {
        this.awt();
        double d2 = this.eHQ;
        this.eHQ = 0.0;
        return d2;
    }

    public void aws() {
        this.awt();
        this.eHQ = this.eHR;
    }

    private void awt() {
        long l2 = System.currentTimeMillis();
        if (l2 <= this.eHT + 10L) {
            return;
        }
        double d2 = (double)(l2 - this.eHT) / 1000.0;
        this.eHQ += this.eHS * d2;
        if (this.eHQ > this.eHR) {
            this.eHQ = this.eHR;
        }
        this.eHT = l2;
    }
}

