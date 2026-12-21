// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class krg
implements Comparable {
    protected int ks = 0;
    protected boolean haP = false;

    public int getLevel() {
        return this.ks;
    }

    public void setLevel(int n2) {
        this.ks = n2;
    }

    public boolean aZC() {
        return this.haP;
    }

    public void jQ(boolean bl2) {
        this.haP = bl2;
    }

    public abstract int compareTo(Object var1);
}

