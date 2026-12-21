// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ooi
implements Runnable {
    final /* synthetic */ int bxvj;
    final /* synthetic */ int bxvk;
    final /* synthetic */ oog bxvl;

    ooi(oog oog2, int n, int n2) {
        this.bxvl = oog2;
        this.bxvj = n;
        this.bxvk = n2;
    }

    @Override
    public void run() {
        this.bxvl.bxvh.setMaximum(this.bxvj);
        this.bxvl.bxvh.setValue(this.bxvk);
    }
}

