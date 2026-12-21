// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kbd
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ eqn jYe;

    kbd(eqn eqn2) {
        this.jYe = eqn2;
    }

    @Override
    public final void a(cef cef2, boolean bl2) {
        if (!s && cef2 != eqn.b(this.jYe)) {
            throw new AssertionError();
        }
        if (bl2) {
            this.jYe.hz(true);
        }
    }

    static {
        s = !eqn.class.desiredAssertionStatus();
    }
}

