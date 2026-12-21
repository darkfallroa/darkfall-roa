// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class esf
implements lrc {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    esf(amh amh2) {
        this.fzL = amh2;
    }

    @Override
    public final void a(boolean bl2, aps aps2) {
        if (!s && aps2 == null) {
            throw new AssertionError();
        }
        if (!s && !(!bl2 ? amh.u(this.fzL) == aps2 : amh.u(this.fzL) == null)) {
            throw new AssertionError();
        }
        if (bl2) {
            amh.a(this.fzL, aps2);
        } else {
            amh.a(this.fzL, null);
        }
        this.fzL.fq.kyU.l(egr.b(this.fzL.fq.kyT, bl2));
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

