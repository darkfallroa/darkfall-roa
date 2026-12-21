// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qgq
implements ndk {
    final /* synthetic */ qgm ceqm;

    qgq(qgm qgm2) {
        this.ceqm = qgm2;
    }

    @Override
    public void observeEvent() {
        if (this.ceqm.ceps == null) {
            this.ceqm.ceps = new nkj(this.ceqm.cepg.axkj.ryj(), 0.35);
        } else {
            this.ceqm.ceps.aiq(this.ceqm.cepg.axkj.ryj());
        }
    }
}

