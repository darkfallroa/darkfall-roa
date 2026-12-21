// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bqh
implements hcz {
    bk cLj;
    dck NV;
    aky NX;
    final /* synthetic */ hzn cLk;

    public bqh(hzn hzn2, bk bk2, dck dck2, aky aky2) {
        this.cLk = hzn2;
        this.cLj = bk2;
        this.NV = dck2;
        this.NX = aky2;
        this.cLj.gO().a(true, this);
    }

    public void unregister() {
        this.cLj.gO().a(false, this);
    }

    @Override
    public void w() {
        this.NV.D(this.NX.a(new vv(this.cLj.getValue())).h());
    }
}

