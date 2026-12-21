// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bjj
extends dbm
implements hbm {
    private int bu = -1;
    private int cvF = -1;
    private boolean cvG = false;
    private double cvH = 0.0;
    private int cvI = 0;

    bjj() {
        super(19970);
    }

    public int Oh() {
        return this.cvF;
    }

    public void hU(int n2) {
        this.cvF = n2;
    }

    public boolean Oi() {
        return this.cvG;
    }

    public void cR(boolean bl2) {
        this.cvG = bl2;
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public double Oj() {
        return this.cvH;
    }

    public void K(double d2) {
        this.cvH = d2;
    }

    public final int Ok() {
        return this.cvI;
    }

    public final void hV(int n2) {
        this.cvI = n2;
    }
}

