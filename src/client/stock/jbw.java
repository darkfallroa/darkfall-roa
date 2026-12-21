// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jbw
implements ndq {
    final /* synthetic */ jbv athg;

    jbw(jbv jbv2) {
        this.athg = jbv2;
    }

    public void aaa(bqz bqz2) {
        if (bqz2 == null) {
            return;
        }
        Object object = bqz2.miw.utterDisplayName();
        if (bqz2.mim > 0) {
            object = (String)object + " (" + bqz2.mim + ")";
        }
        this.athg.atgl.bdx((String)object);
        brc brc2 = this.athg.atgq.mfz().aohf.oij();
        this.athg.aaa(bqz2, brc2);
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aaa((bqz)object);
    }
}

