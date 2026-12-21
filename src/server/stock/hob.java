// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hob
implements Runnable {
    final /* synthetic */ aoq ii;

    hob(aoq aoq2) {
        this.ii = aoq2;
    }

    @Override
    public void run() {
        aoq.f(this.ii).setValue(this.ii.aMR.size());
    }
}

