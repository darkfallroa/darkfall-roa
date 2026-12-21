// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ide
implements lrc {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bji iKR;

    ide(bji bji2) {
        this.iKR = bji2;
    }

    @Override
    public final void a(boolean bl2, aps aps2) {
        if (!s && !bji.a(this.iKR)) {
            throw new AssertionError();
        }
        if (!s && aps2 == null) {
            throw new AssertionError();
        }
        if (!s && bji.c(this.iKR) != (bl2 ? null : aps2)) {
            throw new AssertionError();
        }
        if (bl2) {
            bji.a(this.iKR, aps2);
        } else {
            bji.a(this.iKR, null);
        }
    }

    static {
        s = !bji.class.desiredAssertionStatus();
    }
}

