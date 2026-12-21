// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jce
implements ndq {
    final /* synthetic */ jbv atho;

    jce(jbv jbv2) {
        this.atho = jbv2;
    }

    public void aaa(brf brf2) {
        jcj jcj2 = (jcj)this.atho.atgk.get(brf2.cav());
        if (jcj2 == null) {
            nhv.acy(jbv.atgi, "observerForTeamUpdated: Team component not found.");
            return;
        }
        jcj2.alw(brf2.cax());
        jcj2.setName(brf2.getName());
        jcj2.alx(brf2.getScore());
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aaa((brf)object);
    }
}

