// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jdq
implements Runnable {
    final /* synthetic */ int h;
    final /* synthetic */ int f;
    final /* synthetic */ String ggg;
    final /* synthetic */ hmu jwF;

    jdq(hmu hmu2, int n2, int n3, String string) {
        this.jwF = hmu2;
        this.h = n2;
        this.f = n3;
        this.ggg = string;
    }

    @Override
    public void run() {
        hmu.a(this.jwF).setString("" + this.h + "/" + this.f);
        if (hmu.a(this.jwF).isIndeterminate() && this.f != 0) {
            hmu.a(this.jwF).setIndeterminate(false);
            hmu.a(this.jwF).setString(null);
        }
        hmu.a(this.jwF).setMaximum(this.f);
        hmu.a(this.jwF).setValue(this.h);
        hmu.b(this.jwF).append(this.ggg + "\n");
    }
}

