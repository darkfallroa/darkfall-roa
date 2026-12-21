// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class fku
implements Runnable {
    final /* synthetic */ int h;
    final /* synthetic */ int f;
    final /* synthetic */ String ggg;
    final /* synthetic */ mi ggf;

    fku(mi mi2, int n2, int n3, String string) {
        this.ggf = mi2;
        this.h = n2;
        this.f = n3;
        this.ggg = string;
    }

    @Override
    public void run() {
        mi.a(this.ggf).setString("" + this.h + "/" + this.f);
        if (mi.a(this.ggf).isIndeterminate() && this.f != 0) {
            mi.a(this.ggf).setIndeterminate(false);
            mi.a(this.ggf).setString(null);
        }
        mi.a(this.ggf).setMaximum(this.f);
        mi.a(this.ggf).setValue(this.h);
        mi.b(this.ggf).append(this.ggg + "\n");
    }
}

