// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hwf
implements ndk {
    static final /* synthetic */ boolean aovy;
    final /* synthetic */ hwe aovz;

    hwf(hwe hwe2) {
        this.aovz = hwe2;
    }

    @Override
    public final void observeEvent() {
        if (!aovy && !this.aovz.Initialized) {
            throw new AssertionError();
        }
        if (!aovy && this.aovz.aovw == null) {
            throw new AssertionError();
        }
        this.aovz.bbk(false);
        this.aovz.aovw = null;
    }

    static {
        aovy = !hwe.class.desiredAssertionStatus();
    }
}

