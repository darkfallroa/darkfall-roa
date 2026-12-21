// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jce
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ibz jvb;

    jce(ibz ibz2) {
        this.jvb = ibz2;
    }

    @Override
    public final void w() {
        if (!s && !ibz.a(this.jvb)) {
            throw new AssertionError();
        }
        ibz.c(this.jvb);
    }

    static {
        s = !ibz.class.desiredAssertionStatus();
    }
}

