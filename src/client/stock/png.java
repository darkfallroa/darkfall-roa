// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class png
implements Runnable {
    final /* synthetic */ int catb;
    final /* synthetic */ int catc;
    final /* synthetic */ String catd;
    final /* synthetic */ pnd cate;

    png(pnd pnd2, int n, int n2, String string) {
        this.cate = pnd2;
        this.catb = n;
        this.catc = n2;
        this.catd = string;
    }

    @Override
    public void run() {
        this.cate.bwii.setString(this.catb + "/" + this.catc);
        if (this.cate.bwii.isIndeterminate() && this.catc != 0) {
            this.cate.bwii.setIndeterminate(false);
            this.cate.bwii.setString(null);
        }
        this.cate.bwii.setMaximum(this.catc);
        this.cate.bwii.setValue(this.catb);
        this.cate.cata.append(this.catd + "\n");
    }
}

