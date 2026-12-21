// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class eko
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ dji fqd;

    eko(dji dji2) {
        this.fqd = dji2;
    }

    @Override
    public final void w() {
        if (!s && !dji.b(this.fqd)) {
            throw new AssertionError();
        }
        this.fqd.aqn();
    }

    static {
        s = !dji.class.desiredAssertionStatus();
    }
}

