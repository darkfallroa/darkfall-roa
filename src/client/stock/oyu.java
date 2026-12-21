// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class oyu
implements Runnable {
    final /* synthetic */ int bzdf;
    final /* synthetic */ int bzdg;
    final /* synthetic */ oyh bzdh;

    oyu(oyh oyh2, int n, int n2) {
        this.bzdh = oyh2;
        this.bzdf = n;
        this.bzdg = n2;
    }

    @Override
    public void run() {
        if (this.bzdh.bzcc.isIndeterminate()) {
            this.bzdh.bzcc.setIndeterminate(false);
            this.bzdh.bzcc.setString(null);
        }
        this.bzdh.bzcc.setMaximum(this.bzdf);
        this.bzdh.bzcc.setValue(this.bzdg);
    }
}

