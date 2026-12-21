// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class khz
implements ndk {
    final /* synthetic */ int aymv;
    final /* synthetic */ khy aymw;

    khz(khy khy2, int n) {
        this.aymw = khy2;
        this.aymv = n;
    }

    @Override
    public void observeEvent() {
        if (this.aymw.ayko == this.aymv) {
            this.aymw.pfn();
            return;
        }
        this.aymw.ayko = this.aymv;
        this.aymw.pfp();
        this.aymw.pfn();
        this.aymw.pfy();
    }
}

