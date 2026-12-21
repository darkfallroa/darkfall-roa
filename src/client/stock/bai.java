// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class bai {
    protected float hlq = 0.0f;
    protected float hlr = 0.0f;

    public bai(float f, float f2) {
        if (f >= f2) {
            throw new RuntimeException("SFEffectModifierValueProcessor lower and upper bounds invalid range!");
        }
        this.hlq = f;
        this.hlr = f2;
    }

    public final float aco(float f) {
        return this.acq(this.acp(f));
    }

    protected abstract float acp(float var1);

    private float acq(float f) {
        if (f < this.hlq) {
            return this.hlq;
        }
        if (f > this.hlr) {
            return this.hlr;
        }
        return f;
    }
}

