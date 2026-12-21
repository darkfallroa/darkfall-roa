// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class esc
implements lrc {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    esc(amh amh2) {
        this.fzL = amh2;
    }

    @Override
    public final void a(boolean bl2, aps aps2) {
        if (!s && !(!bl2 ? amh.v(this.fzL) == aps2 : amh.v(this.fzL) == null)) {
            throw new AssertionError();
        }
        if (!s && aps2 == null) {
            throw new AssertionError();
        }
        if (bl2) {
            amh.b(this.fzL, aps2);
        } else {
            amh.b(this.fzL, null);
        }
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

