// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cql
implements hcz {
    final /* synthetic */ dqu dTB;

    cql(dqu dqu2) {
        this.dTB = dqu2;
    }

    @Override
    public final void w() {
        double d2 = dqu.a(this.dTB).sH().getValue();
        d2 = Math.max(d2, dqu.a(this.dTB).sI().getValue());
        dqu.a(this.dTB).sH().N(d2);
        double d3 = dqu.a(this.dTB).sJ().getValue();
        d3 = Math.min(dqu.a(this.dTB).sI().getValue(), d3);
        dqu.a(this.dTB).sJ().N(d3);
    }
}

