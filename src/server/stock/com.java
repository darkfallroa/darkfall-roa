// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class com
implements Runnable {
    final /* synthetic */ int f;
    final /* synthetic */ int dRF;
    final /* synthetic */ lfk dQX;

    com(lfk lfk2, int n2, int n3) {
        this.dQX = lfk2;
        this.f = n2;
        this.dRF = n3;
    }

    @Override
    public void run() {
        lfk.a(this.dQX).setMaximum(this.f);
        lfk.a(this.dQX).setValue(this.dRF);
    }
}

