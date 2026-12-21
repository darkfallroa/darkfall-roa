// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rlt {
    public static final float cnwg = 0.7f;
    private float cnwh = 0.0f;
    private float iwz = 0.0f;
    private float cnwi = -1.0f;

    public void aaa(float f, boolean bl, float f2) {
        float f3;
        if (!(f > 0.0f) || Float.isNaN(f2)) {
            return;
        }
        if (this.cnwi >= 0.0f && f2 > this.cnwi && this.iwz > 0.0f) {
            f3 = f2 - this.cnwi;
            float f4 = Math.max(0.0f, this.iwz - f3) / this.iwz;
            this.cnwh *= f4;
            this.iwz *= f4;
        }
        f3 = Math.min(f, Math.max(f2, 0.0f));
        this.iwz += f3;
        if (bl) {
            this.cnwh += f3;
        }
        this.cnwi = f2 - f3;
    }

    public float bfl(float f) {
        float f2 = this.iwz - this.cnwh;
        if (this.cnwi >= 0.0f && !Float.isNaN(f) && f > this.cnwi && this.iwz > 0.0f) {
            f2 *= Math.max(0.0f, this.iwz - (f - this.cnwi)) / this.iwz;
        }
        return Math.max(0.0f, f2);
    }

    public float xad() {
        return this.cnwh;
    }

    public float xae() {
        return this.iwz;
    }

    public float xaf() {
        return this.iwz > 0.0f ? this.cnwh / this.iwz : 1.0f;
    }

    public boolean xag() {
        if (this.iwz <= 0.0f) {
            return true;
        }
        return this.cnwh >= 0.7f * this.iwz;
    }
}

