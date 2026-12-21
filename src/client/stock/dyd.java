// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class dyd
implements Comparable {
    protected int aamw = 0;
    protected boolean aamj = false;

    public int kec() {
        return this.aamw;
    }

    public void cga(int n) {
        this.aamw = n;
    }

    public boolean kdx() {
        return this.aamj;
    }

    public void auz(boolean bl) {
        this.aamj = bl;
    }

    public abstract int compareTo(Object var1);
}

