// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class nks
implements ndk {
    final /* synthetic */ nkr btzf;

    nks(nkr nkr2) {
        this.btzf = nkr2;
    }

    @Override
    public final void observeEvent() {
        nkq nkq2;
        double d;
        double d2 = this.btzf.btzc.ryj();
        while (this.btzf.btzb.size() != 0 && !((d = (nkq2 = this.btzf.sle()).sky()) >= d2)) {
            nkq2.sld();
            if (!nkq2.sla() || !(nkq2.sky() <= d)) continue;
            nkq2.slc();
        }
    }
}

