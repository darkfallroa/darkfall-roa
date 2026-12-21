// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class dwd
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ kmm eIg;

    dwd(kmm kmm2) {
        this.eIg = kmm2;
    }

    @Override
    public final void w() {
        if (!s && !kmm.a(this.eIg)) {
            throw new AssertionError();
        }
        kmm.b(this.eIg);
    }

    static {
        s = !kmm.class.desiredAssertionStatus();
    }
}

