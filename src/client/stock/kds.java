// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kds
implements ndn {
    static final /* synthetic */ boolean axtb;
    final /* synthetic */ kdn axtc;

    kds(kdn kdn2) {
        this.axtc = kdn2;
    }

    @Override
    public final boolean lwu() {
        if (!axtb && !this.axtc.Initialized) {
            throw new AssertionError();
        }
        if (!this.axtc.axsk.pvj().mvl().equals(this.axtc.axrl)) {
            this.axtc.axsr = this.axtc.axsj.size();
            this.axtc.axrn = true;
            this.axtc.axsk.pvj().bao(this.axtc.axrl);
            this.axtc.axsk.pvj().cyj(this.axtc.axrl.length());
            this.axtc.axrn = false;
            return true;
        }
        return false;
    }

    static {
        axtb = !kdn.class.desiredAssertionStatus();
    }
}

