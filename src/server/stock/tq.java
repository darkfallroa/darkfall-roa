// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class tq
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ heg QZ;

    tq(heg heg2) {
        this.QZ = heg2;
    }

    @Override
    public final void w() {
        if (!s && !heg.a(this.QZ)) {
            throw new AssertionError();
        }
        heg.c(this.QZ);
    }

    static {
        s = !heg.class.desiredAssertionStatus();
    }
}

