// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ccz
implements Comparable {
    public final int ohx;
    public final String ohy;

    public ccz(int n, String string) {
        this.ohx = n;
        this.ohy = string;
    }

    public final int compareTo(Object object) {
        assert (object instanceof ccz);
        ccz ccz2 = (ccz)object;
        if (this.ohx < ccz2.ohx) {
            return -1;
        }
        if (this.ohx > ccz2.ohx) {
            return 1;
        }
        return this.ohy.compareTo(ccz2.ohy);
    }
}

