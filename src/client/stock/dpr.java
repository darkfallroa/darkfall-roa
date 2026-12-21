// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dpr {
    private float StartTime;
    private float yol;
    private float yom;

    public float anr(float f) {
        if (f > this.yol) {
            return 0.0f;
        }
        float f2 = (f - this.StartTime) / (this.yol - this.StartTime);
        if (f2 < 0.5f) {
            return this.yom * 2.0f * f2;
        }
        return this.yom * (1.0f - f2) * 2.0f;
    }

    public float jgb() {
        return this.yol;
    }

    public float jgc() {
        return this.yom;
    }

    public float getStartTime() {
        return this.StartTime;
    }

    public void ans(float f) {
        this.yol = f;
    }

    public void ant(float f) {
        this.yom = f;
    }

    public void setStartTime(float f) {
        this.StartTime = f;
    }
}

