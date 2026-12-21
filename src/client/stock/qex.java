// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qex
implements ndk {
    final /* synthetic */ qew cegl;

    qex(qew qew2) {
        this.cegl = qew2;
    }

    @Override
    public void observeEvent() {
        if (this.cegl.ayod < 0) {
            return;
        }
        if (this.cegl.ayoe) {
            return;
        }
        if (!this.cegl.cegh) {
            return;
        }
        if (this.cegl.cegg == null) {
            return;
        }
        this.cegl.cegg.ehr(this.cegl.ayod);
    }
}

