// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class hvm
implements ndk {
    static final /* synthetic */ boolean aosq;
    final /* synthetic */ hvl aosr;

    hvm(hvl hvl2) {
        this.aosr = hvl2;
    }

    @Override
    public final void observeEvent() {
        double d = this.aosr.aosm.skn() * 5.0;
        double d2 = Math.sin(d);
        double d3 = (1.0 + d2) / 2.0;
        if (!(aosq || d3 >= 0.0 && d3 <= 1.0)) {
            throw new AssertionError();
        }
        double d4 = Math.abs(d2);
        if (!(aosq || d4 >= 0.0 && d4 <= 1.0)) {
            throw new AssertionError();
        }
        SFColorRGBA sFColorRGBA = new SFColorRGBA((float)d3, (float)d3, (float)d3, (float)d4);
        sFColorRGBA = sFColorRGBA.newShiftedBy(this.aosr.aosn);
        this.aosr.aca(sFColorRGBA);
    }

    static {
        aosq = !hvg.class.desiredAssertionStatus();
    }
}

