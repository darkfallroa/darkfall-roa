// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cas
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ lxf dvB;

    cas(lxf lxf2) {
        this.dvB = lxf2;
    }

    @Override
    public final void a(cef cef2, boolean bl2) {
        if (!s && cef2 != fti.gSt) {
            throw new AssertionError();
        }
        if (bl2) {
            lxf.b(this.dvB, 1);
        }
    }

    static {
        s = !lxf.class.desiredAssertionStatus();
    }
}

