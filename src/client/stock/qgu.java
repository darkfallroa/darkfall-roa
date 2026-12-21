// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qgu
implements ndq {
    final /* synthetic */ qgt cere;

    qgu(qgt qgt2) {
        this.cere = qgt2;
    }

    public void aab(qdy qdy2) {
        if (this.cere.cera == null || qdy2 == null) {
            return;
        }
        if (qdy2.cear == 15) {
            if (this.cere.cera instanceof qgm) {
                ((qgm)this.cere.cera).aad(qdy2);
            }
            return;
        }
        if (qdy2.cear != this.cere.cerb) {
            return;
        }
        this.cere.cera.aac(qdy2);
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aab((qdy)object);
    }
}

