// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lmv
implements hcz {
    final /* synthetic */ blq hqn;

    lmv(blq blq2) {
        this.hqn = blq2;
    }

    @Override
    public final void w() {
        if (blq.a(this.hqn) == 0) {
            return;
        }
        crr crr2 = crr.f(blq.b((blq)this.hqn).kyT);
        crr2.mh(blq.a(this.hqn));
        if ((blq.a(this.hqn) & 1) != 0) {
            crr2.eN(blq.c(this.hqn));
        }
        if ((blq.a(this.hqn) & 4) != 0) {
            crr2.setCursorType(blq.d(this.hqn));
        }
        if ((blq.a(this.hqn) & 2) != 0) {
            crr2.setCursorVisible(blq.e(this.hqn));
        }
        blq.b((blq)this.hqn).kyU.l(crr2);
        blq.a(this.hqn, 0);
    }
}

