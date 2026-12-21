// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rtk
implements ndk {
    final /* synthetic */ int crdl;
    final /* synthetic */ hmb crdm;

    rtk(hmb hmb2, int n) {
        this.crdm = hmb2;
        this.crdl = n;
    }

    @Override
    public void observeEvent() {
        this.crdm.ekw(this.crdl);
    }
}

