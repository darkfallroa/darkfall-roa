// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hyd {
    int ipt;
    final int ResourceType;
    final boolean iFB;
    final boolean iFC;
    final boolean iFD;
    final /* synthetic */ lfu iFE;

    public hyd(lfu lfu2, int n2) {
        this.iFE = lfu2;
        this.ResourceType = n2;
        this.iFB = lfu.a(lfu2, this.ResourceType);
        this.iFC = !this.iFB && lfu.b(lfu2, this.ResourceType);
        this.iFD = !this.iFB && !this.iFC && lfu.c(lfu2, this.ResourceType);
        this.ipt = 1;
    }
}

