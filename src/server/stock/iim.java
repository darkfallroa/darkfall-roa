// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iim
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ kns iSZ;

    iim(kns kns2) {
        this.iSZ = kns2;
    }

    @Override
    public final void w() {
        if (!s && !kns.b(this.iSZ)) {
            throw new AssertionError();
        }
        kns.c(this.iSZ);
    }

    static {
        s = !kns.class.desiredAssertionStatus();
    }
}

