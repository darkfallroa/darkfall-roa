// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cre
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ esd dTK;

    cre(esd esd2) {
        this.dTK = esd2;
    }

    @Override
    public final void w() {
        if (!s && !esd.a(this.dTK)) {
            throw new AssertionError();
        }
        if (esd.b(this.dTK).isFocusOwner()) {
            esd.c(this.dTK).aGt();
        }
    }

    static {
        s = !esd.class.desiredAssertionStatus();
    }
}

