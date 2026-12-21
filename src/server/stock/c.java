// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class c
implements Runnable {
    final /* synthetic */ int f;
    final /* synthetic */ int h;
    final /* synthetic */ bhs d;

    c(bhs bhs2, int n2, int n3) {
        this.d = bhs2;
        this.f = n2;
        this.h = n3;
    }

    @Override
    public void run() {
        if (bhs.c(this.d).isIndeterminate()) {
            bhs.c(this.d).setIndeterminate(false);
            bhs.c(this.d).setString(null);
        }
        bhs.c(this.d).setMaximum(this.f);
        bhs.c(this.d).setValue(this.h);
    }
}

