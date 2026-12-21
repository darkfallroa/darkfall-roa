// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class fhg {
    private final ibk gcs;
    private final lwi gct;
    final /* synthetic */ ahv gcu;

    public fhg(ahv ahv2, ibk ibk2) {
        this.gcu = ahv2;
        this.gcs = ibk2;
        this.gct = new lwi(1.0 / (double)ibk2.bAP());
    }

    public ibk aOP() {
        return this.gcs;
    }

    boolean px() {
        return this.gct.cl(this.gcu.aye);
    }
}

