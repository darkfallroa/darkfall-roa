// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rca
implements ndk {
    final /* synthetic */ int crcn;
    final /* synthetic */ qhq clfa;

    rca(qhq qhq2, int n) {
        this.clfa = qhq2;
        this.crcn = n;
    }

    @Override
    public void observeEvent() {
        this.clfa.ekw(this.crcn);
    }
}

