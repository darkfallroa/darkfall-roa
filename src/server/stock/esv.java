// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class esv
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    esv(amh amh2) {
        this.fzL = amh2;
    }

    public void a(inc inc2) {
        if (!s && !kax.bz(inc2)) {
            throw new AssertionError();
        }
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

