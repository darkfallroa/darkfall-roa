// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mle
extends mlk {
    public static final int blyl = 1;
    public static final int blym = 2;
    public static final int blyn = 4;
    public static final int blyo = 8;
    private int blyp;
    private SFVector3 DeltaPos;
    private nir DeltaRot;

    mle() {
        this.clt(781);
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

    public int rhv() {
        return this.blyp;
    }

    public void drq(int n) {
        this.blyp = n;
    }
}

