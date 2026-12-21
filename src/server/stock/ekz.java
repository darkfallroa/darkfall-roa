// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ekz {
    private final ifs fqF;
    private boolean fqG;
    static final /* synthetic */ boolean s;
    final /* synthetic */ fbz fqH;

    public ekz(fbz fbz2, ifs ifs2) {
        this.fqH = fbz2;
        this.fqF = ifs2;
        fbz.a(fbz2).a(true, this.fqF);
        this.fqG = true;
    }

    public void cleanup() {
        if (!s && !this.fqG) {
            throw new AssertionError();
        }
        fbz.a(this.fqH).a(false, this.fqF);
        this.fqG = false;
    }

    static /* synthetic */ ifs a(ekz ekz2) {
        return ekz2.fqF;
    }

    static {
        s = !fbz.class.desiredAssertionStatus();
    }
}

