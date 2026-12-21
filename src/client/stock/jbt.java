// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jbt
implements ndq {
    final /* synthetic */ jbj atgg;

    jbt(jbj jbj2) {
        this.atgg = jbj2;
    }

    public void aab(exx[] exxArray) {
        if (exxArray == null) {
            exxArray = new exx[]{};
        }
        this.atgg.atfm = exxArray;
        boolean bl = this.atgg.atfm.length > 0;
        this.atgg.atfa.bga(!bl);
        this.atgg.nsl();
        this.atgg.atfg.bew(!bl);
        this.atgg.atfe.bdx(bl ? String.format("%d structures available to build", this.atgg.atfm.length) : "No buildable structures loaded");
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aab((exx[])object);
    }
}

