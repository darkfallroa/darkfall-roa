// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class etf
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    etf(amh amh2) {
        this.fzL = amh2;
    }

    public void a(jyd jyd2) {
        if (!s && !amh.t(this.fzL)) {
            throw new AssertionError();
        }
        if (amh.u(this.fzL) != null) {
            amh.u(this.fzL).l(jyd2.dCo);
        }
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

