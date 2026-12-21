// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lxn
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ aki lzP;

    lxn(aki aki2) {
        this.lzP = aki2;
    }

    @Override
    public final void a(cef cef2, boolean bl2) {
        if (!s && cef2 != fti.gSz) {
            throw new AssertionError();
        }
        if (bl2) {
            aki.a(this.lzP);
        }
    }

    static {
        s = !aki.class.desiredAssertionStatus();
    }
}

