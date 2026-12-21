// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mlf
extends mlk {
    public static final int blyq = 1;
    public static final int blyr = 2;
    public static final int blys = 4;
    public static final int blyt = 8;
    public static final int blyu = 16;
    public static final int blyv = 32;
    public static final int blyw = 64;
    public static final int blyx = 128;
    public static final int blyy = 256;
    public static final int blyz = 512;
    private int blza = 0;
    private SFVector3 DeltaPos = null;
    private nir DeltaRot = null;

    mlf() {
        this.clt(777);
    }

    public int rhw() {
        return this.blza;
    }

    public void drr(int n) {
        this.blza = n;
    }

    public SFVector3 getDeltaPos() {
        return this.DeltaPos;
    }

    public void abu(SFVector3 sFVector3) {
        this.DeltaPos = sFVector3;
    }

    public nir getDeltaRot() {
        return this.DeltaRot;
    }

    public void aac(nir nir2) {
        this.DeltaRot = nir2;
    }
}

