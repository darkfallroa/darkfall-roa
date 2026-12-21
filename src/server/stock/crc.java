// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class crc
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ esd dTK;

    crc(esd esd2) {
        this.dTK = esd2;
    }

    @Override
    public final void w() {
        if (!s && !esd.a(this.dTK)) {
            throw new AssertionError();
        }
        this.dTK.refresh();
    }

    static {
        s = !esd.class.desiredAssertionStatus();
    }
}

