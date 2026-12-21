// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cqt
implements hcz {
    final /* synthetic */ dqu dTB;

    cqt(dqu dqu2) {
        this.dTB = dqu2;
    }

    @Override
    public final void w() {
        double d2 = dqu.a(this.dTB).sI().getValue();
        d2 = Math.max(dqu.a(this.dTB).sJ().getValue(), d2);
        dqu.a(this.dTB).sI().N(d2);
        double d3 = dqu.a(this.dTB).sH().getValue();
        d3 = Math.max(d3, dqu.a(this.dTB).sI().getValue());
        dqu.a(this.dTB).sH().N(d3);
    }
}

