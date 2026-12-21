// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hol
extends ahe {
    final /* synthetic */ o itp;
    final /* synthetic */ aoq ii;

    hol(aoq aoq2, o o2) {
        this.ii = aoq2;
        this.itp = o2;
    }

    @Override
    public Object a() {
        return aoq.a(this.ii, this.itp);
    }

    @Override
    public void finished() {
        aoq.e(this.ii).setEnabled(true);
    }
}

