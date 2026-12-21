// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ffr
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bd gbf;

    ffr(bd bd2) {
        this.gbf = bd2;
    }

    @Override
    public final void w() {
        if (!s && !bd.a(this.gbf)) {
            throw new AssertionError();
        }
        if (!s && !this.gbf.isInTransition()) {
            throw new AssertionError();
        }
        bd.a(this.gbf, bd.b(this.gbf).aci());
        if (!(s || bd.c(this.gbf) >= 0.0 && bd.c(this.gbf) <= 1.0)) {
            throw new AssertionError();
        }
        this.gbf.a(bd.c(this.gbf));
    }

    static {
        s = !bd.class.desiredAssertionStatus();
    }
}

