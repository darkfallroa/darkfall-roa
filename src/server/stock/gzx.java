// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gzx
implements Comparable {
    public final int aF;
    public final int hPH;

    private gzx() {
        this.aF = -1;
        this.hPH = -1;
    }

    public gzx(int n2, int n3) {
        this.aF = n2;
        this.hPH = n3;
        assert (this.isValid());
    }

    public boolean isValid() {
        return this.aF >= 0 && this.aF < 10 && this.hPH >= 0 && this.hPH < 20;
    }

    public int b(gzx gzx2) {
        if (this.aF < gzx2.aF) {
            return -1;
        }
        if (this.aF > gzx2.aF) {
            return 1;
        }
        if (this.hPH < gzx2.hPH) {
            return -1;
        }
        if (this.hPH > gzx2.hPH) {
            return 1;
        }
        return 0;
    }
}

