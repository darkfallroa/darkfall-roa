// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ntc
implements Comparable {
    private int edw;
    private String bvpk;
    private boolean bvpn;

    public boolean isCapital() {
        return this.bvpn;
    }

    public void bqh(boolean bl) {
        this.bvpn = bl;
    }

    public int sww() {
        return this.edw;
    }

    public void dbl(int n) {
        this.edw = n;
    }

    public String swu() {
        return this.bvpk;
    }

    public void bum(String string) {
        this.bvpk = string;
    }

    public int compareTo(Object object) {
        assert (object instanceof ntc);
        ntc ntc2 = (ntc)object;
        if (this.edw < ntc2.edw) {
            return -1;
        }
        if (this.edw > ntc2.edw) {
            return 1;
        }
        return 0;
    }
}

