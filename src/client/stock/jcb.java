// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jcb
implements ndq {
    final /* synthetic */ jbv athl;

    jcb(jbv jbv2) {
        this.athl = jbv2;
    }

    public void aab(brc brc2) {
        int n;
        jch jch2 = (jch)this.athl.atgj.get(brc2.cau());
        if (jch2 == null) {
            nhv.acz(jbv.atgi, "observerForMemberUpdated: component not found for " + brc2.cau());
            return;
        }
        int n2 = jch2.cav();
        if (n2 != (n = brc2.cav())) {
            this.athl.aaa(jch2, n2, false);
            jch2.dbg(n);
            this.athl.aaa(jch2, n);
        }
        if (jch2.euz() != brc2.euz()) {
            jch2.aab(brc2.euz());
        }
        if (this.athl.aaa(brc2)) {
            bqz bqz2 = this.athl.atgq.mfz().aohf.oii();
            this.athl.aaa(bqz2, brc2);
        }
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aab((brc)object);
    }
}

