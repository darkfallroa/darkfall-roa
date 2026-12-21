// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class si
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ elp NR;

    si(elp elp2) {
        this.NR = elp2;
    }

    @Override
    public final void w() {
        if (!s && !elp.c(this.NR)) {
            throw new AssertionError();
        }
        bie bie2 = (bie)this.NR.getSelectedItem();
        if (bie2 == null) {
            return;
        }
        if (this.NR.aJI.J(bie2)) {
            this.NR.r(bie2);
        }
    }

    static {
        s = !elp.class.desiredAssertionStatus();
    }
}

