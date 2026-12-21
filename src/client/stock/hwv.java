// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hwv
implements Runnable {
    final /* synthetic */ hus csld;
    final /* synthetic */ int csle;

    hwv(hus hus2, int n) {
        this.csld = hus2;
        this.csle = n;
    }

    @Override
    public void run() {
        int n = Math.max(hwu.chau.W, Math.min(hwu.chav.W, this.csld.ovt() + this.csle));
        this.csld.ahm(n, this.csld.ovu());
    }
}

