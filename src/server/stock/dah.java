// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class dah
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ fds ekF;

    dah(fds fds2) {
        this.ekF = fds2;
    }

    @Override
    public final void w() {
        if (!s && !fds.a(this.ekF)) {
            throw new AssertionError();
        }
        this.ekF.NR.refresh();
    }

    static {
        s = !elp.class.desiredAssertionStatus();
    }
}

