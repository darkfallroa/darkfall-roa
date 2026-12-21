// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qsq
implements ndf {
    final /* synthetic */ qsp chnh;

    qsq(qsp qsp2) {
        this.chnh = qsp2;
    }

    public void aac(qso qso2) {
        boolean bl;
        if (qso2 == null || qso2.chlz == null) {
            return;
        }
        boolean bl2 = this.chnh.aaa(this.chnh.chnb, this.chnh.chnc, qso2.chlz);
        boolean bl3 = this.chnh.aaa(this.chnh.chnd, this.chnh.chne, qso2.chlz);
        if (bl2) {
            this.chnh.chnb = null;
        } else if (bl3) {
            this.chnh.chnd = null;
        }
        boolean bl4 = bl = bl2 || bl3;
        if (this.chnh.chmz != null && this.chnh.chmz.equals(qso2.chlz)) {
            this.chnh.chmy = qso2;
            this.chnh.chmw.abt(qso2);
            return;
        }
        if (bl) {
            return;
        }
        this.chnh.chmz = qso2.chlz;
        this.chnh.chmy = qso2;
        this.chnh.chmw.abt(qso2);
        this.chnh.chmu.mkz().chms.mfn();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aac((qso)object);
    }
}

