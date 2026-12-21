// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.spenefett.SFDeviceDirectInput;
import spenefett.input.spenefett.SFDeviceobject$TYPE;

public class lox
extends low
implements lna {
    private double beey;
    private boolean beez;
    private double befa;
    public int Granularity;

    public lox(SFDeviceDirectInput sFDeviceDirectInput, SFDeviceobject$TYPE sFDeviceobject$TYPE, String string, nlg nlg2, int n, int n2, ndf ndf2) {
        super(sFDeviceDirectInput, sFDeviceobject$TYPE, string, nlg2, n, ndf2);
        this.Granularity = n2;
        this.beey = 1.0;
        this.beez = false;
        this.qkl();
    }

    public final double qkj() {
        return this.beey;
    }

    public final void aic(double d) {
        assert (d >= 0.0);
        this.beey = d;
        this.qkl();
    }

    public final boolean qkk() {
        return this.beez;
    }

    public final void bii(boolean bl) {
        this.beez = bl;
        this.qkl();
    }

    public final void dku(int n) {
        assert (n > 0);
        this.Granularity = n;
    }

    @Override
    public int getGranularity() {
        return this.Granularity;
    }

    @Override
    public void ajf(int n, int n2) {
        assert (nfe.dwt(n2));
    }

    protected void aab(double d, int n) {
        this.beew.aah(new lnf(this, (float)(this.befa * d)));
    }

    public String toString() {
        return null;
    }

    private void qkl() {
        this.befa = this.beez ? -this.beey : this.beey;
    }
}

