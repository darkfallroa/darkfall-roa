// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class rjz {
    int dfe;
    String aai = "";
    int afmq;
    int cnfi;
    int cnhb;
    int cnhc;
    int cnhd;
    int cnhe;

    rjz() {
    }

    void aaa(rjx rjx2) {
        this.cnfi += rjx2.cngw;
        if (rjv.exx(rjx2.cngv)) {
            ++this.cnhb;
        }
        if (rjv.exy(rjx2.cngv)) {
            ++this.cnhc;
        }
        if (rjv.exz(rjx2.cngv)) {
            ++this.cnhd;
        }
        if (rjv.eya(rjx2.cngv)) {
            ++this.cnhe;
        }
        if (rjx2.cngu.length() > 0) {
            this.aai = rjx2.cngu;
        }
    }
}

