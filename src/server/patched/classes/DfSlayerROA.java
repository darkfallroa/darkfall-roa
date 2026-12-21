// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class DfSlayerROA {
    public final int cozg;
    public int cozh;
    public final int cozi;
    public final boolean cozj;
    public final int cozk;
    public final boolean cozl;
    public final boolean cozm;
    public int cozn;

    public DfSlayerROA(int n, int n2, int n3) {
        this(n, n2, n3, false);
    }

    public DfSlayerROA(int n, int n2, int n3, boolean bl) {
        this(n, n2, n3, bl, 0);
    }

    public DfSlayerROA(int n, int n2, int n3, boolean bl, int n4) {
        this(n, n2, n3, bl, n4, false);
    }

    public DfSlayerROA(int n, int n2, int n3, boolean bl, int n4, boolean bl2) {
        this(n, n2, n3, bl, n4, bl2, false);
    }

    public DfSlayerROA(int n, int n2, int n3, boolean bl, int n4, boolean bl2, boolean bl3) {
        this.cozg = n;
        this.cozh = n2;
        this.cozi = n3;
        this.cozj = bl;
        this.cozk = DfSlayerRNV.ffe(n4);
        this.cozl = bl2;
        this.cozm = bl2 && bl3;
    }

    public DfSlayerROA(int n, int n2, int n3, boolean bl, int n4, boolean bl2, int n5) {
        this(n, n2, n3, bl, n4, bl2, false, n5);
    }

    public DfSlayerROA(int n, int n2, int n3, boolean bl, int n4, boolean bl2, boolean bl3, int n5) {
        this(n, n2, n3, bl, n4, bl2, bl3);
        this.cozn = Math.max(0, n5);
    }

    public int xip() {
        return Math.max(0, this.cozi - this.cozh);
    }

    public void bgc(float f) {
        if (!(f > 0.0f)) {
            return;
        }
        this.cozn = (int)Math.min(0x3FFFFFFL, (long)this.cozn + (long)Math.round(f));
    }
}

