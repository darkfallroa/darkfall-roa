// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.spenefett.SFDeviceDirectInput;
import spenefett.input.spenefett.SFDeviceobject;
import spenefett.input.spenefett.SFDeviceobject$TYPE;

public class lpb
extends SFDeviceobject {
    public final nde befe;
    public final int beff;
    public final lpc befg;
    public final lpc befh;
    private double beey;
    private boolean beez;
    private boolean befi;
    private int bcmq;
    private double befa;

    public lpb(nde nde2, SFDeviceDirectInput sFDeviceDirectInput, SFDeviceobject$TYPE sFDeviceobject$TYPE, String string, nlg nlg2, int n, int n2, ndf ndf2, String string2, nlg nlg3, String string3, nlg nlg4) {
        super(sFDeviceDirectInput, sFDeviceobject$TYPE, string, nlg2, n, ndf2);
        this.befe = nde2;
        this.beff = n2;
        this.befg = new lpc(sFDeviceDirectInput, SFDeviceobject$TYPE.BUTTON, string2, nlg3, -1, ndf2);
        this.befh = new lpc(sFDeviceDirectInput, SFDeviceobject$TYPE.BUTTON, string3, nlg4, -1, ndf2);
        this.beey = 0.01f;
        this.beez = false;
        this.qkl();
    }

    public final double qkm() {
        return this.beey;
    }

    public final void aid(double d) {
        assert (d >= 0.0);
        this.beey = d;
        this.qkl();
    }

    public final boolean qkn() {
        return this.beez;
    }

    public final void bij(boolean bl) {
        this.beez = bl;
        this.befi = false;
        this.qkl();
    }

    public int getGranularity() {
        return this.beff;
    }

    @Override
    public void ajf(int n, int n2) {
        assert (nfe.dwt(n2));
        float f = (float)((double)n * this.befa);
        int n3 = (int)Math.signum(f);
        int n4 = (int)Math.abs(f);
        if (this.beff > 0) {
            n4 /= this.beff;
        }
        block4: for (int i = 0; i < n4; ++i) {
            switch (n3) {
                case -1: {
                    this.befh.aje(1, n2);
                    this.befh.aje(0, n2 + 1);
                    continue block4;
                }
                case 1: {
                    this.befg.aje(1, n2);
                    this.befg.aje(0, n2 + 1);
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
    public lmz[] qkh() {
        return new lmz[]{this.befg, this.befh};
    }

    public String toString() {
        return null;
    }

    private void qkl() {
        this.befa = this.beey;
        if (this.beez) {
            this.befa = -this.befa;
        }
    }
}

