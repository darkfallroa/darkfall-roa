// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class bfs {
    public abstract aky hs(int var1);

    public abstract int getSelectionCount();

    public final aky ht(int n2) {
        return this.hs(n2 % this.getSelectionCount());
    }

    public final aky Lx() {
        int n2 = (int)(lbh.ckg().IL(1) * (float)this.getSelectionCount());
        return this.hs(n2);
    }
}

