// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class esg
implements fak {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    esg(amh amh2) {
        this.fzL = amh2;
    }

    @Override
    public final void a(cef cef2, boolean bl2) {
        if (!s && !amh.z(this.fzL)) {
            throw new AssertionError();
        }
        if (!s && cef2 != fti.gSn) {
            throw new AssertionError();
        }
        if (bl2) {
            amh.A(this.fzL).aKM();
        }
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

