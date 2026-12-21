// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nmg {
    private float bubs;
    private float bubt;
    private float ebg;

    public nmg(float f, float f2) {
        this.bubs = f;
        this.bubt = f2;
        this.ebg = f2;
    }

    public void ayf(float f) {
        this.bubt = f;
    }

    public float bcw() {
        return this.ebg;
    }

    public float ayg(float f) {
        float f2 = this.bubt - this.ebg;
        float f3 = nhd.aax(f2, -f * this.bubs, f * this.bubs);
        this.ebg += f3;
        return this.ebg;
    }
}

