// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class agn {
    int dcd;
    final int dce;
    final boolean dcf;
    final boolean dcg;
    final boolean dch;

    public agn(agm agm2, int n) {
        this.dce = n;
        this.dcf = agm2.afc(this.dce);
        this.dcg = !this.dcf && agm2.afd(this.dce);
        this.dch = !this.dcf && !this.dcg && agm2.afe(this.dce);
        this.dcd = 1;
    }
}

