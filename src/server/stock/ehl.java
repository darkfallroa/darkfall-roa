// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ehl {
    private float StartTime;
    private float fmB;
    private float fmC;

    public float fy(float f2) {
        if (f2 > this.fmB) {
            return 0.0f;
        }
        float f3 = (f2 - this.StartTime) / (this.fmB - this.StartTime);
        if (f3 < 0.5f) {
            return this.fmC * 2.0f * f3;
        }
        return this.fmC * (1.0f - f3) * 2.0f;
    }

    public float aCR() {
        return this.fmB;
    }

    public float aCS() {
        return this.fmC;
    }

    public float getStartTime() {
        return this.StartTime;
    }

    public void fz(float f2) {
        this.fmB = f2;
    }

    public void fA(float f2) {
        this.fmC = f2;
    }

    public void setStartTime(float f2) {
        this.StartTime = f2;
    }
}

