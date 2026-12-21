// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jao
implements ndk {
    final /* synthetic */ jam cuxh;

    jao(jam jam2) {
        this.cuxh = jam2;
    }

    @Override
    public final void observeEvent() {
        if (this.cuxh.cstn == null || this.cuxh.cstn.isEmpty()) {
            this.cuxh.csto = false;
            return;
        }
        double d = this.cuxh.axfv.axkj.ryj();
        if (d - this.cuxh.cuwy >= 0.06666666666666667) {
            this.cuxh.cuwy = d;
            this.cuxh.psm();
        }
        this.cuxh.axfv.axkj.aag(this.cuxh.cuxg);
    }
}

