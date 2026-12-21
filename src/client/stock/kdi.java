// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kdi
implements ndk {
    static final /* synthetic */ boolean axsb;
    final /* synthetic */ kdf axsc;

    kdi(kdf kdf2) {
        this.axsc = kdf2;
    }

    @Override
    public final void observeEvent() {
        if (!axsb && !this.axsc.Initialized) {
            throw new AssertionError();
        }
        if (!this.axsc.axrn) {
            this.axsc.axrm = this.axsc.axrj.pvj().mvm();
        }
    }

    static {
        axsb = !kdf.class.desiredAssertionStatus();
    }
}

