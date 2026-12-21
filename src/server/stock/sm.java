// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sm
implements hcz {
    iqv NU;
    dck NV;
    aky NX;
    final /* synthetic */ gjk NY;

    public sm(gjk gjk2, iqv iqv2, dck dck2, aky aky2) {
        this.NY = gjk2;
        this.NU = iqv2;
        this.NV = dck2;
        this.NX = aky2;
        this.NU.gO().a(true, this);
    }

    public void unregister() {
        this.NU.gO().a(false, this);
    }

    @Override
    public void w() {
        this.NV.D(this.NX.a(new r(this.NU.getValue())).h());
    }
}

