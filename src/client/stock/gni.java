// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gni
extends gng {
    public static final int ajlr = 1;
    public static final int ajls = 2;
    public static final int ajlt = 4;
    public static final int ajlu = 8;
    public static final int ajlv = 16;
    public static final int ajlw = 32;
    public static final int ajlx = 64;
    public static final int ajly = 128;
    public static final int ajlz = 256;
    public int gsu = 0;
    public int gsv = 0;
    public boolean gsw = false;
    public SFVector3 DeltaPos = null;
    public nir DeltaRot = null;

    gni() {
        super(775);
    }

    public int llo() {
        return this.gsu;
    }

    public void amo(int n) {
        this.gsu = n;
    }

    public int llp() {
        return this.gsv;
    }

    public void amp(int n) {
        this.gsv = n;
    }

    public boolean isCollider() {
        return this.gsw;
    }

    public void afd(boolean bl) {
        this.gsw = bl;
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

