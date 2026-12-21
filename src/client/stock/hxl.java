// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hxl
implements ndk {
    static final /* synthetic */ boolean apai;
    final /* synthetic */ hxi apaj;

    hxl(hxi hxi2) {
        this.apaj = hxi2;
    }

    @Override
    public final void observeEvent() {
        if (!apai && !this.apaj.Initialized) {
            throw new AssertionError();
        }
        if (this.apaj.edw >= this.apaj.aozx.length - 1) {
            this.apaj.fdo();
        } else {
            this.apaj.cyp();
        }
    }

    static {
        apai = !hxi.class.desiredAssertionStatus();
    }
}

