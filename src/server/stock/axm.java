// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class axm
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ffp bab;

    axm(ffp ffp2) {
        this.bab = ffp2;
    }

    @Override
    public final void w() {
        if (!s && !ffp.b(this.bab)) {
            throw new AssertionError();
        }
        ffu ffu2 = (ffu)this.bab.getSelectedItem();
        if (ffu2 == null) {
            return;
        }
        if (this.bab.aJI.J(ffu2)) {
            this.bab.r(ffu2);
            return;
        }
    }

    static {
        s = !ffp.class.desiredAssertionStatus();
    }
}

