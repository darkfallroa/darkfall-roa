// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ai
implements hcz {
    final /* synthetic */ auq aT;

    ai(auq auq2) {
        this.aT = auq2;
    }

    @Override
    public final void w() {
        double d2 = auq.a(this.aT).atZ();
        double d3 = d2 * (double)auq.b((auq)this.aT).kFO;
        d3 = Math.sin(d3);
        d3 = Math.abs(d3);
        float f2 = (float)d3;
        auq.a(this.aT, f2);
    }
}

