// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ikg
implements ndk {
    static final /* synthetic */ boolean ctnw;
    final /* synthetic */ ijx aqqf;

    ikg(ijx ijx2) {
        this.aqqf = ijx2;
    }

    @Override
    public final void observeEvent() {
        if (!ctnw && !this.aqqf.Initialized) {
            throw new AssertionError();
        }
        hsc hsc2 = this.aqqf.nbi();
        if (hsc2 == null) {
            return;
        }
        if (!this.aqqf.aaj(hsc2)) {
            this.aqqf.axfv.aaa(this.aqqf.nbl().awtk.awkh);
            return;
        }
        this.aqqf.aai(hsc2);
    }

    static {
        ctnw = !ijx.class.desiredAssertionStatus();
    }
}

