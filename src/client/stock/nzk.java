// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class nzk
implements Runnable {
    final /* synthetic */ int bwik;
    final /* synthetic */ int bwil;
    final /* synthetic */ String bwim;
    final /* synthetic */ nzh bwin;

    nzk(nzh nzh2, int n, int n2, String string) {
        this.bwin = nzh2;
        this.bwik = n;
        this.bwil = n2;
        this.bwim = string;
    }

    @Override
    public void run() {
        this.bwin.bwii.setString(this.bwik + "/" + this.bwil);
        if (this.bwin.bwii.isIndeterminate() && this.bwil != 0) {
            this.bwin.bwii.setIndeterminate(false);
            this.bwin.bwii.setString(null);
        }
        this.bwin.bwii.setMaximum(this.bwil);
        this.bwin.bwii.setValue(this.bwik);
        this.bwin.bwig.append(this.bwim + "\n");
    }
}

