// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class eow
implements hcz {
    bnf fux;
    dck NV;
    aky NX;
    final /* synthetic */ gjk NY;

    public eow(gjk gjk2, bnf bnf2, dck dck2, aky aky2) {
        this.NY = gjk2;
        this.fux = bnf2;
        this.NV = dck2;
        this.NX = aky2;
        this.fux.gO().a(true, this);
    }

    public void unregister() {
        this.fux.gO().a(false, this);
    }

    @Override
    public void w() {
        this.NV.D(this.NX.a(new r((float)this.fux.getValue())).h());
    }
}

