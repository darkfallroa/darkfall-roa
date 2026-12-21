// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ene
extends enf {
    public static final int afpw = 1;
    public static final int afpx = 2;
    private int afpy = 0;
    private int plq = 0;
    private int plr = 0;

    ene() {
        super(7427);
    }

    public int kpm() {
        return this.afpy;
    }

    public void cie(int n) {
        this.afpy = n;
    }

    public int gce() {
        return this.plq;
    }

    public void cif(int n) {
        this.plq = n;
    }

    public int gcf() {
        return this.plr;
    }

    public void cig(int n) {
        this.plr = n;
    }
}

