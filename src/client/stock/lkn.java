// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lkn
implements Comparable {
    public final String bclw;
    public final int bclx;
    public final int bcly;
    public final boolean bclz;

    public lkn(String string, int n, int n2, boolean bl) {
        this.bclw = string;
        this.bclx = n;
        this.bcly = n2;
        this.bclz = bl;
    }

    public int aab(lkn lkn2) {
        if (this == lkn2) {
            return 0;
        }
        int n = this.bclw.compareTo(lkn2.bclw);
        if (n != 0) {
            return n;
        }
        n = this.bclx - lkn2.bclx;
        if (n != 0) {
            return n;
        }
        n = this.bcly - lkn2.bcly;
        if (n != 0) {
            return n;
        }
        if (this.bclz && !lkn2.bclz) {
            return 1;
        }
        if (!this.bclz && lkn2.bclz) {
            return -1;
        }
        return 0;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aab((lkn)object);
    }
}

