// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class imn
implements ndk {
    static final /* synthetic */ boolean aqzd;
    final /* synthetic */ iml aqze;

    imn(iml iml2) {
        this.aqze = iml2;
    }

    @Override
    public final void observeEvent() {
        if (!aqzd && !this.aqze.Initialized) {
            throw new AssertionError();
        }
        hsf hsf2 = this.aqze.ncx();
        if (hsf2 == null) {
            return;
        }
        if (!this.aqze.aam(hsf2)) {
            this.aqze.axfv.aaa(this.aqze.ncz().awtk.awkh);
            return;
        }
        this.aqze.aai(hsf2);
    }

    static {
        aqzd = !iml.class.desiredAssertionStatus();
    }
}

