// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qgr
implements ndk {
    final /* synthetic */ qgm ceqn;

    qgr(qgm qgm2) {
        this.ceqn = qgm2;
    }

    @Override
    public void observeEvent() {
        if (this.ceqn.ceps == null) {
            return;
        }
        if (this.ceqn.ceps.aip(this.ceqn.cepg.axkj.ryj())) {
            this.ceqn.ceps = null;
            this.ceqn.uww();
        }
    }
}

