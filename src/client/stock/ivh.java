// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ivh
implements ndk {
    final /* synthetic */ ivg asgp;

    ivh(ivg ivg2) {
        this.asgp = ivg2;
    }

    @Override
    public final void observeEvent() {
        --this.asgp.asgn;
        if (this.asgp.asgn == 0) {
            this.asgp.nns();
        } else {
            this.asgp.nnr();
        }
    }
}

