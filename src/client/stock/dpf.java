// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class dpf {
    private float ymr = 0.0f;
    private float yms = 0.0f;
    private float ymt = 0.0f;
    private float ymu = 0.0f;
    private float ymv = 0.0f;

    public float jec() {
        return this.ymr;
    }

    public void anf(float f) {
        assert (f >= -1.0f && f <= 1.0f);
        this.ymr = f;
    }

    public float jed() {
        return this.yms;
    }

    public void ang(float f) {
        assert (f >= -1.0f && f <= 1.0f);
        this.yms = f;
    }

    public float jee() {
        return this.ymt;
    }

    public void anh(float f) {
        assert (f >= -1.0f && f <= 1.0f);
        this.ymt = f;
    }

    public float jef() {
        return this.ymu;
    }

    public void ani(float f) {
        assert (f >= 0.0f && f <= 1.0f);
        this.ymu = f;
    }

    public float jeg() {
        return this.ymv;
    }

    public void anj(float f) {
        assert (f >= 0.0f && f <= 1.0f);
        this.ymv = f;
    }

    public abstract dpf jeh();

    protected void aaa(dpf dpf2) {
        dpf2.anf(this.ymr);
        dpf2.ang(this.yms);
        dpf2.anh(this.ymt);
        dpf2.ani(this.ymu);
        dpf2.anj(this.ymv);
    }
}

