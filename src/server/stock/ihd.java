// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ihd
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    ihd(amh amh2) {
        this.fzL = amh2;
    }

    public void d(ixw ixw2) {
        if (!s && !kax.bz(ixw2)) {
            throw new AssertionError();
        }
        if (!s && !amh.m(this.fzL)) {
            throw new AssertionError();
        }
        if (this.fzL.aHJ.a(ixw2)) {
            return;
        }
        if (this.fzL.aHK.a(ixw2)) {
            return;
        }
        if (this.fzL.aHH.a(ixw2)) {
            return;
        }
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

