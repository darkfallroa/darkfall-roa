// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ihb
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    ihb(amh amh2) {
        this.fzL = amh2;
    }

    public void a(fyg fyg2) {
        if (!s && !amh.k(this.fzL)) {
            throw new AssertionError();
        }
        if (amh.l(this.fzL) == null) {
            return;
        }
        amh.l(this.fzL).bj(fyg2.gZu);
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

