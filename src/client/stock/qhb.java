// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qhb
implements ndk {
    final /* synthetic */ int cevs;
    final /* synthetic */ kwp cevt;

    qhb(kwp kwp2, int n) {
        this.cevt = kwp2;
        this.cevs = n;
    }

    @Override
    public void observeEvent() {
        if (this.cevt.amkp.pad()) {
            this.cevt.dai(this.cevs);
        }
    }
}

