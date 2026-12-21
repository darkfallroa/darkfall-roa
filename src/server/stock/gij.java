// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gij
extends cdg {
    private float eaz;
    private SFVector3 eay;
    private boolean hpq;

    public gij() {
        this.fdI = 5379;
    }

    public float ajL() {
        return this.eaz;
    }

    public void dR(float f2) {
        this.eaz = f2;
    }

    public SFVector3 ajK() {
        return this.eay;
    }

    public void al(SFVector3 sFVector3) {
        this.eay = sFVector3;
    }

    public boolean beN() {
        return this.hpq;
    }

    public void kn(boolean bl2) {
        this.hpq = bl2;
    }

    @Override
    public String toString() {
        return "BoundingSphereRadius = " + this.eaz + ", BoundingSphereCenter = " + this.eay + ", CanWalkOnWater = " + this.hpq;
    }
}

