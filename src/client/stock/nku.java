// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nku {
    private double btzh;
    private double btzi;
    private double btzj;
    private long btzk;

    public nku(double d, double d2, boolean bl) {
        this.btzi = d;
        this.btzj = d2;
        this.btzh = bl ? this.btzi : 0.0;
        this.btzk = System.currentTimeMillis();
    }

    public double slg() {
        this.sll();
        return this.btzh;
    }

    public double slh() {
        return this.btzi;
    }

    public double sli() {
        return this.btzj;
    }

    public void aja(double d) {
        assert (d >= 0.01);
        this.btzi = d;
        if (this.btzh > this.btzi) {
            this.btzh = this.btzi;
        }
    }

    public void ajb(double d) {
        assert (d > 0.0);
        this.btzj = d;
    }

    public boolean ajc(double d) {
        return this.slg() >= this.btzh;
    }

    public boolean ajd(double d) {
        this.sll();
        if (d > this.btzh) {
            return false;
        }
        this.btzh -= d;
        return true;
    }

    public double slj() {
        this.sll();
        double d = this.btzh;
        this.btzh = 0.0;
        return d;
    }

    public void slk() {
        this.sll();
        this.btzh = this.btzi;
    }

    private void sll() {
        long l = System.currentTimeMillis();
        if (l <= this.btzk + 10L) {
            return;
        }
        double d = (double)(l - this.btzk) / 1000.0;
        this.btzh += this.btzj * d;
        if (this.btzh > this.btzi) {
            this.btzh = this.btzi;
        }
        this.btzk = l;
    }
}

