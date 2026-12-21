// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mkw
extends mlk {
    public static final int blwp = 1;
    public static final int blwq = 8;
    public static final int blwr = 16;
    public static final int blws = 32;
    public static final int blwt = 64;
    public static final int blwu = 128;
    public static final int blwv = 256;
    public static final int blww = 512;
    public static final int blwx = 1024;
    public static final int blwy = 2048;
    public int blwz = 0;
    public float blxa = -1.0f;
    public int blxb = -1;
    public SFVector3 DeltaPos = null;
    public SFVector3 pdc = null;

    mkw() {
        this.clt(773);
    }

    public int rhj() {
        return this.blwz;
    }

    public void drj(int n) {
        this.blwz = n;
    }

    public float rhk() {
        return this.blxa;
    }

    public void awz(float f) {
        this.blxa = f;
    }

    public int rhl() {
        return this.blxb;
    }

    public void drk(int n) {
        this.blxb = n;
    }

    public SFVector3 getDeltaPos() {
        return this.DeltaPos;
    }

    public void abu(SFVector3 sFVector3) {
        this.DeltaPos = sFVector3;
    }

    public SFVector3 rhm() {
        return this.pdc;
    }

    public void aij(SFVector3 sFVector3) {
        this.pdc = sFVector3;
    }
}

