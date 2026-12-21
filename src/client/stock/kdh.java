// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kdh
implements ndk {
    static final /* synthetic */ boolean axrz;
    final /* synthetic */ kdf axsa;

    kdh(kdf kdf2) {
        this.axsa = kdf2;
    }

    @Override
    public final void observeEvent() {
        if (!axrz && !this.axsa.Initialized) {
            throw new AssertionError();
        }
        if (!this.axsa.axrn) {
            this.axsa.axrl = this.axsa.axrj.pvj().mvl();
        }
    }

    static {
        axrz = !kdf.class.desiredAssertionStatus();
    }
}

