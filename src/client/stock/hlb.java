// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hlb
implements ndk {
    static final /* synthetic */ boolean alqq;
    final /* synthetic */ hla alqr;

    hlb(hla hla2) {
        this.alqr = hla2;
    }

    @Override
    public final void observeEvent() {
        lmn lmn2;
        lmi lmi2;
        if (!alqq && !this.alqr.Initialized) {
            throw new AssertionError();
        }
        if (!alqq && this.alqr.alqk == null) {
            throw new AssertionError();
        }
        ivg ivg2 = this.alqr.mac();
        if (!ivg2.nnp()) {
            lmi2 = null;
            lmn2 = null;
        } else {
            lmn2 = ivg2.nno();
            hlh hlh2 = (hlh)ivg2.nnq();
            lmi2 = hlh2.alra;
        }
        this.alqr.bas(false);
        this.alqr.alqk = null;
        if (lmn2 == null) {
            return;
        }
        this.alqr.alqn = lmn2;
        this.alqr.aida = lmi2;
        this.alqr.axfv.axkj.aag(this.alqr.alqf);
    }

    static {
        alqq = !hla.class.desiredAssertionStatus();
    }
}

