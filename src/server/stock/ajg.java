// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ajg
implements Comparable {
    public String Name;
    public int kq;
    final /* synthetic */ bnn aCG;

    ajg(bnn bnn2, String string, int n2) {
        this.aCG = bnn2;
        this.Name = string;
        this.kq = n2;
    }

    public int a(ajg ajg2) {
        return this.Name.compareTo(ajg2.Name);
    }
}

