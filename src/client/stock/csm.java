// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class csm
extends csl {
    public float rby = 0.0f;
    public float rbz = 0.0f;
    public boolean rca = false;
    static final /* synthetic */ boolean rcb;

    public csm(csk csk2) {
        super(csk2);
    }

    public final boolean gzt() {
        if (!rcb && this.rbw == null) {
            throw new AssertionError();
        }
        if (!rcb && this.rbw.aos() == null) {
            throw new AssertionError();
        }
        return this.rbw.aom() == this.rbw.aow();
    }

    public final void aji(float f) {
        this.rby = -5.0f / (1.0f + 22.5f * f / 50.0f);
    }

    static {
        rcb = !csk.class.desiredAssertionStatus();
    }
}

