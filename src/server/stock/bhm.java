// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bhm
implements aps {
    final /* synthetic */ gze csp;

    bhm(gze gze2) {
        this.csp = gze2;
    }

    public void a(egr egr2) {
        if (egr2.aeo) {
            gze.e(this.csp).add(egr2.cC());
            gze.f((gze)this.csp).kyU.l(jyd.a(gze.f((gze)this.csp).kyT, egr2.cC(), gze.b(this.csp)));
            gze.f((gze)this.csp).kyU.l(jyd.a(gze.f((gze)this.csp).kyT, egr2.cC(), gze.c(this.csp)));
        } else {
            gze.e(this.csp).remove(egr2.cC());
        }
    }
}

