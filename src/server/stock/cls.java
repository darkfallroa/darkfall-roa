// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cls
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bcs dJa;

    cls(bcs bcs2) {
        this.dJa = bcs2;
    }

    @Override
    public void a(cef cef2, boolean bl2) {
        if (!s && !bcs.d(this.dJa)) {
            throw new AssertionError();
        }
        if (!s && cef2 != fti.gSk) {
            throw new AssertionError(cef2);
        }
        if (bl2) {
            bcs.j(this.dJa);
        }
    }

    static {
        s = !bcs.class.desiredAssertionStatus();
    }
}

