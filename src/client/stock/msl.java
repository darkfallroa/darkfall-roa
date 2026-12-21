// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class msl
extends msm {
    private float bndh;
    private SFVector3 bndg;
    private boolean jgs;

    public msl() {
        this.bmzb = 5379;
    }

    public float roo() {
        return this.bndh;
    }

    public void axo(float f) {
        this.bndh = f;
    }

    public SFVector3 ron() {
        return this.bndg;
    }

    public void aix(SFVector3 sFVector3) {
        this.bndg = sFVector3;
    }

    public boolean rou() {
        return this.jgs;
    }

    public void bnx(boolean bl) {
        this.jgs = bl;
    }

    @Override
    public String toString() {
        return "BoundingSphereRadius = " + this.bndh + ", BoundingSphereCenter = " + String.valueOf(this.bndg) + ", CanWalkOnWater = " + this.jgs;
    }
}

