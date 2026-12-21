// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class skn
implements ndq {
    final /* synthetic */ skm cwmw;

    skn(skm skm2) {
        this.cwmw = skm2;
    }

    public void aab(qdy qdy2) {
        if (this.cwmw.cwmt == null || qdy2 == null) {
            return;
        }
        if (qdy2.cear == 21) {
            this.cwmw.cwmt.aai(qdy2);
            return;
        }
        if (qdy2.cear == 18) {
            this.cwmw.cwmt.aah(qdy2);
            return;
        }
        if (qdy2.cear != this.cwmw.ypk()) {
            return;
        }
        this.cwmw.cwmt.aag(skm.aaj(qdy2));
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aab((qdy)object);
    }
}

