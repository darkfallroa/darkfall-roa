// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hoz
implements lmh {
    static final /* synthetic */ boolean amlc;
    final /* synthetic */ hox amld;

    hoz(hox hox2) {
        this.amld = hox2;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!amlc && lml2 != this.amld.amkr) {
            throw new AssertionError();
        }
        if (bl) {
            this.amld.bav(true);
        }
    }

    static {
        amlc = !hox.class.desiredAssertionStatus();
    }
}

