// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lbq
implements ndk {
    final /* synthetic */ lbl bbfv;

    lbq(lbl lbl2) {
        this.bbfv = lbl2;
    }

    @Override
    public void observeEvent() {
        if (this.bbfv.bbff > 0) {
            --this.bbfv.bbff;
            this.bbfv.psx();
        }
    }
}

