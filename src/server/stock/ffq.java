// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ffq
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bd gbf;

    ffq(bd bd2) {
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
        bd.a(this.gbf, bd.d(this.gbf).withoutTransition());
    }

    static {
        s = !bd.class.desiredAssertionStatus();
    }
}

