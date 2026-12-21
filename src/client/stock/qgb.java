// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qgb
implements ndq {
    final /* synthetic */ qfz cemw;

    qgb(qfz qfz2) {
        this.cemw = qfz2;
    }

    public void aaa(qdx qdx2) {
        if (this.cemw.cemr == null || qdx2 == null || qdx2.ceal != 8) {
            return;
        }
        if (qdx2.ceam == 0) {
            if (qdx2.cean == 0) {
                this.cemw.cemr.aay(qdx2.ceao, qdx2.ceap, qdx2.ceaq);
            }
            return;
        }
        if (qdx2.cean == 0) {
            this.cemw.cemr.eid(qdx2.ceam);
            this.cemw.oix();
        } else if (qdx2.cean == 2) {
            this.cemw.cemr.uwi();
        } else {
            this.cemw.cemr.uwj();
        }
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aaa((qdx)object);
    }
}

