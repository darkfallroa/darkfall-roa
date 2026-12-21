// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ihs
implements ndk {
    final /* synthetic */ ihr aqik;

    ihs(ihr ihr2) {
        this.aqik = ihr2;
    }

    @Override
    public final void observeEvent() {
        jup jup2;
        int n = this.aqik.naa().aogg.wjx();
        int n2 = this.aqik.naa().aogg.wjy();
        if (n >= 0 && n2 >= 0) {
            if (this.aqik.amj(n, n2)) {
                this.aqik.mzy();
                this.aqik.ycs();
            }
        } else {
            this.aqik.nac();
        }
        if ((jup2 = this.aqik.mzz().ansf) != null && (n < 0 || n2 < 0)) {
            jup2.imx();
        }
    }
}

