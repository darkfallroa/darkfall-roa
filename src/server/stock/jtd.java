// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jtd
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ iss jQd;

    jtd(iss iss2) {
        this.jQd = iss2;
    }

    @Override
    public final void w() {
        if (!s && !iss.a(this.jQd)) {
            throw new AssertionError();
        }
        this.jQd.bIO();
    }

    static {
        s = !iss.class.desiredAssertionStatus();
    }
}

