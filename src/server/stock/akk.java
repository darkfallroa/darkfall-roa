// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.spenefett.SFDeviceobject;

public class akk
extends dpq
implements ldn {
    private double JS;
    private boolean JT;
    private double JW;
    public int Granularity;

    public akk(fsu fsu2, SFDeviceobject.TYPE tYPE, String string, hbe hbe2, int n2, int n3, aps aps2) {
        super(fsu2, tYPE, string, hbe2, n2, aps2);
        this.Granularity = n3;
        this.JS = 1.0;
        this.JT = false;
        this.lt();
    }

    public final double lq() {
        return this.JS;
    }

    public final void m(double d2) {
        assert (d2 >= 0.0);
        this.JS = d2;
        this.lt();
    }

    public final boolean lr() {
        return this.JT;
    }

    public final void R(boolean bl2) {
        this.JT = bl2;
        this.lt();
    }

    public final void setGranularity(int n2) {
        assert (n2 > 0);
        this.Granularity = n2;
    }

    @Override
    public int getGranularity() {
        return this.Granularity;
    }

    @Override
    protected void m(int n2, int n3) {
        assert (kax.Gm(n3));
    }

    protected void a(double d2, int n2) {
        this.baI.l(new hbx(this, (float)(this.JW * d2)));
    }

    public String toString() {
        return null;
    }

    private void lt() {
        this.JW = this.JT ? -this.JS : this.JS;
    }
}

