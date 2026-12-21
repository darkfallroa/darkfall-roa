// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class raz
implements ndk {
    final /* synthetic */ ldc[] cksh;
    final /* synthetic */ nrt cksi;

    raz(hkw hkw2, ldc[] ldcArray, nrt nrt2) {
        this.cksh = ldcArray;
        this.cksi = nrt2;
    }

    @Override
    public void observeEvent() {
        if (this.cksh[0] == null) {
            return;
        }
        int n = this.cksh[0].bbks.pca();
        if (n < 0) {
            return;
        }
        String string = this.cksh[0].bbll.diy(n);
        this.cksi.buc("System Default".equals(string) ? "" : string);
    }
}

