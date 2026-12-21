// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class dey
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ dyi epL;

    dey(dyi dyi2) {
        this.epL = dyi2;
    }

    @Override
    public final void w() {
        double d2 = dyi.a(this.epL).atZ() * 5.0;
        double d3 = Math.sin(d2);
        double d4 = (1.0 + d3) / 2.0;
        if (!(s || d4 >= 0.0 && d4 <= 1.0)) {
            throw new AssertionError();
        }
        double d5 = Math.abs(d3);
        if (!(s || d5 >= 0.0 && d5 <= 1.0)) {
            throw new AssertionError();
        }
        SFColorRGBA sFColorRGBA = new SFColorRGBA((float)d4, (float)d4, (float)d4, (float)d5);
        sFColorRGBA = sFColorRGBA.newShiftedBy(dyi.b(this.epL));
        this.epL.a(sFColorRGBA);
    }

    static {
        s = !gdf.class.desiredAssertionStatus();
    }
}

