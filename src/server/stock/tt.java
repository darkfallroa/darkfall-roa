// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class tt
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ heg QZ;

    tt(heg heg2) {
        this.QZ = heg2;
    }

    @Override
    public final void w() {
        if (!s && !heg.a(this.QZ)) {
            throw new AssertionError();
        }
        heg.e(this.QZ);
    }

    static {
        s = !heg.class.desiredAssertionStatus();
    }
}

