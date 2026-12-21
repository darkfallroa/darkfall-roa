// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sfn
implements ndq {
    final /* synthetic */ jcm cvfo;

    sfn(jcm jcm2) {
        this.cvfo = jcm2;
    }

    public void aaa(brf brf2) {
        if (this.cvfo.ativ != null && this.cvfo.ativ.cav() == brf2.cav()) {
            this.cvfo.ativ.aab(brf2);
        } else if (this.cvfo.atiw != null && this.cvfo.atiw.cav() == brf2.cav()) {
            this.cvfo.atiw.aab(brf2);
        }
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aaa((brf)object);
    }
}

