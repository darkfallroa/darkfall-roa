// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class igy
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    igy(amh amh2) {
        this.fzL = amh2;
    }

    public void a(hsq hsq2) {
        if (!s && !amh.o(this.fzL)) {
            throw new AssertionError();
        }
        String string = hsq2.aIF;
        if (!s && string == null) {
            throw new AssertionError();
        }
        amh.a(this.fzL, string);
        amh.p(this.fzL).aKM();
        amh.a(this.fzL, null);
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

