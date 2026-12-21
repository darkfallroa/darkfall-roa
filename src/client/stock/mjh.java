// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mjh
extends mje {
    public static final int blbt = 1;
    public static final int blbu = 2;
    public static final int blbv = 4;
    public static final int blbw = 8;
    public static final int blbx = 16;
    public static final int blby = 32;
    public static final int blbz = 64;
    public static final int blca = 128;
    private int blcb = 0;
    private SFVector3 aivm = new SFVector3();
    private SFVector3 Rotation = new SFVector3();
    private nir aivn = new nir();
    private float avg = 0.0f;

    mjh() {
        this.clt(1032);
    }

    public int rfe() {
        return this.blcb;
    }

    public void dqp(int n) {
        this.blcb = n;
    }

    public SFVector3 lhw() {
        return this.aivm;
    }

    public void ahg(SFVector3 sFVector3) {
        this.aivm = sFVector3;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public nir lhx() {
        return this.aivn;
    }

    public void abz(nir nir2) {
        this.aivn = nir2;
    }

    public float dci() {
        return this.avg;
    }

    public void ary(float f) {
        this.avg = f;
    }
}

