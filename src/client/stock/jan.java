// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jan
implements ndk {
    static final /* synthetic */ boolean atan;
    final /* synthetic */ jam atao;

    jan(jam jam2) {
        this.atao = jam2;
    }

    @Override
    public final void observeEvent() {
        if (!atan && !this.atao.Initialized) {
            throw new AssertionError();
        }
        hsa hsa2 = (hsa)this.atao.prk();
        if (hsa2 == null) {
            return;
        }
        if (this.atao.bave.abc(hsa2)) {
            this.atao.aaz(hsa2);
        }
    }

    static {
        atan = !jam.class.desiredAssertionStatus();
    }
}

