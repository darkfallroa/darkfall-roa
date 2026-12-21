// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lhz
implements ndk {
    static final /* synthetic */ boolean bcci;
    final /* synthetic */ lhy bccj;

    lhz(lhy lhy2) {
        this.bccj = lhy2;
    }

    @Override
    public final void observeEvent() {
        if (!bcci && !this.bccj.amkw) {
            throw new AssertionError();
        }
        if (this.bccj.axly) {
            this.bccj.aab(this.bccj.axln, 0.0f);
            this.bccj.axly = false;
            this.bccj.aae(this.bccj.axln, 1);
        }
    }

    static {
        bcci = !lhy.class.desiredAssertionStatus();
    }
}

