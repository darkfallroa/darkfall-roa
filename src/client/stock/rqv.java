// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rqv
implements Runnable {
    final /* synthetic */ rqw cqbo;
    final /* synthetic */ boolean cqbp;
    final /* synthetic */ rqq cqbq;

    rqv(rqw rqw2, boolean bl, rqq rqq2) {
        this.cqbo = rqw2;
        this.cqbp = bl;
        this.cqbq = rqq2;
    }

    @Override
    public void run() {
        this.cqbo.aaa(this.cqbp, this.cqbq);
    }
}

