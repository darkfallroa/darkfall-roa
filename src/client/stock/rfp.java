// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rfp {
    private final long cmmk;
    private long cmml;
    private int cmmm = -1;
    private long cmmn;

    public rfp(long l) {
        this.cmmk = l;
    }

    public boolean aaa(long l, int n, long l2) {
        boolean bl = n == this.cmmm && l == this.cmml && l2 - this.cmmn < this.cmmk;
        this.cmml = l;
        this.cmmm = n;
        if (!bl) {
            this.cmmn = l2;
        }
        return !bl;
    }
}

