// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gdj
extends gcy {
    public static final int aivd = 1;
    public static final int aive = 2;
    public static final int aivf = 4;
    public static final int aivg = 8;
    public static final int aivh = 16;
    public static final int aivi = 32;
    public static final int aivj = 64;
    public static final int aivk = 128;
    private int aivl = 0;
    private SFVector3 aivm = new SFVector3();
    private SFVector3 Rotation = new SFVector3();
    private nir aivn = new nir();
    private float avg = 0.0f;

    gdj() {
        super(1030);
    }

    public int lhv() {
        return this.aivl;
    }

    public void cqo(int n) {
        this.aivl = n;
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

