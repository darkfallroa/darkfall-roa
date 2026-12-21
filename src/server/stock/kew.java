// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

class kew {
    final SFVector3 knN = new SFVector3();
    final SFVector3[] knO;
    int index = 0;
    double brE;
    static final /* synthetic */ boolean s;
    final /* synthetic */ kfz knP;

    public kew(kfz kfz2, int n2) {
        this.knP = kfz2;
        this.knO = new SFVector3[n2];
        for (int i2 = 0; i2 < this.knO.length; ++i2) {
            this.knO[i2] = new SFVector3();
        }
    }

    void c(SFVector3 sFVector3, double d2) {
        if (!s && sFVector3 == null) {
            throw new AssertionError();
        }
        this.brE = d2;
        this.knO[this.index].copyFrom(sFVector3);
        this.index = ++this.index >= this.knO.length ? 0 : this.index;
    }

    SFVector3 bF(double d2) {
        this.knN.setZero();
        if (d2 - this.brE > 0.5) {
            return this.knN;
        }
        for (SFVector3 sFVector3 : this.knO) {
            this.knN.add(sFVector3);
        }
        if (!this.knN.isZero()) {
            this.knN.multiply(1.0f / (float)this.knO.length);
        }
        return this.knN;
    }

    static {
        s = !kfz.class.desiredAssertionStatus();
    }
}

