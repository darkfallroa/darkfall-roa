// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class rkw {
    private final float cnnl;
    private final double cnnm;
    private float cnnn = -1.0f;
    private double cnno = -1.0;
    private boolean yug = false;

    public rkw(float f, double d) {
        this.cnnl = f;
        this.cnnm = d;
    }

    public void reset() {
        this.cnnn = -1.0f;
    }

    public boolean aaf(float f, double d) {
        boolean bl = false;
        if (this.cnnn >= 0.0f && f < this.cnnn) {
            this.cnno = d + this.cnnm;
            if (!this.yug) {
                this.yug = true;
                bl = true;
            }
        }
        this.cnnn = f;
        if (this.yug && d >= this.cnno) {
            this.yug = false;
            bl = true;
        }
        return bl;
    }

    public float wxi() {
        return this.yug ? 1.0f : this.cnnl;
    }

    public boolean btd() {
        return this.yug;
    }
}

