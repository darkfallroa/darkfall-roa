// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class eso
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    eso(amh amh2) {
        this.fzL = amh2;
    }

    public void b(jem jem2) {
        if (!s && !amh.x(this.fzL)) {
            throw new AssertionError();
        }
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

