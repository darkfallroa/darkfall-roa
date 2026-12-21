// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class esp
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    esp(amh amh2) {
        this.fzL = amh2;
    }

    public void b(hqm hqm2) {
        if (!s && !amh.w(this.fzL)) {
            throw new AssertionError();
        }
        amh.a(this.fzL, hqm2.eAN, -1, hqm2.bu, hqm2, hqm2.dZg, hqm2.dZf, null, hqm2.dZi);
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

