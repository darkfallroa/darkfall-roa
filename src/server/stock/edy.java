// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class edy
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ lyh fgf;

    edy(lyh lyh2) {
        this.fgf = lyh2;
    }

    @Override
    public final void w() {
        if (!s && !lyh.a(this.fgf)) {
            throw new AssertionError();
        }
        lyh.b(this.fgf);
    }

    static {
        s = !lyh.class.desiredAssertionStatus();
    }
}

