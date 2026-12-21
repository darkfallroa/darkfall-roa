// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class etc
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    etc(amh amh2) {
        this.fzL = amh2;
    }

    public void a(co co2) {
        if (!s && !amh.q(this.fzL)) {
            throw new AssertionError();
        }
        if (amh.r(this.fzL) != null) {
            amh.r(this.fzL).a(co2.dG, co2.dH, co2.dI);
        }
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

