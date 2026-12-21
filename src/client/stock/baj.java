// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class baj
extends bai {
    private float hls = 0.0f;
    private float hlt = 0.0f;
    private float hlu = 0.0f;

    public baj(float f, float f2, float f3, float f4, float f5) {
        super(f, f2);
        this.hls = f3;
        this.hlt = f4;
        this.hlu = f5;
    }

    @Override
    protected float acp(float f) {
        return f >= this.hls ? this.hlt : this.hlu;
    }
}

