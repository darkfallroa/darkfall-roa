// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class esi
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    esi(amh amh2) {
        this.fzL = amh2;
    }

    public void a(rm rm2) {
        if (!s && !amh.y(this.fzL)) {
            throw new AssertionError();
        }
        amh.a(this.fzL, rm2.Mb, rm2.Mc, rm2.Position);
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

