// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hld
implements ndk {
    static final /* synthetic */ boolean alqu;
    final /* synthetic */ hla alqv;

    hld(hla hla2) {
        this.alqv = hla2;
    }

    @Override
    public final void observeEvent() {
        if (!alqu && !this.alqv.Initialized) {
            throw new AssertionError();
        }
        if (!alqu && this.alqv.alql == null) {
            throw new AssertionError();
        }
        kup kup2 = (kup)this.alqv.alql.pcu();
        boolean bl = kup2.poo();
        this.alqv.lyt().anvb.mdl().bqe(!bl);
        kuw kuw2 = kup2.poq();
        if (kuw2 == this.alqv.alpu) {
            hlk hlk2 = (hlk)kup2.pop();
            this.alqv.alpx.aaa(hlk2.alrj, null);
            this.alqv.alpx.aaa(hlk2.alrk, hlk2.alri);
            if (this.alqv.alqd) {
                this.alqv.alqo.mak();
                this.alqv.lyt().ansf.orr();
            }
        }
        this.alqv.alql = null;
    }

    static {
        alqu = !hla.class.desiredAssertionStatus();
    }
}

