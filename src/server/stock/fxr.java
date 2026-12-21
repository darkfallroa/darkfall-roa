// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class fxr
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ewc gYQ;

    fxr(ewc ewc2) {
        this.gYQ = ewc2;
    }

    public final void a(erq erq2) {
        if (!s && !ewc.g(this.gYQ)) {
            throw new AssertionError();
        }
        if (!s && erq2 == null) {
            throw new AssertionError();
        }
        if (!s && erq2.md() != null) {
            throw new AssertionError();
        }
        erq2.W(ewc.h(this.gYQ));
        ewc.j(this.gYQ).ac(erq2);
    }

    static {
        s = !ewc.class.desiredAssertionStatus();
    }
}

