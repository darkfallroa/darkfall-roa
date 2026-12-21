// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hpf
implements lmh {
    static final /* synthetic */ boolean ammj;
    final /* synthetic */ hpd ammk;

    hpf(hpd hpd2) {
        this.ammk = hpd2;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        if (!ammj && lml2 != this.ammk.amlz) {
            throw new AssertionError();
        }
        if (bl) {
            this.ammk.bav(true);
        }
    }

    static {
        ammj = !hpd.class.desiredAssertionStatus();
    }
}

