// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jcf
implements ndq {
    final /* synthetic */ jbv athp;

    jcf(jbv jbv2) {
        this.athp = jbv2;
    }

    public void aay(Integer n) {
        jcj jcj2 = (jcj)this.athp.atgk.remove(n);
        if (jcj2 == null) {
            nhv.acy(jbv.atgi, "observerForTeamRemoved: Team component not found.");
            return;
        }
        jcj2.ous();
        this.athp.nsr();
    }
}

