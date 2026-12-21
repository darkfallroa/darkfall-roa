// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bak
extends bai {
    private float hlv = 1.0f;

    public bak(float f, float f2, float f3) {
        super(f, f2);
        this.hlv = f3;
    }

    @Override
    protected float acp(float f) {
        return f * this.hlv;
    }
}

