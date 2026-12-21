// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qfp
implements ndk {
    final /* synthetic */ qfo ceky;

    qfp(qfo qfo2) {
        this.ceky = qfo2;
    }

    @Override
    public void observeEvent() {
        qdw qdw2 = qdw.utv();
        if (qdw2 == null) {
            return;
        }
        if (!qdw2.utz()) {
            if (this.ceky.cekr != null) {
                this.ceky.cekr.aaa(qdw2.uub());
            }
            return;
        }
        qep qep2 = this.ceky.uwh();
        if (qep2 != null) {
            qep2.bpr(qdw2.uua());
        }
    }
}

