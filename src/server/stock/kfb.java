// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kfb
implements hrk {
    static final /* synthetic */ boolean s;
    final /* synthetic */ kbv kog;

    kfb(kbv kbv2) {
        this.kog = kbv2;
    }

    @Override
    public final void Am(int n2) {
        if (!s && !this.kog.isConstructed()) {
            throw new AssertionError();
        }
        byl byl2 = (byl)this.kog.bWy().bqd().get(n2);
        chz chz2 = byl2.bkK;
        iya iya2 = chz2.aeg();
        if (byl2.dpq != null) {
            iya2.i(byl2.dpq);
        }
        this.kog.b(n2, iya2);
    }

    static {
        s = !kbv.class.desiredAssertionStatus();
    }
}

