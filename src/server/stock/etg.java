// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class etg
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    etg(amh amh2) {
        this.fzL = amh2;
    }

    public void b(jvs jvs2) {
        if (!s && !amh.s(this.fzL)) {
            throw new AssertionError();
        }
        if (!jvs2.eAN) {
            // empty if block
        }
        amh.a(this.fzL, jvs2.eAN, jvs2.FO, jvs2.bu, jvs2, jvs2.dZg, jvs2.dZf, jvs2.jjm, jvs2.dZi);
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

