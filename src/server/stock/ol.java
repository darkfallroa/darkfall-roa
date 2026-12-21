// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.spenefett.SFDeviceobject$TYPE;

public class ol
extends doa {
    public final dsu JP;
    public final int Granularity;
    public final sh JQ;
    public final sh JR;
    private double JS;
    private boolean JT;
    private boolean JU;
    private int JV;
    private double JW;

    public ol(dsu dsu2, fsu fsu2, SFDeviceobject$TYPE sFDeviceobject$TYPE, String string, hbe hbe2, int n2, int n3, aps aps2, String string2, hbe hbe3, String string3, hbe hbe4) {
        super(fsu2, sFDeviceobject$TYPE, string, hbe2, n2, aps2);
        this.JP = dsu2;
        this.Granularity = n3;
        this.JQ = new sh(fsu2, SFDeviceobject$TYPE.BUTTON, string2, hbe3, -1, aps2);
        this.JR = new sh(fsu2, SFDeviceobject$TYPE.BUTTON, string3, hbe4, -1, aps2);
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
        this.JU = false;
        this.lt();
    }

    public int getGranularity() {
        return this.Granularity;
    }

    @Override
    protected void m(int n2, int n3) {
        assert (kax.Gm(n3));
        if (!this.JU) {
            this.JV = n2;
            this.JU = true;
            return;
        }
        if (n2 == this.JV) {
            return;
        }
        float f2 = (float)((double)(n2 - this.JV) * this.JW);
        this.JV = n2;
        int n4 = (int)Math.signum(f2);
        int n5 = (int)Math.abs(f2);
        if (this.Granularity > 0) {
            n5 /= this.Granularity;
        }
        block4: for (int i2 = 0; i2 < n5; ++i2) {
            switch (n4) {
                case -1: {
                    this.JR.at(1, n3);
                    this.JR.at(0, n3 + 1);
                    continue block4;
                }
                case 1: {
                    this.JQ.at(1, n3);
                    this.JQ.at(0, n3 + 1);
                    continue block4;
                }
                default: {
                    assert (false);
                    continue block4;
                }
            }
        }
    }

    @Override
    public lgq[] ls() {
        return new lgq[]{this.JQ, this.JR};
    }

    public String toString() {
        return null;
    }

    private void lt() {
        this.JW = this.JS;
        if (this.JT) {
            this.JW = -this.JW;
        }
    }
}

