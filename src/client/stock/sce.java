// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sce
implements ndk {
    final /* synthetic */ int cuib;
    final /* synthetic */ int cuic;
    final /* synthetic */ sbz cuid;

    sce(sbz sbz2, int n, int n2) {
        this.cuid = sbz2;
        this.cuib = n;
        this.cuic = n2;
    }

    @Override
    public void observeEvent() {
        if (this.cuib > 0) {
            this.cuid.cuhf.mfz().clkq.amf(this.cuic, this.cuib);
        }
    }
}

