// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iph
implements ndk {
    static final /* synthetic */ boolean arkc;
    final /* synthetic */ ipe arkd;

    iph(ipe ipe2) {
        this.arkd = ipe2;
    }

    @Override
    public final void observeEvent() {
        if (!arkc && !this.arkd.Initialized) {
            throw new AssertionError();
        }
        if (this.arkd.arjm.skp()) {
            this.arkd.arjm.skq();
        }
        if (this.arkd.arjn.skp()) {
            this.arkd.arjn.skq();
        }
        double d = this.arkd.axfv.axkj.ryj();
        this.arkd.arjs = this.arkd.arjo.cjl() - d;
        if (this.arkd.arjs > 0.0) {
            this.arkd.arjn.aiu(this.arkd.arjs);
        }
    }

    static {
        arkc = !ipe.class.desiredAssertionStatus();
    }
}

