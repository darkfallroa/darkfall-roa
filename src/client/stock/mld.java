// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mld
extends mlk {
    public static final int blxz = 1;
    public static final int blya = 2;
    public static final int blyb = 4;
    public static final int blyc = 8;
    public static final int blyd = 16;
    public static final int blye = 32;
    public static final int blyf = 64;
    public static final int blyg = 128;
    public static final int blyh = 256;
    public static final int blyi = 512;
    private int blyj = 0;
    private boolean blyk = false;
    private SFVector3 DeltaPos = null;
    private nir DeltaRot = null;

    mld() {
        this.clt(776);
    }

    public boolean rht() {
        return this.blyk;
    }

    public void bnb(boolean bl) {
        this.blyk = bl;
    }

    public int rhu() {
        return this.blyj;
    }

    public void drp(int n) {
        this.blyj = n;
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

