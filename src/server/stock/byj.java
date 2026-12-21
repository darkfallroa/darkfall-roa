// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class byj
extends evf {
    private float aaD = 0.0f;
    private float aaI = 0.0f;

    public float Zs() {
        return this.aaD;
    }

    public void au(float f2) {
        this.aaD = f2;
    }

    public float Zt() {
        return this.aaI;
    }

    public void az(float f2) {
        this.aaI = f2;
    }

    @Override
    public float D(int n2) {
        switch (n2) {
            case 2: {
                return this.aaD;
            }
            case 10: {
                return this.aaI;
            }
        }
        return super.D(n2);
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        byj byj2 = (byj)kor2;
        byj2.au(this.aaD);
        byj2.az(this.aaI);
    }
}

