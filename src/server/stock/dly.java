// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class dly
implements hcz {
    final /* synthetic */ bkv evD;

    dly(bkv bkv2) {
        this.evD = bkv2;
    }

    @Override
    public final void w() {
        hdz hdz2;
        double d2;
        double d3 = this.evD.JP.auk();
        while (bkv.a(this.evD).size() != 0 && !((d2 = (hdz2 = bkv.b(this.evD)).boZ()) >= d3)) {
            hdz2.bpb();
            if (!hdz2.isStarted() || !(hdz2.boZ() <= d2)) continue;
            hdz2.stop();
        }
    }
}

