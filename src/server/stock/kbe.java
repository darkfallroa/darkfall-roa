// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kbe
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ eqn jYe;

    kbe(eqn eqn2) {
        this.jYe = eqn2;
    }

    @Override
    public final void w() {
        if (!s && !eqn.a(this.jYe)) {
            throw new AssertionError();
        }
        this.jYe.hz(false);
    }

    static {
        s = !eqn.class.desiredAssertionStatus();
    }
}

