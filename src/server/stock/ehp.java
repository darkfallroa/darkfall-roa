// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ehp
implements hcz {
    public int cKe;
    private gh dax = null;
    private boolean fmM;
    final /* synthetic */ fna fmN;

    ehp(fna fna2, int n2) {
        this.fmN = fna2;
        this.cKe = n2;
    }

    @Override
    public final void w() {
        if (this.fmM) {
            this.dax.pv(true);
        }
        if (this.cKe != 0) {
            fna.a(this.fmN, this.cKe);
        }
    }

    public void e(gh gh2) {
        this.dax = gh2;
    }
}

