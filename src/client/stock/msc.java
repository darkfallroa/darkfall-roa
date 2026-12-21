// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class msc
extends mry {
    private int[] bndp = null;
    private float[] bndq = null;
    private float avy = 0.0f;

    public int[] ror() {
        return this.bndp;
    }

    public void adc(int[] nArray) {
        this.bndp = nArray;
    }

    public float[] ros() {
        return this.bndq;
    }

    public void aal(float[] fArray) {
        this.bndq = fArray;
    }

    public float rlh() {
        return this.avy;
    }

    public void axk(float f) {
        this.avy = f;
    }

    msc() {
        this.bmzb = 1033;
    }
}

