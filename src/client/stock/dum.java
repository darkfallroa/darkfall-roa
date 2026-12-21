// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dum {
    private static final int zhy = 0;
    public static final int zhz = 1;
    public static final int zia = 2;
    public static final int zib = 4;
    public static final int zic = 3;
    public static final int zid = 5;
    private int zie = 0;
    private float zif;
    private float zig;
    private boolean zih = false;

    public int jom() {
        assert (this.zie != 0);
        return this.zie;
    }

    public void cdz(int n) {
        assert (this.zie == 0) : n;
        assert ((n & 1) != 0 || (n & 2) != 0 || (n & 4) != 0) : n;
        this.zie = n;
    }

    public float jon() {
        assert (this.zie != 0);
        return this.zif;
    }

    public void aor(float f) {
        this.zif = f;
    }

    public float joo() {
        assert (this.zie != 0);
        return this.zig;
    }

    public void aos(float f) {
        this.zig = f;
    }

    protected void aad(int n, afm afm2) {
        boolean bl;
        assert (this.zie != 0);
        assert (afm2.ane() == 2) : afm2.ane();
        if (n != 2) {
            return;
        }
        float f = ((afu)afm2).aom() - this.zif;
        int n2 = 0;
        if (Math.abs(f) < this.zig) {
            n2 |= 1;
        }
        if (f < 0.0f + this.zig) {
            n2 |= 2;
        }
        if (f > 0.0f - this.zig) {
            n2 |= 4;
        }
        boolean bl2 = bl = (n2 & this.zie) != 0;
        if (bl != this.zih) {
            this.zih = bl;
        }
    }
}

