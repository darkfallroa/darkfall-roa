// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class jca
implements ndq {
    final /* synthetic */ jbv athk;

    jca(jbv jbv2) {
        this.athk = jbv2;
    }

    public void aab(brc brc2) {
        jch jch2 = new jch(this.athk.atgq, null, SFPoint.ZERO, new SFSize(100, 36), brc2);
        this.athk.atgj.put(brc2.cau(), jch2);
        this.athk.aaa(jch2, jch2.cav());
        if (this.athk.aaa(brc2)) {
            bqz bqz2 = this.athk.atgq.mfz().aohf.oii();
            this.athk.aaa(bqz2, brc2);
        }
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aab((brc)object);
    }
}

